package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0787w {
    public static final long c = TimeUnit.SECONDS.toMillis(10);
    private long a;

    @NonNull
    private final Qm b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w$a */
    public class a implements Runnable {
        public final /* synthetic */ c a;

        public a(C0787w c0787w, c cVar) {
            this.a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w$b */
    public static class b {
        private boolean a = false;

        @NonNull
        private final c b;

        @NonNull
        private final C0787w c;

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w$b$a */
        public class a implements c {
            public final /* synthetic */ Runnable a;

            public a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // com.yandex.metrica.impl.ob.C0787w.c
            public void a() {
                b.this.a = true;
                this.a.run();
            }
        }

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w$b$b, reason: collision with other inner class name */
        public class RunnableC0130b implements Runnable {
            public RunnableC0130b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.b.a();
            }
        }

        @VisibleForTesting
        public b(@NonNull Runnable runnable, @NonNull C0787w c0787w) {
            this.b = new a(runnable);
            this.c = c0787w;
        }

        public void a(long j, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn) {
            if (!this.a) {
                this.c.a(j, interfaceExecutorC0786vn, this.b);
            } else {
                ((C0761un) interfaceExecutorC0786vn).execute(new RunnableC0130b());
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w$c */
    public interface c {
        void a();
    }

    public C0787w() {
        this(new Qm());
    }

    public void a() {
        this.b.getClass();
        this.a = System.currentTimeMillis();
    }

    @VisibleForTesting
    public C0787w(@NonNull Qm qm) {
        this.b = qm;
    }

    public void a(long j, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull c cVar) {
        this.b.getClass();
        C0761un c0761un = (C0761un) interfaceExecutorC0786vn;
        c0761un.a(new a(this, cVar), Math.max(j - (System.currentTimeMillis() - this.a), 0L));
    }
}
