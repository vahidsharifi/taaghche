package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0350ea {

    @NonNull
    private final a a;

    @NonNull
    private final C0865ym b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ea$a */
    public static class a {
    }

    public C0350ea() {
        this(new a(), new C0865ym());
    }

    @Nullable
    public byte[] a(@Nullable byte[] bArr, @NonNull String str) {
        Throwable th;
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream;
        try {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
            a aVar = this.a;
            byte[] bytes = str.getBytes();
            aVar.getClass();
            C0438hn c0438hn = new C0438hn("AES/CBC/PKCS5Padding", bytes, bArrCopyOfRange);
            if (U2.a(bArr)) {
                return null;
            }
            byte[] bArrA = c0438hn.a(bArr, 16, bArr.length - 16);
            this.b.getClass();
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArrA);
                try {
                    gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                    try {
                        byte[] bArrA2 = V0.a(gZIPInputStream, Integer.MAX_VALUE);
                        U2.a((Closeable) gZIPInputStream);
                        U2.a((Closeable) byteArrayInputStream);
                        return bArrA2;
                    } catch (Throwable th2) {
                        th = th2;
                        U2.a((Closeable) gZIPInputStream);
                        U2.a((Closeable) byteArrayInputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    gZIPInputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                gZIPInputStream = null;
                byteArrayInputStream = null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    @VisibleForTesting
    public C0350ea(@NonNull a aVar, @NonNull C0865ym c0865ym) {
        this.a = aVar;
        this.b = c0865ym;
    }
}
