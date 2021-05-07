package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.app.Dialog;
import android.content.DialogInterface;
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
import org.greenrobot.eventbus.ThreadMode;

public class NewCharacterDialogue extends DialogFragment {

    private static final String TAG = NewCharacterDialogue.class.getSimpleName();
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

            String url = "http://opennet.ru";
//            HTMLoader.getPage(4);

//            showProgressBar();

            HTMLoader.getHTML(url);
                    /*.subscribe(new Observer<String>() {
                        @Override
                        public void onCompleted() {
                            hideProgressBar();
                        }

                        @Override
                        public void onError(Throwable e) {
                            hideProgressBar();
                            String errorMsg = ExceptionUtils.getMessage(e);
                            showError(errorMsg);
                            Log.e(TAG, errorMsg, e);
                        }

                        @Override
                        public void onNext(String s) {
                            hideProgressBar();
                            showInfo(s);
                        }
                    });*/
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


    private void showProgressBar() {
        mViewBinding.progressBar.setVisibility(View.VISIBLE);
    }

    private void hideProgressBar() {
        mViewBinding.progressBar.setVisibility(View.GONE);
    }

    private void showInfo(String text) {
        mViewBinding.textView.setText(text);
        mViewBinding.textView.setVisibility(View.VISIBLE);
    }

    private void showError(String errorMsg) {
        mViewBinding.errorView.setText(errorMsg);
        mViewBinding.errorView.setVisibility(View.VISIBLE);
    }
}
