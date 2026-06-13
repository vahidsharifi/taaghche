package com.yandex.metrica.identifiers.impl;

import android.content.Intent;
import defpackage.kb;

/* JADX INFO: loaded from: classes2.dex */
public final class p {
    public static final Intent a;

    static {
        Intent intent = new Intent("com.yandex.android.advid.IDENTIFIER_SERVICE").setPackage("com.yandex.android.advid");
        kb.e(intent, "Intent(\"com.yandex.andro…om.yandex.android.advid\")");
        a = intent;
    }
}
