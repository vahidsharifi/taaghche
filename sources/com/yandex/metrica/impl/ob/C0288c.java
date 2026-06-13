package com.yandex.metrica.impl.ob;

import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0288c {
    public static final Object a = new Object();

    public static byte[] a(String str) {
        try {
            return str.getBytes(com.google.android.exoplayer2.C.ISO88591_NAME);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException("Java VM does not support a standard character set.", e);
        }
    }
}
