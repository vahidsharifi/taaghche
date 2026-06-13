package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.gpllibrary.a;
import com.yandex.metrica.impl.ob.C0580ng;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0649qa implements InterfaceC0425ha {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0580ng.k.a.b.C0128a b(@NonNull Kc kc) {
        C0580ng.k.a.b.C0128a c0128a = new C0580ng.k.a.b.C0128a();
        c0128a.b = kc.b;
        c0128a.c = kc.c;
        int iOrdinal = kc.a.ordinal();
        int i = 3;
        if (iOrdinal == 1) {
            i = 1;
        } else if (iOrdinal == 2) {
            i = 2;
        } else if (iOrdinal != 3) {
            i = 0;
        }
        c0128a.d = i;
        return c0128a;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    @NonNull
    public Kc a(@NonNull C0580ng.k.a.b.C0128a c0128a) {
        a.EnumC0116a enumC0116a;
        int i = c0128a.d;
        if (i == 1) {
            enumC0116a = a.EnumC0116a.PRIORITY_LOW_POWER;
        } else if (i == 2) {
            enumC0116a = a.EnumC0116a.PRIORITY_BALANCED_POWER_ACCURACY;
        } else if (i != 3) {
            enumC0116a = a.EnumC0116a.PRIORITY_NO_POWER;
        } else {
            enumC0116a = a.EnumC0116a.PRIORITY_HIGH_ACCURACY;
        }
        return new Kc(enumC0116a, c0128a.b, c0128a.c);
    }
}
