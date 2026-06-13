package com.google.firebase.crashlytics.internal.network;

import defpackage.g22;
import defpackage.js;
import defpackage.nx2;
import defpackage.ps3;
import defpackage.qx2;
import defpackage.z81;

/* JADX INFO: loaded from: classes2.dex */
public class HttpResponse {
    private String body;
    private int code;
    private z81 headers;

    public HttpResponse(int i, String str, z81 z81Var) {
        this.code = i;
        this.body = str;
        this.headers = z81Var;
    }

    public static HttpResponse create(nx2 nx2Var) {
        String strF;
        qx2 qx2Var = nx2Var.g;
        if (qx2Var == null) {
            strF = null;
        } else {
            js jsVarG = qx2Var.g();
            try {
                g22 g22VarB = qx2Var.b();
                strF = jsVarG.F(ps3.b(jsVarG, g22VarB != null ? g22VarB.a(ps3.i) : ps3.i));
            } finally {
                ps3.f(jsVarG);
            }
        }
        return new HttpResponse(nx2Var.c, strF, nx2Var.f);
    }

    public String body() {
        return this.body;
    }

    public int code() {
        return this.code;
    }

    public String header(String str) {
        return this.headers.c(str);
    }
}
