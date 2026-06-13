package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.C0787w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class M0 {

    @NonNull
    private final List<d> a = new ArrayList();

    @Nullable
    private Ti b;

    public static class b {
        private boolean a = false;
        private long b;
        private long c;
        private long d;

        @NonNull
        private final c e;

        public b(@Nullable Ti ti, @NonNull c cVar, @NonNull String str) {
            this.e = cVar;
            this.c = ti == null ? 0L : ti.p();
            this.b = ti != null ? ti.B() : 0L;
            this.d = Long.MAX_VALUE;
        }

        public void a(long j, @NonNull TimeUnit timeUnit) {
            this.d = timeUnit.toMillis(j);
        }

        public boolean b() {
            if (this.a) {
                return true;
            }
            c cVar = this.e;
            long j = this.c;
            long j2 = this.b;
            long j3 = this.d;
            cVar.getClass();
            return j2 - j >= j3;
        }

        public void a() {
            this.a = true;
        }

        public void a(@NonNull Ti ti) {
            this.b = ti.B();
            this.c = ti.p();
        }
    }

    public static class c {
    }

    public static class d {

        @NonNull
        private b a;

        @NonNull
        private final C0787w.b b;

        @NonNull
        private final InterfaceExecutorC0786vn c;

        public void a(@NonNull Ti ti) {
            this.a.a(ti);
        }

        private d(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull C0787w.b bVar, @NonNull b bVar2) {
            this.b = bVar;
            this.a = bVar2;
            this.c = interfaceExecutorC0786vn;
        }

        public void a(long j) {
            this.a.a(j, TimeUnit.SECONDS);
        }

        public boolean a(int i) {
            if (!this.a.b()) {
                return false;
            }
            this.b.a(TimeUnit.SECONDS.toMillis(i), this.c);
            this.a.a();
            return true;
        }
    }

    public synchronized d a(@NonNull Runnable runnable, @NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull String str) {
        d dVar;
        C0787w.b bVar = new C0787w.b(runnable, P0.i().a());
        b bVar2 = new b(this.b, new c(), str);
        synchronized (this) {
            dVar = new d(interfaceExecutorC0786vn, bVar, bVar2);
            this.a.add(dVar);
        }
        return dVar;
        return dVar;
    }

    public void a(@NonNull Ti ti) {
        ArrayList arrayList;
        synchronized (this) {
            this.b = ti;
            arrayList = new ArrayList(this.a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d) it.next()).a(ti);
        }
    }
}
