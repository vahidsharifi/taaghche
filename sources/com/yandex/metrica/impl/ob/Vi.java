package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0581nh;
import com.yandex.metrica.impl.ob.Ii;
import com.yandex.metrica.impl.ob.Ti;
import com.yandex.metrica.impl.ob.Ui;
import defpackage.w31;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Vi {

    @NonNull
    private final C0293c4 a;

    @NonNull
    private final Si b;

    @NonNull
    private final Ti.b c;

    @Nullable
    private volatile K2 d;

    @NonNull
    private Ji e;

    @NonNull
    private final Rm f;

    @NonNull
    private final Q g;

    @NonNull
    private final C0756ui h;

    @NonNull
    private final F3 i;

    public class a implements w31<Q> {
        public a() {
        }

        @Override // defpackage.w31
        public Q invoke() {
            return Vi.this.g;
        }
    }

    public Vi(@NonNull Context context, @NonNull String str, @NonNull C0581nh.b bVar, @NonNull Si si) {
        this(context, new Y3(str), bVar, si, new Ti.b(context), new C0835xm(context), new Qm(), P0.i().e(), new C0756ui(), F3.a());
    }

    @Nullable
    public synchronized K2 b() {
        if (!d()) {
            return null;
        }
        if (this.d == null) {
            this.d = new K2(this, this.e.b());
        }
        return this.d;
    }

    @NonNull
    public Ti c() {
        return this.e.d();
    }

    public synchronized boolean d() {
        boolean zB;
        Ti tiD = this.e.d();
        zB = Ri.b(tiD);
        if (!zB && !(!Ri.a(tiD))) {
            if (!this.h.a(this.e.b().D(), tiD, this.g)) {
                zB = true;
            }
        }
        return zB;
    }

    private void a(@NonNull C0835xm c0835xm, @NonNull Hj hj, @NonNull Ti ti) {
        Ti.a aVarA = ti.a();
        if (!Ri.a(ti.V())) {
            aVarA = aVarA.l(hj.a().a);
        }
        String strA = c0835xm.a();
        if (!Ri.a(ti.i())) {
            aVarA = aVarA.c(strA).e("");
        }
        if (!Ri.a(ti.j())) {
            aVarA = aVarA.d(strA);
        }
        Ti tiA = aVarA.a();
        b(tiA);
        a(tiA);
    }

    private Vi(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull C0581nh.b bVar, @NonNull Si si, @NonNull Ti.b bVar2, @NonNull C0835xm c0835xm, @NonNull Rm rm, @NonNull Q q, @NonNull C0756ui c0756ui, @NonNull F3 f3) {
        this(context, c0293c4, bVar, si, bVar2, bVar2.a(), c0835xm, rm, q, c0756ui, f3);
    }

    private Vi(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull C0581nh.b bVar, @NonNull Si si, @NonNull Ti.b bVar2, @NonNull Ti ti, @NonNull C0835xm c0835xm, @NonNull Rm rm, @NonNull Q q, @NonNull C0756ui c0756ui, @NonNull F3 f3) {
        this(context, c0293c4, si, bVar2, ti, c0835xm, new Ji(new C0581nh.c(context, c0293c4.b()), ti, bVar), rm, q, c0756ui, Ij.a(context).a(context, new Mj(bVar2)), f3);
    }

    private synchronized void b(@NonNull Ti ti) {
        this.e.a(ti);
        this.c.a(ti);
        P0.i().a(ti);
        this.i.a((H3) new K3(this.a.b(), ti));
    }

    @VisibleForTesting
    public Vi(@NonNull Context context, @NonNull C0293c4 c0293c4, @NonNull Si si, @NonNull Ti.b bVar, @NonNull Ti ti, @NonNull C0835xm c0835xm, @NonNull Ji ji, @NonNull Rm rm, @NonNull Q q, @NonNull C0756ui c0756ui, @NonNull Hj hj, @NonNull F3 f3) {
        this.a = c0293c4;
        this.b = si;
        this.c = bVar;
        this.e = ji;
        this.f = rm;
        this.g = q;
        this.h = c0756ui;
        this.i = f3;
        a(c0835xm, hj, ti);
    }

    @NonNull
    public C0293c4 a() {
        return this.a;
    }

    public void a(@NonNull Ki ki) {
        ArrayList arrayList;
        synchronized (this) {
            this.d = null;
        }
        Si si = this.b;
        String strB = this.a.b();
        Ti tiD = this.e.d();
        Ii.a aVar = (Ii.a) si;
        synchronized (Ii.this.b) {
            Collection collectionA = Ii.this.a.a(strB);
            if (collectionA == null) {
                arrayList = new ArrayList();
            } else {
                arrayList = new ArrayList(collectionA);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Oi) it.next()).a(ki, tiD);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(@androidx.annotation.NonNull com.yandex.metrica.impl.ob.C0862yj r6, @androidx.annotation.NonNull com.yandex.metrica.impl.ob.C0581nh r7, @androidx.annotation.Nullable java.util.Map<java.lang.String, java.util.List<java.lang.String>> r8) {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = com.yandex.metrica.impl.ob.U2.b(r8)     // Catch: java.lang.Throwable -> L5f
            r1 = 0
            if (r0 != 0) goto L33
            java.lang.String r0 = "Date"
            java.lang.Object r8 = r8.get(r0)     // Catch: java.lang.Throwable -> L5f
            java.util.List r8 = (java.util.List) r8     // Catch: java.lang.Throwable -> L5f
            boolean r0 = com.yandex.metrica.impl.ob.U2.b(r8)     // Catch: java.lang.Throwable -> L5f
            if (r0 != 0) goto L33
            r0 = 0
            java.lang.Object r8 = r8.get(r0)     // Catch: java.lang.Throwable -> L33
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L33
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat     // Catch: java.lang.Throwable -> L33
            java.lang.String r2 = "E, d MMM yyyy HH:mm:ss z"
            java.util.Locale r3 = java.util.Locale.US     // Catch: java.lang.Throwable -> L33
            r0.<init>(r2, r3)     // Catch: java.lang.Throwable -> L33
            java.util.Date r8 = r0.parse(r8)     // Catch: java.lang.Throwable -> L33
            long r2 = r8.getTime()     // Catch: java.lang.Throwable -> L33
            java.lang.Long r8 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L33
            goto L34
        L33:
            r8 = r1
        L34:
            r2 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L5f
            if (r8 != 0) goto L3d
            r8 = r0
        L3d:
            java.lang.Long r0 = r6.M()     // Catch: java.lang.Throwable -> L5f
            com.yandex.metrica.impl.ob.Om r2 = com.yandex.metrica.impl.ob.Om.c()     // Catch: java.lang.Throwable -> L5f
            long r3 = r8.longValue()     // Catch: java.lang.Throwable -> L5f
            r2.a(r3, r0)     // Catch: java.lang.Throwable -> L5f
            com.yandex.metrica.impl.ob.Ti r6 = r5.a(r6, r7, r8)     // Catch: java.lang.Throwable -> L5f
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L5f
            r5.d = r1     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5f
            r5.b(r6)     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5f
            r5.a(r6)
            return
        L5c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5f
            throw r6     // Catch: java.lang.Throwable -> L5f
        L5f:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5f
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.Vi.a(com.yandex.metrica.impl.ob.yj, com.yandex.metrica.impl.ob.nh, java.util.Map):void");
    }

    @NonNull
    @VisibleForTesting
    public Ti a(@NonNull C0862yj c0862yj, @NonNull C0581nh c0581nh, @Nullable Long l) {
        boolean zEquals;
        String strC = Bm.c(c0581nh.D());
        Map<String, String> mapB = c0581nh.C().b();
        String strN = c0862yj.n();
        String strO = this.e.d().o();
        if (!Bm.d(Bm.a(strN))) {
            strN = Bm.d(Bm.a(strO)) ? strO : null;
        }
        String strI = this.e.d().i();
        if (TextUtils.isEmpty(strI)) {
            strI = c0862yj.i();
        }
        Ti tiD = this.e.d();
        Ti.a aVarI = new Ti.a(new Ui.b(c0862yj.e())).c(strI).e(c0862yj.h()).c(this.f.b()).d(tiD.j()).l(tiD.V()).g(c0862yj.o()).c(c0862yj.F()).b(c0581nh.K()).i(c0862yj.x()).e(c0862yj.r()).j(c0862yj.w()).k(c0862yj.C()).a(c0862yj.d()).a(c0862yj.j()).g(c0862yj.t()).a(c0862yj.g()).f(strN).i(strC);
        this.h.getClass();
        Map<String, String> mapA = Bm.a(strN);
        if (U2.b(mapB)) {
            zEquals = U2.b(mapA);
        } else {
            zEquals = mapA.equals(mapB);
        }
        Ti.a aVarA = aVarI.c(zEquals).h(Bm.c(mapB)).a(c0862yj.D()).d(c0862yj.q()).a(c0862yj.N()).j(c0862yj.y()).b(c0862yj.f()).a(c0862yj.v()).h(c0862yj.u()).a(c0862yj.B()).a(c0862yj.G()).a(true);
        Long lValueOf = Long.valueOf((System.currentTimeMillis() / 1000) * 1000);
        if (l != null) {
            lValueOf = l;
        }
        return aVarA.b(lValueOf.longValue()).a(this.e.b().a(l.longValue())).b(false).a(c0862yj.p()).a(c0862yj.A()).a(c0862yj.K()).b(c0862yj.J()).c(c0862yj.L()).a(c0862yj.I()).a(c0862yj.H()).a(c0862yj.c()).a(c0862yj.k()).f(c0862yj.s()).a(c0862yj.b()).a(c0862yj.a()).a(c0862yj.l()).a(c0862yj.m()).a(c0862yj.E()).a();
    }

    private void a(@NonNull Ti ti) {
        ArrayList arrayList;
        Si si = this.b;
        String strB = this.a.b();
        Ii.a aVar = (Ii.a) si;
        synchronized (Ii.this.b) {
            Ii.this.c = ti;
            Collection collectionA = Ii.this.a.a(strB);
            if (collectionA == null) {
                arrayList = new ArrayList();
            } else {
                arrayList = new ArrayList(collectionA);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Oi) it.next()).a(ti);
        }
    }

    public synchronized boolean a(@Nullable List<String> list, @NonNull Map<String, String> map) {
        return !Ri.a(this.e.d(), list, map, new a());
    }

    public synchronized void a(@NonNull C0581nh.b bVar) {
        this.e.a(bVar);
        C0581nh c0581nhB = this.e.b();
        if (c0581nhB.L()) {
            boolean z = false;
            List<String> listH = c0581nhB.H();
            boolean z2 = true;
            Ti.a aVarB = null;
            if (U2.b(listH) && !U2.b(c0581nhB.K())) {
                aVarB = this.e.d().a().b((List<String>) null);
                z = true;
            }
            if (U2.b(listH) || U2.a(listH, c0581nhB.K())) {
                z2 = z;
            } else {
                aVarB = this.e.d().a().b(listH);
            }
            if (z2) {
                Ti tiA = aVarB.a();
                b(tiA);
                a(tiA);
            }
        }
    }
}
