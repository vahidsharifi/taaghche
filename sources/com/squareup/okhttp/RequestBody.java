package com.squareup.okhttp;

import com.squareup.okhttp.internal.Util;
import defpackage.hd3;
import defpackage.is;
import defpackage.kt;
import defpackage.sb2;
import java.io.File;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RequestBody {

    public static class a extends RequestBody {
        public final /* synthetic */ MediaType a;
        public final /* synthetic */ kt b;

        public a(MediaType mediaType, kt ktVar) {
            this.a = mediaType;
            this.b = ktVar;
        }

        @Override // com.squareup.okhttp.RequestBody
        public final long contentLength() {
            return this.b.V();
        }

        @Override // com.squareup.okhttp.RequestBody
        public final MediaType contentType() {
            return this.a;
        }

        @Override // com.squareup.okhttp.RequestBody
        public final void writeTo(is isVar) {
            isVar.G(this.b);
        }
    }

    public static class b extends RequestBody {
        public final /* synthetic */ MediaType a;
        public final /* synthetic */ int b;
        public final /* synthetic */ byte[] c;
        public final /* synthetic */ int d;

        public b(MediaType mediaType, int i, byte[] bArr, int i2) {
            this.a = mediaType;
            this.b = i;
            this.c = bArr;
            this.d = i2;
        }

        @Override // com.squareup.okhttp.RequestBody
        public final long contentLength() {
            return this.b;
        }

        @Override // com.squareup.okhttp.RequestBody
        public final MediaType contentType() {
            return this.a;
        }

        @Override // com.squareup.okhttp.RequestBody
        public final void writeTo(is isVar) {
            isVar.write(this.c, this.d, this.b);
        }
    }

    public static class c extends RequestBody {
        public final /* synthetic */ MediaType a;
        public final /* synthetic */ File b;

        public c(MediaType mediaType, File file) {
            this.a = mediaType;
            this.b = file;
        }

        @Override // com.squareup.okhttp.RequestBody
        public final long contentLength() {
            return this.b.length();
        }

        @Override // com.squareup.okhttp.RequestBody
        public final MediaType contentType() {
            return this.a;
        }

        @Override // com.squareup.okhttp.RequestBody
        public final void writeTo(is isVar) {
            hd3 hd3VarF = null;
            try {
                hd3VarF = sb2.f(this.b);
                isVar.v(hd3VarF);
            } finally {
                Util.closeQuietly(hd3VarF);
            }
        }
    }

    public static RequestBody create(MediaType mediaType, String str) {
        Charset charset = Util.UTF_8;
        if (mediaType != null) {
            Charset charset2 = mediaType.charset();
            if (charset2 == null) {
                mediaType = MediaType.parse(mediaType + "; charset=utf-8");
            } else {
                charset = charset2;
            }
        }
        return create(mediaType, str.getBytes(charset));
    }

    public long contentLength() {
        return -1L;
    }

    public abstract MediaType contentType();

    public abstract void writeTo(is isVar);

    public static RequestBody create(MediaType mediaType, kt ktVar) {
        return new a(mediaType, ktVar);
    }

    public static RequestBody create(MediaType mediaType, byte[] bArr) {
        return create(mediaType, bArr, 0, bArr.length);
    }

    public static RequestBody create(MediaType mediaType, byte[] bArr, int i, int i2) {
        if (bArr != null) {
            Util.checkOffsetAndCount(bArr.length, i, i2);
            return new b(mediaType, i2, bArr, i);
        }
        throw new NullPointerException("content == null");
    }

    public static RequestBody create(MediaType mediaType, File file) {
        if (file != null) {
            return new c(mediaType, file);
        }
        throw new NullPointerException("content == null");
    }
}
