package defpackage;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class tx1 extends lj implements Choreographer.FrameCallback {

    @Nullable
    public cx1 j;
    public float c = 1.0f;
    public boolean d = false;
    public long e = 0;
    public float f = 0.0f;
    public int g = 0;
    public float h = -2.1474836E9f;
    public float i = 2.1474836E9f;

    @VisibleForTesting
    public boolean k = false;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Set<android.animation.Animator$AnimatorListener>, java.util.concurrent.CopyOnWriteArraySet] */
    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public final void cancel() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        l();
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.Set<android.animation.Animator$AnimatorListener>, java.util.concurrent.CopyOnWriteArraySet] */
    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        k();
        cx1 cx1Var = this.j;
        if (cx1Var == null || !this.k) {
            return;
        }
        float fAbs = (this.e != 0 ? j - r1 : 0L) / ((1.0E9f / cx1Var.m) / Math.abs(this.c));
        float f = this.f;
        if (j()) {
            fAbs = -fAbs;
        }
        float f2 = f + fAbs;
        this.f = f2;
        float fI = i();
        float fH = h();
        PointF pointF = n32.a;
        boolean z = !(f2 >= fI && f2 <= fH);
        this.f = n32.b(this.f, i(), h());
        this.e = j;
        d();
        if (z) {
            if (getRepeatCount() == -1 || this.g < getRepeatCount()) {
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.g++;
                if (getRepeatMode() == 2) {
                    this.d = !this.d;
                    this.c = -this.c;
                } else {
                    this.f = j() ? h() : i();
                }
                this.e = j;
            } else {
                this.f = this.c < 0.0f ? i() : h();
                l();
                b(j());
            }
        }
        if (this.j != null) {
            float f3 = this.f;
            if (f3 < this.h || f3 > this.i) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.h), Float.valueOf(this.i), Float.valueOf(this.f)));
            }
        }
        xo1.a();
    }

    @MainThread
    public final void e() {
        l();
        b(j());
    }

    @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d)
    public final float f() {
        cx1 cx1Var = this.j;
        if (cx1Var == null) {
            return 0.0f;
        }
        float f = this.f;
        float f2 = cx1Var.k;
        return (f - f2) / (cx1Var.l - f2);
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d)
    public final float getAnimatedFraction() {
        float fI;
        float fH;
        float fI2;
        if (this.j == null) {
            return 0.0f;
        }
        if (j()) {
            fI = h() - this.f;
            fH = h();
            fI2 = i();
        } else {
            fI = this.f - i();
            fH = h();
            fI2 = i();
        }
        return fI / (fH - fI2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(f());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        cx1 cx1Var = this.j;
        if (cx1Var == null) {
            return 0L;
        }
        return (long) cx1Var.b();
    }

    public final float h() {
        cx1 cx1Var = this.j;
        if (cx1Var == null) {
            return 0.0f;
        }
        float f = this.i;
        return f == 2.1474836E9f ? cx1Var.l : f;
    }

    public final float i() {
        cx1 cx1Var = this.j;
        if (cx1Var == null) {
            return 0.0f;
        }
        float f = this.h;
        return f == -2.1474836E9f ? cx1Var.k : f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.k;
    }

    public final boolean j() {
        return this.c < 0.0f;
    }

    public final void k() {
        if (this.k) {
            Choreographer.getInstance().removeFrameCallback(this);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    public final void l() {
        Choreographer.getInstance().removeFrameCallback(this);
        this.k = false;
    }

    public final void m(float f) {
        if (this.f == f) {
            return;
        }
        this.f = n32.b(f, i(), h());
        this.e = 0L;
        d();
    }

    public final void n(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        cx1 cx1Var = this.j;
        float f3 = cx1Var == null ? -3.4028235E38f : cx1Var.k;
        float f4 = cx1Var == null ? Float.MAX_VALUE : cx1Var.l;
        this.h = n32.b(f, f3, f4);
        this.i = n32.b(f2, f3, f4);
        m((int) n32.b(this.f, f, f2));
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.d) {
            return;
        }
        this.d = false;
        this.c = -this.c;
    }
}
