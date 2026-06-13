package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class z53 extends TextView {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public boolean f;
    public Rect g;
    public int h;

    public z53(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 14.0f;
        this.c = 8.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.f = false;
        this.h = 0;
        d();
    }

    public final int c(CharSequence charSequence, TextPaint textPaint, int i, float f) {
        TextPaint textPaint2 = new TextPaint(textPaint);
        textPaint2.setTextSize(f);
        return new StaticLayout(charSequence, textPaint2, i, Layout.Alignment.ALIGN_CENTER, this.d, this.e, true).getHeight();
    }

    public final void d() {
        this.g = new Rect();
        this.c = getResources().getDimension(R.dimen.text_size_micro);
        this.b = getResources().getDimension(R.dimen.text_size_small);
        setClickable(true);
        setTextSize(0, getResources().getDimension(R.dimen.text_size_small));
        setLineSpacing(this.e, this.d);
        setPadding((int) getResources().getDimension(R.dimen.micro_padding), 0, (int) getResources().getDimension(R.dimen.micro_padding), 0);
    }

    public int getPosition() {
        return this.h;
    }

    @Override // android.view.View
    public final boolean isSelected() {
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClipBounds(this.g);
        int iWidth = this.g.width();
        int iHeight = this.g.height();
        canvas.save();
        Rect rect = this.g;
        canvas.translate(rect.left, rect.top);
        getPaint().setColor(getTextColors().getDefaultColor());
        getPaint().setTextAlign(Paint.Align.CENTER);
        getPaint().getTextBounds((String) getText(), 0, getText().length(), this.g);
        canvas.drawText((String) getText(), iWidth / 2.0f, ((this.g.height() / 2.0f) + (iHeight / 2.0f)) - this.g.bottom, getPaint());
        canvas.restore();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (z || this.f) {
            int compoundPaddingLeft = ((i3 - i) - getCompoundPaddingLeft()) - getCompoundPaddingRight();
            int compoundPaddingBottom = ((i4 - i2) - getCompoundPaddingBottom()) - getCompoundPaddingTop();
            CharSequence text = getText();
            if (text != null && text.length() != 0 && compoundPaddingBottom > 0 && compoundPaddingLeft > 0 && this.a != 0.0f) {
                if (getTransformationMethod() != null) {
                    text = getTransformationMethod().getTransformation(text, this);
                }
                TextPaint paint = getPaint();
                float f = this.b;
                float fMin = f > 0.0f ? Math.min(this.a, f) : this.a;
                int iC = c(text, paint, compoundPaddingLeft, fMin);
                while (iC > compoundPaddingBottom) {
                    float f2 = this.c;
                    if (fMin <= f2) {
                        break;
                    }
                    fMin = Math.max(fMin - 2.0f, f2);
                    iC = c(text, paint, compoundPaddingLeft, fMin);
                }
                setTextSize(0, fMin);
                setLineSpacing(this.e, this.d);
                this.f = false;
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i == i3 && i2 == i4) {
            return;
        }
        this.f = true;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.f = true;
        float f = this.a;
        if (f > 0.0f) {
            super.setTextSize(0, f);
            this.b = this.a;
        }
    }

    @Override // android.widget.TextView
    public final void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.d = f2;
        this.e = f;
    }

    public void setMaxTextSize(float f) {
        this.b = f;
        requestLayout();
        invalidate();
    }

    public void setMinTextSize(float f) {
        this.c = f;
        requestLayout();
        invalidate();
    }

    public void setPosition(int i) {
        this.h = i;
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        this.a = getTextSize();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.a = getTextSize();
    }

    public z53(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = 14.0f;
        this.c = 8.0f;
        this.d = 1.0f;
        this.e = 0.0f;
        this.f = false;
        this.h = 0;
        d();
    }
}
