package com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.RecordCancelledEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.ViewUtils;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.DialogRecordingBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.RecordPausedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.RecordResumedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.PlayPausedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.PlayStartedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.RecordCloseButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.RecordDoneEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.RecordSaveButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.RecordStartButtonEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.RecordStartEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.RecordStopEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.RecordingDialogueDismissEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.jetbrains.annotations.NotNull;

public class RecordingDialogue extends DialogFragment {

    private static final String TAG = RecordingDialogue.class.getSimpleName();
    private EventBus mEventBus;
    private DialogRecordingBinding mViewBinding;


    public RecordingDialogue() {
        super();
        setCancelable(false);
    }


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mEventBus = EventBus.getDefault();
        mEventBus.register(this);

        mViewBinding = DialogRecordingBinding.inflate(requireActivity().getLayoutInflater());

        mViewBinding.recordButton.setOnClickListener(v -> {
            mEventBus.post(new RecordStartButtonEvent());
        });

        mViewBinding.closeControl.setOnClickListener(v -> {
            mEventBus.post(new RecordCloseButtonEvent());
        });

        mViewBinding.saveControl.setOnClickListener(v -> {
            mEventBus.post(new RecordSaveButtonEvent());
        });
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        mViewBinding = null;

        mEventBus.post(new RecordingDialogueDismissEvent());
        mEventBus.unregister(this);
    }

    @Override
    public void onCancel(@NonNull @NotNull DialogInterface dialog) {
        //super.onCancel(dialog);
        Log.d(TAG, "onCancel()");
    }

    @NonNull @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        return new AlertDialog.Builder(getContext())
                .setView(mViewBinding.getRoot())
                .create();
    }


    @Subscribe/*(sticky = true)*/
    public void onRecordStart(RecordStartEvent event) {
        showStateRecording();
    }

    @Subscribe
    public void onRecordPaused(RecordPausedEvent event) {
        displayRecordPauseAnimation();
        mViewBinding.statusTextView.setText(R.string.RECORDING_DIALOGUE_start_button_text_continue);
//        mViewBinding.doneButton.setText(R.string.RECORDING_DIALOGUE_done_button_cancel);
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

    private void removeRecordPauseAnimation() {
        mViewBinding.recordButton.setBackground(null);
    }

    private void showStateRecording() {
        mViewBinding.statusTextView.setText(R.string.RECORDING_DIALOGUE_status_text_recording_is_active);
        mViewBinding.recordButton.setImageResource(R.drawable.ic_stop);
    }


    @Subscribe
    public void onRecordCancelled(RecordCancelledEvent event) {
        dismiss();
    }


    @Subscribe
    public void onRecorderPlayEvent(PlayStartedEvent event) {
        mViewBinding.recordButton.setImageResource(R.drawable.ic_pause);
        mViewBinding.statusTextView.setText(R.string.RECORDING_DIALOGUE_status_text_playing_is_active);
    }

    @Subscribe
    public void onPlayPausedEvent(PlayPausedEvent event) {
        mViewBinding.recordButton.setImageResource(R.drawable.ic_play);
        mViewBinding.statusTextView.setText(R.string.RECORDING_DIALOGUE_status_text_playing_is_paused);
    }


    @Subscribe
    public void onRecordDone(RecordDoneEvent event) {
        dismiss();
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
