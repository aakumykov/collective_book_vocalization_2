package com.gitlab.aakumykov.collective_book_vocalization_2;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Stream;

public class TextProcessor {

    private static final String TAG = TextProcessor.class.getSimpleName();

    public static List<Sentence> splitTextToSentences(String rawText) {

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
                .map(new Function<String, RawSentence>() {
                    @Override
                    public RawSentence apply(String s) {
                        return new RawSentence(s, ".");
                    }
                })
                // Разбиваю параграфы на предложения по конечному восклицательному знаку.
                .flatMap(new Function<RawSentence, Stream<String>>() {
                    @Override
                    public Stream<String> apply(RawSentence rawSentence) {
                        return Arrays.stream(rawSentence.toString().split(sentenceDelimiterPatternAccent));
                    }
                })
                // Оборачиваю предложения в объекты RawSentence
                .map(new Function<String, RawSentence>() {
                    @Override
                    public RawSentence apply(String s) {
                        return new RawSentence(s, ".");
                    }
                })
                .forEach(rawSentence -> {
//                    Log.d(TAG, paragraphString);
                    sentenceList.add(new Sentence(
                            UUID.randomUUID().toString(),
                            rawSentence.toString(),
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
}
