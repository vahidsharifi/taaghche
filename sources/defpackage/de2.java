package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import ir.taaghche.taaghche_epub.view.EpubReaderView;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class de2 extends AppCompatTextView {
    public eg1 a;
    public ts0 b;
    public boolean c;
    public int d;
    public Rect e;

    public de2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 0;
        this.e = new Rect();
        ts0 ts0Var = new ts0(getContext());
        this.b = ts0Var;
        ts0Var.b = this;
    }

    private float getDrawableWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setFirstLineTextHeight(String str) {
        getPaint().getTextBounds(str, 0, str.length(), this.e);
        this.d = this.e.height();
    }

    public final void a(Canvas canvas, int i, String str) {
        if (i == 1) {
            setFirstLineTextHeight(str);
        }
        float lineHeight = (getLineHeight() * (i - 1)) + getPaddingTop() + this.d;
        String[] strArrSplit = str.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrSplit) {
            sb.append(str2);
        }
        float measuredWidth = getMeasuredWidth() - getPaddingRight();
        float drawableWidth = (getDrawableWidth() - getPaint().measureText(sb.toString())) / (strArrSplit.length - 1);
        for (String str3 : strArrSplit) {
            canvas.drawText(str3, measuredWidth, lineHeight, getPaint());
            measuredWidth -= getPaint().measureText(str3) + drawableWidth;
        }
    }

    public final void b(Canvas canvas, int i, String str) {
        if (i == 1) {
            setFirstLineTextHeight(str);
        }
        canvas.drawText(str, getMeasuredWidth() - getPaddingRight(), (getLineHeight() * (i - 1)) + getPaddingTop() + this.d, getPaint());
    }

    public eg1 getContainer() {
        return this.a;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.c) {
            super.onDraw(canvas);
            return;
        }
        getPaint().setColor(getCurrentTextColor());
        getPaint().drawableState = getDrawableState();
        String string = getText().toString();
        float lineHeight = getLineHeight();
        float drawableWidth = getDrawableWidth();
        int i = 0;
        if (string.indexOf(32, 0) == -1) {
            float paddingTop = getPaddingTop() + lineHeight;
            float measuredWidth = getMeasuredWidth() - getPaddingRight();
            float drawableWidth2 = (getDrawableWidth() - getPaint().measureText(string)) / (string.length() - 1);
            float fMeasureText = measuredWidth;
            int i2 = 0;
            while (i2 < string.length()) {
                int i3 = i2 + 1;
                canvas.drawText(string, i2, i3, fMeasureText, paddingTop, (Paint) getPaint());
                fMeasureText -= getPaint().measureText(string, i2, i3) + drawableWidth2;
                i2 = i3;
            }
            return;
        }
        int i4 = 0;
        int i5 = 1;
        while (i >= 0) {
            int i6 = i + 1;
            int iIndexOf = string.indexOf(32, i6);
            if (iIndexOf != -1) {
                getPaint().getTextBounds(string, i4, iIndexOf, this.e);
                if (this.e.width() >= drawableWidth) {
                    a(canvas, i5, string.substring(i4, i6));
                    i5++;
                    i4 = i6;
                }
            } else {
                getPaint().getTextBounds(string, i4, string.length(), this.e);
                if (this.e.width() >= drawableWidth) {
                    a(canvas, i5, string.substring(i4, i6));
                    i5++;
                    b(canvas, i5, string.substring(i6));
                } else if (i5 == 1) {
                    b(canvas, i5, string);
                } else {
                    b(canvas, i5, string.substring(i4));
                }
            }
            i = iIndexOf;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ts0 ts0Var = this.b;
        ts0Var.getClass();
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            if (ts0Var.f) {
                EpubReaderView epubReaderView = (EpubReaderView) ts0Var.c;
                Iterator<ls0> it = epubReaderView.g.iterator();
                while (it.hasNext()) {
                    it.next().d(epubReaderView);
                }
            }
            if (!ts0Var.d) {
                EpubReaderView epubReaderView2 = (EpubReaderView) ts0Var.c;
                epubReaderView2.getClass();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (epubReaderView2.b || epubReaderView2.c) {
                    if (epubReaderView2.d) {
                        z = false;
                    } else {
                        Iterator<mm3> it2 = epubReaderView2.i.iterator();
                        z = false;
                        while (it2.hasNext()) {
                            if (it2.next().e(x, y)) {
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        Iterator<ls0> it3 = epubReaderView2.g.iterator();
                        while (it3.hasNext()) {
                            it3.next().b(x);
                        }
                    }
                }
            }
            ts0Var.f = false;
        }
        if (ts0Var.f && motionEvent.getAction() == 2) {
            EpubReaderView epubReaderView3 = (EpubReaderView) ts0Var.c;
            epubReaderView3.getClass();
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            Iterator<ls0> it4 = epubReaderView3.g.iterator();
            while (it4.hasNext()) {
                it4.next().c(epubReaderView3, x2, y2);
            }
        }
        ts0Var.a.onTouchEvent(motionEvent);
        return true;
    }

    public void setContainer(eg1 eg1Var) {
        this.a = eg1Var;
        this.b.c = eg1Var;
    }

    public void setContent(CharSequence charSequence) {
        setText(charSequence, TextView.BufferType.SPANNABLE);
    }

    public void setJustified(boolean z) {
        this.c = z;
    }

    public de2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = 0;
        this.e = new Rect();
        ts0 ts0Var = new ts0(getContext());
        this.b = ts0Var;
        ts0Var.b = this;
    }
}
