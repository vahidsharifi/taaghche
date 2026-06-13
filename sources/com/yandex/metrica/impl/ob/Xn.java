package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Xn extends Un {
    public Xn(int i) {
        super(i);
    }

    @Override // com.yandex.metrica.impl.ob.Un
    @NonNull
    public Tn<String, In> a(@Nullable String str) {
        int length = 0;
        if (str != null && str.length() > a()) {
            String strSubstring = str.substring(0, a());
            int length2 = O2.c(str).length;
            int length3 = O2.c(strSubstring).length;
            length = str.getBytes().length - strSubstring.getBytes().length;
            str = strSubstring;
        }
        return new Tn<>(str, new Hn(length));
    }
}
