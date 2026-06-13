package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.E;
import com.yandex.metrica.impl.ob.M;
import com.yandex.metrica.impl.ob.Ti;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0276bd implements M.c, E.b {

    @NonNull
    private List<Zc> a;

    @NonNull
    private final M b;

    @NonNull
    private final C0403gd c;

    @NonNull
    private final E d;

    @Nullable
    private volatile Xc e;

    @NonNull
    private final Set<Yc> f;
    private final Object g;

    public C0276bd(@NonNull Context context) {
        this(P0.i().d(), C0403gd.a(context), new Ti.b(context), P0.i().c());
    }

    @AnyThread
    private void d() {
        Xc xcA = a();
        if (U2.a(this.e, xcA)) {
            return;
        }
        this.c.a(xcA);
        this.e = xcA;
        Xc xc = this.e;
        Iterator<Yc> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().a(xc);
        }
    }

    @AnyThread
    public synchronized void a(@NonNull Yc yc) {
        this.f.add(yc);
    }

    public void b() {
        synchronized (this.g) {
            this.b.a(this);
            this.d.a(this);
        }
    }

    public synchronized void c() {
        d();
    }

    @AnyThread
    public synchronized void a(@NonNull Ti ti) {
        this.a = ti.x();
        this.e = a();
        this.c.a(ti, this.e);
        Xc xc = this.e;
        Iterator<Yc> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().a(xc);
        }
    }

    @VisibleForTesting
    public C0276bd(@NonNull M m, @NonNull C0403gd c0403gd, @NonNull Ti.b bVar, @NonNull E e) {
        this.f = new HashSet();
        this.g = new Object();
        this.b = m;
        this.c = c0403gd;
        this.d = e;
        this.a = bVar.a().x();
    }

    @Override // com.yandex.metrica.impl.ob.E.b
    public synchronized void a(@NonNull E.a aVar) {
        d();
    }

    @Override // com.yandex.metrica.impl.ob.M.c
    public synchronized void a(@NonNull M.b.a aVar) {
        d();
    }

    @Nullable
    private Xc a() {
        E.a aVarC = this.d.c();
        M.b.a aVarB = this.b.b();
        for (Zc zc : this.a) {
            if (zc.b.a.contains(aVarB) && zc.b.b.contains(aVarC)) {
                return zc.a;
            }
        }
        return null;
    }
}
