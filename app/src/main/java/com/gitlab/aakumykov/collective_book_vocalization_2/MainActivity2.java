package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.Menu;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityMain2Binding;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.iSentenceClickListener;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.SentenceSpan;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.SpannableHelper;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceSelectionEvent;

import java.util.List;

public class MainActivity2 extends AppCompatActivity {

    private static final String TAG = MainActivity2.class.getSimpleName();
    private ActivityMain2Binding mViewBinding;
    private MainViewModel mViewModel;
    private BookController mBookController;
    private SpanCreator mSpanCreator;
    private iToolbarController mToolbarController;
    private SelectionProcessor mSelectionProcessor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prepareLayout();

        prepareViewModel();

        prepareBookController();

        prepareToolbarController();

        prepareSelectionProcessor();

        prepareSpansCreator();

        prepareLiveData();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        getMenuInflater().inflate(R.menu.main_buttons, menu);
        mToolbarController.setMenu(menu);
        return true;
    }

    private void prepareLayout() {

        mViewBinding = ActivityMain2Binding.inflate(getLayoutInflater());

        setContentView(mViewBinding.getRoot());
    }

    private void prepareViewModel() {

        MainViewModel.Factory factory = new MainViewModel.Factory(getApplication());

        mViewModel = new ViewModelProvider(this, factory).get(MainViewModel.class);
    }

    private void prepareToolbarController() {
        mToolbarController = new BasicToolbarController();
    }

    private void prepareSelectionProcessor() {
        mSelectionProcessor = new SelectionProcessor(mToolbarController);
        getLifecycle().addObserver(mSelectionProcessor);
    }

    private void prepareSpansCreator() {
        mSpanCreator = new SpanCreator(this);
    }

    private void prepareBookController() {

        if (mViewModel.hasPresenter2())
            mBookController = mViewModel.getPresenter2();
        else {
            mBookController = new BookController(getApplicationContext());
            mViewModel.storePresenter2(mBookController);
        }

        getLifecycle().addObserver(mBookController);
    }

    private void prepareLiveData() {

        mBookController.getProgressMessageLiveData().observe(this, new Observer<ProgressMsg>() {
            @Override
            public void onChanged(ProgressMsg progressMessage) {
                hideErrorMessage();
                showProgressMessage(progressMessage);
            }
        });

        mBookController.getErrorMessageLiveData().observe(this, new Observer<ErrorMsg>() {
            @Override
            public void onChanged(ErrorMsg errorMsg) {
                hideProgressMessage();
                showErrorMessage(errorMsg);
            }
        });

        mBookController.getBookLiveData().observe(this, new Observer<BookWithNestedObjects>() {
            @Override
            public void onChanged(BookWithNestedObjects bookWithNestedObjects) {
                hideProgressMessage();
                displayBook(bookWithNestedObjects);
            }
        });

        mBookController.getSentenceSelectionLiveData().observe(this, new Observer<SentenceSelectionEvent>() {
            @Override
            public void onChanged(SentenceSelectionEvent sentenceSelectionEvent) {
                mSelectionProcessor.processSelection(sentenceSelectionEvent);
                mViewBinding.bookTextView.invalidate();
            }
        });
    }


    private void showProgressMessage(@NonNull ProgressMsg progressMsg) {
        mViewBinding.progressTextView.setText(progressMsg.getText(this));
        mViewBinding.progressTextView.setVisibility(View.VISIBLE);

        mViewBinding.progressBar.setVisibility(View.VISIBLE);
    }

    private void hideProgressMessage() {
        mViewBinding.progressTextView.setVisibility(View.GONE);

        mViewBinding.progressBar.setVisibility(View.GONE);
    }

    private void showErrorMessage(@NonNull ErrorMsg errorMsg) {
        mViewBinding.errorTextView.setText(errorMsg.getText(this));
        mViewBinding.errorTextView.setVisibility(View.VISIBLE);
    }

    private void hideErrorMessage() {
        mViewBinding.errorTextView.setVisibility(View.GONE);
    }

    private void displayBook(@NonNull BookWithNestedObjects bookWithNestedObjects) {

        setPageTitle(bookWithNestedObjects.getBook());

        displaySentences(bookWithNestedObjects.getSentenceList());
    }

    private void setPageTitle(@NonNull Book book) {
        setTitle(book.getTitle());
    }

    private void displaySentences(List<Sentence> sentenceList) {

        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();

        boolean isFirstSentence = true;

        for (Sentence sentence : sentenceList) {

            SentenceSpan sentenceSpan = mSpanCreator.wrapSentenceToSpan(sentence);

            sentenceSpan.setClickListener(new iSentenceClickListener() {
                @Override
                public void onSentenceClicked() {
                    Log.d(TAG, "onSentenceClicked()");
                }
            });

            Spannable spannable = SpannableHelper.wrapSpanToSpannable(sentence, sentenceSpan);

            if (isFirstSentence) {
                spannableStringBuilder.append("\t");
                isFirstSentence = false;
            }
            else if (sentence.isNewParagraph()) {
                spannableStringBuilder.append("\n\t");
            }

            spannableStringBuilder.append(spannable);
        }

        mViewBinding.bookTextView.setText(spannableStringBuilder);

        mViewBinding.bookTextView.setMovementMethod(LinkMovementMethod.getInstance());
    }

}