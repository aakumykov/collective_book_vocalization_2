package com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.DialogRecordingBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.RecordingButtonClickedEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue.events.RecordingDialogueDismissEvent;

import org.greenrobot.eventbus.EventBus;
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
//        mEventBus.register(this);

        mViewBinding = DialogRecordingBinding.inflate(requireActivity().getLayoutInflater());

        mViewBinding.recordingControl.setOnClickListener(v -> {
            mEventBus.post(new RecordingButtonClickedEvent());
        });
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        mViewBinding = null;

        mEventBus.post(new RecordingDialogueDismissEvent());
//        mEventBus.unregister(this);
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


}
