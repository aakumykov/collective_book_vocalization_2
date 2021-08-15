package com.gitlab.aakumykov.collective_book_vocalization_2.book_show;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.gitlab.aakumykov.audio_player_service.AudioPlayerService;
import com.gitlab.aakumykov.audio_player_service.player_state.PlayerState;
import com.gitlab.aakumykov.audio_player_service.player_state.PlayerStateError;
import com.gitlab.aakumykov.audio_player_service.player_state.ePlayerStateType;
import com.gitlab.aakumykov.collective_book_vocalization_2.App;
import com.gitlab.aakumykov.collective_book_vocalization_2.BasicActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.Config;
import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.book.Book;
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.BookVocalizationActivity;
import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityBookShowBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;

public class BookShowActivity extends BasicActivity {

    public static final String KEY_BOOK_ID = "BOOK_ID";

    private static final int CODE_VOCALIZE_BOOK = 10;

    private ActivityBookShowBinding mViewBinding;
    private BookShowViewModel mViewModel;
    private Menu mMenu;
    private ePlayerStateType mPlayerStateType = ePlayerStateType.UNKNOWN;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prepareLayout();
        prepareViewModel();
        prepareLiveData();
        prepareLiveCycle();

        processIntent();
    }

    // Нет нужды обновлять книгу в onActivityResult(), это делает ViewModel по событию ON_START.

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.book_show, menu);
        mMenu = menu;
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int iconId = item.getItemId();

        if (R.id.actionVocalize == item.getItemId()) {
            onVocalizeButtonClicked();
            return true;
        }
        else if (R.id.actionPlay == iconId) {
            onPlayButtonClicked();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }



    private void prepareLiveCycle() {
        getLifecycle().addObserver(mViewModel);
    }

    private void prepareLiveData() {

        mViewModel.getBookLiveData().observe(this, this::displayBook);

        AudioPlayerService.getPlayerStateLiveData().observe(this, this::onPlayerStateChanged);
    }

    private void prepareViewModel() {
        mViewModel = BookShowViewModel.getViewModel(this, getApplication(), BookShowViewModel.class);
    }

    private void prepareLayout() {
        mViewBinding = ActivityBookShowBinding.inflate(getLayoutInflater());
        setContentView(mViewBinding.getRoot());

        setPageTitle(R.string.BOOK_SHOW_page_title);
        activateUpButton();
    }

    private void processIntent() {
        mViewModel.setBookId(
                getIntent().getStringExtra(KEY_BOOK_ID)
        );
    }

    private void displayBook(Book book) {

        // Заголовок окна
        setPageTitle(getString(
                R.string.BOOK_SHOW_page_title_extended,
                book.getTitle()
        ));

        // Название книги
        mViewBinding.titleView.setText(book.getTitle());

        // Текст книги
        StringBuilder stringBuilder = new StringBuilder();

        boolean isFirstSentence = true;

        for (Sentence sentence : book.getSentenceList()) {

            if (isFirstSentence) {
                stringBuilder.append(Config.FIRST_LINE_INDENT);
                isFirstSentence = false;
            }
            else {
                if (sentence.isNewParagraph()) {
                    stringBuilder.append(Config.PARAGRAPH_SEPARATOR);
                    stringBuilder.append(Config.FIRST_LINE_INDENT);
                }
            }

            stringBuilder.append(sentence.getText());

            stringBuilder.append(Config.SENTENCE_SEPARATOR);
        }

        // Отображение названия + текста
        mViewBinding.textView.setText(stringBuilder.toString());
    }

    private void onVocalizeButtonClicked() {

        Intent intent = new Intent(this, BookVocalizationActivity.class);
        intent.putExtra(BookVocalizationActivity.BOOK_ID, mViewModel.getBookId());
        startActivityForResult(intent, CODE_VOCALIZE_BOOK);
    }

    private void onPlayButtonClicked() {

        switch (mPlayerStateType) {
            case PLAY:
                mViewModel.pausePlayingBook();
                break;

            default:
                mViewModel.startPlayingBook();
                break;
        }
    }


    private void onPlayerStateChanged(@NonNull PlayerState playerState) {

        mPlayerStateType = playerState.getStateType();

        switch (playerState.getStateType()) {
            case PLAY:
                showPlayingPlayState();
                break;
            case PAUSE:
                showPausedPlayState();
                break;
            case STOP:
                showStoppedPlayState();
                break;
            case ERROR:
                showErrorPlayState(playerState);
                break;
        }
    }

    private void showPlayingPlayState() {
        setPlayerIcon(R.drawable.ic_menu_pause);
    }

    private void showPausedPlayState() {
        setPlayerIcon(R.drawable.ic_menu_play);
    }

    private void showStoppedPlayState() {
        setPlayerIcon(R.drawable.ic_menu_play);
    }

    private void showErrorPlayState(PlayerState playerState) {
        PlayerStateError playerStateError = (PlayerStateError) playerState;
        App.showToast(playerStateError.getErrorMsg());
    }

    private void setPlayerIcon(int drawableResourceId) {
        MenuItem menuItem = mMenu.findItem(R.id.actionPlay);
        if (null != menuItem)
            menuItem.setIcon(drawableResourceId);
    }
}
