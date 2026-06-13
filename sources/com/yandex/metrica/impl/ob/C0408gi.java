package com.yandex.metrica.impl.ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.net.Socket;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0408gi extends AbstractC0333di {
    public C0408gi(@NonNull Socket socket, @NonNull Uri uri, @NonNull InterfaceC0482ji interfaceC0482ji, @NonNull Hi hi, @NonNull C0507ki c0507ki) {
        super(socket, uri, interfaceC0482ji, hi, c0507ki);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0333di
    public void a() throws Throwable {
        Set<String> queryParameterNames = this.d.getQueryParameterNames();
        HashMap map = new HashMap();
        for (String str : queryParameterNames) {
            map.put(str, this.d.getQueryParameter(str));
        }
        map.remove("t");
        a("HTTP/1.1 200 OK", new HashMap(), new byte[0]);
        ((RunnableC0557mi) this.b).a(map, this.a.getLocalPort(), this.e);
    }
}
