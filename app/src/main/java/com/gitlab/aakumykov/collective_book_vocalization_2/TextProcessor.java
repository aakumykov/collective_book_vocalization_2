package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextProcessor {

    private static final String TAG = TextProcessor.class.getSimpleName();

    public static final String EOL_PATTERN = "\n\n";

    // Разные виды "тире", встречающиеся в тексте (не факт, что это все)
    private static final char[] DASH_LIST = new char[]{
            '-',
            '−',
            '–',
            '—',
    };

    // Строка для использования в регулярном выражении
    private static String DASH_PATTERN = "";


    // Собираю единый паттерн знаков тире
    static {
        for (char aDash : DASH_LIST)
            DASH_PATTERN += aDash;
    }


    public static List<Sentence> splitTextToSentences(String rawText, @NonNull String bookId) {

        List<DialogPattern> allDialogPatterns = new ArrayList<>();
        allDialogPatterns.add(new DialogPattern(',', "@DIALOG_COMMA@"));
        allDialogPatterns.add(new DialogPattern('.', "@DIALOG_DOT@"));
        allDialogPatterns.add(new DialogPattern('?', "@DIALOG_QUESTION@"));
        allDialogPatterns.add(new DialogPattern('!', "@DIALOG_ACCENT@"));

        List<SentencePattern> allSentencePatterns = new ArrayList<>();
        allSentencePatterns.add(new SentencePattern('.', "@SENTENCE_DOT@"));
        allSentencePatterns.add(new SentencePattern('!', "@SENTENCE_ACCENT@"));
        allSentencePatterns.add(new SentencePattern('?', "@SENTENCE_QUESTION@"));
        allSentencePatterns.add(new SentencePattern(':', "@SENTENCE_COLON@"));


        List<String> bookRawLines = RawTextProcessor.splitTextToLines(rawText);

        List<Sentence> sentenceList = new ArrayList<>();


        int orderCounter = 0;

        /* Разбиваю строки (фактически, параграфы) на предложения, а предложения с диалогами на
           "диалоговые" части. */
        for (String paragraphRawLine : bookRawLines) {

            // Заменяю разделители на временные заглушки
            for (DialogPattern dialogPattern : allDialogPatterns)
                paragraphRawLine = paragraphRawLine.replaceAll(
                        dialogPattern.getPattern(),
                        dialogPattern.getReplacementString()
                );

            for (SentencePattern sentencePattern : allSentencePatterns)
                paragraphRawLine = paragraphRawLine.replaceAll(
                        sentencePattern.getPattern(),
                        sentencePattern.getReplacementString()
                );

            // Сохраняю позиции заглушек ...
            List<Delimiter> allDelimiters = new ArrayList<>();

            // ... разделителей диалогов
            for (DialogPattern dialogPattern : allDialogPatterns) {

                String replacementSearchPattern = "(" + dialogPattern.getReplacementString() + ")";

                Matcher matcher = Pattern.compile(replacementSearchPattern).matcher(paragraphRawLine);

                while (matcher.find()) {
                    int start = matcher.start();
                    int end = matcher.end();
                    allDelimiters.add(new Delimiter(
                            start,
                            end,
                            dialogPattern.getReplacementString(),
                            dialogPattern.getRestoringString()
                    ));
                }
            }

            // ... разделителей предложений
            for (SentencePattern pattern : allSentencePatterns) {
                String replacementSearchPattern = "(" + pattern.getReplacementString() + ")";

                Matcher matcher = Pattern.compile(replacementSearchPattern).matcher(paragraphRawLine);

                while (matcher.find()) {
                    int start = matcher.start();
                    int end = matcher.end();
                    allDelimiters.add(new Delimiter(
                            start,
                            end,
                            pattern.getReplacementString(),
                            pattern.getRestoringString()
                    ));
                }
            }

            // Выделяю кусочки текста (предложения и части диалогов), ориентируясь на разделители.
            Collections.sort(allDelimiters);

            int startOfTextPiece = 0;

            for (Delimiter delimiter : allDelimiters) {

                String textPiece = paragraphRawLine.substring(startOfTextPiece, delimiter.getStart());

                textPiece += delimiter.getOriginalEnding();

                textPiece = textPiece.trim();

                Sentence sentence = new Sentence(
                        UUID.randomUUID().toString(),
                        bookId,
                        textPiece,
                        (0 == startOfTextPiece)
                );

                sentence.setOrderNum(orderCounter++);

                sentenceList.add(sentence);

                startOfTextPiece = delimiter.getEnd();
            }


            // Последний кусочек каждой строки обрабатывается отдельно
            String endTextPiece = paragraphRawLine.substring(startOfTextPiece);

            endTextPiece = endTextPiece.trim();

            Sentence sentence = new Sentence(
                    UUID.randomUUID().toString(),
                    bookId,
                    endTextPiece,
                    (0 == startOfTextPiece)
            );

            sentence.setOrderNum(orderCounter++);

            sentenceList.add(sentence);
        }

        return sentenceList;
    }



    private abstract static class TextPiecePattern {

        private final char mMainCharacter;
        private final String mReplacementString;

        public TextPiecePattern(char mainCharacter, String mReplacementString) {
            this.mMainCharacter = mainCharacter;
            this.mReplacementString = mReplacementString;
        }

        public char getMainCharacter() {
            return mMainCharacter;
        }

        public String getReplacementString() {
            return mReplacementString;
        }

        public abstract String getPattern();

        public abstract String getRestoringString();
    }

    private static class DialogPattern extends TextPiecePattern {

        public DialogPattern(char mainCharacter, String replacement) {
            super(mainCharacter, replacement);
        }

        public String getPattern() {
            return "[" + getMainCharacter() + "]\\s+[" + TextProcessor.DASH_PATTERN + "]\\s+";
        }

        @Override
        public String getRestoringString() {
            return getMainCharacter() + " - ";
        }

        @NonNull
        @Override
        public String toString() {
            return DialogPattern.class.getSimpleName() + " { "+ getReplacementString() + ", " + getPattern() + " }";
        }
    }

    private static class SentencePattern extends TextPiecePattern {

        public SentencePattern(char mainCharacter, String replacement) {
            super(mainCharacter, replacement);
        }

        @Override
        public String getPattern() {
            return "["+getMainCharacter()+"]\\s+";
        }

        @Override
        public String getRestoringString() {
            return getMainCharacter() + " ";
        }
    }

    private static class Delimiter implements Comparable<Delimiter> {

        private final int mStart;
        private final int mEnd;
        private final String mDelimiterString;
        private final String mRestoringString;

        public Delimiter(int start, int end, String delimiterString, String restoringString) {
            mStart = start;
            mEnd = end;
            mDelimiterString = delimiterString;
            mRestoringString = restoringString;
        }

        public int getStart() {
            return mStart;
        }

        public int getEnd() {
            return mEnd;
        }

        public String getDelimiterString() {
            return mDelimiterString;
        }

        public String getOriginalEnding() {
            return mRestoringString;
        }

        @NonNull
        @Override
        public String toString() {
            return Delimiter.class.getSimpleName() + " { " + mDelimiterString + " ("+mStart+", "+mEnd+") "+mRestoringString+" }";
        }

        @Override
        public int compareTo(Delimiter delimiter) {
            Integer firstStartIndex = getStart();
            Integer secondStartIndex = delimiter.getStart();
            return firstStartIndex.compareTo(secondStartIndex);
        }
    }
}
