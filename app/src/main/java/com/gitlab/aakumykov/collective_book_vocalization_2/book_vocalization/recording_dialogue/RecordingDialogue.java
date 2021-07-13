package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.recording_dialogue;

import android.app.Dialog;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.ViewUtils;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.RecordPausedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.RecordResumedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.player.PlayCompleteEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.player.PlayErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.player.PlayPausedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.player.PlayStartedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.recorder.RecordDoneEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.recorder.RecordStartEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.recorder.RecordStopEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.recording_dialogue.events.RecordCancelledEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.recording_dialogue.events.RecorderAppearingEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.recording_dialogue.events.RecorderCloseButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.recording_dialogue.events.RecorderDisappearingEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.recording_dialogue.events.RecorderSaveButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.recording_dialogue.events.RecorderStartButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.DialogRecordingBinding;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class RecordingDialogue extends DialogFragment {

    private static final String TAG = RecordingDialogue.class.getSimpleName();
    private EventBus mEventBus;
    private DialogRecordingBinding mViewBinding;


    public RecordingDialogue() {
        super();
        setCancelable(false);
    }


    // Создание и уничтожение диалога
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mEventBus = EventBus.getDefault();
        mEventBus.register(this);

        mViewBinding = DialogRecordingBinding.inflate(requireActivity().getLayoutInflater());

        mViewBinding.recordButton.setOnClickListener(v -> {
            mEventBus.post(new RecorderStartButtonEvent());
        });

        mViewBinding.closeControl.setOnClickListener(v -> {
            mEventBus.post(new RecorderCloseButtonEvent());
        });

        mViewBinding.saveControl.setOnClickListener(v -> {
            mEventBus.post(new RecorderSaveButtonEvent());
        });
    }

    @NonNull @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        return new AlertDialog.Builder(getContext())
                .setView(mViewBinding.getRoot())
                .create();
    }

    @Override
    public void onStart() {
        super.onStart();
        mEventBus.post(new RecorderAppearingEvent());
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        mViewBinding = null;

        mEventBus.post(new RecorderDisappearingEvent());
        mEventBus.unregister(this);
    }



    // События записи
    @Subscribe
    public void onRecordStart(RecordStartEvent event) {
        showStateRecording();
    }

    @Subscribe
    public void onRecordPaused(RecordPausedEvent event) {
        mViewBinding.recordButton.setImageResource(R.drawable.ic_play);
        mViewBinding.statusTextView.setText(R.string.RECORDING_DIALOGUE_start_button_text_continue);
    }

    @Subscribe
    public void onRecordResumed(RecordResumedEvent event) {
        removeRecordPauseAnimation();
        showStateRecording();
    }

    @Subscribe
    public void onRecordStopped(RecordStopEvent event) {
        mViewBinding.statusTextView.setText(R.string.RECORDING_DIALOGUE_status_text_recording_is_finished);
        mViewBinding.recordButton.setImageResource(R.drawable.ic_play);
        ViewUtils.show(mViewBinding.saveControl);
    }

    @Subscribe
    public void onRecordDone(RecordDoneEvent event) {
        dismiss();
    }

    @Subscribe
    public void onRecordCancelled(RecordCancelledEvent event) {
        dismiss();
    }

    private void removeRecordPauseAnimation() {
        mViewBinding.recordButton.setBackground(null);
    }

    private void showStateRecording() {
        mViewBinding.statusTextView.setText(R.string.RECORDING_DIALOGUE_status_text_recording_is_active);
        mViewBinding.recordButton.setImageResource(R.drawable.ic_stop);
    }



    // События воспроизведения
    @Subscribe
    public void onPlayStartedEvent(PlayStartedEvent event) {
        hideErrorMsg();
        mViewBinding.recordButton.setImageResource(R.drawable.ic_pause);
        mViewBinding.statusTextView.setText(R.string.RECORDING_DIALOGUE_status_text_playing_is_active);
    }

    @Subscribe
    public void onPlayPausedEvent(PlayPausedEvent event) {
        mViewBinding.recordButton.setImageResource(R.drawable.ic_play);
        mViewBinding.statusTextView.setText(R.string.RECORDING_DIALOGUE_status_text_playing_is_paused);
    }

    @Subscribe
    public void onPlayCompleteEvent(PlayCompleteEvent event) {
        mViewBinding.recordButton.setImageResource(R.drawable.ic_play);
        mViewBinding.statusTextView.setText(R.string.RECORDING_DIALOGUE_status_text_player_initial);
    }

    @Subscribe
    public void onPlayErrorEvent(PlayErrorEvent event) {
        mViewBinding.recordButton.setImageResource(R.drawable.ic_play);
        showErrorMsg(event.getErrorMsg());
    }


    private void showErrorMsg(String errorMsg) {
        mViewBinding.errorView.setText(errorMsg);
        ViewUtils.show(mViewBinding.errorView);
    }

    private void hideErrorMsg() {
        mViewBinding.errorView.setText("");
        ViewUtils.hide(mViewBinding.errorView);
    }

    private void displayRecordPauseAnimation() {
        mViewBinding.recordButton.setImageDrawable(null);

        mViewBinding.recordButton.setBackgroundResource(R.drawable.recording_pause_animation);

        AnimationDrawable animationDrawable =
                (AnimationDrawable) mViewBinding.recordButton.getBackground();

        int animationDuration = animationDrawable.getDuration(0);
        int fadeDuration = (int) (animationDuration / 2.5);

        animationDrawable.setEnterFadeDuration(fadeDuration);
        animationDrawable.setExitFadeDuration(fadeDuration);

        animationDrawable.start();
    }

    private void displayPlayPauseAnimation() {
        mViewBinding.recordButton.setImageDrawable(null);

        mViewBinding.recordButton.setBackgroundResource(R.drawable.play_pause_animation);

        AnimationDrawable animationDrawable =
                (AnimationDrawable) mViewBinding.recordButton.getBackground();

        int animationDuration = animationDrawable.getDuration(0);
        int fadeDuration = (int) (animationDuration / 2.5);

        animationDrawable.setEnterFadeDuration(fadeDuration);
        animationDrawable.setExitFadeDuration(fadeDuration);

        animationDrawable.start();
    }
}
