package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import carbon.widget.FrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class bj extends FrameLayout {
    public static LayoutInflater U;

    public bj(Context context) {
        super(context);
        r(context);
        s(context);
    }

    public abstract void c();

    public abstract int getState();

    public abstract void q();

    public final void r(Context context) {
        if (U == null) {
            U = (LayoutInflater) context.getSystemService("layout_inflater");
        }
    }

    public abstract void s(Context context);

    public abstract void setProgress(int i);

    public abstract void t();

    public abstract void u();

    public abstract void v();

    public abstract void w();

    public abstract void x();

    public bj(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        r(context);
        s(context);
    }

    public bj(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        r(context);
        s(context);
    }
}
