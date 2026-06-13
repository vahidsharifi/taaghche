package defpackage;

import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public final class ev2 extends InputStream {
    public URL a;
    public long b;
    public long c;
    public InputStream d;

    public ev2(String str) throws IOException {
        try {
            this.a = new URL(str);
            a(0L);
        } catch (MalformedURLException unused) {
            throw new IOException("MalformedURLException");
        }
    }

    public final void a(long j) throws IOException {
        close();
        Response responseExecute = new OkHttpClient().newCall(new Request.Builder().url(this.a).get().addHeader("range", "bytes=" + j + "-").build()).execute();
        if (!responseExecute.isSuccessful()) {
            throw new IOException(responseExecute.toString());
        }
        this.d = responseExecute.body().byteStream();
        this.c = ((long) Integer.parseInt(responseExecute.header("Content-Length"))) + j;
        this.b = j;
    }

    @Override // java.io.InputStream
    public final int available() {
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = new byte[1];
        if (read(bArr) < 1) {
            return -1;
        }
        return bArr[0];
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        if (j == 0) {
            return 0L;
        }
        long jMin = Math.min(j, this.c - this.b);
        a(this.b + jMin);
        return jMin;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return this.d.read(bArr);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        int i3 = read(bArr2);
        if (i3 < 0) {
            return -1;
        }
        System.arraycopy(bArr2, 0, bArr, i, i3);
        return i3;
    }
}
