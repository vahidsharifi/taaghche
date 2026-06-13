package ir.mservices.presentation.components.countDown;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import defpackage.aj;
import defpackage.fm1;
import defpackage.xh;

/* JADX INFO: loaded from: classes2.dex */
public class CountdownView extends View {
    public aj a;
    public ir.mservices.presentation.components.countDown.a b;
    public a c;
    public long d;

    public interface a {
    }

    public CountdownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final int a(int i, int i2, int i3) {
        int paddingTop;
        int paddingBottom;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == 1073741824) {
            return Math.max(i2, size);
        }
        if (i == 1) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        return paddingBottom + paddingTop + i2;
    }

    public final void b(long j) {
        int i;
        int i2;
        boolean z;
        this.d = j;
        aj ajVar = this.a;
        boolean z2 = false;
        if (ajVar.k) {
            i = (int) (j / 3600000);
            i2 = 0;
        } else {
            i2 = (int) (j / 86400000);
            i = (int) ((j % 86400000) / 3600000);
        }
        ajVar.a = i2;
        ajVar.b = i;
        ajVar.c = (int) ((j % 3600000) / 60000);
        ajVar.d = (int) ((j % 60000) / 1000);
        ajVar.e = (int) (j % 1000);
        if (ajVar.l) {
            if (!ajVar.m) {
                boolean z3 = ajVar.g;
                if (!z3 && (i2 > 0 || i > 0)) {
                    ajVar.k(ajVar.f, true, ajVar.h, ajVar.i, ajVar.j);
                } else if (z3 && i2 == 0 && i == 0) {
                    ajVar.k(ajVar.f, false, ajVar.h, ajVar.i, ajVar.j);
                }
                z = true;
            }
            z = false;
        } else {
            boolean z4 = ajVar.f;
            if (z4 || i2 <= 0) {
                if (z4 && i2 == 0) {
                    ajVar.k(false, ajVar.g, ajVar.h, ajVar.i, ajVar.j);
                } else {
                    if (!ajVar.m) {
                        boolean z5 = ajVar.g;
                        if (!z5 && (i2 > 0 || i > 0)) {
                            ajVar.k(z4, true, ajVar.h, ajVar.i, ajVar.j);
                        } else if (z5 && i2 == 0 && i == 0) {
                            ajVar.k(false, false, ajVar.h, ajVar.i, ajVar.j);
                        }
                    }
                    z = false;
                }
            } else if (ajVar.m) {
                ajVar.k(true, ajVar.g, ajVar.h, ajVar.i, ajVar.j);
            } else {
                ajVar.k(true, true, ajVar.h, ajVar.i, ajVar.j);
            }
            z = true;
        }
        if (!z) {
            aj ajVar2 = this.a;
            if (ajVar2.f) {
                boolean z6 = ajVar2.z;
                if (!z6 && ajVar2.a > 99) {
                    ajVar2.z = true;
                } else if (z6 && ajVar2.a <= 99) {
                    ajVar2.z = false;
                }
                z2 = true;
            }
            if (!z2) {
                invalidate();
                return;
            }
        }
        aj ajVar3 = this.a;
        ajVar3.g();
        ajVar3.h();
        requestLayout();
    }

    public int getDay() {
        return this.a.a;
    }

    public int getHour() {
        return this.a.b;
    }

    public int getMinute() {
        return this.a.c;
    }

    public long getRemainTime() {
        return this.d;
    }

    public int getSecond() {
        return this.a.d;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ir.mservices.presentation.components.countDown.a aVar = this.b;
        if (aVar != null) {
            synchronized (aVar) {
                aVar.d = true;
                aVar.e.removeMessages(1);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a.i(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iB = this.a.b();
        int iA = this.a.a();
        int iA2 = a(1, iB, i);
        int iA3 = a(2, iA, i2);
        setMeasuredDimension(iA2, iA3);
        this.a.j(this, iA2, iA3, iB, iA);
    }

    public void setOnCountdownEndListener(a aVar) {
        this.c = aVar;
    }

    public CountdownView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fm1.g);
        aj ajVar = typedArrayObtainStyledAttributes.getBoolean(1, true) ? new aj() : new xh();
        this.a = ajVar;
        ajVar.f(context, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        aj ajVar2 = this.a;
        ajVar2.W = !TextUtils.isEmpty(ajVar2.p);
        ajVar2.X = !TextUtils.isEmpty(ajVar2.q);
        ajVar2.Y = !TextUtils.isEmpty(ajVar2.r);
        ajVar2.Z = !TextUtils.isEmpty(ajVar2.s);
        boolean z = !TextUtils.isEmpty(ajVar2.t);
        ajVar2.a0 = z;
        if ((ajVar2.f && ajVar2.W) || ((ajVar2.g && ajVar2.X) || ((ajVar2.h && ajVar2.Y) || ((ajVar2.i && ajVar2.Z) || (ajVar2.j && z))))) {
            ajVar2.b0 = true;
        }
        ajVar2.v0 = ajVar2.r;
        ajVar2.w0 = ajVar2.s;
        ajVar2.e();
        ajVar2.g();
        if (!ajVar2.i) {
            ajVar2.j = false;
        }
        ajVar2.h();
    }
}
