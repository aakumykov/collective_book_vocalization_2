package com.gitlab.aakumykov.collective_book_vocalization_2;

public enum eSentenceMode {

    UNASSIGNED {
        @Override
        public int fgColorId() {
            return R.color.unassigned_sentence_fg;
        }

        @Override
        public int bgColorId() {
            return R.color.unassigned_sentence_bg;
        }
    },
    ASSIGNED {
        @Override
        public int fgColorId() {
            return R.color.assigned_sentence_fg;
        }

        @Override
        public int bgColorId() {
            return R.color.assigned_sentence_fg;
        }
    },
    VOCALIZED {
        @Override
        public int fgColorId() {
            return R.color.vocalized_sentence_fg;
        }

        @Override
        public int bgColorId() {
            return R.color.vocalized_sentence_bg;
        }
    },
    SAVED {
        @Override
        public int fgColorId() {
            return R.color.saved_sentence_fg;
        }

        @Override
        public int bgColorId() {
            return R.color.saved_sentence_bg;
        }
    },
    MIXED_MODE {
        @Override
        public int fgColorId() {
            throw new RuntimeException(EXCEPTION_MESSAGE);
        }

        @Override
        public int bgColorId() {
            throw new RuntimeException(EXCEPTION_MESSAGE);
        }
    },
    DUMMY_MODE {
        @Override
        public int fgColorId() {
            throw new RuntimeException(EXCEPTION_MESSAGE);
        }

        @Override
        public int bgColorId() {
            throw new RuntimeException(EXCEPTION_MESSAGE);
        }
    };

    public static boolean isMixedMode(eSentenceMode testedMode) {
        return MIXED_MODE.equals(testedMode);
    }

    public abstract int fgColorId();
    public abstract int bgColorId();

    private static final String EXCEPTION_MESSAGE = "Это значение не предназначено для установки цветов";
}
