package carbon.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import defpackage.h61;

/* JADX INFO: loaded from: classes.dex */
public class TextMarker extends View {
    public TextPaint a;
    public Rect b;
    public Rect c;
    public CharSequence d;
    public int e;
    public int f;
    public StaticLayout g;

    public TextMarker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = new Rect();
        this.d = "I";
        a(attributeSet, 0);
    }

    public final void a(AttributeSet attributeSet, int i) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.T, i, 0);
            for (int i2 = 0; i2 < typedArrayObtainStyledAttributes.getIndexCount(); i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 0) {
                    setText(typedArrayObtainStyledAttributes.getText(index).toString());
                } else if (index == 1) {
                    this.e = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        return getPaddingTop() + this.f;
    }

    public Paint getPaint() {
        return this.a;
    }

    public CharSequence getText() {
        return this.d;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.e != 0) {
            android.widget.TextView textView = (android.widget.TextView) ((ViewGroup) getParent()).findViewById(this.e);
            if (this.d == null) {
                this.d = textView.getText();
            }
            this.a = textView.getPaint();
            if (this.g == null) {
                this.g = new StaticLayout(this.d, this.a, getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            String string = this.d.subSequence(0, this.g.getLineEnd(0)).toString();
            this.a.getTextBounds(string, 0, string.length(), this.b);
            this.f = Math.abs(this.b.top);
            this.b.top = (-this.g.getLineAscent(0)) + this.b.top;
            String string2 = this.d.subSequence(this.g.getLineStart(r10.getLineCount() - 1), this.g.getLineEnd(r1.getLineCount() - 1)).toString();
            this.a.getTextBounds(string2, 0, string2.length(), this.c);
            this.b.bottom = (this.g.getHeight() - this.g.getLineDescent(r0.getLineCount() - 1)) + this.c.bottom;
            setMeasuredDimension(getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + this.b.height());
        }
    }

    public void setPaint(TextPaint textPaint) {
        this.a = textPaint;
    }

    public void setText(String str) {
        this.d = str;
    }

    public TextMarker(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new Rect();
        this.c = new Rect();
        this.d = "I";
        a(attributeSet, i);
    }
}
