package com.jakewharton.retrofit2.adapter.rxjava2;

import defpackage.nx2;
import defpackage.ox2;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public final class HttpException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public HttpException(ox2<?> ox2Var) {
        if (ox2Var == null) {
            throw new NullPointerException("response == null");
        }
        StringBuilder sbA = p12.a("HTTP ");
        sbA.append(ox2Var.a.c);
        sbA.append(" ");
        sbA.append(ox2Var.a.d);
        super(sbA.toString());
        nx2 nx2Var = ox2Var.a;
        int i = nx2Var.c;
        String str = nx2Var.d;
    }
}
