package com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.spans;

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
import com.gitlab.aakumykov.collective_book_vocalization_2.book_vocalization.events.DummyEvent;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.Sentence;
import com.gitlab.aakumykov.collective_book_vocalization_2.sentence.iSentenceClickListener;
import com.gitlab.aakumykov.collective_book_vocalization_2.text_controller.events.SentenceClickedEvent;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

public abstract class SentenceSpan extends ClickableSpan {

    private final Context mContext;
    private final Sentence mSentence;

    private iSentenceClickListener mSentenceClickListener;

    private final EventBus mEventBus = EventBus.getDefault();


    public SentenceSpan(@NonNull Context context, @NonNull Sentence sentence) {
        mContext = context;
        mSentence = sentence;
        mEventBus.register(this);
    }


    /**
     * Возвращает базовый цвет конкретного типа предложения,
     * на основании которого можно выводить цвета span-ов
     * разных режимов.
     * @return Integer-представление цвета.
     */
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


    /**
     * Меняет значения насыщенности и светлости базового цвета объекта SentenceSpan.
     * @param saturation 0..1 (Насыщенность)
     * @param lightness 0..1 (Светлость)
     * @return Integer-представление цвета.
     * @see SentenceSpan#getBasicColor()
     */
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
        mEventBus.post(new SentenceClickedEvent(mSentence));

        if (null != mSentenceClickListener)
            mSentenceClickListener.onSentenceClicked();
    }


    @Override
    public void updateDrawState(@NonNull TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);

        if (mSentence.isSelected()) {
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
    public Sentence getSentence() {
        return mSentence;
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
