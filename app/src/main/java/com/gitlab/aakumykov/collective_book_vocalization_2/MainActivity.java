package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityMainBinding;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.TextController;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.iTextController;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.ToolbarController;
import com.gitlab.aakumykov.collective_book_vocalization_2.toolbar_controller.iToolbarController;

public class MainActivity extends AppCompatActivity implements iMainView {

    private ActivityMainBinding mViewBinding;
    private MainPresenter mPresenter;
    private Menu mMenu;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mViewBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mViewBinding.getRoot());

        mPresenter = new MainPresenter(getApplicationContext());
    }

    @Override
    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onStop() {
        super.onStop();
        mPresenter.unbindViews();
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);

        mMenu = menu;

        getMenuInflater().inflate(R.menu.main_buttons, menu);

        iTextController textController = new TextController(getBookTextView());
        iToolbarController toolbarController = new ToolbarController(getMenu());

        mPresenter.bindViews(this, textController, toolbarController);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (R.id.actionAssign == itemId) {
            mPresenter.onAssignButtonClicked();
        }
        else if (R.id.actionVocalize == itemId) {
            mPresenter.onVocalizeButtonClicked();
        }
        else if (R.id.actionPlay == itemId) {
            mPresenter.onPlayButtonClicked();
        }
        else {
            super.onOptionsItemSelected(item);
        }

        return true;
    }


    @Override
    public View getBookTextView() {
        return mViewBinding.bookTextView;
    }

    @Override
    public Menu getMenu() {
        return mMenu;
    }


    @Override
    public void showProgressMessage(int stringResourceId) {
        showProgressMessage(getString(stringResourceId));
    }

    // iMainView
    @Override
    public void showProgressMessage(String text) {
        showProgressBar();
        showMessage(text);
        setMessageTextColor(R.color.info_msg_fg);
        setMessageBackgroundColor(R.color.info_msg_bg);
    }

    @Override
    public void hideProgressMessage() {
        hideProgressBar();
        hideMessage();
    }

    @Override
    public void showError(String errorMsg) {
        hideProgressBar();
        showMessage(errorMsg);
        setMessageTextColor(R.color.error_msg_fg);
        setMessageBackgroundColor(R.color.error_msg_bg);
    }



    private void showMessage(String text) {
        mViewBinding.messageView.setText(text);
        mViewBinding.messageView.setVisibility(View.VISIBLE);
    }

    private void hideMessage() {
        mViewBinding.messageView.setVisibility(View.GONE);
    }

    private void showProgressBar() {
        mViewBinding.progressBar.setVisibility(View.VISIBLE);
    }

    private void hideProgressBar() {
        mViewBinding.progressBar.setVisibility(View.GONE);
    }

    private void setMessageTextColor(int colorId) {
        mViewBinding.messageView.setTextColor(
                ResourcesCompat.getColor(getResources(), colorId, null)
        );
    }

    private void setMessageBackgroundColor(int colorId) {
        mViewBinding.messageView.setBackgroundColor(
                ResourcesCompat.getColor(getResources(), colorId, null)
        );
    }
}