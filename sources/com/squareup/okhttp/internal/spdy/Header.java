package com.squareup.okhttp.internal.spdy;

import defpackage.kt;

/* JADX INFO: loaded from: classes2.dex */
public final class Header {
    public final int hpackSize;
    public final kt name;
    public final kt value;
    public static final kt RESPONSE_STATUS = kt.i(":status");
    public static final kt TARGET_METHOD = kt.i(":method");
    public static final kt TARGET_PATH = kt.i(":path");
    public static final kt TARGET_SCHEME = kt.i(":scheme");
    public static final kt TARGET_AUTHORITY = kt.i(":authority");
    public static final kt TARGET_HOST = kt.i(":host");
    public static final kt VERSION = kt.i(":version");

    public Header(String str, String str2) {
        this(kt.i(str), kt.i(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return this.name.equals(header.name) && this.value.equals(header.value);
    }

    public int hashCode() {
        return this.value.hashCode() + ((this.name.hashCode() + 527) * 31);
    }

    public String toString() {
        return String.format("%s: %s", this.name.o0(), this.value.o0());
    }

    public Header(kt ktVar, String str) {
        this(ktVar, kt.i(str));
    }

    public Header(kt ktVar, kt ktVar2) {
        this.name = ktVar;
        this.value = ktVar2;
        this.hpackSize = ktVar2.V() + ktVar.V() + 32;
    }
}
