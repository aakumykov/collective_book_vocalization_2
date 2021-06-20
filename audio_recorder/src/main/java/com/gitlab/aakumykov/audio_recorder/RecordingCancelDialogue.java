package com.gitlab.aakumykov.audio_recorder;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class RecordingCancelDialogue extends DialogFragment {

    public interface Callbacks {
        void onRecordCancelYesButtonClicked();
        void onRecordCancelNoButtonClicked();
    }

    private Callbacks mCallbacks;

    public void setCallbacks(@NonNull Callbacks callbacks) {
        mCallbacks = callbacks;
    }

    @NonNull @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {

        Activity parentActivity = requireActivity();

        return new AlertDialog.Builder(getContext())
                .setTitle(R.string.RECORDING_DIALOGUE_close_confirmation_title)
                .setPositiveButton(R.string.dialog_button_yes, (dialog, which) -> {
                    mCallbacks.onRecordCancelYesButtonClicked();
                })
                .setNegativeButton(R.string.dialog_button_no, (dialog, which) -> {
                    mCallbacks.onRecordCancelNoButtonClicked();
                })
                .create();
    }
}
