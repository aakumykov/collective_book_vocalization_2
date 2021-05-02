package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.util.Log;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class TextProcessor {

    private static final String TAG = TextProcessor.class.getSimpleName();

    public static List<Sentence> splitTextToSentences(String rawText) {

        final String paragraphDelimiterPattern = "\\n";
        final String sentenceDelimiterPatternDot = "[.]\\s+"; // А другие знаки препинания?
        final String sentenceDelimiterPatternAccent = "[!]\\s+"; // А другие знаки препинания?
        final String sentenceDelimiterPatternQuestion = "[?]\\s+"; // А другие знаки препинания?
        final String dialogDelimiterPattern = "^\\s*[-]+\\s*.+$";
        final String dialogPartsDelimiterPattern = "[.!?]\\s+-\\s";
//        final String combinedSplitPattern = "(" + sentenceDelimiterPattern + "|" + dialogDelimiterPattern + ")";

        final String firstLineIndent = "  ";

        List<Sentence> sentenceList = new ArrayList<>();

        Arrays.stream(rawText.split(paragraphDelimiterPattern))
                .forEach(paragraphString -> {
                    Log.d(TAG, paragraphString);
                    sentenceList.add(new Sentence(
                            UUID.randomUUID().toString(),
                            paragraphString,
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
