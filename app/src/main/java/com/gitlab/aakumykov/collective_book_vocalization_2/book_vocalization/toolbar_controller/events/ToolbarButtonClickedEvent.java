package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.toolbar_controller.events;

public class ToolbarButtonClickedEvent {

    private int mItemId;

    public ToolbarButtonClickedEvent() {
    }

    public ToolbarButtonClickedEvent(int itemId) {
        mItemId = itemId;
    }

    public int getItemId() {
        return mItemId;
    }
}
