package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.c;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.g;
import defpackage.ye3;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class yb3<R> implements zv2, fc3, ax2 {
    public static final boolean C = Log.isLoggable("Request", 2);

    @GuardedBy("requestLock")
    public boolean A;

    @Nullable
    public RuntimeException B;
    public final ye3.a a;
    public final Object b;

    @Nullable
    public final nw2<R> c;
    public final gw2 d;
    public final Context e;
    public final c f;

    @Nullable
    public final Object g;
    public final Class<R> h;
    public final gk<?> i;
    public final int j;
    public final int k;
    public final vk2 l;
    public final mj3<R> m;

    @Nullable
    public final List<nw2<R>> n;
    public final go3<? super R> o;
    public final Executor p;

    @GuardedBy("requestLock")
    public xw2<R> q;

    @GuardedBy("requestLock")
    public g.d r;

    @GuardedBy("requestLock")
    public long s;
    public volatile g t;

    @GuardedBy("requestLock")
    public int u;

    @Nullable
    @GuardedBy("requestLock")
    public Drawable v;

    @Nullable
    @GuardedBy("requestLock")
    public Drawable w;

    @Nullable
    @GuardedBy("requestLock")
    public Drawable x;

    @GuardedBy("requestLock")
    public int y;

    @GuardedBy("requestLock")
    public int z;

    public yb3(Context context, c cVar, @NonNull Object obj, @Nullable Object obj2, Class cls, gk gkVar, int i, int i2, vk2 vk2Var, mj3 mj3Var, @Nullable nw2 nw2Var, @Nullable List list, g gVar, Executor executor) {
        go3<? super R> go3Var = (go3<? super R>) r92.b;
        if (C) {
            String.valueOf(hashCode());
        }
        this.a = new ye3.a();
        this.b = obj;
        this.e = context;
        this.f = cVar;
        this.g = obj2;
        this.h = cls;
        this.i = gkVar;
        this.j = i;
        this.k = i2;
        this.l = vk2Var;
        this.m = mj3Var;
        this.c = nw2Var;
        this.n = list;
        this.d = null;
        this.t = gVar;
        this.o = go3Var;
        this.p = executor;
        this.u = 1;
        if (this.B == null && cVar.h) {
            this.B = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // defpackage.fc3
    public final void a(int i, int i2) throws Throwable {
        Object obj;
        int iRound = i;
        this.a.a();
        Object obj2 = this.b;
        synchronized (obj2) {
            try {
                boolean z = C;
                if (z) {
                    mv1.a(this.s);
                }
                if (this.u == 3) {
                    this.u = 2;
                    float f = this.i.b;
                    if (iRound != Integer.MIN_VALUE) {
                        iRound = Math.round(iRound * f);
                    }
                    this.y = iRound;
                    this.z = i2 == Integer.MIN_VALUE ? i2 : Math.round(f * i2);
                    if (z) {
                        mv1.a(this.s);
                    }
                    g gVar = this.t;
                    c cVar = this.f;
                    Object obj3 = this.g;
                    gk<?> gkVar = this.i;
                    try {
                        obj = obj2;
                        try {
                            try {
                                this.r = gVar.b(cVar, obj3, gkVar.l, this.y, this.z, gkVar.s, this.h, this.l, gkVar.c, gkVar.r, gkVar.m, gkVar.D, gkVar.q, gkVar.i, gkVar.B, gkVar.E, gkVar.C, this, this.p);
                                if (this.u != 2) {
                                    this.r = null;
                                }
                                if (z) {
                                    mv1.a(this.s);
                                }
                            } catch (Throwable th) {
                                th = th;
                                while (true) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = obj2;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                obj = obj2;
            }
        }
    }

    @Override // defpackage.zv2
    public final boolean b() {
        boolean z;
        synchronized (this.b) {
            z = this.u == 6;
        }
        return z;
    }

    @Override // defpackage.zv2
    public final void c() {
        synchronized (this.b) {
            e();
            this.a.a();
            this.s = mv1.b();
            if (this.g == null) {
                if (ns3.i(this.j, this.k)) {
                    this.y = this.j;
                    this.z = this.k;
                }
                l(new GlideException("Received null model"), g() == null ? 5 : 3);
                return;
            }
            int i = this.u;
            if (i == 2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (i == 4) {
                m(this.q, gd0.MEMORY_CACHE);
                return;
            }
            this.u = 3;
            if (ns3.i(this.j, this.k)) {
                a(this.j, this.k);
            } else {
                this.m.a(this);
            }
            int i2 = this.u;
            if (i2 == 2 || i2 == 3) {
                gw2 gw2Var = this.d;
                if (gw2Var == null || gw2Var.e(this)) {
                    this.m.h(h());
                }
            }
            if (C) {
                mv1.a(this.s);
            }
        }
    }

    @Override // defpackage.zv2
    public final void clear() {
        synchronized (this.b) {
            e();
            this.a.a();
            if (this.u == 6) {
                return;
            }
            f();
            xw2<R> xw2Var = this.q;
            if (xw2Var != null) {
                this.q = null;
            } else {
                xw2Var = null;
            }
            gw2 gw2Var = this.d;
            if (gw2Var == null || gw2Var.d(this)) {
                this.m.j(h());
            }
            this.u = 6;
            if (xw2Var != null) {
                this.t.f(xw2Var);
            }
        }
    }

    @Override // defpackage.zv2
    public final boolean d() {
        boolean z;
        synchronized (this.b) {
            z = this.u == 4;
        }
        return z;
    }

    @GuardedBy("requestLock")
    public final void e() {
        if (this.A) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @GuardedBy("requestLock")
    public final void f() {
        e();
        this.a.a();
        this.m.f(this);
        g.d dVar = this.r;
        if (dVar != null) {
            synchronized (g.this) {
                dVar.a.h(dVar.b);
            }
            this.r = null;
        }
    }

    @GuardedBy("requestLock")
    public final Drawable g() {
        int i;
        if (this.x == null) {
            gk<?> gkVar = this.i;
            Drawable drawable = gkVar.o;
            this.x = drawable;
            if (drawable == null && (i = gkVar.p) > 0) {
                this.x = k(i);
            }
        }
        return this.x;
    }

    @GuardedBy("requestLock")
    public final Drawable h() {
        int i;
        if (this.w == null) {
            gk<?> gkVar = this.i;
            Drawable drawable = gkVar.g;
            this.w = drawable;
            if (drawable == null && (i = gkVar.h) > 0) {
                this.w = k(i);
            }
        }
        return this.w;
    }

    public final boolean i(zv2 zv2Var) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        gk<?> gkVar;
        vk2 vk2Var;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        gk<?> gkVar2;
        vk2 vk2Var2;
        int size2;
        if (!(zv2Var instanceof yb3)) {
            return false;
        }
        synchronized (this.b) {
            i = this.j;
            i2 = this.k;
            obj = this.g;
            cls = this.h;
            gkVar = this.i;
            vk2Var = this.l;
            List<nw2<R>> list = this.n;
            size = list != null ? list.size() : 0;
        }
        yb3 yb3Var = (yb3) zv2Var;
        synchronized (yb3Var.b) {
            i3 = yb3Var.j;
            i4 = yb3Var.k;
            obj2 = yb3Var.g;
            cls2 = yb3Var.h;
            gkVar2 = yb3Var.i;
            vk2Var2 = yb3Var.l;
            List<nw2<R>> list2 = yb3Var.n;
            size2 = list2 != null ? list2.size() : 0;
        }
        if (i == i3 && i2 == i4) {
            char[] cArr = ns3.a;
            if ((obj == null ? obj2 == null : obj instanceof q32 ? ((q32) obj).a() : obj.equals(obj2)) && cls.equals(cls2) && gkVar.equals(gkVar2) && vk2Var == vk2Var2 && size == size2) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.zv2
    public final boolean isRunning() {
        boolean z;
        synchronized (this.b) {
            int i = this.u;
            z = i == 2 || i == 3;
        }
        return z;
    }

    @GuardedBy("requestLock")
    public final boolean j() {
        gw2 gw2Var = this.d;
        return gw2Var == null || !gw2Var.getRoot().c();
    }

    @GuardedBy("requestLock")
    public final Drawable k(@DrawableRes int i) {
        Resources.Theme theme = this.i.z;
        if (theme == null) {
            theme = this.e.getTheme();
        }
        c cVar = this.f;
        return pn0.a(cVar, cVar, i, theme);
    }

    public final void l(GlideException glideException, int i) {
        this.a.a();
        synchronized (this.b) {
            glideException.getClass();
            int i2 = this.f.i;
            if (i2 <= i) {
                l2.c(this.g);
                if (i2 <= 4) {
                    glideException.h();
                }
            }
            this.r = null;
            this.u = 5;
            this.A = true;
            try {
                List<nw2<R>> list = this.n;
                if (list != null) {
                    for (nw2<R> nw2Var : list) {
                        j();
                        nw2Var.c(glideException);
                    }
                }
                nw2<R> nw2Var2 = this.c;
                if (nw2Var2 != null) {
                    j();
                    nw2Var2.c(glideException);
                }
                o();
                this.A = false;
                gw2 gw2Var = this.d;
                if (gw2Var != null) {
                    gw2Var.a(this);
                }
            } catch (Throwable th) {
                this.A = false;
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [yb3, yb3<R>, zv2] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2, types: [yb3] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final void m(xw2<?> xw2Var, gd0 gd0Var) throws Throwable {
        ?? r8;
        Throwable th;
        this.a.a();
        xw2<?> xw2Var2 = null;
        try {
            synchronized (this.b) {
                try {
                    this.r = null;
                    if (xw2Var == null) {
                        l(new GlideException("Expected to receive a Resource<R> with an object of " + this.h + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = xw2Var.get();
                    try {
                        if (obj == null || !this.h.isAssignableFrom(obj.getClass())) {
                            this.q = null;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Expected to receive an object of ");
                            sb.append(this.h);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(xw2Var);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            l(new GlideException(sb.toString()), 5);
                        } else {
                            gw2 gw2Var = this.d;
                            if (gw2Var == null || gw2Var.f(this)) {
                                n(xw2Var, obj, gd0Var);
                                return;
                            } else {
                                this.q = null;
                                this.u = 4;
                            }
                        }
                        this.t.f(xw2Var);
                    } catch (Throwable th2) {
                        th = th2;
                        xw2Var2 = xw2Var;
                        r8 = this;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (xw2Var2 != null) {
                                        r8.t.f(xw2Var2);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                r8 = r8;
                            }
                            th = th4;
                            r8 = r8;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    r8 = this;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            r8 = this;
        }
    }

    @GuardedBy("requestLock")
    public final void n(xw2<R> xw2Var, R r, gd0 gd0Var) {
        j();
        this.u = 4;
        this.q = xw2Var;
        if (this.f.i <= 3) {
            l2.c(gd0Var);
            l2.c(this.g);
            mv1.a(this.s);
        }
        this.A = true;
        try {
            List<nw2<R>> list = this.n;
            if (list != null) {
                Iterator<nw2<R>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().b(r);
                }
            }
            nw2<R> nw2Var = this.c;
            if (nw2Var != null) {
                nw2Var.b(r);
            }
            this.o.getClass();
            this.m.e(r);
            this.A = false;
            gw2 gw2Var = this.d;
            if (gw2Var != null) {
                gw2Var.b(this);
            }
        } catch (Throwable th) {
            this.A = false;
            throw th;
        }
    }

    @GuardedBy("requestLock")
    public final void o() {
        int i;
        gw2 gw2Var = this.d;
        if (gw2Var == null || gw2Var.e(this)) {
            Drawable drawableG = this.g == null ? g() : null;
            if (drawableG == null) {
                if (this.v == null) {
                    gk<?> gkVar = this.i;
                    Drawable drawable = gkVar.e;
                    this.v = drawable;
                    if (drawable == null && (i = gkVar.f) > 0) {
                        this.v = k(i);
                    }
                }
                drawableG = this.v;
            }
            if (drawableG == null) {
                drawableG = h();
            }
            this.m.g(drawableG);
        }
    }

    @Override // defpackage.zv2
    public final void pause() {
        synchronized (this.b) {
            if (isRunning()) {
                clear();
            }
        }
    }
}
