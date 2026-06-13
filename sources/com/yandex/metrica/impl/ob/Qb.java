package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.Pb;
import defpackage.ko2;

/* JADX INFO: loaded from: classes2.dex */
public final class Qb {
    private final Pb.b a = new Pb.b(false, 1);

    public final Pb a(C0831xi c0831xi) {
        Pb.b bVar = this.a;
        ko2.a aVar = ko2.a;
        P0 p0I = P0.i();
        defpackage.kb.e(p0I, "GlobalServiceLocator.getInstance()");
        Cn cnS = p0I.s();
        defpackage.kb.e(cnS, "GlobalServiceLocator.get…).serviceExecutorProvider");
        InterfaceExecutorC0786vn interfaceExecutorC0786vnH = cnS.h();
        defpackage.kb.e(interfaceExecutorC0786vnH, "GlobalServiceLocator.get…ortDataCollectingExecutor");
        Rb rb = new Rb(c0831xi);
        W0 w0A = Rh.a();
        defpackage.kb.e(w0A, "YandexMetricaSelfReportFacade.getReporter()");
        return new Pb(c0831xi, bVar, aVar, interfaceExecutorC0786vnH, new Ub(rb, new Tb(c0831xi, w0A)));
    }
}
