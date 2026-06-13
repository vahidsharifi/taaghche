package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import carbon.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class nh extends FrameLayout {
    public oh U;
    public ph V;

    public nh(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if ((view instanceof oh) && this.U == null) {
            this.U = (oh) view;
            super.addView(view, i, layoutParams);
        }
        if ((view instanceof ph) && this.V == null) {
            this.V = (ph) view;
            super.addView(view, i, layoutParams);
        }
    }

    public nh(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
