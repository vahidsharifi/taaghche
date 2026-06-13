package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public final class hc0 extends View {
    public PopupWindow a;
    public View b;
    public int c;
    public ic0 d;
    public Drawable e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    public hc0(View view, ic0 ic0Var, boolean z) {
        super(view.getContext());
        this.b = view;
        this.d = ic0Var;
        Drawable drawable = z ? ContextCompat.getDrawable(view.getContext(), R.drawable.cursor_left) : ContextCompat.getDrawable(view.getContext(), R.drawable.cursor_right);
        this.e = drawable;
        this.l = drawable.getIntrinsicWidth();
        this.f = this.e.getIntrinsicHeight();
        PopupWindow popupWindow = new PopupWindow(this);
        this.a = popupWindow;
        popupWindow.setClippingEnabled(false);
        this.a.setWidth(this.l);
        this.a.setHeight(this.f);
        this.c = (z ? this.l * 2 : this.l) / 3;
        invalidate();
    }

    public final void a(int[] iArr) {
        iArr[0] = this.i;
        if (iArr.length <= 2) {
            iArr[1] = this.k;
        } else {
            iArr[1] = this.j;
            iArr[2] = this.k;
        }
    }

    public final void b() {
        if (c()) {
            this.a.dismiss();
        }
    }

    public final boolean c() {
        return this.a.isShowing();
    }

    public final void d(int i, int i2, int i3) {
        if (c()) {
            this.i = i;
            this.j = i2;
            this.k = i3;
            int i4 = this.l;
            int iB = wc0.b(i4, 2, 3, i3 - i2);
            this.f = iB;
            this.a.update(i - this.c, i2, i4, iB);
            invalidate();
        }
    }

    public final void e(int i, int i2, int i3) {
        this.i = i;
        this.j = i2;
        this.k = i3;
    }

    public final void f(int i, int i2, int i3) {
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.f = wc0.b(this.l, 2, 3, i3 - i2);
        this.a.showAtLocation(this.b, 0, i - this.c, i2);
        this.a.update(this.l, this.f);
        invalidate();
    }

    public int getArrowHeight() {
        return getWidth() / 2;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        this.e.setBounds(0, 0, this.l, this.f);
        this.e.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.l, this.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00f7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc0.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
