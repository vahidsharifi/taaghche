package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public class qx3 extends ViewGroup {
    public View a;
    public Drawable b;
    public int c;
    public View d;
    public int e;

    public qx3(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d != null || this.b == null || this.a.getVisibility() == 8) {
            return;
        }
        this.b.draw(canvas);
    }

    public View getHeader() {
        return this.d;
    }

    public View getItem() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width = getWidth();
        int height = getHeight();
        View view = this.d;
        if (view != null) {
            int measuredHeight = view.getMeasuredHeight();
            this.d.layout(0, 0, width, measuredHeight);
            this.e = measuredHeight;
            this.a.layout(0, measuredHeight, width, height);
            return;
        }
        Drawable drawable = this.b;
        if (drawable == null) {
            this.e = 0;
            this.a.layout(0, 0, width, height);
        } else {
            drawable.setBounds(0, 0, width, this.c);
            int i5 = this.c;
            this.e = i5;
            this.a.layout(0, i5, width, height);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            int r7 = android.view.View.MeasureSpec.getSize(r7)
            r8 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r8)
            android.view.View r1 = r6.d
            r2 = 0
            r3 = 8
            if (r1 == 0) goto L35
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            if (r1 == 0) goto L25
            int r1 = r1.height
            if (r1 <= 0) goto L25
            android.view.View r4 = r6.d
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
            r4.measure(r0, r1)
            goto L2e
        L25:
            android.view.View r1 = r6.d
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)
            r1.measure(r0, r4)
        L2e:
            android.view.View r1 = r6.d
            int r1 = r1.getMeasuredHeight()
            goto L43
        L35:
            android.graphics.drawable.Drawable r1 = r6.b
            if (r1 == 0) goto L45
            android.view.View r1 = r6.a
            int r1 = r1.getVisibility()
            if (r1 == r3) goto L45
            int r1 = r6.c
        L43:
            int r1 = r1 + r2
            goto L46
        L45:
            r1 = 0
        L46:
            android.view.View r4 = r6.a
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            android.view.View r5 = r6.a
            int r5 = r5.getVisibility()
            if (r5 != r3) goto L5e
            android.view.View r3 = r6.a
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r8)
            r3.measure(r0, r8)
            goto L84
        L5e:
            if (r4 == 0) goto L74
            int r3 = r4.height
            if (r3 < 0) goto L74
            android.view.View r2 = r6.a
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r8)
            r2.measure(r0, r8)
            android.view.View r8 = r6.a
            int r8 = r8.getMeasuredHeight()
            goto L83
        L74:
            android.view.View r8 = r6.a
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)
            r8.measure(r0, r2)
            android.view.View r8 = r6.a
            int r8 = r8.getMeasuredHeight()
        L83:
            int r1 = r1 + r8
        L84:
            r6.setMeasuredDimension(r7, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qx3.onMeasure(int, int):void");
    }
}
