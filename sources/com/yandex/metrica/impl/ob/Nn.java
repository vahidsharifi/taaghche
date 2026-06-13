package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import defpackage.th3;

/* JADX INFO: loaded from: classes2.dex */
public class Nn {
    private final Qn a;
    private final Qn b;
    private final Jn c;

    @NonNull
    private final Lm d;
    private final String e;

    public Nn(int i, int i2, int i3, @NonNull String str, @NonNull Lm lm) {
        this(new Jn(i), new Qn(i2, th3.a(str, "map key"), lm), new Qn(i3, th3.a(str, "map value"), lm), str, lm);
    }

    public Jn a() {
        return this.c;
    }

    public Qn b() {
        return this.a;
    }

    public Qn c() {
        return this.b;
    }

    public void a(@NonNull String str) {
        if (this.d.c()) {
            this.d.c("The %s has reached the limit of %d items. Item with key %s will be ignored", this.e, Integer.valueOf(this.c.a()), str);
        }
    }

    @VisibleForTesting
    public Nn(@NonNull Jn jn, @NonNull Qn qn, @NonNull Qn qn2, @NonNull String str, @NonNull Lm lm) {
        this.c = jn;
        this.a = qn;
        this.b = qn2;
        this.e = str;
        this.d = lm;
    }
}
