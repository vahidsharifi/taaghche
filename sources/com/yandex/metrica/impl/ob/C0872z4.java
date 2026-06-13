package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0872z4 {

    @NonNull
    private final J9 a;

    @NonNull
    private final Rm b;

    @NonNull
    private final R2 c;

    @Nullable
    private Xi d;
    private long e;

    public C0872z4(@NonNull Context context, @NonNull C0293c4 c0293c4) {
        this(new J9(Ta.a(context).b(c0293c4)), new Qm(), new R2());
    }

    public boolean a(@Nullable Boolean bool) {
        Xi xi;
        return Boolean.FALSE.equals(bool) && (xi = this.d) != null && this.c.a(this.e, xi.a, "should report diagnostic");
    }

    public void a() {
        long jA = this.b.a();
        this.e = jA;
        this.a.d(jA).d();
    }

    public C0872z4(@NonNull J9 j9, @NonNull Rm rm, @NonNull R2 r2) {
        this.a = j9;
        this.b = rm;
        this.c = r2;
        this.e = j9.k();
    }

    public void a(@Nullable Xi xi) {
        this.d = xi;
    }
}
