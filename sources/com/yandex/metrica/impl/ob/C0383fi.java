package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.fi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0383fi {

    @NonNull
    private final Socket a;

    @NonNull
    private final InterfaceC0482ji b;

    @NonNull
    private final Map<String, InterfaceC0358ei> c;

    @NonNull
    private final C0507ki d;

    public C0383fi(@NonNull Socket socket, @NonNull InterfaceC0482ji interfaceC0482ji, @NonNull Map<String, InterfaceC0358ei> map, @NonNull C0507ki c0507ki) {
        this.a = socket;
        this.b = interfaceC0482ji;
        this.c = map;
        this.d = c0507ki;
    }

    public void a() {
        BufferedReader bufferedReader;
        int iIndexOf;
        int iIndexOf2;
        BufferedReader bufferedReader2 = null;
        String strSubstring = null;
        try {
            try {
                this.a.setSoTimeout(1000);
                bufferedReader = new BufferedReader(new InputStreamReader(this.a.getInputStream()));
            } catch (Throwable unused) {
                return;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.d.a();
            String line = bufferedReader.readLine();
            if (TextUtils.isEmpty(line) || (!(line.startsWith("GET /") || line.startsWith("POST /")) || (iIndexOf2 = line.indexOf(32, (iIndexOf = line.indexOf(47) + 1))) <= 0)) {
                ((RunnableC0557mi) this.b).a("invalid_route", line);
            } else {
                strSubstring = line.substring(iIndexOf, iIndexOf2);
            }
            if (strSubstring != null) {
                Uri uri = Uri.parse(strSubstring);
                InterfaceC0358ei interfaceC0358ei = this.c.get(uri.getPath());
                if (interfaceC0358ei != null) {
                    AbstractC0333di abstractC0333diA = interfaceC0358ei.a(this.a, uri, this.d);
                    if (abstractC0333diA.c.b.equals(abstractC0333diA.d.getQueryParameter("t"))) {
                        abstractC0333diA.a();
                    } else {
                        ((RunnableC0557mi) abstractC0333diA.b).a("request_with_wrong_token");
                    }
                } else {
                    ((RunnableC0557mi) this.b).a("request_to_unknown_path", strSubstring);
                }
            }
            bufferedReader.close();
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            try {
                ((RunnableC0557mi) this.b).a("LocalHttpServer exception", th);
                if (bufferedReader2 == null) {
                } else {
                    bufferedReader2.close();
                }
            } catch (Throwable th3) {
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Throwable unused2) {
                    }
                }
                throw th3;
            }
        }
    }
}
