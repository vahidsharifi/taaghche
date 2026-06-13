package com.yandex.metrica.identifiers.impl;

import android.content.Context;
import defpackage.jz3;
import defpackage.kb;
import defpackage.lz3;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements i {
    public final e a = new e(s.a, jz3.a, "huawei");

    @Override // com.yandex.metrica.identifiers.impl.i
    public final g a(Context context) {
        g gVar;
        g gVar2;
        e eVar;
        l lVar = l.c;
        kb.f(context, "context");
        try {
            try {
                try {
                    lz3 lz3Var = (lz3) this.a.a(context);
                    gVar2 = new g(l.b, new f("huawei", lz3Var.a(), Boolean.valueOf(lz3Var.c())), null, 4);
                    eVar = this.a;
                } catch (Throwable unused) {
                }
            } catch (j e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown exception during binding huawei services";
                }
                gVar = new g(lVar, null, message);
                gVar2 = gVar;
                eVar = this.a;
            } catch (Throwable th) {
                String str = "exception while fetching hoaid: " + th.getMessage();
                kb.f(str, "errorMessage");
                gVar = new g(lVar, null, str);
                gVar2 = gVar;
                eVar = this.a;
            }
            eVar.b(context);
            return gVar2;
        } catch (Throwable th2) {
            try {
                this.a.b(context);
            } catch (Throwable unused2) {
            }
            throw th2;
        }
    }
}
