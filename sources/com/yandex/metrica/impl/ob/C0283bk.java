package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Yj;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.bk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0283bk {
    private boolean a(@Nullable Integer num) {
        return (num == null || num.intValue() == Integer.MAX_VALUE) ? false : true;
    }

    @NonNull
    public Yj a(@NonNull Yj yj) {
        Yj.a aVar = new Yj.a();
        aVar.a(yj.c());
        if (a(yj.p())) {
            aVar.l(yj.p());
        }
        if (a(yj.k())) {
            aVar.i(yj.k());
        }
        if (a(yj.l())) {
            aVar.j(yj.l());
        }
        if (a(yj.e())) {
            aVar.c(yj.e());
        }
        if (a(yj.b())) {
            aVar.b(yj.b());
        }
        if (!TextUtils.isEmpty(yj.n())) {
            aVar.b(yj.n());
        }
        if (!TextUtils.isEmpty(yj.m())) {
            aVar.a(yj.m());
        }
        aVar.a(yj.q());
        if (a(yj.o())) {
            aVar.k(yj.o());
        }
        aVar.a(yj.d());
        if (a(yj.h())) {
            aVar.f(yj.h());
        }
        if (a(yj.j())) {
            aVar.h(yj.j());
        }
        if (a(yj.a())) {
            aVar.a(yj.a());
        }
        if (a(yj.i())) {
            aVar.g(yj.i());
        }
        if (a(yj.f())) {
            aVar.d(yj.f());
        }
        if (a(yj.g())) {
            aVar.e(yj.g());
        }
        return new Yj(aVar);
    }
}
