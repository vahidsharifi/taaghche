package com.yandex.metrica.impl.ob;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.di, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0333di {

    @NonNull
    public final Socket a;

    @NonNull
    public final InterfaceC0482ji b;

    @NonNull
    public final Hi c;

    @NonNull
    public final Uri d;

    @NonNull
    public final C0507ki e;

    public AbstractC0333di(@NonNull Socket socket, @NonNull Uri uri, @NonNull InterfaceC0482ji interfaceC0482ji, @NonNull Hi hi, @NonNull C0507ki c0507ki) {
        this.a = socket;
        this.d = uri;
        this.b = interfaceC0482ji;
        this.c = hi;
        this.e = c0507ki;
    }

    public abstract void a();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public void a(@NonNull String str, @NonNull Map<String, String> map, @NonNull byte[] bArr) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        this.e.b();
        ?? r0 = 0;
        String str2 = null;
        BufferedOutputStream bufferedOutputStream3 = null;
        try {
            try {
                bufferedOutputStream2 = new BufferedOutputStream(this.a.getOutputStream());
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            bufferedOutputStream2.write(str.getBytes());
            a(bufferedOutputStream2);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                a(bufferedOutputStream2, key, entry.getValue());
                str2 = key;
            }
            a(bufferedOutputStream2);
            bufferedOutputStream2.write(bArr);
            bufferedOutputStream2.flush();
            this.e.c();
            ((RunnableC0557mi) this.b).b(this.a.getLocalPort(), this.e);
            r0 = str2;
            bufferedOutputStream = bufferedOutputStream2;
        } catch (IOException e2) {
            e = e2;
            bufferedOutputStream3 = bufferedOutputStream2;
            ((RunnableC0557mi) this.b).a("io_exception_during_sync", e);
            bufferedOutputStream = bufferedOutputStream3;
            r0 = bufferedOutputStream3;
        } catch (Throwable th2) {
            th = th2;
            r0 = bufferedOutputStream2;
            U2.a((Closeable) r0);
            throw th;
        }
        U2.a((Closeable) bufferedOutputStream);
    }

    private void a(@NonNull OutputStream outputStream, @NonNull String str, @NonNull String str2) throws IOException {
        outputStream.write((str + ": " + str2).getBytes());
        a(outputStream);
    }

    private void a(@NonNull OutputStream outputStream) throws IOException {
        outputStream.write("\r\n".getBytes());
    }
}
