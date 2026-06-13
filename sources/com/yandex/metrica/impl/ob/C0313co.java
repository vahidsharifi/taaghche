package com.yandex.metrica.impl.ob;

import java.util.Comparator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.co, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0313co implements Comparator<Yj> {
    @Override // java.util.Comparator
    public int compare(Yj yj, Yj yj2) {
        Yj yj3 = yj;
        Yj yj4 = yj2;
        if (yj3 == yj4) {
            return 0;
        }
        if (!((yj4 == null) ^ (yj3 == null)) && yj3.q() == yj4.q() && yj3.c() == yj4.c() && (yj3.k() == null ? yj4.k() == null : yj3.k().equals(yj4.k())) && (yj3.l() == null ? yj4.l() == null : yj3.l().equals(yj4.l())) && (yj3.e() == null ? yj4.e() == null : yj3.e().equals(yj4.e())) && (yj3.b() == null ? yj4.b() == null : yj3.b().equals(yj4.b())) && (yj3.n() == null ? yj4.n() == null : yj3.n().equals(yj4.n())) && (yj3.m() == null ? yj4.m() == null : yj3.m().equals(yj4.m()))) {
            if (yj3.o() != null) {
                if (yj3.o().equals(yj4.o())) {
                    return 0;
                }
            } else if (yj4.o() == null) {
                return 0;
            }
        }
        return 10;
    }
}
