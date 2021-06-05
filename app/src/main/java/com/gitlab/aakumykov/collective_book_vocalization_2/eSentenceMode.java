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
    DUMMY_MODE {
        @Override
        public int fgColorId() {
            throw new RuntimeException(DUMMY_MODE_EXCEPTION_MESSAGE);
        }

        @Override
        public int bgColorId() {
            throw new RuntimeException(DUMMY_MODE_EXCEPTION_MESSAGE);
        }
    };

    public abstract int fgColorId();
    public abstract int bgColorId();

    private static final String DUMMY_MODE_EXCEPTION_MESSAGE = "Это значение-заглушка, не предназначено для установки цветов";
}
