package com.gitlab.aakumykov.collective_book_vocalization_2.character_assign_dialogue;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.gitlab.aakumykov.collective_book_vocalization_2.Character;
import com.gitlab.aakumykov.collective_book_vocalization_2.DimensionUtils;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.DialogCharacterAssignBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialogue.NewCharacterDialogue;
import com.gitlab.aakumykov.collective_book_vocalization_2.new_character_dialogue.events.AddNewCharacterSuccessEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class CharacterAssignDialogue extends DialogFragment {

    private static final String TAG = CharacterAssignDialogue.class.getSimpleName();
    private static final String CHARACTERS_LIST = "CHARACTERS_LIST";
    private EventBus mEventBus;
    private ProgressBar mProgressBar;
    private DialogCharacterAssignBinding mViewBinding;
    private final ArrayList<Character> mCharactersList = new ArrayList<Character>();
    private String mBookId;


    public CharacterAssignDialogue() {
    }

    public CharacterAssignDialogue(@NonNull String bookId, List<Character> charactersList) {
        mBookId = bookId;
        mCharactersList.addAll(charactersList);
    }


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mEventBus = EventBus.getDefault();

        prepareView(savedInstanceState);
        prepareCallbacks();
    }

    @NonNull @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder
                .setTitle(R.string.characters_assign_dialog_title)
                .setView(mViewBinding.getRoot());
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
    public void onSaveInstanceState(@NonNull @NotNull Bundle outState) {
        super.onSaveInstanceState(outState);
//        outState.putStringArrayList(CHARACTERS_LIST, mCharactersList);
        outState.putParcelableArrayList(CHARACTERS_LIST, mCharactersList);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        mViewBinding = null;
    }


    @Subscribe
    public void onNewCharacterAdded(AddNewCharacterSuccessEvent event) {
        Character character = event.getCharacter();
        mCharactersList.add(character);
        displayCharacter(character);
    }


    private void prepareView(@Nullable Bundle savedInstanceState) {
        mViewBinding = DialogCharacterAssignBinding.inflate(requireActivity().getLayoutInflater());

        if (null != savedInstanceState && savedInstanceState.containsKey(CHARACTERS_LIST))
            mCharactersList.addAll(savedInstanceState.getParcelableArrayList(CHARACTERS_LIST));

        for (Character characterName : mCharactersList)
            displayCharacter(characterName);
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
        NewCharacterDialogue newCharacterDialogue = new NewCharacterDialogue(mBookId);
        newCharacterDialogue.show(getFragmentManager(), "ncd");
    }

    private void displayCharacter(@NonNull Character character) {

        Context context = getContext();
        if (null == context)
            return;

        Resources resources = context.getResources();

        TextView textView = new TextView(getContext());
        textView.setTextSize(TypedValue.COMPLEX_UNIT_PX, resources.getDimension(R.dimen.characters_list_text_size));
        textView.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        int padding = (int) DimensionUtils.getSizeForScreen(context, R.dimen.characters_list_padding);

        textView.setPadding(
                padding,padding,padding,padding
        );

        textView.setText(character.getName());
        textView.setBackgroundColor(character.getBasicColor());

        textView.setOnClickListener(v -> onCharacterClicked(character));

        mViewBinding.listContainer.addView(textView);
    }

    private void onCharacterClicked(@NonNull Character character) {
        mEventBus.post(new CharacterSelectedEvent(character));
        dismiss();
    }
}

