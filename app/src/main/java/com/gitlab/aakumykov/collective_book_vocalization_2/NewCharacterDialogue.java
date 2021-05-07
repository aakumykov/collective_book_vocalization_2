package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;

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
import org.greenrobot.eventbus.ThreadMode;

public class NewCharacterDialogue extends DialogFragment {

    private DialogNewCharacterBinding mViewBinding;
    private EventBus mEventBus;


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
        mViewBinding.button.setOnClickListener(v -> {
            ViewUtils.hide(mViewBinding.errorView);
            ViewUtils.hide(mViewBinding.textView);

            // "http://opennet.ru"
            HTMLoader.getPage(4);
//            mEventBus.post(new HTMLoaderSuccessEvent(":-)"));
        });
    }

    private void prepareEventBus() {
        mEventBus = EventBus.getDefault();
        mEventBus.register(this);
    }


    @Subscribe(threadMode = ThreadMode.MAIN, sticky = true)
    public void onWorkProgress(HTMLoaderProgressEvent event) {
        ViewUtils.show(mViewBinding.progressBar);
    }

    @Subscribe(threadMode = ThreadMode.MAIN, sticky = true)
    public void onWorkSuccess(HTMLoaderSuccessEvent event) {
        ViewUtils.hide(mViewBinding.progressBar);

        mViewBinding.textView.setText(event.getMessage());
        ViewUtils.show(mViewBinding.textView);
    }

    @Subscribe(threadMode = ThreadMode.MAIN, sticky = true)
    public void onWorkError(HTMLoaderErrorEvent event) {
        ViewUtils.hide(mViewBinding.progressBar);

        mViewBinding.errorView.setText(event.getErrorMsg());
        ViewUtils.show(mViewBinding.errorView);
    }
}
