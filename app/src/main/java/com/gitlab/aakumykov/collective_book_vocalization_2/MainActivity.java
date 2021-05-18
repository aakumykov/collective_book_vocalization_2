package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.Manifest;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.ViewModelProvider;

import com.gitlab.aakumykov.collective_book_vocalization_2.character_assign_dialogue.CharacterAssignDialogue;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityMainBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.ActivityStartedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.ActivityStopedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.lifecycle.MenuCreatedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.progress.ErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.progress.HideProgressMessageEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.progress.ProgressEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.RecordingDialogue;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.TextController;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.ToolbarController;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.CharacterToolbarButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.PlayToolbarButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.events.RecordToolbarButtonClickedEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import permissions.dispatcher.NeedsPermission;
import permissions.dispatcher.RuntimePermissions;

@RuntimePermissions
public class MainActivity extends AppCompatActivity implements iMainView {

    public static final String RECORDING_DIALOGUE_TAG = "RECORDING_DIALOGUE";
    private static final int HIGH_EVENT_PRIORITY = 100;
    private static final int LOW_EVENT_PRIORITY = 10;
    private ActivityMainBinding mViewBinding;
    private EventBus mEventBus;
    private MainPresenter mPresenter;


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

        if (viewModel.hasPresenter()) {
            mPresenter = viewModel.getPresenter();
            mPresenter.initEventBus();
        }
        else {
            mPresenter = new MainPresenter();
            viewModel.storePresenter(mPresenter);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull @NotNull String[] permissions, @NonNull @NotNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        MainActivityPermissionsDispatcher.onRequestPermissionsResult(this, requestCode, grantResults);
    }

    @Override
    protected void onStart() {
        super.onStart();
        mEventBus.register(this);
        mEventBus.post(new ActivityStartedEvent(this));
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
        mEventBus.post(new MenuCreatedEvent(this, getApplicationContext(), menu));

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        EventBus eventBus = EventBus.getDefault();

        if (R.id.actionArtist == itemId) {
            eventBus.post(new CharacterToolbarButtonClickedEvent());
        }
        else if (R.id.actionRecord == itemId) {
            eventBus.post(new RecordToolbarButtonClickedEvent());
        }
        else if (R.id.actionPlay == itemId) {
            eventBus.post(new PlayToolbarButtonClickedEvent());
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


    @Subscribe
    public void onToastEvent(ToastEvent toastEvent) {
        Toast.makeText(this, toastEvent.getText(), Toast.LENGTH_SHORT).show();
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


    // iMainView
    @Override
    public void showCharacterAssignDialogue(List<Character> charactersList) {
        CharacterAssignDialogue characterAssignDialogue =
                new CharacterAssignDialogue(charactersList);
        characterAssignDialogue.show(getSupportFragmentManager(), "cad");

    }

    @Override
    public void showRecordingDialogue() {
        MainActivityPermissionsDispatcher.displayRecordingDialogueWithPermissionCheck(this);
    }

    @Override
    public void showCancelDialogue(int messageId, iCancelDialogueCallbacks callbacks) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setMessage(messageId);

        builder.setPositiveButton(R.string.yes, (dialog, which) -> callbacks.onCancelConfirmed());

        builder.setNegativeButton(R.string.no, (dialog, which) -> {});

        builder.create().show();
    }

    @NeedsPermission(Manifest.permission.RECORD_AUDIO)
    public void displayRecordingDialogue() {
        RecordingDialogue newCharacterDialogue = new RecordingDialogue();
        newCharacterDialogue.show(getSupportFragmentManager(), RECORDING_DIALOGUE_TAG);
    }
}