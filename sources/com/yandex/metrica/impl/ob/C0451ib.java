package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.Pa;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0451ib {

    @NonNull
    private final T9 a;

    @NonNull
    private final T9 b;

    @NonNull
    private final C0300cb<Ee> c;

    @NonNull
    private final C0300cb<P3> d;

    public C0451ib(@NonNull Context context) {
        this(context, Pa.b.a(P3.class).a(context), Pa.b.a(Ee.class).a(context), new C0326db());
    }

    public void a(@NonNull Ti ti) {
        this.c.a((Ee) this.b.b(), ti.m());
        this.d.a((P3) this.a.b(), ti.m());
    }

    @VisibleForTesting
    public C0451ib(@NonNull Context context, @NonNull T9 t9, @NonNull T9 t92, @NonNull C0326db c0326db) {
        this.a = t9;
        this.b = t92;
        this.c = c0326db.c(context, Om.c());
        this.d = c0326db.b(context, Om.c());
    }
}
