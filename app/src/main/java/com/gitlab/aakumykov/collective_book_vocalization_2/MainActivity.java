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
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.ActivityStartedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.ActivityStopedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.MenuCreatedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.progress.ErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.progress.HideProgressMessageEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.progress.ProgressEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.TextController;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.ToolbarController;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.ArtistButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.PlayButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.RecordButtonEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class MainActivity extends AppCompatActivity {

    private static final int HIGH_EVENT_PRIORITY = 100;
    private static final int LOW_EVENT_PRIORITY = 10;
    private ActivityMainBinding mViewBinding;
    private EventBus mEventBus;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mViewBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mViewBinding.getRoot());

        MainViewModel.Factory factory = new MainViewModel.Factory(getApplication());
        MainViewModel viewModel = new ViewModelProvider(this, factory).get(MainViewModel.class);

        mEventBus = EventBus.getDefault();

        TextController textController = new TextController(mViewBinding.bookTextView);

        ToolbarController toolbarController = new ToolbarController();

        MainPresenter presenter;
        if (viewModel.hasPresenter()) {
            presenter = viewModel.getPresenter();
            presenter.initEventBus();
        }
        else {
            presenter = new MainPresenter(getApplicationContext());
            viewModel.storePresenter(presenter);
        }

        mViewBinding.floatingActionButton3.setOnClickListener(v -> {
            CharacterAssignDialogueFragment characterAssignDialogue = new CharacterAssignDialogueFragment();
            characterAssignDialogue.show(getSupportFragmentManager(), "characterAssigningDialogue");
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        mEventBus.register(this);
        mEventBus.post(new ActivityStartedEvent());
        mEventBus.post(new AddNewCharacterRequestEvent("345"));
    }

    @Override
    protected void onStop() {
        super.onStop();
        mEventBus.post(new ActivityStopedEvent());
        mEventBus.unregister(this);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        getMenuInflater().inflate(R.menu.main_buttons, menu);
        mEventBus.post(new MenuCreatedEvent(menu));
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


    @Subscribe
    public void onProgressMessage(ProgressEvent progressEvent) {
        showProgressMessage(progressEvent.getMessage(this));
    }

    @Subscribe
    public void onErrorMessage(ErrorEvent errorEvent) {
        hideProgressBar();
        showMessage(errorEvent.getMessage());
        setMessageTextColor(R.color.error_msg_fg);
        setMessageBackgroundColor(R.color.error_msg_bg);
    }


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


    private void showProgressMessage(String text) {
        showProgressBar();
        showMessage(text);
        setMessageTextColor(R.color.info_msg_fg);
        setMessageBackgroundColor(R.color.info_msg_bg);
    }


    @Subscribe
    public void hideProgressMessage(HideProgressMessageEvent hideProgressMessageEvent) {
        hideProgressBar();
        hideMessage();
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