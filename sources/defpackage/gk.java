package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.gk;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class gk<T extends gk<T>> implements Cloneable {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean E;
    public int a;

    @Nullable
    public Drawable e;
    public int f;

    @Nullable
    public Drawable g;
    public int h;
    public boolean m;

    @Nullable
    public Drawable o;
    public int p;
    public boolean y;

    @Nullable
    public Resources.Theme z;
    public float b = 1.0f;

    @NonNull
    public el0 c = el0.d;

    @NonNull
    public vk2 d = vk2.NORMAL;
    public boolean i = true;
    public int j = -1;
    public int k = -1;

    @NonNull
    public fo1 l = fq0.b;
    public boolean n = true;

    @NonNull
    public sc2 q = new sc2();

    @NonNull
    public Map<Class<?>, yn3<?>> r = new xt();

    @NonNull
    public Class<?> s = Object.class;
    public boolean D = true;

    public static boolean i(int i, int i2) {
        return (i & i2) != 0;
    }

    /* JADX WARN: Type inference failed for: r0v45, types: [java.util.Map<java.lang.Class<?>, yn3<?>>, xt] */
    @NonNull
    @CheckResult
    public T b(@NonNull gk<?> gkVar) {
        if (this.A) {
            return (T) clone().b(gkVar);
        }
        if (i(gkVar.a, 2)) {
            this.b = gkVar.b;
        }
        if (i(gkVar.a, 262144)) {
            this.B = gkVar.B;
        }
        if (i(gkVar.a, 1048576)) {
            this.E = gkVar.E;
        }
        if (i(gkVar.a, 4)) {
            this.c = gkVar.c;
        }
        if (i(gkVar.a, 8)) {
            this.d = gkVar.d;
        }
        if (i(gkVar.a, 16)) {
            this.e = gkVar.e;
            this.f = 0;
            this.a &= -33;
        }
        if (i(gkVar.a, 32)) {
            this.f = gkVar.f;
            this.e = null;
            this.a &= -17;
        }
        if (i(gkVar.a, 64)) {
            this.g = gkVar.g;
            this.h = 0;
            this.a &= -129;
        }
        if (i(gkVar.a, 128)) {
            this.h = gkVar.h;
            this.g = null;
            this.a &= -65;
        }
        if (i(gkVar.a, 256)) {
            this.i = gkVar.i;
        }
        if (i(gkVar.a, 512)) {
            this.k = gkVar.k;
            this.j = gkVar.j;
        }
        if (i(gkVar.a, 1024)) {
            this.l = gkVar.l;
        }
        if (i(gkVar.a, 4096)) {
            this.s = gkVar.s;
        }
        if (i(gkVar.a, 8192)) {
            this.o = gkVar.o;
            this.p = 0;
            this.a &= -16385;
        }
        if (i(gkVar.a, 16384)) {
            this.p = gkVar.p;
            this.o = null;
            this.a &= -8193;
        }
        if (i(gkVar.a, 32768)) {
            this.z = gkVar.z;
        }
        if (i(gkVar.a, 65536)) {
            this.n = gkVar.n;
        }
        if (i(gkVar.a, 131072)) {
            this.m = gkVar.m;
        }
        if (i(gkVar.a, 2048)) {
            this.r.putAll(gkVar.r);
            this.D = gkVar.D;
        }
        if (i(gkVar.a, 524288)) {
            this.C = gkVar.C;
        }
        if (!this.n) {
            this.r.clear();
            int i = this.a & (-2049);
            this.m = false;
            this.a = i & (-131073);
            this.D = true;
        }
        this.a |= gkVar.a;
        this.q.d(gkVar.q);
        o();
        return this;
    }

    @NonNull
    public final T c() {
        if (this.y && !this.A) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.A = true;
        this.y = true;
        return this;
    }

    @Override // 
    @CheckResult
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t = (T) super.clone();
            sc2 sc2Var = new sc2();
            t.q = sc2Var;
            sc2Var.d(this.q);
            xt xtVar = new xt();
            t.r = xtVar;
            xtVar.putAll(this.r);
            t.y = false;
            t.A = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    @CheckResult
    public final T e(@NonNull Class<?> cls) {
        if (this.A) {
            return (T) clone().e(cls);
        }
        this.s = cls;
        this.a |= 4096;
        o();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gk) {
            gk gkVar = (gk) obj;
            if (Float.compare(gkVar.b, this.b) == 0 && this.f == gkVar.f && ns3.b(this.e, gkVar.e) && this.h == gkVar.h && ns3.b(this.g, gkVar.g) && this.p == gkVar.p && ns3.b(this.o, gkVar.o) && this.i == gkVar.i && this.j == gkVar.j && this.k == gkVar.k && this.m == gkVar.m && this.n == gkVar.n && this.B == gkVar.B && this.C == gkVar.C && this.c.equals(gkVar.c) && this.d == gkVar.d && this.q.equals(gkVar.q) && this.r.equals(gkVar.r) && this.s.equals(gkVar.s) && ns3.b(this.l, gkVar.l) && ns3.b(this.z, gkVar.z)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    @CheckResult
    public final T f(@NonNull el0 el0Var) {
        if (this.A) {
            return (T) clone().f(el0Var);
        }
        this.c = el0Var;
        this.a |= 4;
        o();
        return this;
    }

    @NonNull
    @CheckResult
    public final T h() {
        return (T) p(p61.b, Boolean.TRUE);
    }

    public final int hashCode() {
        float f = this.b;
        char[] cArr = ns3.a;
        return ns3.f(this.z, ns3.f(this.l, ns3.f(this.s, ns3.f(this.r, ns3.f(this.q, ns3.f(this.d, ns3.f(this.c, (((((((((((((ns3.f(this.o, (ns3.f(this.g, (ns3.f(this.e, ((Float.floatToIntBits(f) + 527) * 31) + this.f) * 31) + this.h) * 31) + this.p) * 31) + (this.i ? 1 : 0)) * 31) + this.j) * 31) + this.k) * 31) + (this.m ? 1 : 0)) * 31) + (this.n ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0))))))));
    }

    @NonNull
    public final T j(@NonNull in0 in0Var, @NonNull yn3<Bitmap> yn3Var) {
        if (this.A) {
            return (T) clone().j(in0Var, yn3Var);
        }
        p(in0.f, in0Var);
        return (T) t(yn3Var, false);
    }

    @NonNull
    @CheckResult
    public final T k(int i, int i2) {
        if (this.A) {
            return (T) clone().k(i, i2);
        }
        this.k = i;
        this.j = i2;
        this.a |= 512;
        o();
        return this;
    }

    @NonNull
    @CheckResult
    public final T l(@DrawableRes int i) {
        if (this.A) {
            return (T) clone().l(i);
        }
        this.h = i;
        int i2 = this.a | 128;
        this.g = null;
        this.a = i2 & (-65);
        o();
        return this;
    }

    @NonNull
    @CheckResult
    public final T m(@Nullable Drawable drawable) {
        if (this.A) {
            return (T) clone().m(drawable);
        }
        this.g = drawable;
        int i = this.a | 64;
        this.h = 0;
        this.a = i & (-129);
        o();
        return this;
    }

    @NonNull
    @CheckResult
    public final T n(@NonNull vk2 vk2Var) {
        if (this.A) {
            return (T) clone().n(vk2Var);
        }
        this.d = vk2Var;
        this.a |= 8;
        o();
        return this;
    }

    @NonNull
    public final T o() {
        if (this.y) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.collection.ArrayMap<oc2<?>, java.lang.Object>, xt] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NonNull
    @CheckResult
    public final <Y> T p(@NonNull oc2<Y> oc2Var, @NonNull Y y) {
        if (this.A) {
            return (T) clone().p(oc2Var, y);
        }
        jk2.f(oc2Var);
        jk2.f(y);
        this.q.b.put((oc2<?>) oc2Var, y);
        o();
        return this;
    }

    @NonNull
    @CheckResult
    public final T q(@NonNull fo1 fo1Var) {
        if (this.A) {
            return (T) clone().q(fo1Var);
        }
        this.l = fo1Var;
        this.a |= 1024;
        o();
        return this;
    }

    @NonNull
    @CheckResult
    public final gk r() {
        if (this.A) {
            return clone().r();
        }
        this.i = false;
        this.a |= 256;
        o();
        return this;
    }

    @NonNull
    @CheckResult
    public final T s(@NonNull in0 in0Var, @NonNull yn3<Bitmap> yn3Var) {
        if (this.A) {
            return (T) clone().s(in0Var, yn3Var);
        }
        p(in0.f, in0Var);
        return (T) t(yn3Var, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public final T t(@NonNull yn3<Bitmap> yn3Var, boolean z) {
        if (this.A) {
            return (T) clone().t(yn3Var, z);
        }
        un0 un0Var = new un0(yn3Var, z);
        u(Bitmap.class, yn3Var, z);
        u(Drawable.class, un0Var, z);
        u(BitmapDrawable.class, un0Var, z);
        u(f61.class, new j61(yn3Var), z);
        o();
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map<java.lang.Class<?>, yn3<?>>, xt] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NonNull
    public final <Y> T u(@NonNull Class<Y> cls, @NonNull yn3<Y> yn3Var, boolean z) {
        if (this.A) {
            return (T) clone().u(cls, yn3Var, z);
        }
        jk2.f(yn3Var);
        this.r.put((Class<?>) cls, (yn3<?>) yn3Var);
        int i = this.a | 2048;
        this.n = true;
        int i2 = i | 65536;
        this.a = i2;
        this.D = false;
        if (z) {
            this.a = i2 | 131072;
            this.m = true;
        }
        o();
        return this;
    }

    @NonNull
    @CheckResult
    public final gk v() {
        if (this.A) {
            return clone().v();
        }
        this.E = true;
        this.a |= 1048576;
        o();
        return this;
    }
}
