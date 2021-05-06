package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.DialogNewCharacterBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.htmloader.HTMLoader;
import com.gitlab.aakumykov.collective_book_vocalization_2.htmloader.HTMLoaderErrorEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.htmloader.HTMLoaderProgressEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.htmloader.HTMLoaderSuccessEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public class NewCharacterDialogue extends DialogFragment {

    private DialogNewCharacterBinding mViewBinding;
    private EventBus mEventBus;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mEventBus = EventBus.getDefault();
        mEventBus.register(this);

        prepareLayout();
        prepareCallbacks();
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
        mViewBinding.button.setOnClickListener(v -> {
            ViewUtils.hide(mViewBinding.errorView);
            ViewUtils.hide(mViewBinding.textView);

            HTMLoader.getPage("http://opennet.ru");
//            mEventBus.post(new HTMLoaderSuccessEvent(":-)"));
        });
    }

    @Subscribe
    public void onWorkProgress(HTMLoaderProgressEvent event) {
        ViewUtils.show(mViewBinding.dncProgressBar);
    }

    @Subscribe
    public void onWorkSuccess(HTMLoaderSuccessEvent event) {
//        ViewUtils.hide(mViewBinding.progressBar);
        mViewBinding.dncProgressBar.setVisibility(View.GONE);
        String message = event.getMessage();
        mViewBinding.textView.setText(message);
        ViewUtils.show(mViewBinding.textView);
    }

    @Subscribe
    public void onWorkError(HTMLoaderErrorEvent event) {
        ViewUtils.hide(mViewBinding.dncProgressBar);

        mViewBinding.errorView.setText(event.getErrorMsg());
        ViewUtils.show(mViewBinding.errorView);
    }
}
