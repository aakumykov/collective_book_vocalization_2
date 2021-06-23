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


    public static List<Sentence> splitTextToSentences(String rawText, @NonNull String bookId) {

        List<DialogPattern> dialogPatternList = new ArrayList<>();
        dialogPatternList.add(new DialogPattern(",", "@DIALOG_COMMA@"));
        dialogPatternList.add(new DialogPattern(".", "@DIALOG_DOT@"));
        dialogPatternList.add(new DialogPattern("?", "@DIALOG_QUESTION@"));
        dialogPatternList.add(new DialogPattern("!", "@DIALOG_ACCENT@"));

        List<SentencePattern> sentencePatternList = new ArrayList<>();
        sentencePatternList.add(new SentencePattern(".", "@SENTENCE_DOT@"));
        sentencePatternList.add(new SentencePattern("!", "@SENTENCE_ACCENT@"));
        sentencePatternList.add(new SentencePattern("?", "@SENTENCE_QUESTION@"));
        sentencePatternList.add(new SentencePattern(":", "@SENTENCE_COLON@"));

        String[] lines = rawText.split(RawTextLoader.PARAGRAPH_DELIMITER);
        List<Sentence> sentenceList = new ArrayList<>();

        for (String textLine : lines) {

            // Заменяю
            for (DialogPattern dialogPattern : dialogPatternList)
                textLine = textLine.replaceAll(dialogPattern.getPattern(), dialogPattern.getReplacementString());

            for (SentencePattern sentencePattern : sentencePatternList)
                textLine = textLine.replaceAll(sentencePattern.getPattern(), sentencePattern.getReplacementString());

            // Нахожу позиции
            List<Delimiter> delimiterList = new ArrayList<>();

//        findDelimiterPositions()
            for (DialogPattern dialogPattern : dialogPatternList) {
                String replacementSearchPattern = "(" + dialogPattern.getReplacementString() + ")";

                Matcher matcher = Pattern.compile(replacementSearchPattern).matcher(textLine);

                while (matcher.find()) {
                    int start = matcher.start();
                    int end = matcher.end();
                    delimiterList.add(new Delimiter(
                            start,
                            end,
                            dialogPattern.getReplacementString(),
                            dialogPattern.getRestoringString()
                    ));
                }
            }

            for (SentencePattern pattern : sentencePatternList) {
                String replacementSearchPattern = "(" + pattern.getReplacementString() + ")";

                Matcher matcher = Pattern.compile(replacementSearchPattern).matcher(textLine);

                while (matcher.find()) {
                    int start = matcher.start();
                    int end = matcher.end();
                    delimiterList.add(new Delimiter(
                            start,
                            end,
                            pattern.getReplacementString(),
                            pattern.getRestoringString()
                    ));
                }
            }


            // Выделяю кусочки текста с соответствующими окончаниями
            Collections.sort(delimiterList);

            int textPieceStart = 0;

            int counter = 0;

            for (Delimiter delimiter : delimiterList) {
                String textPiece = textLine.substring(textPieceStart, delimiter.getStart());
                textPiece += delimiter.getRestoringString();

                Sentence sentence = new Sentence(
                        UUID.randomUUID().toString(),
                        bookId,
                        textPiece,
                        (0 == textPieceStart)
                );

                sentence.setOrderNum(counter++);

                sentenceList.add(sentence);
                textPieceStart = delimiter.getEnd();
            }


            String endTextPiece = textLine.substring(textPieceStart);

            Sentence sentence = new Sentence(
                    UUID.randomUUID().toString(),
                    bookId,
                    endTextPiece,
                    (0 == textPieceStart)
            );

            sentence.setOrderNum(counter);

            sentenceList.add(sentence);
        }

        return sentenceList;
    }



    private abstract static class TextPiecePattern {
        private String mMainCharacter;
        private String mReplacementString;

        public TextPiecePattern(String mainCharacter, String mReplacementString) {
            this.mMainCharacter = mainCharacter;
            this.mReplacementString = mReplacementString;
        }

        public String getMainCharacter() {
            return mMainCharacter;
        }

        public String getReplacementString() {
            return mReplacementString;
        }

        public abstract String getPattern();

        public abstract String getRestoringString();
    }

    private static class DialogPattern extends TextPiecePattern {
        public DialogPattern(String mainCharacter, String replacement) {
            super(mainCharacter, replacement);
        }

        public String getPattern() {
            return "["+getMainCharacter()+"]\\s+[-]\\s+";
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
        public SentencePattern(String mainCharacter, String replacement) {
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

        public String getRestoringString() {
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
