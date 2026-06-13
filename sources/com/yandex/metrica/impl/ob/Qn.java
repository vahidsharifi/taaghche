package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Qn extends Fn<String> {
    public Qn(int i, @NonNull String str) {
        this(i, str, Lm.g());
    }

    public Qn(int i, @NonNull String str, @NonNull Lm lm) {
        super(i, str, lm);
    }

    @Override // com.yandex.metrica.impl.ob.Sn
    @Nullable
    public String a(@Nullable String str) {
        if (str == null || str.length() <= super.b()) {
            return str;
        }
        String strSubstring = str.substring(0, super.b());
        if (this.c.c()) {
            this.c.c("\"%s\" %s size exceeded limit of %d characters", super.a(), str, Integer.valueOf(super.b()));
        }
        return strSubstring;
    }
}
