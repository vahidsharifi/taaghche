package com.yandex.metrica.impl.ob;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.IMetricaService;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0814x1 {
    public static final long j = TimeUnit.SECONDS.toMillis(10);
    private final Context a;
    private final InterfaceExecutorC0786vn b;
    private boolean c;
    private final List<c> d;
    private IMetricaService e;
    private final Object f;

    @NonNull
    private final L1 g;
    private final Runnable h;
    private final ServiceConnection i;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x1$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0814x1.a(C0814x1.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x1$b */
    public class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IMetricaService c0114a;
            synchronized (C0814x1.this) {
                C0814x1 c0814x1 = C0814x1.this;
                int i = IMetricaService.a.a;
                if (iBinder == null) {
                    c0114a = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.yandex.metrica.IMetricaService");
                    c0114a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMetricaService)) ? new IMetricaService.a.C0114a(iBinder) : (IMetricaService) iInterfaceQueryLocalInterface;
                }
                c0814x1.e = c0114a;
            }
            C0814x1.b(C0814x1.this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (C0814x1.this) {
                C0814x1.this.e = null;
            }
            C0814x1.c(C0814x1.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x1$c */
    public interface c {
        void onServiceConnected();

        void onServiceDisconnected();
    }

    public C0814x1(Context context, InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
        this(context, interfaceExecutorC0786vn, Y.g().i());
    }

    public static void c(C0814x1 c0814x1) {
        Iterator<c> it = c0814x1.d.iterator();
        while (it.hasNext()) {
            it.next().onServiceDisconnected();
        }
    }

    public synchronized void b() {
        if (this.e == null) {
            Intent intentB = H2.b(this.a);
            try {
                this.g.a(this.a);
                this.a.bindService(intentB, this.i, 1);
            } catch (Throwable unused) {
            }
        }
    }

    public synchronized IMetricaService d() {
        return this.e;
    }

    public synchronized boolean e() {
        return this.e != null;
    }

    public void f() {
        synchronized (this.f) {
            ((C0761un) this.b).a(this.h);
        }
    }

    public void g() {
        InterfaceExecutorC0786vn interfaceExecutorC0786vn = this.b;
        synchronized (this.f) {
            C0761un c0761un = (C0761un) interfaceExecutorC0786vn;
            c0761un.a(this.h);
            if (!this.c) {
                c0761un.a(this.h, j);
            }
        }
    }

    public static void a(C0814x1 c0814x1) {
        synchronized (c0814x1) {
            if (c0814x1.a != null && c0814x1.e()) {
                try {
                    c0814x1.e = null;
                    c0814x1.a.unbindService(c0814x1.i);
                } catch (Throwable unused) {
                }
            }
            c0814x1.e = null;
            Iterator<c> it = c0814x1.d.iterator();
            while (it.hasNext()) {
                it.next().onServiceDisconnected();
            }
        }
    }

    @VisibleForTesting
    public C0814x1(@NonNull Context context, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull L1 l1) {
        this.d = new CopyOnWriteArrayList();
        this.e = null;
        this.f = new Object();
        this.h = new a();
        this.i = new b();
        this.a = context.getApplicationContext();
        this.b = interfaceExecutorC0786vn;
        this.c = false;
        this.g = l1;
    }

    public void c() {
        synchronized (this.f) {
            this.c = true;
            f();
        }
    }

    public static void b(C0814x1 c0814x1) {
        Iterator<c> it = c0814x1.d.iterator();
        while (it.hasNext()) {
            it.next().onServiceConnected();
        }
    }

    public void a(c cVar) {
        this.d.add(cVar);
    }

    public void a() {
        synchronized (this.f) {
            this.c = false;
            g();
        }
    }
}
