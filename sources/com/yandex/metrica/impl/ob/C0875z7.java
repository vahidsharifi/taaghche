package com.yandex.metrica.impl.ob;

import defpackage.d00;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0875z7 implements InterfaceC0425ha<Map<String, ? extends String>, Nf[]> {
    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    public Map<String, ? extends String> a(Nf[] nfArr) {
        throw new UnsupportedOperationException();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0425ha
    public /* bridge */ /* synthetic */ Nf[] b(Map<String, ? extends String> map) {
        return a((Map<String, String>) map);
    }

    public Nf[] a(Map<String, String> map) {
        int size = map.size();
        Nf[] nfArr = new Nf[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            nfArr[i2] = new Nf();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            Nf nf = nfArr[i];
            String key = entry.getKey();
            Charset charset = d00.a;
            if (key != null) {
                byte[] bytes = key.getBytes(charset);
                defpackage.kb.e(bytes, "(this as java.lang.String).getBytes(charset)");
                nf.b = bytes;
                Nf nf2 = nfArr[i];
                String value = entry.getValue();
                if (value == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes2 = value.getBytes(charset);
                defpackage.kb.e(bytes2, "(this as java.lang.String).getBytes(charset)");
                nf2.c = bytes2;
                i++;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        return nfArr;
    }
}
