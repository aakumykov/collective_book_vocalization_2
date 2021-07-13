package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.new_character_dialogue;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.flask.colorpicker.ColorPickerView;
import com.flask.colorpicker.OnColorSelectedListener;
import com.flask.colorpicker.builder.ColorPickerClickListener;
import com.flask.colorpicker.builder.ColorPickerDialogBuilder;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.new_character_dialogue.events.NewBookHeroAddingEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.new_character_dialogue.events.NewBookHeroErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.new_character_dialogue.events.NewBookHeroSuccessEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.DialogNewCharacterBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.hero.Hero;
import com.gitlab.aakumykov.collective_book_vocalization_2.htmloader.HTMLoader;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

import java.util.UUID;

public class NewCharacterDialogue extends DialogFragment {

    private DialogNewCharacterBinding mViewBinding;
    private EventBus mEventBus;
    private int mColorInt = -1;

    //
    private String mBookId;


    public NewCharacterDialogue() {
    }

    public NewCharacterDialogue(@NonNull String bookId) {
        mBookId = bookId;
    }


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prepareLayout();
        prepareCallbacks();
        prepareEventBus(); // !должно стоять после prepareLayout()
    }

    @Override
    public void onCancel(@NonNull DialogInterface dialog) {
        super.onCancel(dialog);
        HTMLoader.clearEvents();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        mViewBinding = null;
        mEventBus.unregister(this);
    }

    @NonNull @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Новый персонаж").setView(mViewBinding.getRoot());
        return builder.create();
    }


    private void prepareLayout() {
        mViewBinding = DialogNewCharacterBinding.inflate(requireActivity().getLayoutInflater());
    }

    private void prepareCallbacks() {
        mViewBinding.buttonAdd.setOnClickListener(this::onAddButtonClicked);
        mViewBinding.colorIcon.setOnClickListener(this::onColorIconClicked);
    }

    private void onAddButtonClicked(View view) {

        String name = mViewBinding.nameInput.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            showError(R.string.NEW_CHARACTER_DIALOGUE_name_cannot_be_empty_error);
            return;
        }

        if (-1 == mColorInt) {
            showError(R.string.NEW_CHARACTER_DIALOGUE_no_color_selected_error);
            return;
        }

        Hero hero = new Hero(
                UUID.randomUUID().toString(),
                mBookId,
                name,
                mColorInt
        );

        mEventBus.post(new NewBookHeroAddingEvent(hero));
    }

    private void onColorIconClicked(View view) {
        hideErrorMsg();

        ColorPickerDialogBuilder
                .with(view.getContext())
                .setTitle("Choose color")
                .initialColor(R.color.white)
                .wheelType(ColorPickerView.WHEEL_TYPE.FLOWER)
                .density(12)
                .setOnColorSelectedListener(new OnColorSelectedListener() {
                    @Override
                    public void onColorSelected(int selectedColor) {
                        mColorInt = selectedColor;
                        mViewBinding.colorIcon.setBackgroundColor(selectedColor);
                    }
                })
                .setPositiveButton("ok", new ColorPickerClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int selectedColor, Integer[] allColors) {
//                        changeBackgroundColor(selectedColor);
                    }
                })
                .setNegativeButton("cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                    }
                })
                .build()
                .show();
    }

    private void hideErrorMsg() {
        mViewBinding.errorView.setVisibility(View.GONE);
    }

    private void showError(int stringResourceId) {
        showError(getString(stringResourceId));
    }

    private void showError(String errorMsg) {
        mViewBinding.errorView.setText(errorMsg);
        mViewBinding.errorView.setVisibility(View.VISIBLE);
    }

    private void prepareEventBus() {
        mEventBus = EventBus.getDefault();
        mEventBus.register(this);
    }

    @Subscribe
    public void onNewCharacterAccepted(NewBookHeroSuccessEvent event) {
        dismiss();
    }

    @Subscribe
    public void onNewCharacterError(NewBookHeroErrorEvent event) {
        showError(event.getErrorMsg());
    }
}
