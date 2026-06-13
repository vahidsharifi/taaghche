package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class Xg {
    private final Set<Yg> a;

    @Nullable
    private Ig b;
    private boolean c;

    @NonNull
    private final I8 d;

    @NonNull
    private final Context e;

    public interface a {
        void a(@Nullable Ig ig);
    }

    @WorkerThread
    public Xg(@NonNull Context context) {
        this(context, P0.i().y().a());
    }

    public synchronized void a(@Nullable Ig ig) {
        this.b = ig;
        this.c = true;
        this.d.a(ig);
        this.d.a(true);
        Ig ig2 = this.b;
        synchronized (this) {
            Iterator<Yg> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().a(ig2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b() {
        if (this.c) {
            return;
        }
        Context context = this.e;
        P0 p0I = P0.i();
        defpackage.kb.e(p0I, "GlobalServiceLocator.getInstance()");
        Cn cnS = p0I.s();
        defpackage.kb.e(cnS, "GlobalServiceLocator.get…).serviceExecutorProvider");
        new Rg(this, new C0280bh(context, cnS.b()), new Lg(context), new C0306ch(context, null, 0 == true ? 1 : 0, 6)).b();
    }

    @VisibleForTesting
    public Xg(@NonNull Context context, @NonNull I8 i8) {
        this.a = new HashSet();
        this.e = context;
        this.d = i8;
        this.b = i8.g();
        this.c = i8.h();
    }

    @Nullable
    public Ig a() {
        return this.b;
    }

    public synchronized void a(@NonNull Yg yg) {
        this.a.add(yg);
        if (this.c) {
            yg.a(this.b);
        }
    }
}
