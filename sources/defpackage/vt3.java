package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class vt3 extends ValueAnimator {
    public View a;
    public dc2 b;

    @Override // android.animation.Animator
    public final void setTarget(@Nullable Object obj) {
        super.setTarget(obj);
        this.a = (View) obj;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void start() {
        dc2 dc2Var = this.b;
        if (dc2Var != null) {
            dc2Var.c();
        }
        super.start();
    }
}
