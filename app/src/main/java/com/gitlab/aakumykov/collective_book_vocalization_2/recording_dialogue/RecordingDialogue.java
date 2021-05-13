package com.gitlab.aakumykov.collective_book_vocalization_2.recording_dialogue;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.DialogRecordingBinding;

import org.greenrobot.eventbus.EventBus;

public class RecordingDialogue extends DialogFragment {

    private EventBus mEventBus;
    private DialogRecordingBinding mViewBinding;


    public RecordingDialogue() {
        super();
    }


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mViewBinding = DialogRecordingBinding.inflate(requireActivity().getLayoutInflater());
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        mViewBinding = null;
    }

    @NonNull @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        return new AlertDialog.Builder(getContext())
                .setTitle(R.string.RACORDING_DIALOGUE_title)
                .setView(mViewBinding.getRoot())
                .create();
    }
}
