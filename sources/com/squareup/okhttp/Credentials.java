package com.squareup.okhttp;

import com.google.android.exoplayer2.C;
import defpackage.kt;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class Credentials {
    private Credentials() {
    }

    public static String basic(String str, String str2) {
        try {
            return "Basic " + kt.y((str + ":" + str2).getBytes(C.ISO88591_NAME)).a();
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }
}
