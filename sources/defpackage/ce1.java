package defpackage;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.analytics.ecommerce.Promotion;

/* JADX INFO: loaded from: classes2.dex */
public final class ce1 implements View.OnTouchListener, Runnable {
    public final View.OnClickListener c;
    public View e;
    public final int a = 1000;
    public final int b = 200;
    public final Handler d = new Handler(Looper.getMainLooper());

    public ce1(View.OnClickListener onClickListener) {
        this.c = onClickListener;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        kb.f(view, Promotion.ACTION_VIEW);
        kb.f(motionEvent, "motionEvent");
        int action = motionEvent.getAction();
        if (action == 0) {
            this.d.removeCallbacks(this);
            this.d.postDelayed(this, this.a);
            this.e = view;
            view.setPressed(true);
            this.c.onClick(view);
            return true;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        this.d.removeCallbacks(this);
        View view2 = this.e;
        if (view2 != null) {
            view2.setPressed(false);
        }
        this.e = null;
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.e;
        if (view != null && view.isEnabled()) {
            this.d.postDelayed(this, this.b);
            this.c.onClick(this.e);
            return;
        }
        this.d.removeCallbacks(this);
        View view2 = this.e;
        if (view2 != null) {
            view2.setPressed(false);
        }
        this.e = null;
    }
}
