package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class Gl implements Uk {
    private final int a;

    public Gl(int i) {
        this.a = i;
    }

    @Override // com.yandex.metrica.impl.ob.Uk
    public void a(@NonNull Hl hl) {
        if (hl.h.length() > this.a) {
            int length = hl.h.length();
            int i = this.a;
            int i2 = length - i;
            String strSubstring = hl.h.substring(0, i);
            hl.h = strSubstring;
            hl.j = Integer.valueOf(strSubstring.length() + i2);
        }
    }
}
