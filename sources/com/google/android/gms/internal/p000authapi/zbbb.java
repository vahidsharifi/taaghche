package com.google.android.gms.internal.p000authapi;

import android.util.Base64;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public final class zbbb {
    public static final Random a = new Random();

    public static String zba() {
        byte[] bArr = new byte[16];
        a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
