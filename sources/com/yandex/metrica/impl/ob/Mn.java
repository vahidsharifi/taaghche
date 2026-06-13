package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Mn {
    private final String a;

    @NonNull
    private final Lm b;

    public Mn(int i, @NonNull String str, @NonNull Lm lm) {
        this.a = str;
        this.b = lm;
    }

    public boolean a(@NonNull Jm jm, @NonNull String str, @Nullable String str2) {
        int iA = jm.a();
        if (str2 != null) {
            iA += str2.length();
        }
        if (jm.containsKey(str)) {
            String str3 = jm.get(str);
            if (str3 != null) {
                iA -= str3.length();
            }
        } else {
            iA += str.length();
        }
        return iA > 4500;
    }

    public void a(@NonNull String str) {
        if (this.b.c()) {
            this.b.c("The %s has reached the total size limit that equals %d symbols. Item with key %s will be ignored", this.a, 4500, str);
        }
    }
}
