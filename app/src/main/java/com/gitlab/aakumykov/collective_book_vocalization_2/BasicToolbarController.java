package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;

public class BasicToolbarController implements iToolbarController {

    private Menu mMenu;
    private MenuItem mArtistMenuItem;
    private MenuItem mRecordMenuItem;
    private MenuItem mPlayMenuItem;


    @Override
    public void setMenu(@NonNull Menu menu) {
        mMenu = menu;

        mArtistMenuItem = mMenu.findItem(R.id.actionArtist);
        mRecordMenuItem = mMenu.findItem(R.id.actionRecord);
        mPlayMenuItem = mMenu.findItem(R.id.actionPlay);
    }

    @Override
    public void setInactiveMode() {
        disableArtistButton();
        disableRecordButton();
        disablePlayButton();
    }

    @Override
    public void setUnassignedMode() {
        enableArtistButton();
        disableRecordButton();
        disablePlayButton();
    }

    @Override
    public void setAssignedMode() {
        enableArtistButton();
        enableRecordButton();
        disablePlayButton();
    }

    @Override
    public void setVocalizedMode() {
        enableArtistButton();
        enableRecordButton();
        enablePlayButton();
    }



    private void disablePlayButton() {
        if (null != mPlayMenuItem)
            mPlayMenuItem.setEnabled(false);
    }

    private void disableRecordButton() {
        if (null != mRecordMenuItem)
            mRecordMenuItem.setEnabled(false);
    }

    private void disableArtistButton() {
        if (null != mArtistMenuItem)
            mArtistMenuItem.setEnabled(false);
    }


    private void enableArtistButton() {
        if (null != mArtistMenuItem)
            mArtistMenuItem.setEnabled(true);
    }

    private void enablePlayButton() {
        if (null != mPlayMenuItem)
            mPlayMenuItem.setEnabled(true);
    }

    private void enableRecordButton() {
        if (null != mRecordMenuItem)
            mRecordMenuItem.setEnabled(true);
    }
}
