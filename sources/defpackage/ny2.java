package defpackage;

import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class ny2 implements Runnable {
    public final /* synthetic */ oy2 a;

    public ny2(oy2 oy2Var) {
        this.a = oy2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View childAt = this.a.getChildAt(0);
        if (childAt != null) {
            this.a.scrollTo(childAt.getMeasuredWidth(), 0);
            if (childAt.getMeasuredWidth() >= this.a.getMeasuredWidth()) {
                childAt.setVisibility(0);
                return;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 5;
            childAt.setLayoutParams(layoutParams);
            childAt.setVisibility(0);
        }
    }
}
