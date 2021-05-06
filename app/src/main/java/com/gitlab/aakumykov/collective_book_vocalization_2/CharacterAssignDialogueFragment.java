package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.DialogCharacterAssignBinding;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class CharacterAssignDialogueFragment extends DialogFragment {

    private static final String TAG = CharacterAssignDialogueFragment.class.getSimpleName();
    private EventBus mEventBus;
    private ProgressBar mProgressBar;
    private DialogCharacterAssignBinding mViewBinding;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mEventBus = EventBus.getDefault();

        prepareView();
        prepareCallbacks();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        mViewBinding = null;
    }

    @NonNull @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(R.string.characters_assign_dialog_title).setView(mViewBinding.getRoot());
        return builder.create();
    }

    @Override
    public void onStart() {
        super.onStart();
        mEventBus.register(this);
    }

    @Override
    public void onStop() {
        super.onStop();
        mEventBus.unregister(this);
    }

    @Subscribe(sticky = true)
    public void onCharacterSavingProgress(CharacterSavingEvent characterSavingEvent) {
        mProgressBar.setVisibility(View.VISIBLE);
    }

    private void prepareView() {
        mViewBinding = DialogCharacterAssignBinding
                .inflate(requireActivity().getLayoutInflater());
    }

    private void prepareCallbacks() {
        mViewBinding.addCharacterImage.setOnClickListener(v -> onAddCharacterClicked());
        mViewBinding.addCharacterText.setOnClickListener(v -> onAddCharacterClicked());

        mViewBinding.sendControl.setOnClickListener(v -> {
            String text = mViewBinding.nameInput.getText().toString();
//            mEventBus.post();
        });
    }

    private void onAddCharacterClicked() {
//        showNewCharacterForm();
        NewCharacterDialogue newCharacterDialogue = new NewCharacterDialogue();
        newCharacterDialogue.show(getFragmentManager(), "ncd");
    }

    private void showNewCharacterForm() {
        ViewUtils.hide(mViewBinding.addControlsGroup);
        ViewUtils.show(mViewBinding.nameInputGroup);
    }

    private void hideNewCharacterForm() {
        ViewUtils.show(mViewBinding.addControlsGroup);
        ViewUtils.hide(mViewBinding.nameInputGroup);
    }
}

