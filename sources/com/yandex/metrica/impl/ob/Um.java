package com.yandex.metrica.impl.ob;

import defpackage.bg3;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class Um {
    public final String a() {
        String string = UUID.randomUUID().toString();
        defpackage.kb.e(string, "UUID.randomUUID().toString()");
        String strW = bg3.w(string, "-", "");
        Locale locale = Locale.US;
        defpackage.kb.e(locale, "Locale.US");
        String lowerCase = strW.toLowerCase(locale);
        defpackage.kb.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }
}
