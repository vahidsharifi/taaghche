package com.yandex.metrica.identifiers.impl;

import android.content.Intent;
import defpackage.kb;

/* JADX INFO: loaded from: classes2.dex */
public final class s {
    public static final Intent a;

    static {
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage("com.huawei.hwid");
        kb.e(intent, "Intent(\"com.uodis.opende…ackage(\"com.huawei.hwid\")");
        a = intent;
    }
}
