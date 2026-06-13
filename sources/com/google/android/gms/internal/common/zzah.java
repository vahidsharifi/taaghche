package com.google.android.gms.internal.common;

import defpackage.v1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzah {
    public static Object[] a(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                throw new NullPointerException(v1.b(20, "at index ", i2));
            }
        }
        return objArr;
    }
}
