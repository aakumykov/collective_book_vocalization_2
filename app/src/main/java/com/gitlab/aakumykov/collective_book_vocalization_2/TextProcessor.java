package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.util.Log;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class TextProcessor {

    private static final String TAG = TextProcessor.class.getSimpleName();

    public static List<Sentence> splitTextToSentencesOLDEST(String rawText) {

        final String sentenceDelimiterPatternDot = "[.]\\s+"; // А другие знаки препинания?
        final String sentenceDelimiterPatternAccent = "[!]\\s+"; // А другие знаки препинания?
        final String sentenceDelimiterPatternQuestion = "[?]\\s+"; // А другие знаки препинания?
        final String dialogDelimiterPattern = "^\\s*[-]+\\s*.+$";
        final String dialogPartsDelimiterPattern = "[.!?]\\s+-\\s";
//        final String combinedSplitPattern = "(" + sentenceDelimiterPattern + "|" + dialogDelimiterPattern + ")";
        final String firstLineIndent = "   ";

        List<Sentence> sentenceList = new ArrayList<>();

        String[] paragraphs = rawText.split(RawBookLoader.PARAGRAPH_DELIMITER);

        Object[] paragraphsWithRedLine = Arrays.stream(paragraphs)
                .map(new Function<String, String>() {
                    @Override
                    public String apply(String s) {
                        return firstLineIndent + s;
                    }
                })
                .toArray();

        Object[] dotSentences = Arrays.stream(paragraphs)
                .flatMap(new Function<String, Stream<?>>() {
                    @Override
                    public Stream<?> apply(String oneParagraph) {
                        String[] dotSentences = oneParagraph.split("[.]\\s+");
                        return Arrays.stream(dotSentences);
                    }
                })
                .toArray();

        Arrays.stream(paragraphs)
                // Добавляю красную строку
                .map(new Function<String, String>() {
                    @Override
                    public String apply(String s) {
                        return firstLineIndent + s;
                    }
                })
                // Разбиваю параграфы на предложения по конечной точке.
                .flatMap(new Function<String, Stream<String>>() {
                    @Override
                    public Stream<String> apply(String paragraphText) {
                        return Arrays.stream(paragraphText.split(sentenceDelimiterPatternDot));
                    }
                })
                // Оборачиваю предложения в объекты RawSentence
                .map(new Function<String, TextSentence>() {
                    @Override
                    public TextSentence apply(String s) {
                        return new TextSentence(s, ".");
                    }
                })
                // Разбиваю параграфы на предложения по конечному восклицательному знаку.
                .flatMap(new Function<TextSentence, Stream<String>>() {
                    @Override
                    public Stream<String> apply(TextSentence textSentence) {
                        return Arrays.stream(textSentence.toString().split(sentenceDelimiterPatternAccent));
                    }
                })
                // Оборачиваю предложения в объекты RawSentence
                .map(new Function<String, TextSentence>() {
                    @Override
                    public TextSentence apply(String s) {
                        return new TextSentence(s, ".");
                    }
                })
                .forEach(textSentence -> {
//                    Log.d(TAG, paragraphString);
                    sentenceList.add(new Sentence(
                            UUID.randomUUID().toString(),
                            textSentence.toString(),
                            true
                    ));
                });

        /*for (int i=0; i<textLines.length; i++) {

            final boolean isNewParagraph = (0 == i);

            String oneParagraph = textLines[i];

            oneParagraph = firstLineIndent + oneParagraph;

            String[] sentenceStrings = oneParagraph.split(sentenceDelimiterPattern);

            Arrays.stream(sentenceStrings)
                    .map(new Function<String, String>() {
                        @Override
                        public String apply(String s) {
                            return s + "@ ";
                        }
                    })
                    .flatMap(new Function<String, Stream<String>>() {
                        @Override
                        public Stream<String> apply(String s) {
                            return Arrays.stream(s.split(dialogDelimiterPattern));
                        }
                    })
                    *//*.flatMap(new Function<String, Stream<String>>() {
                        @Override
                        public Stream<String> apply(String s) {
                            return Arrays.stream(s.split(dialogPartsDelimiterPattern));
                        }
                    })*//*
                    .forEach(new Consumer<String>() {
                        @Override
                        public void accept(String s) {

                            Sentence sentence = new Sentence(
                                    UUID.randomUUID().toString(),
                                    s,
                                    isNewParagraph
                            );

                            sentenceList.add(sentence);
                        }
                    });

            *//*for (int j=0; j < sentenceStrings.length; j++) {
                String oneSentenceString = sentenceStrings[j];
                oneSentenceString += ". ";

                Sentence sentence = new Sentence(
                        UUID.randomUUID().toString(),
                        oneSentenceString,
                        0 == j
                );

                sentenceList.add(sentence);
            }*//*
        }*/

        return sentenceList;
    }

    public static List<Sentence> splitTextToSentencesOLD(String rawText) {
        List<Sentence> list = new ArrayList<>();

        String[] textLines = rawText.split(RawBookLoader.PARAGRAPH_DELIMITER);

        /*List<TextSentence> textSentences = new ArrayList<>();
        for (String aLine : textLines) {
            String[] dotSentences = aLine.split("[.]\\s+");
            for (String oneDotSentence : dotSentences) {
                String tailLetter = String.valueOf(oneDotSentence.charAt(oneDotSentence.length()-1));
                String tailCharacter = (tailLetter.matches("[.:?!-]")) ? "" : ".";
                textSentences.add(new TextSentence(oneDotSentence, tailCharacter));
            }
        }*/

        String text = "- Много ты понимаешь! - говорю я. - Конечно, “Москвич”, - говорит Мишка. - Посмотри, какой у него капор. - Какой, - говорю, - капор? Это у девчонок бывает капор, а у машины - капот! Ты посмотри, какой кузов. Мишка посмотрел и говорит:";

//        String pattern = "(?<dialog_accented_text>.+)(?<dialog_accent_delimiter>[!]\\s+[-]\\s+)";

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

        for (DialogPattern dialogPattern : dialogPatternList)
            text = text.replaceAll(dialogPattern.getPattern(), dialogPattern.getReplacementString());

        for (SentencePattern sentencePattern : sentencePatternList)
            text = text.replaceAll(sentencePattern.getPattern(), sentencePattern.getReplacementString());

        String[] specialPatterns = {
                "@DIALOG_COMMA@",
                "@DIALOG_DOT@",
                "@DIALOG_QUESTION@",
                "@DIALOG_ACCENT@",
                "@SENTENCE_DOT@",
                "@SENTENCE_ACCENT@",
                "@SENTENCE_QUESTION@",
                "@SENTENCE_COLON@",
        };

        String mixedPattern = "(.+?)("+specialPatterns[0]+")";
        for (int i=1; i<specialPatterns.length; i++)
            mixedPattern += "|(.+?)("+specialPatterns[i]+")";

        Pattern pattern = Pattern.compile(mixedPattern);
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            String textPiece = matcher.group(1);
            String delimiter = matcher.group(2);
//            String textPiece = text.substring(matcher.start(), matcher.end());
            Log.d(TAG, "delimiter: "+delimiter+", textPiece: "+textPiece);
        }

        return list;
    }

    public static List<Sentence> splitTextToSentences3(String rawText) {

        List<Sentence> sentenceList = new ArrayList<>();

        Arrays.stream(rawText.split(RawBookLoader.PARAGRAPH_DELIMITER))
                .map(new Function<String, String>() {
                    @Override
                    public String apply(String s) {
                        return s;
                    }
                })
                .flatMap(new Function<String, Stream<String>>() {
                    @Override
                    public Stream<String> apply(String s) {
                        String character = ",";
                        String[] parts = s.split("["+character+"]\\s+[-]\\s+");
                        String[] repairedParts = new String[parts.length];
                        for (int i=0; i<parts.length-1; i++)
                            repairedParts[i] = parts[i] + character + " - ";
                        repairedParts[repairedParts.length-1] = parts[parts.length-1];
                        return Arrays.stream(repairedParts);
                    }
                })
                .flatMap(new Function<String, Stream<String>>() {
                    @Override
                    public Stream<String> apply(String s) {
                        String character = ".";
                        String[] parts = s.split("["+character+"]\\s+[-]\\s+");
                        String[] repairedParts = new String[parts.length];
                        for (int i=0; i<parts.length-1; i++)
                            repairedParts[i] = parts[i] + character + " - ";
                        repairedParts[repairedParts.length-1] = parts[parts.length-1];
                        return Arrays.stream(repairedParts);
                    }
                })
                .flatMap(new Function<String, Stream<String>>() {
                    @Override
                    public Stream<String> apply(String s) {
                        String character = "!";
                        String[] parts = s.split("["+character+"]\\s+[-]\\s+");
                        String[] repairedParts = new String[parts.length];
                        for (int i=0; i<parts.length-1; i++)
                            repairedParts[i] = parts[i] + character + " - ";
                        repairedParts[repairedParts.length-1] = parts[parts.length-1];
                        return Arrays.stream(repairedParts);
                    }
                })
                .flatMap(new Function<String, Stream<String>>() {
                    @Override
                    public Stream<String> apply(String s) {
                        String character = "?";
                        String[] parts = s.split("["+character+"]\\s+[-]\\s+");
                        String[] repairedParts = new String[parts.length];
                        for (int i=0; i<parts.length-1; i++)
                            repairedParts[i] = parts[i] + character + " - ";
                        repairedParts[repairedParts.length-1] = parts[parts.length-1];
                        return Arrays.stream(repairedParts);
                    }
                })
                .flatMap(new Function<String, Stream<String>>() {
                    @Override
                    public Stream<String> apply(String s) {
                        String character = ":";
                        String[] parts = s.split("["+character+"]\\s+");
                        String[] repairedParts = new String[parts.length];
                        for (int i=0; i<parts.length-1; i++)
                            repairedParts[i] = parts[i] + character;
                        repairedParts[repairedParts.length-1] = parts[parts.length-1];
                        return Arrays.stream(repairedParts);
                    }
                })
                .flatMap(new Function<String, Stream<String>>() {
                    @Override
                    public Stream<String> apply(String s) {
                        String character = "!";
                        String[] parts = s.split("["+character+"]\\s+");
                        String[] repairedParts = new String[parts.length];
                        for (int i=0; i<parts.length-1; i++)
                            repairedParts[i] = parts[i] + character;
                        repairedParts[repairedParts.length-1] = parts[parts.length-1];
                        return Arrays.stream(repairedParts);
                    }
                })
                .flatMap(new Function<String, Stream<String>>() {
                    @Override
                    public Stream<String> apply(String s) {
                        String character = "?";
                        String[] parts = s.split("["+character+"]\\s+");
                        String[] repairedParts = new String[parts.length];
                        for (int i=0; i<parts.length-1; i++)
                            repairedParts[i] = parts[i] + character;
                        repairedParts[repairedParts.length-1] = parts[parts.length-1];
                        return Arrays.stream(repairedParts);
                    }
                })
                .flatMap(new Function<String, Stream<String>>() {
                    @Override
                    public Stream<String> apply(String s) {
                        String character = ".";
                        String[] parts = s.split("["+character+"]\\s+");
                        String[] repairedParts = new String[parts.length];
                        for (int i=0; i<parts.length-1; i++)
                            repairedParts[i] = parts[i] + character;
                        repairedParts[repairedParts.length-1] = parts[parts.length-1];
                        return Arrays.stream(repairedParts);
                    }
                })
                .forEach(new Consumer<String>() {
                    @Override
                    public void accept(String s) {
                        sentenceList.add(new Sentence(
                                UUID.randomUUID().toString(),
                                s,
                                false
                        ));
                    }
                });

        return sentenceList;
    }

    public static List<Sentence> splitTextToSentences(String rawText) {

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

        String[] lines = rawText.split(RawBookLoader.PARAGRAPH_DELIMITER);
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

            for (Delimiter delimiter : delimiterList) {
                String textPiece = textLine.substring(textPieceStart, delimiter.getStart());
                textPiece += delimiter.getRestoringString();
                sentenceList.add(new Sentence(
                        UUID.randomUUID().toString(),
                        textPiece,
                        (0 == textPieceStart)
                ));
                textPieceStart = delimiter.getEnd();
//                textLine = textLine.substring(delimiter.getEnd(), textLine.length());
            }

            String endTextPiece = textLine.substring(textPieceStart, textLine.length());
            sentenceList.add(new Sentence(
                    UUID.randomUUID().toString(),
                    endTextPiece,
                    (0 == textPieceStart)
            ));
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
