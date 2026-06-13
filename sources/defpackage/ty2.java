package defpackage;

import android.animation.Animator;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public abstract class ty2 {
    public final wy2 a;
    public final Rect b;
    public Animator c;
    public boolean d;
    public float e;
    public float f;

    public ty2(wy2 wy2Var, Rect rect) {
        this.a = wy2Var;
        this.b = rect;
    }

    public static float d(Rect rect) {
        float fWidth = rect.width() / 2.0f;
        float fHeight = rect.height() / 2.0f;
        return (float) Math.sqrt((fHeight * fHeight) + (fWidth * fWidth));
    }

    public abstract Animator a(boolean z);

    public final void b() {
        Animator animator = this.c;
        if (animator != null) {
            animator.end();
            this.c = null;
        }
    }

    public final void c(boolean z) {
        Animator animator = this.c;
        if (animator != null) {
            animator.cancel();
            this.c = null;
        }
        Animator animatorA = a(z);
        this.c = animatorA;
        if (animatorA != null) {
            animatorA.start();
        }
    }

    public final void e() {
        this.a.n(false);
    }

    public final void f() {
        if (this.d) {
            return;
        }
        float fWidth = this.b.width() / 2.0f;
        float fHeight = this.b.height() / 2.0f;
        Math.sqrt((fHeight * fHeight) + (fWidth * fWidth));
        g();
    }

    public void g() {
    }

    public final void h(float f, float f2) {
        if (f >= 0.0f) {
            this.d = true;
            this.e = f;
        } else {
            this.e = d(this.b);
        }
        this.f = f2;
        g();
    }
}
