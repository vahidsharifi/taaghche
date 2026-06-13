package com.yandex.metrica.impl.ob;

import android.content.Context;
import defpackage.by3;
import defpackage.ey3;
import defpackage.fy3;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0816x3 {
    public final r a(Context context, Executor executor, Executor executor2, by3 by3Var, InterfaceC0737u interfaceC0737u, InterfaceC0712t interfaceC0712t) {
        int iOrdinal = by3Var.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? new A3() : new ey3(context, executor, executor2, interfaceC0737u, interfaceC0712t, new C0538m(interfaceC0737u), new C0588o(null, 1)) : new fy3(context, executor, executor2, new C0463j(interfaceC0737u), new C0488k(), interfaceC0712t);
    }
}
