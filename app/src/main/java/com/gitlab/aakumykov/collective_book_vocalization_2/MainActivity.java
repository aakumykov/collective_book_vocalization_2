package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.ViewModelProvider;

import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityMainBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.TextController;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.iTextController;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.ToolbarController;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.ArtistButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.PlayButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.RecordButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.iToolbarController;

import org.greenrobot.eventbus.EventBus;

public class MainActivity extends AppCompatActivity implements iMainView {

    private ActivityMainBinding mViewBinding;
    private MainPresenter mPresenter;
    private iTextController mTextController;
    private iToolbarController mToolbarController;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prepareLayout();
        preparePresenter();
        prepareViewControllers();
    }

    private void prepareLayout() {
        mViewBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mViewBinding.getRoot());
    }

    private void prepareViewControllers() {
        mTextController = new TextController(mViewBinding.bookTextView);
        mToolbarController = new ToolbarController();
    }

    private void preparePresenter() {
        MainViewModel.Factory factory = new MainViewModel.Factory(getApplication());
        MainViewModel mainViewModel = new ViewModelProvider(this, factory).get(MainViewModel.class);

        if (!mainViewModel.hasPresenter())
            mainViewModel.setMainPresenter(new MainPresenter(getApplicationContext()));

        mPresenter = mainViewModel.getMainPresenter();
    }


    @Override
    protected void onStart() {
        super.onStart();
        mPresenter.bindViews(this, mTextController, mToolbarController);
    }

    @Override
    protected void onStop() {
        super.onStop();
        mPresenter.unbindViews();
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);

        getMenuInflater().inflate(R.menu.main_buttons, menu);

        mToolbarController.bindMenu(menu);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        EventBus eventBus = EventBus.getDefault();

        if (R.id.actionArtist == itemId) {
            eventBus.post(new ArtistButtonEvent());
        }
        else if (R.id.actionRecord == itemId) {
            eventBus.post(new RecordButtonEvent());
        }
        else if (R.id.actionPlay == itemId) {
            eventBus.post(new PlayButtonEvent());
        }
        else {
            super.onOptionsItemSelected(item);
        }

        return true;
    }


    @Override
    public void showProgressMessage(int stringResourceId) {
        showProgressMessage(getString(stringResourceId));
    }

    // iMainView
    @Override
    public void showProgressMessage(String text) {
        showProgressBar();
        showMessage(text);
        setMessageTextColor(R.color.info_msg_fg);
        setMessageBackgroundColor(R.color.info_msg_bg);
    }

    @Override
    public void hideProgressMessage() {
        hideProgressBar();
        hideMessage();
    }

    @Override
    public void showError(String errorMsg) {
        hideProgressBar();
        showMessage(errorMsg);
        setMessageTextColor(R.color.error_msg_fg);
        setMessageBackgroundColor(R.color.error_msg_bg);
    }

    @Override
    public void showArtistAssignDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.assign_artist_dialog_title);
        builder.setItems(
                ArtistsProvider.getArtistNames(),
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                    }
                }
        );
        builder.create().show();
    }


    private void showMessage(String text) {
        mViewBinding.messageView.setText(text);
        mViewBinding.messageView.setVisibility(View.VISIBLE);
    }

    private void hideMessage() {
        mViewBinding.messageView.setVisibility(View.GONE);
    }

    private void showProgressBar() {
        mViewBinding.progressBar.setVisibility(View.VISIBLE);
    }

    private void hideProgressBar() {
        mViewBinding.progressBar.setVisibility(View.GONE);
    }

    private void setMessageTextColor(int colorId) {
        mViewBinding.messageView.setTextColor(
                ResourcesCompat.getColor(getResources(), colorId, null)
        );
    }

    private void setMessageBackgroundColor(int colorId) {
        mViewBinding.messageView.setBackgroundColor(
                ResourcesCompat.getColor(getResources(), colorId, null)
        );
    }
}