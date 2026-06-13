package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0307ci {
    private final String a;

    @NonNull
    private final R2 b;

    @NonNull
    private final Rm c;

    @NonNull
    private final C0255ai d;

    public C0307ci(String str, @NonNull Zh zh) {
        this(str, new R2(), new Qm(), new C0255ai(zh));
    }

    public void a(@NonNull InterfaceC0482ji interfaceC0482ji, int i, @NonNull Hi hi) {
        this.d.a(hi.g);
        R2 r2 = this.b;
        long jA = this.d.a(i);
        long j = hi.g;
        StringBuilder sbA = p12.a("report ");
        sbA.append(this.a);
        if (r2.b(jA, j, sbA.toString())) {
            ((RunnableC0557mi) interfaceC0482ji).a(this.a, Integer.valueOf(i));
            this.d.a(i, this.c.b());
        }
    }

    @VisibleForTesting
    public C0307ci(@NonNull String str, @NonNull R2 r2, @NonNull Rm rm, @NonNull C0255ai c0255ai) {
        this.a = str;
        this.b = r2;
        this.c = rm;
        this.d = c0255ai;
    }
}
