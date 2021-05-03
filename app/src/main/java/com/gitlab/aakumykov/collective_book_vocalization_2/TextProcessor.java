package com.gitlab.aakumykov.collective_book_vocalization_2;

import androidx.annotation.NonNull;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Stream;

public class TextProcessor {

    private static final String TAG = TextProcessor.class.getSimpleName();

    public static List<Sentence> splitTextToSentencesOLD(String rawText) {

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


    public static List<Sentence> splitTextToSentences(String rawText) {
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
        dialogPatternList.add(new DialogPattern(",", "*COMMA*"));
        dialogPatternList.add(new DialogPattern(".", "*DOT*"));
        dialogPatternList.add(new DialogPattern("?", "*QUESTION*"));
        dialogPatternList.add(new DialogPattern("!", "*ACCENT*"));

        for (DialogPattern dialogPattern : dialogPatternList) {
            text = text.replaceAll(dialogPattern.getPattern(), dialogPattern.replacement);
        }

        return list;
    }

    private static class DialogPattern {
        protected final String replacement;
        private final String mainCharacter;
        public DialogPattern(String mainCharacter, String replacement) {
            this.replacement = replacement;
            this.mainCharacter = mainCharacter;
        }
        public String getPattern() {
            return "["+mainCharacter+"]\\s+[-]\\s+";
        }

        @NonNull
        @Override
        public String toString() {
            return DialogPattern.class.getSimpleName() + " { "+ this.replacement + " " + getPattern() + " }";
        }
    }
}
