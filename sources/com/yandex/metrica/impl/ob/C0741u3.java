package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0381fg;
import defpackage.py3;
import defpackage.wx3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0741u3 implements InterfaceC0425ha<wx3, C0381fg.a> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0381fg.a b(@NonNull wx3 wx3Var) {
        C0381fg.a aVar = new C0381fg.a();
        int iOrdinal = wx3Var.a.ordinal();
        int i = 1;
        if (iOrdinal == 0) {
            i = 2;
        } else if (iOrdinal == 1) {
            i = 3;
        }
        aVar.b = i;
        aVar.c = wx3Var.b;
        aVar.d = wx3Var.c;
        aVar.e = wx3Var.d;
        aVar.f = wx3Var.e;
        return aVar;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public wx3 a(@NonNull C0381fg.a aVar) {
        py3 py3Var;
        int i = aVar.b;
        if (i == 2) {
            py3Var = py3.INAPP;
        } else if (i != 3) {
            py3Var = py3.UNKNOWN;
        } else {
            py3Var = py3.SUBS;
        }
        return new wx3(py3Var, aVar.c, aVar.d, aVar.e, aVar.f);
    }
}
