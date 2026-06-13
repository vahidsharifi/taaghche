package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.C0305cg;
import defpackage.iy3;
import defpackage.my3;
import defpackage.py3;
import java.util.Currency;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class B3 {

    @NonNull
    private final my3 a;

    public B3(@NonNull my3 my3Var) {
        this.a = my3Var;
    }

    @NonNull
    public byte[] a() {
        String currencyCode;
        my3 my3Var = this.a;
        C0305cg c0305cg = new C0305cg();
        c0305cg.b = my3Var.c;
        c0305cg.h = my3Var.d;
        try {
            currencyCode = Currency.getInstance(my3Var.e).getCurrencyCode();
        } catch (Throwable unused) {
            currencyCode = "";
        }
        c0305cg.d = currencyCode.getBytes();
        c0305cg.e = my3Var.b.getBytes();
        C0305cg.a aVar = new C0305cg.a();
        aVar.b = my3Var.n.getBytes();
        aVar.c = my3Var.j.getBytes();
        c0305cg.g = aVar;
        c0305cg.i = true;
        c0305cg.j = 1;
        c0305cg.k = my3Var.a.ordinal() == 1 ? 2 : 1;
        C0305cg.c cVar = new C0305cg.c();
        cVar.b = my3Var.k.getBytes();
        cVar.c = TimeUnit.MILLISECONDS.toSeconds(my3Var.l);
        c0305cg.l = cVar;
        if (my3Var.a == py3.SUBS) {
            C0305cg.b bVar = new C0305cg.b();
            bVar.b = my3Var.m;
            iy3 iy3Var = my3Var.i;
            if (iy3Var != null) {
                bVar.c = a(iy3Var);
            }
            C0305cg.b.a aVar2 = new C0305cg.b.a();
            aVar2.b = my3Var.f;
            iy3 iy3Var2 = my3Var.g;
            if (iy3Var2 != null) {
                aVar2.c = a(iy3Var2);
            }
            aVar2.d = my3Var.h;
            bVar.d = aVar2;
            c0305cg.m = bVar;
        }
        return AbstractC0339e.a(c0305cg);
    }

    @NonNull
    private C0305cg.b.C0122b a(@NonNull iy3 iy3Var) {
        C0305cg.b.C0122b c0122b = new C0305cg.b.C0122b();
        c0122b.b = iy3Var.a;
        int iB = defpackage.t6.b(iy3Var.b);
        c0122b.c = iB != 1 ? iB != 2 ? iB != 3 ? iB != 4 ? 0 : 4 : 3 : 2 : 1;
        return c0122b;
    }
}
