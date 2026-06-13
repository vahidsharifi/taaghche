package com.squareup.okhttp;

import com.squareup.okhttp.internal.Util;
import defpackage.fs;
import defpackage.js;
import defpackage.v1;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ResponseBody implements Closeable {
    private Reader reader;

    public static class a extends ResponseBody {
        public final /* synthetic */ MediaType a;
        public final /* synthetic */ long b;
        public final /* synthetic */ js c;

        public a(MediaType mediaType, long j, js jsVar) {
            this.a = mediaType;
            this.b = j;
            this.c = jsVar;
        }

        @Override // com.squareup.okhttp.ResponseBody
        public final long contentLength() {
            return this.b;
        }

        @Override // com.squareup.okhttp.ResponseBody
        public final MediaType contentType() {
            return this.a;
        }

        @Override // com.squareup.okhttp.ResponseBody
        public final js source() {
            return this.c;
        }
    }

    private Charset charset() {
        MediaType mediaTypeContentType = contentType();
        return mediaTypeContentType != null ? mediaTypeContentType.charset(Util.UTF_8) : Util.UTF_8;
    }

    public static ResponseBody create(MediaType mediaType, String str) {
        Charset charset = Util.UTF_8;
        if (mediaType != null) {
            Charset charset2 = mediaType.charset();
            if (charset2 == null) {
                mediaType = MediaType.parse(mediaType + "; charset=utf-8");
            } else {
                charset = charset2;
            }
        }
        fs fsVarT0 = new fs().t0(str, 0, str.length(), charset);
        return create(mediaType, fsVarT0.b, fsVarT0);
    }

    public final InputStream byteStream() {
        return source().Y();
    }

    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException(v1.c("Cannot buffer entire body for content length: ", jContentLength));
        }
        js jsVarSource = source();
        try {
            byte[] bArrP = jsVarSource.p();
            Util.closeQuietly(jsVarSource);
            if (jContentLength == -1 || jContentLength == bArrP.length) {
                return bArrP;
            }
            throw new IOException("Content-Length and stream length disagree");
        } catch (Throwable th) {
            Util.closeQuietly(jsVarSource);
            throw th;
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        InputStreamReader inputStreamReader = new InputStreamReader(byteStream(), charset());
        this.reader = inputStreamReader;
        return inputStreamReader;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        source().close();
    }

    public abstract long contentLength();

    public abstract MediaType contentType();

    public abstract js source();

    public final String string() {
        return new String(bytes(), charset().name());
    }

    public static ResponseBody create(MediaType mediaType, byte[] bArr) {
        fs fsVar = new fs();
        fsVar.m0(bArr);
        return create(mediaType, bArr.length, fsVar);
    }

    public static ResponseBody create(MediaType mediaType, long j, js jsVar) {
        if (jsVar != null) {
            return new a(mediaType, j, jsVar);
        }
        throw new NullPointerException("source == null");
    }
}
