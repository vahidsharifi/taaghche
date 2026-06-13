package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.a;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class kx1 extends Drawable implements Drawable.Callback, Animatable {
    public final Matrix a = new Matrix();
    public cx1 b;
    public final tx1 c;
    public float d;
    public boolean e;
    public boolean f;
    public final ArrayList<o> g;
    public final f h;

    @Nullable
    public ImageView.ScaleType i;

    @Nullable
    public wg1 j;

    @Nullable
    public String k;

    @Nullable
    public vg1 l;

    @Nullable
    public s11 m;
    public boolean n;

    @Nullable
    public q70 o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean y;

    public class a implements o {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.q(this.a);
        }
    }

    public class b implements o {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.p(this.a, this.b);
        }
    }

    public class c implements o {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.l(this.a);
        }
    }

    public class d implements o {
        public final /* synthetic */ float a;

        public d(float f) {
            this.a = f;
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.u(this.a);
        }
    }

    public class e implements o {
        public final /* synthetic */ ho1 a;
        public final /* synthetic */ Object b;
        public final /* synthetic */ ux1 c;

        public e(ho1 ho1Var, Object obj, ux1 ux1Var) {
            this.a = ho1Var;
            this.b = obj;
            this.c = ux1Var;
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.a(this.a, this.b, this.c);
        }
    }

    public class f implements ValueAnimator.AnimatorUpdateListener {
        public f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kx1 kx1Var = kx1.this;
            q70 q70Var = kx1Var.o;
            if (q70Var != null) {
                q70Var.p(kx1Var.c.f());
            }
        }
    }

    public class g implements o {
        public g() {
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.j();
        }
    }

    public class h implements o {
        public h() {
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.k();
        }
    }

    public class i implements o {
        public final /* synthetic */ int a;

        public i(int i) {
            this.a = i;
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.r(this.a);
        }
    }

    public class j implements o {
        public final /* synthetic */ float a;

        public j(float f) {
            this.a = f;
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.t(this.a);
        }
    }

    public class k implements o {
        public final /* synthetic */ int a;

        public k(int i) {
            this.a = i;
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.m(this.a);
        }
    }

    public class l implements o {
        public final /* synthetic */ float a;

        public l(float f) {
            this.a = f;
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.o(this.a);
        }
    }

    public class m implements o {
        public final /* synthetic */ String a;

        public m(String str) {
            this.a = str;
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.s(this.a);
        }
    }

    public class n implements o {
        public final /* synthetic */ String a;

        public n(String str) {
            this.a = str;
        }

        @Override // kx1.o
        public final void run() {
            kx1.this.n(this.a);
        }
    }

    public interface o {
        void run();
    }

    public kx1() {
        tx1 tx1Var = new tx1();
        this.c = tx1Var;
        this.d = 1.0f;
        this.e = true;
        this.f = false;
        new HashSet();
        this.g = new ArrayList<>();
        f fVar = new f();
        this.h = fVar;
        this.p = 255;
        this.s = true;
        this.y = false;
        tx1Var.addUpdateListener(fVar);
    }

    public final <T> void a(ho1 ho1Var, T t, ux1<T> ux1Var) {
        q70 q70Var = this.o;
        if (q70Var == null) {
            this.g.add(new e(ho1Var, t, ux1Var));
            return;
        }
        boolean zIsEmpty = true;
        if (ho1Var == ho1.c) {
            q70Var.e(t, ux1Var);
        } else {
            io1 io1Var = ho1Var.b;
            if (io1Var != null) {
                io1Var.e(t, ux1Var);
            } else {
                ArrayList arrayList = new ArrayList();
                this.o.f(ho1Var, 0, arrayList, new ho1(new String[0]));
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((ho1) arrayList.get(i2)).b.e(t, ux1Var);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t == px1.A) {
                u(g());
            }
        }
    }

    public final void b() {
        cx1 cx1Var = this.b;
        a.C0060a c0060a = jp1.a;
        Rect rect = cx1Var.j;
        hp1 hp1Var = new hp1(Collections.emptyList(), cx1Var, "__container", -1L, 1, -1L, null, Collections.emptyList(), new x7(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, Collections.emptyList(), 1, null, false);
        cx1 cx1Var2 = this.b;
        this.o = new q70(this, hp1Var, cx1Var2.i, cx1Var2);
    }

    public final void c() {
        tx1 tx1Var = this.c;
        if (tx1Var.k) {
            tx1Var.cancel();
        }
        this.b = null;
        this.o = null;
        this.j = null;
        tx1 tx1Var2 = this.c;
        tx1Var2.j = null;
        tx1Var2.h = -2.1474836E9f;
        tx1Var2.i = 2.1474836E9f;
        invalidateSelf();
    }

    public final void d(@NonNull Canvas canvas) {
        float f2;
        float f3;
        int iSave = -1;
        if (ImageView.ScaleType.FIT_XY != this.i) {
            if (this.o == null) {
                return;
            }
            float f4 = this.d;
            float fMin = Math.min(canvas.getWidth() / this.b.j.width(), canvas.getHeight() / this.b.j.height());
            if (f4 > fMin) {
                f2 = this.d / fMin;
            } else {
                fMin = f4;
                f2 = 1.0f;
            }
            if (f2 > 1.0f) {
                iSave = canvas.save();
                float fWidth = this.b.j.width() / 2.0f;
                float fHeight = this.b.j.height() / 2.0f;
                float f5 = fWidth * fMin;
                float f6 = fHeight * fMin;
                float f7 = this.d;
                canvas.translate((fWidth * f7) - f5, (f7 * fHeight) - f6);
                canvas.scale(f2, f2, f5, f6);
            }
            this.a.reset();
            this.a.preScale(fMin, fMin);
            this.o.g(canvas, this.a, this.p);
            if (iSave > 0) {
                canvas.restoreToCount(iSave);
                return;
            }
            return;
        }
        if (this.o == null) {
            return;
        }
        Rect bounds = getBounds();
        float fWidth2 = bounds.width() / this.b.j.width();
        float fHeight2 = bounds.height() / this.b.j.height();
        if (this.s) {
            float fMin2 = Math.min(fWidth2, fHeight2);
            if (fMin2 < 1.0f) {
                f3 = 1.0f / fMin2;
                fWidth2 /= f3;
                fHeight2 /= f3;
            } else {
                f3 = 1.0f;
            }
            if (f3 > 1.0f) {
                iSave = canvas.save();
                float fWidth3 = bounds.width() / 2.0f;
                float fHeight3 = bounds.height() / 2.0f;
                float f8 = fWidth3 * fMin2;
                float f9 = fMin2 * fHeight3;
                canvas.translate(fWidth3 - f8, fHeight3 - f9);
                canvas.scale(f3, f3, f8, f9);
            }
        }
        this.a.reset();
        this.a.preScale(fWidth2, fHeight2);
        this.o.g(canvas, this.a, this.p);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        this.y = false;
        if (this.f) {
            try {
                d(canvas);
            } catch (Throwable unused) {
                tv1.a.getClass();
            }
        } else {
            d(canvas);
        }
        xo1.a();
    }

    public final float e() {
        return this.c.h();
    }

    public final float f() {
        return this.c.i();
    }

    @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d)
    public final float g() {
        return this.c.f();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        if (this.b == null) {
            return -1;
        }
        return (int) (r0.j.height() * this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        if (this.b == null) {
            return -1;
        }
        return (int) (r0.j.width() * this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final int h() {
        return this.c.getRepeatCount();
    }

    public final boolean i() {
        tx1 tx1Var = this.c;
        if (tx1Var == null) {
            return false;
        }
        return tx1Var.k;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.y) {
            return;
        }
        this.y = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return i();
    }

    @MainThread
    public final void j() {
        if (this.o == null) {
            this.g.add(new g());
            return;
        }
        if (this.e || h() == 0) {
            tx1 tx1Var = this.c;
            tx1Var.k = true;
            tx1Var.c(tx1Var.j());
            tx1Var.m((int) (tx1Var.j() ? tx1Var.h() : tx1Var.i()));
            tx1Var.e = 0L;
            tx1Var.g = 0;
            tx1Var.k();
        }
        if (this.e) {
            return;
        }
        l((int) (this.c.c < 0.0f ? f() : e()));
        this.c.e();
    }

    @MainThread
    public final void k() {
        if (this.o == null) {
            this.g.add(new h());
            return;
        }
        if (this.e || h() == 0) {
            tx1 tx1Var = this.c;
            tx1Var.k = true;
            tx1Var.k();
            tx1Var.e = 0L;
            if (tx1Var.j() && tx1Var.f == tx1Var.i()) {
                tx1Var.f = tx1Var.h();
            } else if (!tx1Var.j() && tx1Var.f == tx1Var.h()) {
                tx1Var.f = tx1Var.i();
            }
        }
        if (this.e) {
            return;
        }
        l((int) (this.c.c < 0.0f ? f() : e()));
        this.c.e();
    }

    public final void l(int i2) {
        if (this.b == null) {
            this.g.add(new c(i2));
        } else {
            this.c.m(i2);
        }
    }

    public final void m(int i2) {
        if (this.b == null) {
            this.g.add(new k(i2));
            return;
        }
        tx1 tx1Var = this.c;
        tx1Var.n(tx1Var.h, i2 + 0.99f);
    }

    public final void n(String str) {
        cx1 cx1Var = this.b;
        if (cx1Var == null) {
            this.g.add(new n(str));
            return;
        }
        d02 d02VarC = cx1Var.c(str);
        if (d02VarC == null) {
            throw new IllegalArgumentException(ze.d("Cannot find marker with name ", str, "."));
        }
        m((int) (d02VarC.b + d02VarC.c));
    }

    public final void o(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f2) {
        cx1 cx1Var = this.b;
        if (cx1Var == null) {
            this.g.add(new l(f2));
            return;
        }
        float f3 = cx1Var.k;
        float f4 = cx1Var.l;
        PointF pointF = n32.a;
        m((int) ad0.b(f4, f3, f2, f3));
    }

    public final void p(int i2, int i3) {
        if (this.b == null) {
            this.g.add(new b(i2, i3));
        } else {
            this.c.n(i2, i3 + 0.99f);
        }
    }

    public final void q(String str) {
        cx1 cx1Var = this.b;
        if (cx1Var == null) {
            this.g.add(new a(str));
            return;
        }
        d02 d02VarC = cx1Var.c(str);
        if (d02VarC == null) {
            throw new IllegalArgumentException(ze.d("Cannot find marker with name ", str, "."));
        }
        int i2 = (int) d02VarC.b;
        p(i2, ((int) d02VarC.c) + i2);
    }

    public final void r(int i2) {
        if (this.b == null) {
            this.g.add(new i(i2));
        } else {
            this.c.n(i2, (int) r0.i);
        }
    }

    public final void s(String str) {
        cx1 cx1Var = this.b;
        if (cx1Var == null) {
            this.g.add(new m(str));
            return;
        }
        d02 d02VarC = cx1Var.c(str);
        if (d02VarC == null) {
            throw new IllegalArgumentException(ze.d("Cannot find marker with name ", str, "."));
        }
        r((int) d02VarC.b);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG, to = 255) int i2) {
        this.p = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
        tv1.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public final void start() {
        j();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public final void stop() {
        this.g.clear();
        this.c.e();
    }

    public final void t(float f2) {
        cx1 cx1Var = this.b;
        if (cx1Var == null) {
            this.g.add(new j(f2));
            return;
        }
        float f3 = cx1Var.k;
        float f4 = cx1Var.l;
        PointF pointF = n32.a;
        r((int) ad0.b(f4, f3, f2, f3));
    }

    public final void u(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f2) {
        cx1 cx1Var = this.b;
        if (cx1Var == null) {
            this.g.add(new d(f2));
            return;
        }
        tx1 tx1Var = this.c;
        float f3 = cx1Var.k;
        float f4 = cx1Var.l;
        PointF pointF = n32.a;
        tx1Var.m(((f4 - f3) * f2) + f3);
        xo1.a();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public final void v(float f2) {
        this.d = f2;
        w();
    }

    public final void w() {
        if (this.b == null) {
            return;
        }
        float f2 = this.d;
        setBounds(0, 0, (int) (r0.j.width() * f2), (int) (this.b.j.height() * f2));
    }
}
