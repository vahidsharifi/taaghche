package com.google.android.gms.tagmanager;

import java.net.URLEncoder;

/* JADX INFO: loaded from: classes2.dex */
final class zzfy {
    public static String zza(String str) {
        return URLEncoder.encode(str, "UTF-8").replaceAll("\\+", "%20");
    }
}
