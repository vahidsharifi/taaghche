package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0379fe {
    public static final boolean a(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }
}
