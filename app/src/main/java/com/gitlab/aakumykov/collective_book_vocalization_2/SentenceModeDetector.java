package com.gitlab.aakumykov.collective_book_vocalization_2;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SentenceModeDetector {

    public static eSentenceMode detectCollectiveSentenceMode(
            List<Sentence> allBookSentenceList,
            List<Sentence> selectedSentenceList
    ) {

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

        List<Integer> indexList = new ArrayList<>();
        for (Sentence sentence : selectedSentenceList)
            indexList.add(allBookSentenceList.indexOf(sentence));

        Integer maxIndex = allBookSentenceList.indexOf(selectedSentenceList.get(selectedSentenceList.size()-1));

        Optional<Integer> difference = indexList
                .stream()
                .reduce(new BinaryOperator<Integer>() {
                    @Override
                    public Integer apply(Integer integer, Integer integer2) {
                        return null;
                    }
                });


        return (1 == modeList.size()) ?
                modeList.get(0) :
                eSentenceMode.MIXED_MODE;

    }
}
