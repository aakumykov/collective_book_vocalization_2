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
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.DialogRecordingBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.RecordPausedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.RecordResumedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.RecordDialoguePrimaryButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.RecordDialogueSecondaryButtonClickedEvent;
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

        mViewBinding.primaryButton.setOnClickListener(v -> {
            mEventBus.post(new RecordDialoguePrimaryButtonClickedEvent());
        });

        mViewBinding.secondaryButton.setOnClickListener(v -> {
            mEventBus.post(new RecordDialogueSecondaryButtonClickedEvent());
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
        setStateRecording();
    }

    @Subscribe
    public void onRecordPaused(RecordPausedEvent event) {
        displayRecordPauseAnimation();
        mViewBinding.statusText.setText(R.string.RECORDING_DIALOGUE_start_button_text_continue);
//        mViewBinding.doneButton.setText(R.string.RECORDING_DIALOGUE_done_button_cancel);
    }

    @Subscribe
    public void onRecordResumed(RecordResumedEvent event) {
        removeRecordPauseAnimation();
        setStateRecording();
    }

    @Subscribe
    public void onRecordStop(RecordStopEvent event) {
        dismiss();
    }

    private void displayRecordPauseAnimation() {
        mViewBinding.statusImage.setImageDrawable(null);

        mViewBinding.statusImage.setBackgroundResource(R.drawable.recording_pause_animation);

        AnimationDrawable animationDrawable =
                (AnimationDrawable) mViewBinding.statusImage.getBackground();

        int animationDuration = animationDrawable.getDuration(0);
        int fadeDuration = (int) (animationDuration / 2.5);

        animationDrawable.setEnterFadeDuration(fadeDuration);
        animationDrawable.setExitFadeDuration(fadeDuration);

        animationDrawable.start();
    }

    private void removeRecordPauseAnimation() {
        mViewBinding.statusImage.setBackground(null);
    }

    private void setStateRecording() {
        mViewBinding.statusText.setText(R.string.RECORDING_DIALOGUE_status_text_recording_is_active);
        mViewBinding.statusImage.setImageResource(R.drawable.ic_pause);
        mViewBinding.primaryButton.setText(R.string.RECORDING_DIALOGUE_start_button_text_pause);
    }
}
