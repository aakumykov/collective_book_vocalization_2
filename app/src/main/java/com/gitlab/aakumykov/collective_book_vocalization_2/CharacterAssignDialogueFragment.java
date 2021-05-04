package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import org.greenrobot.eventbus.EventBus;

public class CharacterAssignDialogueFragment extends DialogFragment {

    private static final String TAG = CharacterAssignDialogueFragment.class.getSimpleName();
    private EventBus mEventBus;


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mEventBus = EventBus.getDefault();
    }

    @Override
    public void onStart() {
        super.onStart();
//        mEventBus.register(this);
    }

    @Override
    public void onStop() {
        super.onStop();
//        mEventBus.unregister(this);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @NonNull @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());

        builder.setView(R.layout.dialog_character_assign)
//                .setMessage("Сообщение")
                /*.setPositiveButton("Да", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {

                    }
                })
                .setNegativeButton("Нет", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {

                    }
                })*/
        ;

        return builder.create();
    }
}

