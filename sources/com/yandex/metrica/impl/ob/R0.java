package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class R0 {

    @NonNull
    private final InterfaceExecutorC0786vn a;

    @NonNull
    private final T0 b;

    @NonNull
    private final d c;

    @NonNull
    private final Runnable d = new a();

    @NonNull
    private final Runnable e = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            R0.this.b.a();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((P2) R0.this.c).b()) {
                R0.this.d.run();
            }
        }
    }

    public static class c {
        @NonNull
        public R0 a(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull T0 t0, @NonNull d dVar) {
            return new R0(interfaceExecutorC0786vn, t0, dVar);
        }
    }

    public interface d {
    }

    public R0(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull T0 t0, @NonNull d dVar) {
        this.a = interfaceExecutorC0786vn;
        this.b = t0;
        this.c = dVar;
    }

    public void a() {
        ((C0761un) this.a).a(this.d);
        ((C0761un) this.a).a(this.d, 90L, TimeUnit.SECONDS);
    }

    public void b() {
        ((C0761un) this.a).execute(this.e);
    }

    public void c() {
        ((C0761un) this.a).a(this.d);
        ((C0761un) this.a).a(this.e);
    }
}
