package com.gitlab.aakumykov.collective_book_vocalization_2.spans;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.ColorUtils;

import com.gitlab.aakumykov.collective_book_vocalization_2.R;
import com.gitlab.aakumykov.collective_book_vocalization_2.events.DummyEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.SentencePOJO;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.iSentenceClickListener;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceClickedEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public abstract class SentenceSpan extends ClickableSpan {

    private final Context mContext;
    private final SentencePOJO mSentencePOJO;

    private iSentenceClickListener mSentenceClickListener;

    private final EventBus mEventBus = EventBus.getDefault();


    public SentenceSpan(@NonNull Context context, @NonNull SentencePOJO sentencePOJO) {
        mContext = context;
        mSentencePOJO = sentencePOJO;
        mEventBus.register(this);
    }


    @ColorInt protected abstract int getBasicColor();

    public abstract int getFgColor();
    public abstract int getBgColor();

    public int getSelectedFgColor() {
        return mContext.getResources().getColor(R.color.default_selected_foreground_color);
    }
    public int getSelectedBgColor() {
        return mContext.getResources().getColor(R.color.default_selected_background_color);
    }


    @Subscribe
    public void dummyMethod(DummyEvent dummyEvent) {}


    @ColorInt
    protected int adjustBasicColor(float saturation, float lightness) {

        float[] basicColorComponents = new float[3];
        ColorUtils.colorToHSL(getBasicColor(), basicColorComponents);

        return ColorUtils.HSLToColor(new float[]{
                basicColorComponents[0],
                saturation,
                lightness
        });
    }


    @Override
    public void onClick(@NonNull View widget) {
        mEventBus.post(new SentenceClickedEvent(mSentencePOJO));

        if (null != mSentenceClickListener)
            mSentenceClickListener.onSentenceClicked();
    }


    @Override
    public void updateDrawState(@NonNull TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);

        if (mSentencePOJO.isSelected()) {
            textPaint.setColor(getSelectedFgColor());
            textPaint.bgColor = getSelectedBgColor();
        }
        else {
            textPaint.setColor(getFgColor());
            textPaint.bgColor = getBgColor();
        }
    }



    public void setClickListener(iSentenceClickListener clickListener) {
        mSentenceClickListener = clickListener;
    }

    public Context getContext() {
        return mContext;
    }

    @NonNull
    public SentencePOJO getSentence() {
        return mSentencePOJO;
    }


    protected float getDimension(int dimensionResourceId) {
        TypedValue outValue = new TypedValue();
        getContext().getResources().getValue(dimensionResourceId, outValue, true);
        return outValue.getFloat();
    }

    private int getColor(int colorId) {
        return ResourcesCompat.getColor(mContext.getResources(), colorId, null);
    }

}
