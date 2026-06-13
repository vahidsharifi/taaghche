package com.yandex.metrica.impl.ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0386fl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0486jm {

    @Nullable
    private Runnable a;

    @NonNull
    private final InterfaceExecutorC0786vn b;

    @NonNull
    private final Pk c;

    @NonNull
    private final Kl d;

    @NonNull
    private final C0336dl e;

    @NonNull
    private final a f;

    @NonNull
    private final List<InterfaceC0387fm> g;

    @NonNull
    private final List<Al> h;

    @NonNull
    private final C0386fl.a i;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jm$a */
    @VisibleForTesting
    public static class a {
    }

    public C0486jm(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull Pk pk, @NonNull C0336dl c0336dl) {
        this(interfaceExecutorC0786vn, pk, c0336dl, new Kl(), new a(), Collections.emptyList(), new C0386fl.a());
    }

    public static void a(C0486jm c0486jm, List list, Throwable th, C0362em c0362em) {
        c0486jm.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC0337dm) it.next()).a(th, c0362em);
        }
        Iterator<InterfaceC0387fm> it2 = c0486jm.g.iterator();
        while (it2.hasNext()) {
            it2.next().a(th, c0362em);
        }
    }

    @VisibleForTesting
    public C0486jm(@NonNull InterfaceExecutorC0786vn interfaceExecutorC0786vn, @NonNull Pk pk, @NonNull C0336dl c0336dl, @NonNull Kl kl, @NonNull a aVar, @NonNull List<Al> list, @NonNull C0386fl.a aVar2) {
        this.g = new ArrayList();
        this.b = interfaceExecutorC0786vn;
        this.c = pk;
        this.e = c0336dl;
        this.d = kl;
        this.f = aVar;
        this.h = list;
        this.i = aVar2;
    }

    public static void a(C0486jm c0486jm, List list, Jl jl, List list2, Activity activity, Ll ll, C0386fl c0386fl, long j) {
        c0486jm.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC0337dm) it.next()).a(j, activity, jl, list2, ll, c0386fl);
        }
        Iterator<InterfaceC0387fm> it2 = c0486jm.g.iterator();
        while (it2.hasNext()) {
            it2.next().a(j, activity, jl, list2, ll, c0386fl);
        }
    }

    public void a(@NonNull InterfaceC0387fm... interfaceC0387fmArr) {
        this.g.addAll(Arrays.asList(interfaceC0387fmArr));
    }

    public static void a(C0486jm c0486jm, Activity activity, long j) {
        Iterator<InterfaceC0387fm> it = c0486jm.g.iterator();
        while (it.hasNext()) {
            it.next().a(activity, j);
        }
    }

    public void a(@NonNull Activity activity, long j, @NonNull Ll ll, @NonNull C0362em c0362em, @NonNull List<InterfaceC0337dm> list) {
        boolean z;
        Iterator<Al> it = this.h.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (it.next().a(activity, c0362em)) {
                z = true;
                break;
            }
        }
        WeakReference weakReference = new WeakReference(activity);
        C0386fl.a aVar = this.i;
        C0336dl c0336dl = this.e;
        aVar.getClass();
        RunnableC0461im runnableC0461im = new RunnableC0461im(this, weakReference, list, ll, c0362em, new C0386fl(c0336dl, ll), z);
        Runnable runnable = this.a;
        if (runnable != null) {
            ((C0761un) this.b).a(runnable);
        }
        this.a = runnableC0461im;
        Iterator<InterfaceC0387fm> it2 = this.g.iterator();
        while (it2.hasNext()) {
            it2.next().a(activity, z);
        }
        ((C0761un) this.b).a(runnableC0461im, j);
    }
}
