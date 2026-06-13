package com.yandex.metrica.impl.ob;

import android.app.Activity;
import com.yandex.metrica.impl.ob.C0486jm;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.im, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC0461im implements Runnable {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ List b;
    public final /* synthetic */ Ll c;
    public final /* synthetic */ C0362em d;
    public final /* synthetic */ C0386fl e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ C0486jm g;

    public RunnableC0461im(C0486jm c0486jm, WeakReference weakReference, List list, Ll ll, C0362em c0362em, C0386fl c0386fl, boolean z) {
        this.g = c0486jm;
        this.a = weakReference;
        this.b = list;
        this.c = ll;
        this.d = c0362em;
        this.e = c0386fl;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        Jl jlA;
        Activity activity = (Activity) this.a.get();
        if (activity == null) {
            return;
        }
        C0486jm.a aVar = this.g.f;
        List list = this.b;
        List list2 = this.g.g;
        Ll ll = this.c;
        aVar.getClass();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (((InterfaceC0337dm) it2.next()).a(ll)) {
                    }
                }
                z = false;
            } else if (((InterfaceC0337dm) it.next()).a(ll)) {
                break;
            }
        }
        z = true;
        InterfaceC0535ll c0889zl = z ? new C0889zl() : new Tk();
        long jA = this.g.c.a();
        C0486jm.a(this.g, activity, jA);
        try {
            jlA = this.g.d.a(activity, this.d, this.e.c(), c0889zl, this.f);
        } catch (Throwable th) {
            C0486jm.a(this.g, this.b, th, this.d);
            jlA = null;
        }
        if (jlA != null) {
            C0486jm.a(this.g, this.b, jlA, c0889zl.a(), activity, this.c, this.e, jA);
        }
    }
}
