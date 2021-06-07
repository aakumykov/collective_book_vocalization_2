package com.gitlab.aakumykov.collective_book_vocalization_2;

import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SentenceModeDetector {

    public static eSentenceMode detectCollectiveSentenceMode(Collection<Sentence> selectedSentenceList) {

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

        return (1 == modeList.size()) ?
                modeList.get(0) :
                eSentenceMode.MIXED_MODE;

    }
}
