package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.i;
import defpackage.fo1;
import defpackage.jk2;
import defpackage.t1;
import defpackage.u1;
import defpackage.xw2;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final boolean a;

    @VisibleForTesting
    public final Map<fo1, C0065a> b;
    public final ReferenceQueue<i<?>> c;
    public i.a d;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    @VisibleForTesting
    public static final class C0065a extends WeakReference<i<?>> {
        public final fo1 a;
        public final boolean b;

        @Nullable
        public xw2<?> c;

        public C0065a(@NonNull fo1 fo1Var, @NonNull i<?> iVar, @NonNull ReferenceQueue<? super i<?>> referenceQueue, boolean z) {
            xw2<?> xw2Var;
            super(iVar, referenceQueue);
            jk2.f(fo1Var);
            this.a = fo1Var;
            if (iVar.a && z) {
                xw2<?> xw2Var2 = iVar.c;
                jk2.f(xw2Var2);
                xw2Var = xw2Var2;
            } else {
                xw2Var = null;
            }
            this.c = xw2Var;
            this.b = iVar.a;
        }
    }

    public a() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new t1());
        this.b = new HashMap();
        this.c = new ReferenceQueue<>();
        this.a = false;
        executorServiceNewSingleThreadExecutor.execute(new u1(this));
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.HashMap, java.util.Map<fo1, com.bumptech.glide.load.engine.a$a>] */
    public final synchronized void a(fo1 fo1Var, i<?> iVar) {
        C0065a c0065a = (C0065a) this.b.put(fo1Var, new C0065a(fo1Var, iVar, this.c, this.a));
        if (c0065a != null) {
            c0065a.c = null;
            c0065a.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<fo1, com.bumptech.glide.load.engine.a$a>] */
    public final void b(@NonNull C0065a c0065a) {
        xw2<?> xw2Var;
        synchronized (this) {
            this.b.remove(c0065a.a);
            if (c0065a.b && (xw2Var = c0065a.c) != null) {
                this.d.a(c0065a.a, new i<>(xw2Var, true, false, c0065a.a, this.d));
            }
        }
    }
}
