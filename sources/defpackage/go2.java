package defpackage;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.c;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class go2 implements View.OnTouchListener {
    public kt0 a;
    public WeakReference<View> b;
    public WeakReference<View> c;

    @Nullable
    public View.OnTouchListener d;
    public boolean e;

    public go2(kt0 kt0Var, View view, View view2) {
        this.e = false;
        if (view2 == null) {
            return;
        }
        this.d = du3.f(view2);
        this.a = kt0Var;
        this.b = new WeakReference<>(view2);
        this.c = new WeakReference<>(view);
        this.e = true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        kt0 kt0Var;
        if (motionEvent.getAction() == 1 && (kt0Var = this.a) != null) {
            String str = kt0Var.a;
            Bundle bundleB = x40.b(kt0Var, this.c.get(), this.b.get());
            if (bundleB.containsKey("_valueToSum")) {
                bundleB.putDouble("_valueToSum", tb.c(bundleB.getString("_valueToSum")));
            }
            bundleB.putString("_is_fb_codeless", "1");
            c.b().execute(new fo2(str, bundleB));
        }
        View.OnTouchListener onTouchListener = this.d;
        return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
    }
}
