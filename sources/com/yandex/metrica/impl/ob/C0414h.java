package com.yandex.metrica.impl.ob;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0414h {
    private static final long f = TimeUnit.SECONDS.toMillis(1);
    private final b a;
    private final Handler b = new Handler(Looper.getMainLooper());
    private final Thread c = new c();
    private final AtomicBoolean d = new AtomicBoolean();
    private final Runnable e = new a();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0414h.this.d.set(true);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h$b */
    public interface b {
        @WorkerThread
        void a();
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.h$c */
    public class c extends Thread {
        public c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z = false;
            int i = 0;
            while (!isInterrupted()) {
                if (!z) {
                    C0414h.this.d.set(false);
                    C0414h.this.b.post(C0414h.this.e);
                    i = 0;
                }
                try {
                    Thread.sleep(C0414h.f);
                    if (C0414h.this.d.get()) {
                        z = false;
                    } else {
                        i++;
                        if (i == 4 && !Debug.isDebuggerConnected()) {
                            C0414h.this.b();
                        }
                        z = true;
                    }
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }

    public C0414h(b bVar) {
        this.a = bVar;
    }

    @VisibleForTesting
    public void b() {
        this.a.a();
    }

    public void c() {
        try {
            this.c.setName("CR-WatchDog");
        } catch (SecurityException unused) {
        }
        this.c.start();
    }
}
