package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.utils;

import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.eSentenceMode;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupSelectionModeDetector {

    public static eSentenceMode detectGroupMode(
            List<Sentence> selectedSentenceList,
            List<Sentence> allSentenceList
    ) {

        // Список уникальных режимов, использованных в выделенных предложениях
        List<eSentenceMode> modeList = selectedSentenceList
                .stream()
                .map(new Function<Sentence, eSentenceMode>() {
                    @Override
                    public eSentenceMode apply(Sentence sentence) {
                        return sentence.getSentenceMode();
                    }
                })
                .distinct()
                .collect(Collectors.toList());

        /**
         * Результирующий режим. "Смешанный", если выделены предложения с разными режимами,
         *         если с одинаковыми, то общий для них (не смешанный).
         */
        eSentenceMode detectedMode = (1 == modeList.size()) ?
                modeList.get(0) :
                eSentenceMode.MIXED_MODE;

        // Определение, выделение с разрывами или нет.
        detectedMode.setIsSparsed(
                detectSparseSelection(selectedSentenceList, allSentenceList)
        );

        detectedMode.setIsSameCharacter(
                detectIsSameCharacter(selectedSentenceList)
        );

        return detectedMode;
    }


    private static boolean detectSparseSelection(
            List<Sentence> selectedSentenceList,
            List<Sentence> allSentenceList
    ) {

        List<Integer> selectedSentencesIndexList = selectedSentenceList.stream()
                .map(new Function<Sentence, Integer>() {
                    @Override
                    public Integer apply(Sentence sentence) {
                        return allSentenceList.indexOf(sentence);
                    }
                })
                .sorted()
                .collect(Collectors.toList());

        Integer maxSelectedSentenceIndex = selectedSentencesIndexList.get(selectedSentencesIndexList.size()-1);

        Optional<Integer> sumOfIndexIntervals = selectedSentencesIndexList
                .stream()
                .reduce(
                        new BinaryOperator<Integer>() {
                            @Override
                            public Integer apply(Integer integer, Integer integer2) {
                                return (integer2 - integer) * integer2;
                            }
                        }
                );

        return (! sumOfIndexIntervals.orElse(0).equals(maxSelectedSentenceIndex));
    }

    private static boolean detectIsSameCharacter(List<Sentence> selectedSentenceList) {

        List<Hero> heroList = selectedSentenceList
                        .stream()
                        .map(Sentence::getHero)
                        .distinct()
                        .collect(Collectors.toList());

        return 1 == heroList.size();
    }
}
