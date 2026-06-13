package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.C0591o2;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.d7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0322d7 {

    @NonNull
    private final C0770v7 a;

    public C0322d7() {
        this(new C0770v7());
    }

    public C0591o2.f a(@NonNull C0621p7 c0621p7, @NonNull C0491k2 c0491k2) {
        String strB;
        C0571n7 c0571n7 = c0621p7.a;
        String str = "";
        if (c0571n7 != null && (strB = c0571n7.b()) != null) {
            str = strB;
        }
        byte[] bArrA = this.a.a(c0621p7);
        Lm lmB = Cm.b(c0491k2.b().a());
        List<Integer> list = J0.i;
        S s = new S(bArrA, str, EnumC0490k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF.b(), lmB);
        s.c(c0491k2.d());
        return new C0591o2.f(s, c0491k2).a(s.s()).a(true);
    }

    @VisibleForTesting
    public C0322d7(@NonNull C0770v7 c0770v7) {
        this.a = c0770v7;
    }
}
