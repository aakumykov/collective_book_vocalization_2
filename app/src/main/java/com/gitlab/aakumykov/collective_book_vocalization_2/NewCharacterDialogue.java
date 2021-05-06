package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.DialogNewCharacterBinding;

public class NewCharacterDialogue extends DialogFragment {

    private DialogNewCharacterBinding mViewBinding;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mViewBinding = DialogNewCharacterBinding.inflate(requireActivity().getLayoutInflater());
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        mViewBinding = null;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Новый персонаж").setView(mViewBinding.getRoot());
        return builder.create();
    }
}
