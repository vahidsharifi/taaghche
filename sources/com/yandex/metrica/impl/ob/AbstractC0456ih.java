package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0407gh;
import com.yandex.metrica.impl.ob.C0407gh.d;
import com.yandex.metrica.impl.ob.C0615p1;
import com.yandex.metrica.impl.ob.InterfaceC0382fh;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ih, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0456ih<T extends C0407gh, IA, A extends InterfaceC0382fh<IA, A>, L extends C0407gh.d<T, C0407gh.c<A>>> implements C0615p1.a {

    @Nullable
    private T a;

    @NonNull
    private L b;

    @NonNull
    private C0407gh.c<A> c;

    public AbstractC0456ih(@NonNull L l, @NonNull Ti ti, @NonNull A a) {
        this.b = l;
        C0615p1.a(P0.i().f()).a(this);
        a((C0407gh.c) new C0407gh.c<>(ti, a));
    }

    @Override // com.yandex.metrica.impl.ob.C0615p1.a
    public void a() {
        synchronized (this) {
            this.a = null;
        }
    }

    @NonNull
    public synchronized T b() {
        if (this.a == null) {
            this.a = (T) this.b.a(this.c);
        }
        return this.a;
    }

    @NonNull
    @VisibleForTesting(otherwise = 4)
    public synchronized A c() {
        return this.c.b;
    }

    @NonNull
    public synchronized Ti d() {
        return this.c.a;
    }

    public synchronized void e() {
        this.a = null;
    }

    public synchronized void a(@NonNull C0407gh.c<A> cVar) {
        this.c = cVar;
    }

    public synchronized void a(@NonNull IA ia) {
        if (!this.c.b.b(ia)) {
            synchronized (this) {
                C0407gh.c<A> cVar = this.c;
                C0407gh.c<A> cVar2 = new C0407gh.c<>(cVar.a, cVar.b.a(ia));
                synchronized (this) {
                    this.c = cVar2;
                }
            }
            synchronized (this) {
                this.a = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void a(@androidx.annotation.NonNull com.yandex.metrica.impl.ob.Ti r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            com.yandex.metrica.impl.ob.gh$c r0 = new com.yandex.metrica.impl.ob.gh$c     // Catch: java.lang.Throwable -> L22
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L22
            com.yandex.metrica.impl.ob.gh$c<A extends com.yandex.metrica.impl.ob.fh<IA, A>> r1 = r2.c     // Catch: java.lang.Throwable -> L1f
            A r1 = r1.b     // Catch: java.lang.Throwable -> L1f
            com.yandex.metrica.impl.ob.fh r1 = (com.yandex.metrica.impl.ob.InterfaceC0382fh) r1     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            r0.<init>(r3, r1)     // Catch: java.lang.Throwable -> L22
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L22
            r2.c = r0     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L22
            r3 = 0
            r2.a = r3     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r2)
            return
        L19:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            throw r3     // Catch: java.lang.Throwable -> L22
        L1c:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            throw r3     // Catch: java.lang.Throwable -> L22
        L1f:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L22
            throw r3     // Catch: java.lang.Throwable -> L22
        L22:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.AbstractC0456ih.a(com.yandex.metrica.impl.ob.Ti):void");
    }
}
