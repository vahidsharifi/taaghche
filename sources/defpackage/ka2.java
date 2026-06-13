package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class ka2 extends View {
    public ArrayList<StaticLayout> a;
    public ArrayList<StaticLayout> b;
    public TextPaint c;
    public ObjectAnimator d;
    public float e;
    public int f;

    public ka2(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList<>();
        this.b = new ArrayList<>();
        this.c = new TextPaint(1);
        this.e = 0.0f;
        this.f = 1;
    }

    public final void a(int i) {
        int i2 = this.f;
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.d = null;
        }
        this.b.clear();
        this.b.addAll(this.a);
        this.a.clear();
        Locale locale = Locale.US;
        int i3 = 0;
        String str = String.format(locale, "%d", Integer.valueOf(this.f));
        String str2 = String.format(locale, "%d", Integer.valueOf(i));
        this.f = i;
        this.e = 0.0f;
        while (i3 < str2.length()) {
            int i4 = i3 + 1;
            String strSubstring = str2.substring(i3, i4);
            String strSubstring2 = (this.b.isEmpty() || i3 >= str.length()) ? null : str.substring(i3, i4);
            if (strSubstring2 == null || !strSubstring2.equals(strSubstring)) {
                this.a.add(new StaticLayout(strSubstring, this.c, (int) Math.ceil(r8.measureText(strSubstring)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false));
            } else {
                this.a.add(this.b.get(i3));
                this.b.set(i3, null);
            }
            i3 = i4;
        }
        invalidate();
    }

    public float getProgress() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.a.isEmpty()) {
            return;
        }
        float height = this.a.get(0).getHeight();
        canvas.save();
        canvas.translate(getPaddingLeft(), (getMeasuredHeight() - height) / 2.0f);
        int iMax = Math.max(this.a.size(), this.b.size());
        int i = 0;
        while (i < iMax) {
            canvas.save();
            StaticLayout staticLayout = i < this.b.size() ? this.b.get(i) : null;
            StaticLayout staticLayout2 = i < this.a.size() ? this.a.get(i) : null;
            float f = this.e;
            if (f > 0.0f) {
                if (staticLayout != null) {
                    this.c.setAlpha((int) (f * 255.0f));
                    canvas.save();
                    canvas.translate(0.0f, (this.e - 1.0f) * height);
                    staticLayout.draw(canvas);
                    canvas.restore();
                    if (staticLayout2 != null) {
                        this.c.setAlpha((int) ((1.0f - this.e) * 255.0f));
                        canvas.translate(0.0f, this.e * height);
                    }
                } else {
                    this.c.setAlpha(255);
                }
            } else if (f < 0.0f) {
                if (staticLayout != null) {
                    this.c.setAlpha((int) ((-f) * 255.0f));
                    canvas.save();
                    canvas.translate(0.0f, (this.e + 1.0f) * height);
                    staticLayout.draw(canvas);
                    canvas.restore();
                }
                if (staticLayout2 != null) {
                    if (i == iMax - 1 || staticLayout != null) {
                        this.c.setAlpha((int) ((this.e + 1.0f) * 255.0f));
                        canvas.translate(0.0f, this.e * height);
                    } else {
                        this.c.setAlpha(255);
                    }
                }
            } else if (staticLayout2 != null) {
                this.c.setAlpha(255);
            }
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            }
            canvas.restore();
            canvas.translate(staticLayout2 != null ? staticLayout2.getLineWidth(0) : staticLayout.getLineWidth(0) + qk2.c(1.0f, getContext()), 0.0f);
            i++;
        }
        canvas.restore();
    }

    public void setProgress(float f) {
        if (this.e == f) {
            return;
        }
        this.e = f;
        invalidate();
    }

    public void setTextColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public void setTextSize(int i) {
        this.c.setTextSize(qk2.c(i, getContext()));
        this.b.clear();
        this.a.clear();
        a(this.f);
    }

    public void setTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
        this.b.clear();
        this.a.clear();
        a(this.f);
    }
}
