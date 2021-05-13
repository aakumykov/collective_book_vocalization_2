package com.gitlab.aakumykov.collective_book_vocalization_2;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;

import org.jetbrains.annotations.NotNull;

public class DoneButton extends AppCompatButton {

    boolean recordIsRunning = false;

    public DoneButton(@NonNull @NotNull Context context) {
        super(context);
    }

    public DoneButton(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public DoneButton(@NonNull @NotNull Context context, @Nullable @org.jetbrains.annotations.Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

/*
    View.OnClickListener clicker = new View.OnClickListener() {
        public void onClick(View v) {
//                onRecord(mStartRecording);

            if (recordIsRunning) {
                setText(R.string.RECORDING_DIALOGUE_done_button_done);
            } else {
                setText(R.string.RECORDING_DIALOGUE_done_button_cancel);
            }

            recordIsRunning = !recordIsRunning;
        }
    };
*/

    /*public DoneButton(Context ctx) {
        super(ctx);
        setText(R.string.RECORDING_DIALOGUE_done_button_done);
//        setOnClickListener(clicker);
    }*/

}
