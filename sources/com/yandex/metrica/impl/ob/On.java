package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class On {

    @NonNull
    private final Nn a;

    @NonNull
    private final Mn b;

    public On(@NonNull Lm lm, @NonNull String str) {
        this(new Nn(30, 50, 4000, str, lm), new Mn(4500, str, lm));
    }

    public synchronized boolean a(@NonNull Jm jm, @NonNull String str, @Nullable String str2) {
        if (jm.size() >= this.a.a().a() && (this.a.a().a() != jm.size() || !jm.containsKey(str))) {
            this.a.a(str);
        } else {
            if (!this.b.a(jm, str, str2)) {
                jm.put(str, str2);
                return true;
            }
            this.b.a(str);
        }
        return false;
    }

    public boolean b(@Nullable Jm jm, @NonNull String str, @Nullable String str2) {
        if (jm == null) {
            return false;
        }
        String strA = this.a.b().a(str);
        String strA2 = this.a.c().a(str2);
        if (!jm.containsKey(strA)) {
            if (strA2 != null) {
                return a(jm, strA, strA2);
            }
            return false;
        }
        String str3 = jm.get(strA);
        if (strA2 == null || !strA2.equals(str3)) {
            return a(jm, strA, strA2);
        }
        return false;
    }

    @VisibleForTesting
    public On(@NonNull Nn nn, @NonNull Mn mn) {
        this.a = nn;
        this.b = mn;
    }
}
