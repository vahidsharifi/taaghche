package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.yf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0853yf {

    @NonNull
    private final xo<String> a;

    @NonNull
    private final InterfaceC0703sf b;

    @NonNull
    private final String c;

    public C0853yf(@NonNull String str, @NonNull xo<String> xoVar, @NonNull InterfaceC0703sf interfaceC0703sf) {
        this.c = str;
        this.a = xoVar;
        this.b = interfaceC0703sf;
    }

    @NonNull
    public String a() {
        return this.c;
    }

    @NonNull
    public xo<String> b() {
        return this.a;
    }

    @NonNull
    public InterfaceC0703sf c() {
        return this.b;
    }
}
