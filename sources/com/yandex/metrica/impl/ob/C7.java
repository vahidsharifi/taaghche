package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class C7 implements InterfaceC0425ha<C0521l7, Rf> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public C0521l7 a(@NonNull Rf rf) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Rf b(@NonNull C0521l7 c0521l7) {
        Rf rf = new Rf();
        String strA = c0521l7.a();
        String str = rf.b;
        if (strA == null) {
            strA = str;
        }
        rf.b = strA;
        String strC = c0521l7.c();
        String str2 = rf.c;
        if (strC == null) {
            strC = str2;
        }
        rf.c = strC;
        Integer numD = c0521l7.d();
        Integer numValueOf = Integer.valueOf(rf.d);
        if (numD == null) {
            numD = numValueOf;
        }
        rf.d = numD.intValue();
        Integer numB = c0521l7.b();
        Integer numValueOf2 = Integer.valueOf(rf.g);
        if (numB == null) {
            numB = numValueOf2;
        }
        rf.g = numB.intValue();
        String strE = c0521l7.e();
        String str3 = rf.e;
        if (strE == null) {
            strE = str3;
        }
        rf.e = strE;
        Boolean boolF = c0521l7.f();
        Boolean boolValueOf = Boolean.valueOf(rf.f);
        if (boolF == null) {
            boolF = boolValueOf;
        }
        rf.f = boolF.booleanValue();
        return rf;
    }
}
