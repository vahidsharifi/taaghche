package com.yandex.metrica.impl.ob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Ti;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0403gd {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile C0403gd n;
    public static final long o = TimeUnit.MINUTES.toMillis(1);
    private static final Object p = new Object();
    public static final /* synthetic */ int q = 0;

    @Nullable
    private Xc c;

    @NonNull
    private Ti d;

    @Nullable
    private C0826xd e;

    @NonNull
    private c f;
    private Runnable g;

    @NonNull
    private final Cc h;

    @NonNull
    private final C8 i;

    @NonNull
    private final B8 j;

    @NonNull
    private final C0603oe k;
    private boolean b = false;
    private boolean l = false;
    private final Object m = new Object();

    @NonNull
    private final WeakHashMap<Object, Object> a = new WeakHashMap<>();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gd$a */
    public class a implements Runnable {
        public final /* synthetic */ Ti a;

        public a(Ti ti) {
            this.a = ti;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C0403gd.this.e != null) {
                C0403gd.this.e.a(this.a);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gd$b */
    public class b implements Runnable {
        public final /* synthetic */ Xc a;

        public b(Xc xc) {
            this.a = xc;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C0403gd.this.e != null) {
                C0403gd.this.e.a(this.a);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gd$c */
    public static class c {
    }

    @VisibleForTesting
    public C0403gd(@NonNull Context context, @NonNull C0428hd c0428hd, @NonNull c cVar, @NonNull Ti ti) {
        this.h = new Cc(context, c0428hd.a(), c0428hd.d());
        this.i = c0428hd.c();
        this.j = c0428hd.b();
        this.k = c0428hd.e();
        this.f = cVar;
        this.d = ti;
    }

    public void b(@Nullable Object obj) {
        synchronized (this.m) {
            this.a.remove(obj);
            b();
        }
    }

    public static C0403gd a(Context context) {
        if (n == null) {
            synchronized (p) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    n = new C0403gd(applicationContext, new C0428hd(applicationContext), new c(), new Ti.b(applicationContext).a());
                }
            }
        }
        return n;
    }

    private void b() {
        if (this.l) {
            if (!this.b || this.a.isEmpty()) {
                this.h.b.execute(new RunnableC0328dd(this));
                Runnable runnable = this.g;
                if (runnable != null) {
                    this.h.b.a(runnable);
                }
                this.l = false;
                return;
            }
            return;
        }
        if (!this.b || this.a.isEmpty()) {
            return;
        }
        if (this.e == null) {
            c cVar = this.f;
            C0851yd c0851yd = new C0851yd(this.h, this.i, this.j, this.d, this.c);
            cVar.getClass();
            this.e = new C0826xd(c0851yd);
        }
        this.h.b.execute(new RunnableC0353ed(this));
        if (this.g == null) {
            RunnableC0378fd runnableC0378fd = new RunnableC0378fd(this);
            this.g = runnableC0378fd;
            this.h.b.a(runnableC0378fd, o);
        }
        this.h.b.execute(new RunnableC0302cd(this));
        this.l = true;
    }

    public void a(@Nullable Object obj) {
        synchronized (this.m) {
            this.a.put(obj, null);
            b();
        }
    }

    @Nullable
    public Location a() {
        C0826xd c0826xd = this.e;
        if (c0826xd == null) {
            return null;
        }
        return c0826xd.b();
    }

    @AnyThread
    public void a(boolean z) {
        synchronized (this.m) {
            if (this.b != z) {
                this.b = z;
                this.k.a(z);
                this.h.c.a(this.k.a());
                b();
            }
        }
    }

    public static void b(C0403gd c0403gd) {
        c0403gd.h.b.a(c0403gd.g, o);
    }

    @AnyThread
    public void a(@NonNull Ti ti, @Nullable Xc xc) {
        synchronized (this.m) {
            this.d = ti;
            this.k.a(ti);
            this.h.c.a(this.k.a());
            this.h.b.execute(new a(ti));
            if (!U2.a(this.c, xc)) {
                a(xc);
            }
        }
    }

    @AnyThread
    public void a(@Nullable Xc xc) {
        synchronized (this.m) {
            this.c = xc;
        }
        this.h.b.execute(new b(xc));
    }
}
