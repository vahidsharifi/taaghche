package com.webengage.sdk.android.utils.htmlspanner.j;

import defpackage.o12;
import defpackage.v1;

/* JADX INFO: loaded from: classes2.dex */
public class c extends Exception {
    private final a a;

    public enum a {
        FOUND_SEMICOLON_WHEN_READING_PROPERTY_NAME,
        FOUND_END_BRACKET_BEFORE_SEMICOLON,
        FOUND_COLON_WHEN_READING_SELECTOR_NAME,
        FOUND_COLON_WHILE_READING_VALUE
    }

    public c(a aVar, String str) {
        super(o12.a(v1.e(str, " Line number "), com.webengage.sdk.android.utils.htmlspanner.j.a.a, "."));
        this.a = aVar;
    }
}
