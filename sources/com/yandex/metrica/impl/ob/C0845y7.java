package com.yandex.metrica.impl.ob;

import com.yandex.metrica.plugins.PluginErrorDetails;
import defpackage.d00;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0845y7 implements InterfaceC0425ha<String, byte[]> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    public String a(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] b(String str) {
        if (defpackage.kb.a(PluginErrorDetails.Platform.NATIVE, str)) {
            str = "JVM";
        }
        Charset charset = d00.a;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = str.getBytes(charset);
        defpackage.kb.e(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }
}
