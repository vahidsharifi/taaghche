package com.google.firebase.crashlytics.internal.network;

import androidx.work.WorkRequest;
import defpackage.cw2;
import defpackage.dw2;
import defpackage.g22;
import defpackage.k52;
import defpackage.ps3;
import defpackage.qb2;
import defpackage.qt;
import defpackage.tf1;
import defpackage.uq2;
import defpackage.yv2;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class HttpRequest {
    private static final qb2 CLIENT;
    private static final int DEFAULT_TIMEOUT_MS = 10000;
    private k52.a bodyBuilder = null;
    private final Map<String, String> headers = new HashMap();
    private final HttpMethod method;
    private final Map<String, String> queryParams;
    private final String url;

    static {
        qb2.b bVar = new qb2.b(new qb2());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        bVar.b(WorkRequest.MIN_BACKOFF_MILLIS);
        CLIENT = new qb2(bVar);
    }

    public HttpRequest(HttpMethod httpMethod, String str, Map<String, String> map) {
        this.method = httpMethod;
        this.url = str;
        this.queryParams = map;
    }

    private yv2 build() {
        yv2.a aVar = new yv2.a();
        qt.a aVar2 = new qt.a();
        aVar2.a = true;
        String string = new qt(aVar2).toString();
        if (string.isEmpty()) {
            aVar.c.c("Cache-Control");
        } else {
            aVar.c("Cache-Control", string);
        }
        tf1.a aVarL = tf1.n(this.url).l();
        for (Map.Entry<String, String> entry : this.queryParams.entrySet()) {
            aVarL.a(entry.getKey(), entry.getValue());
        }
        aVar.g(aVarL.b());
        for (Map.Entry<String, String> entry2 : this.headers.entrySet()) {
            aVar.c(entry2.getKey(), entry2.getValue());
        }
        k52.a aVar3 = this.bodyBuilder;
        aVar.d(this.method.name(), aVar3 == null ? null : aVar3.b());
        return aVar.b();
    }

    private k52.a getOrCreateBodyBuilder() {
        if (this.bodyBuilder == null) {
            k52.a aVar = new k52.a();
            aVar.c(k52.f);
            this.bodyBuilder = aVar;
        }
        return this.bodyBuilder;
    }

    public HttpResponse execute() {
        return HttpResponse.create(((uq2) CLIENT.b(build())).c());
    }

    public HttpRequest header(String str, String str2) {
        this.headers.put(str, str2);
        return this;
    }

    public String method() {
        return this.method.name();
    }

    public HttpRequest part(String str, String str2) {
        k52.a orCreateBodyBuilder = getOrCreateBodyBuilder();
        orCreateBodyBuilder.getClass();
        orCreateBodyBuilder.a(k52.b.b(str, null, dw2.c(null, str2.getBytes(ps3.i))));
        this.bodyBuilder = orCreateBodyBuilder;
        return this;
    }

    public HttpRequest header(Map.Entry<String, String> entry) {
        return header(entry.getKey(), entry.getValue());
    }

    public HttpRequest part(String str, String str2, String str3, File file) {
        g22 g22VarC = g22.c(str3);
        if (file != null) {
            cw2 cw2Var = new cw2(g22VarC, file);
            k52.a orCreateBodyBuilder = getOrCreateBodyBuilder();
            orCreateBodyBuilder.getClass();
            orCreateBodyBuilder.a(k52.b.b(str, str2, cw2Var));
            this.bodyBuilder = orCreateBodyBuilder;
            return this;
        }
        throw new NullPointerException("file == null");
    }
}
