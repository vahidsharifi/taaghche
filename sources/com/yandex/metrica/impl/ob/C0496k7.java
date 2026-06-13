package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.impl.ob.AbstractC0397g7;
import defpackage.uy3;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.k7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0496k7 extends AbstractC0397g7 {

    @NonNull
    private S2 d;

    public C0496k7(@NonNull Context context, @NonNull S2 s2, @NonNull AbstractC0397g7.a aVar, @Nullable uy3 uy3Var) {
        this(s2, aVar, uy3Var, new K0(context));
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0397g7
    public void a(@NonNull C0621p7 c0621p7) {
        this.d.a().a(c0621p7);
    }

    @VisibleForTesting
    public C0496k7(@NonNull S2 s2, @NonNull AbstractC0397g7.a aVar, @Nullable uy3 uy3Var, @NonNull K0 k0) {
        super(aVar, uy3Var, k0);
        this.d = s2;
    }
}
