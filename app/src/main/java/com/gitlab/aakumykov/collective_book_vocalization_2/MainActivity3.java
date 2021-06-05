package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.gitlab.aakumykov.collective_book_vocalization_2.databinding.ActivityMain3Binding;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.iSentenceClickListener;
import com.gitlab.aakumykov.collective_book_vocalization_2.spans.UnassignedSpan;

import java.util.UUID;

public class MainActivity3 extends AppCompatActivity {

    private ActivityMain3Binding mViewBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mViewBinding = ActivityMain3Binding.inflate(getLayoutInflater());
        setContentView(mViewBinding.getRoot());

        String text = "Нажимаемый текст";

        Sentence sentence = new Sentence(
                UUID.randomUUID().toString(),
                "book1",
                text,
                false
        );

        UnassignedSpan unassignedSpan = new UnassignedSpan(this, sentence);

        unassignedSpan.setClickListener(new iSentenceClickListener() {
            @Override
            public void onSentenceClicked() {
                Toast.makeText(MainActivity3.this, "клик", Toast.LENGTH_SHORT).show();
            }
        });

        Spannable spannableString = new SpannableString(text);

        spannableString.setSpan(unassignedSpan, 0, spannableString.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);


        mViewBinding.textView.setMovementMethod(LinkMovementMethod.getInstance());

        mViewBinding.textView.setText(spannableString);
    }


    public static class MySpannableFactory extends Spannable.Factory {
        @Override
        public Spannable newSpannable(CharSequence source) {
            return super.newSpannable(source);
        }
    }
}