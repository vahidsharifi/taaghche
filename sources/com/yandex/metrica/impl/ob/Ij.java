package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class Ij {

    @Nullable
    private static volatile Ij b;

    @NonNull
    private final C0338dn a;

    @VisibleForTesting
    public Ij(@NonNull C0338dn c0338dn) {
        this.a = c0338dn;
    }

    @NonNull
    public static Ij a(@NonNull Context context) {
        if (b == null) {
            synchronized (Ij.class) {
                if (b == null) {
                    b = new Ij(new C0338dn(context, "uuid.dat"));
                }
            }
        }
        return b;
    }

    public Hj b(@NonNull Context context, @NonNull Fj fj) {
        return new Hj(fj, new Ej(), this.a, new Jj(context, new L0(), new Um()));
    }

    public Hj a(@NonNull Context context, @NonNull Fj fj) {
        return new Hj(fj, new Kj(context, new L0()), this.a, new Jj(context, new L0(), new Um()));
    }
}
