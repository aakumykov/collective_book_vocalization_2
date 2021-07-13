package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;

public enum eSentenceMode {

    UNASSIGNED {
        private boolean mIsSparsed;
        private boolean mIsSameCharacter;

        @Override
        public int fgColorId() {
            return R.color.unassigned_sentence_fg;
        }

        @Override
        public int bgColorId() {
            return R.color.unassigned_sentence_bg;
        }

        @Override
        public boolean isSparsed() {
            return mIsSparsed;
        }

        @Override
        public void setIsSparsed(boolean b) {
            mIsSparsed = b;
        }

        @Override
        public boolean isSameCharacter() {
            return mIsSameCharacter;
        }

        @Override
        public void setIsSameCharacter(boolean b) {
            mIsSameCharacter = b;
        }
    },
    ASSIGNED {
        private boolean mIsSparsed;
        private boolean mIsSameCharacter;
        
        @Override
        public int fgColorId() {
            return R.color.assigned_sentence_fg;
        }

        @Override
        public int bgColorId() {
            return R.color.assigned_sentence_fg;
        }

        @Override
        public boolean isSparsed() {
            return mIsSparsed;
        }

        @Override
        public void setIsSparsed(boolean b) {
            mIsSparsed = b;
        }

        @Override
        public boolean isSameCharacter() {
            return mIsSameCharacter;
        }

        @Override
        public void setIsSameCharacter(boolean b) {
            mIsSameCharacter = b;
        }
    },
    VOCALIZED {
        private boolean mIsSparsed;
        private boolean mIsSameCharacter;

        @Override
        public int fgColorId() {
            return R.color.vocalized_sentence_fg;
        }

        @Override
        public int bgColorId() {
            return R.color.vocalized_sentence_bg;
        }

        @Override
        public boolean isSparsed() {
            return mIsSparsed;
        }

        @Override
        public void setIsSparsed(boolean b) {
            mIsSparsed = b;
        }

        @Override
        public boolean isSameCharacter() {
            return mIsSameCharacter;
        }

        @Override
        public void setIsSameCharacter(boolean b) {
            mIsSameCharacter = b;
        }
    },
    SAVED {
        private boolean mIsSparsed;
        private boolean mIsSameCharacter;

        @Override
        public int fgColorId() {
            return R.color.saved_sentence_fg;
        }

        @Override
        public int bgColorId() {
            return R.color.saved_sentence_bg;
        }

        @Override
        public boolean isSparsed() {
            return mIsSparsed;
        }

        @Override
        public void setIsSparsed(boolean b) {
            mIsSparsed = b;
        }

        @Override
        public boolean isSameCharacter() {
            return mIsSameCharacter;
        }

        @Override
        public void setIsSameCharacter(boolean b) {
            mIsSameCharacter = b;
        }
    },
    MIXED_MODE {
        private boolean mIsSparsed;
        private boolean mIsSameCharacter;

        @Override
        public int fgColorId() {
            throw new RuntimeException(EXCEPTION_MESSAGE);
        }

        @Override
        public int bgColorId() {
            throw new RuntimeException(EXCEPTION_MESSAGE);
        }

        @Override
        public boolean isSparsed() {
            return mIsSparsed;
        }

        @Override
        public void setIsSparsed(boolean b) {
            mIsSparsed = b;
        }

        @Override
        public boolean isSameCharacter() {
            return mIsSameCharacter;
        }

        @Override
        public void setIsSameCharacter(boolean b) {
            mIsSameCharacter = b;
        }
    },
    DUMMY_MODE {
        private boolean mIsSparsed;
        private boolean mIsSameCharacter;

        @Override
        public int fgColorId() {
            throw new RuntimeException(EXCEPTION_MESSAGE);
        }

        @Override
        public int bgColorId() {
            throw new RuntimeException(EXCEPTION_MESSAGE);
        }

        @Override
        public boolean isSparsed() {
            return mIsSparsed;
        }

        @Override
        public void setIsSparsed(boolean b) {
            mIsSparsed = b;
        }

        @Override
        public boolean isSameCharacter() {
            return mIsSameCharacter;
        }

        @Override
        public void setIsSameCharacter(boolean b) {
            mIsSameCharacter = b;
        }
    };

    
    public static boolean isMixedMode(eSentenceMode testedMode) {
        return MIXED_MODE.equals(testedMode);
    }

    public abstract int fgColorId();
    public abstract int bgColorId();

    public abstract void setIsSparsed(boolean b);
    public abstract boolean isSparsed();

    public abstract boolean isSameCharacter();
    public abstract void setIsSameCharacter(boolean b);


    private static final String EXCEPTION_MESSAGE = "Это значение не предназначено для установки цветов";
}
