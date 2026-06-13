package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.al, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0258al {
    public final int a;

    @NonNull
    public final String b;
    private final int c = a();

    public C0258al(int i, @NonNull String str) {
        this.a = i;
        this.b = str;
    }

    private int a() {
        return this.b.length() + (this.a * 31);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0258al.class != obj.getClass()) {
            return false;
        }
        C0258al c0258al = (C0258al) obj;
        if (this.a != c0258al.a) {
            return false;
        }
        return this.b.equals(c0258al.b);
    }

    public int hashCode() {
        return this.c;
    }
}
