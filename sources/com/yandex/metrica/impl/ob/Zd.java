package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.webkit.ProxyConfig;

/* JADX INFO: loaded from: classes2.dex */
public class Zd extends Yd {
    public Zd(String str) {
        super(a(str));
    }

    private static String a(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        return ProxyConfig.MATCH_HTTP.equals(uri.getScheme()) ? uri.buildUpon().scheme("https").build().toString() : str;
    }
}
