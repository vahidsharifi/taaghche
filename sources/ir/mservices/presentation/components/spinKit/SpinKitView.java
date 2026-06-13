package ir.mservices.presentation.components.spinKit;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import defpackage.dm2;
import defpackage.em2;
import defpackage.ex0;
import defpackage.f00;
import defpackage.fc0;
import defpackage.fm1;
import defpackage.hz2;
import defpackage.iz2;
import defpackage.jm0;
import defpackage.p11;
import defpackage.p52;
import defpackage.q52;
import defpackage.t6;
import defpackage.wc0;
import defpackage.xv3;
import defpackage.yd3;
import defpackage.yk3;
import defpackage.yv3;
import defpackage.z20;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public class SpinKitView extends ProgressBar {
    public int a;
    public int b;
    public yd3 c;

    public SpinKitView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.SpinKitViewStyle);
    }

    @Override // android.view.View
    public final void onScreenStateChanged(int i) {
        yd3 yd3Var;
        super.onScreenStateChanged(i);
        if (i != 0 || (yd3Var = this.c) == null) {
            return;
        }
        yd3Var.stop();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.c != null && getVisibility() == 0) {
            this.c.start();
        }
    }

    public void setColor(int i) {
        this.b = i;
        yd3 yd3Var = this.c;
        if (yd3Var != null) {
            yd3Var.e(i);
        }
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (!(drawable instanceof yd3)) {
            throw new IllegalArgumentException("this d must be instanceof Sprite");
        }
        setIndeterminateDrawable((yd3) drawable);
    }

    @Override // android.view.View
    public final void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        if (drawable instanceof yd3) {
            ((yd3) drawable).stop();
        }
    }

    public SpinKitView(Context context, AttributeSet attributeSet, int i) {
        yd3 iz2Var;
        super(context, attributeSet, i, R.style.SpinKitView);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fm1.q, i, R.style.SpinKitView);
        this.a = wc0.a()[typedArrayObtainStyledAttributes.getInt(1, 0)];
        this.b = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        switch (t6.b(this.a)) {
            case 0:
                iz2Var = new iz2();
                break;
            case 1:
                iz2Var = new jm0();
                break;
            case 2:
                iz2Var = new yv3();
                break;
            case 3:
                iz2Var = new xv3();
                break;
            case 4:
                iz2Var = new dm2();
                break;
            case 5:
                iz2Var = new f00();
                break;
            case 6:
                iz2Var = new yk3();
                break;
            case 7:
                iz2Var = new z20();
                break;
            case 8:
                iz2Var = new fc0();
                break;
            case 9:
                iz2Var = new ex0();
                break;
            case 10:
                iz2Var = new p11();
                break;
            case 11:
                iz2Var = new hz2();
                break;
            case 12:
                iz2Var = new p52();
                break;
            case 13:
                iz2Var = new em2();
                break;
            case 14:
                iz2Var = new q52();
                break;
            default:
                iz2Var = null;
                break;
        }
        iz2Var.e(this.b);
        setIndeterminateDrawable(iz2Var);
        setIndeterminate(true);
    }

    @Override // android.widget.ProgressBar
    public yd3 getIndeterminateDrawable() {
        return this.c;
    }

    public void setIndeterminateDrawable(yd3 yd3Var) {
        super.setIndeterminateDrawable((Drawable) yd3Var);
        this.c = yd3Var;
        if (yd3Var.c() == 0) {
            this.c.e(this.b);
        }
        onSizeChanged(getWidth(), getHeight(), getWidth(), getHeight());
        if (getVisibility() == 0) {
            this.c.start();
        }
    }
}
