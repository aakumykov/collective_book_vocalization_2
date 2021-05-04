package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class CharacterAssignDialogueFragment extends DialogFragment {

    private static final String TAG = CharacterAssignDialogueFragment.class.getSimpleName();
    private EventBus mEventBus;
    private ProgressBar mProgressBar;


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mEventBus = EventBus.getDefault();
    }

    @NonNull @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());

        View view = prepareView();

        builder.setTitle(R.string.characters_assign_dialog_title)
                .setView(view);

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

    @Override
    public void onDestroy() {
        super.onDestroy();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Subscribe(sticky = true)
    public void onCharacterSavingProgress(CharacterSavingEvent characterSavingEvent) {
        mProgressBar.setVisibility(View.VISIBLE);
    }

    private View prepareView() {
        View view = requireActivity().getLayoutInflater().inflate(R.layout.dialog_character_assign, null);
        return view;
    }
}

