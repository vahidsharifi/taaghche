package defpackage;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class sn2 extends TextView {
    public boolean a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g;
    public float[] h;

    public sn2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.b = getMaxTextSize();
    }

    public final void c(int i, int i2) {
        CharSequence text = getText();
        if (text == null || text.length() == 0 || i2 <= 0 || i <= 0 || this.b == 0.0f) {
            return;
        }
        TextPaint textPaint = new TextPaint(getPaint());
        float textSize = textPaint.getTextSize();
        textPaint.setTextSize(textSize);
        StaticLayout staticLayout = new StaticLayout(text, textPaint, i, Layout.Alignment.ALIGN_NORMAL, this.e, this.f, false);
        int height = staticLayout.getHeight();
        float[] fArr = this.h;
        if (fArr != null && fArr.length > 0) {
            int length = fArr.length - 1;
            float f = textSize;
            while (height > i2) {
                float f2 = this.d;
                if (f <= f2 || length < 0) {
                    break;
                }
                float fMax = Math.max(this.h[length], f2);
                textPaint.setTextSize(fMax);
                StaticLayout staticLayout2 = new StaticLayout(text, textPaint, i, Layout.Alignment.ALIGN_NORMAL, this.e, this.f, false);
                height = staticLayout2.getHeight();
                length--;
                f = fMax;
                staticLayout = staticLayout2;
            }
            textSize = f;
        }
        this.g = height < i2 ? staticLayout.getLineCount() : staticLayout.getLineForVertical(i2);
        setTextSize(0, textSize);
        setLineSpacing(this.f, this.e);
        setMaxLines(this.g);
        setEllipsize(TextUtils.TruncateAt.END);
        this.a = false;
    }

    public float getMaxTextSize() {
        return this.c;
    }

    @Override // android.widget.TextView
    public float getTextSize() {
        return this.b;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (z || this.a) {
            c(((i3 - i) - getCompoundPaddingLeft()) - getCompoundPaddingRight(), ((i4 - i2) - getCompoundPaddingBottom()) - getCompoundPaddingTop());
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i == i3 && i2 == i4) {
            return;
        }
        this.a = true;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.a = true;
        super.setTextSize(0, getMaxTextSize());
        this.g = getLineCount();
    }

    @Override // android.widget.TextView
    public final void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.e = f2;
        this.f = f;
    }

    public void setMaxTextSize(float f) {
        this.c = f;
    }

    public void setMinTextSize(float f) {
        this.d = f;
    }

    @Override // ir.mservices.presentation.TextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingBottom()) - getPaddingTop());
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        this.b = getTextSize();
    }

    public void setupAutoSizePresetSizes(float[] fArr) {
        this.h = fArr;
        int length = fArr.length;
        if (length > 0) {
            this.d = fArr[0];
            this.c = fArr[length - 1];
        }
    }

    public sn2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = false;
        this.c = 12.0f;
        this.d = 112.0f;
        this.e = 1.0f;
        this.f = 0.0f;
        this.g = 1;
        this.b = getMaxTextSize();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.b = getTextSize();
    }
}
