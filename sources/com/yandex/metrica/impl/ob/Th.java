package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.webkit.ProxyConfig;
import com.google.android.exoplayer2.util.FileTypes;
import java.net.Socket;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
class Th extends AbstractC0333di {

    @NonNull
    private final String f;

    public class a extends HashMap<String, String> {
        public final /* synthetic */ byte[] a;

        public a(Th th, byte[] bArr) {
            this.a = bArr;
            put(FileTypes.HEADER_CONTENT_TYPE, "text/plain; charset=utf-8");
            put("Access-Control-Allow-Origin", ProxyConfig.MATCH_ALL_SCHEMES);
            put("Access-Control-Allow-Methods", "GET");
            put("Content-Length", String.valueOf(bArr.length));
        }
    }

    public Th(@NonNull Socket socket, @NonNull Uri uri, @NonNull InterfaceC0482ji interfaceC0482ji, @NonNull Hi hi, @NonNull String str, @NonNull C0507ki c0507ki) {
        super(socket, uri, interfaceC0482ji, hi, c0507ki);
        this.f = str;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0333di
    public void a() {
        try {
            byte[] bArrEncode = Base64.encode(new C0487jn().a(this.f.getBytes()), 0);
            a("HTTP/1.1 200 OK", new a(this, bArrEncode), bArrEncode);
        } catch (Throwable unused) {
        }
    }
}
