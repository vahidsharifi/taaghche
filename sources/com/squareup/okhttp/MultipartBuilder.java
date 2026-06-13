package com.squareup.okhttp;

import androidx.browser.trusted.sharing.ShareTarget;
import com.google.android.exoplayer2.util.FileTypes;
import com.squareup.okhttp.internal.Util;
import defpackage.fs;
import defpackage.is;
import defpackage.kt;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class MultipartBuilder {
    private final kt boundary;
    private final List<RequestBody> partBodies;
    private final List<Headers> partHeaders;
    private MediaType type;
    public static final MediaType MIXED = MediaType.parse("multipart/mixed");
    public static final MediaType ALTERNATIVE = MediaType.parse("multipart/alternative");
    public static final MediaType DIGEST = MediaType.parse("multipart/digest");
    public static final MediaType PARALLEL = MediaType.parse("multipart/parallel");
    public static final MediaType FORM = MediaType.parse(ShareTarget.ENCODING_TYPE_MULTIPART);
    private static final byte[] COLONSPACE = {58, 32};
    private static final byte[] CRLF = {13, 10};
    private static final byte[] DASHDASH = {45, 45};

    public static final class a extends RequestBody {
        public final kt a;
        public final MediaType b;
        public final List<Headers> c;
        public final List<RequestBody> d;
        public long e = -1;

        public a(MediaType mediaType, kt ktVar, List<Headers> list, List<RequestBody> list2) {
            if (mediaType == null) {
                throw new NullPointerException("type == null");
            }
            this.a = ktVar;
            this.b = MediaType.parse(mediaType + "; boundary=" + ktVar.o0());
            this.c = Util.immutableList(list);
            this.d = Util.immutableList(list2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final long a(is isVar, boolean z) {
            fs fsVar;
            if (z) {
                isVar = new fs();
                fsVar = isVar;
            } else {
                fsVar = 0;
            }
            int size = this.c.size();
            long j = 0;
            for (int i = 0; i < size; i++) {
                Headers headers = this.c.get(i);
                RequestBody requestBody = this.d.get(i);
                isVar.write(MultipartBuilder.DASHDASH);
                isVar.G(this.a);
                isVar.write(MultipartBuilder.CRLF);
                if (headers != null) {
                    int size2 = headers.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        isVar.C(headers.name(i2)).write(MultipartBuilder.COLONSPACE).C(headers.value(i2)).write(MultipartBuilder.CRLF);
                    }
                }
                MediaType mediaTypeContentType = requestBody.contentType();
                if (mediaTypeContentType != null) {
                    isVar.C("Content-Type: ").C(mediaTypeContentType.toString()).write(MultipartBuilder.CRLF);
                }
                long jContentLength = requestBody.contentLength();
                if (jContentLength != -1) {
                    isVar.C("Content-Length: ").S(jContentLength).write(MultipartBuilder.CRLF);
                } else if (z) {
                    fsVar.b();
                    return -1L;
                }
                isVar.write(MultipartBuilder.CRLF);
                if (z) {
                    j += jContentLength;
                } else {
                    this.d.get(i).writeTo(isVar);
                }
                isVar.write(MultipartBuilder.CRLF);
            }
            isVar.write(MultipartBuilder.DASHDASH);
            isVar.G(this.a);
            isVar.write(MultipartBuilder.DASHDASH);
            isVar.write(MultipartBuilder.CRLF);
            if (!z) {
                return j;
            }
            long j2 = j + fsVar.b;
            fsVar.b();
            return j2;
        }

        @Override // com.squareup.okhttp.RequestBody
        public final long contentLength() {
            long j = this.e;
            if (j != -1) {
                return j;
            }
            long jA = a(null, true);
            this.e = jA;
            return jA;
        }

        @Override // com.squareup.okhttp.RequestBody
        public final MediaType contentType() {
            return this.b;
        }

        @Override // com.squareup.okhttp.RequestBody
        public final void writeTo(is isVar) {
            a(isVar, false);
        }
    }

    public MultipartBuilder() {
        this(UUID.randomUUID().toString());
    }

    private static StringBuilder appendQuotedString(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt != '\"') {
                sb.append(cCharAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append('\"');
        return sb;
    }

    public MultipartBuilder addFormDataPart(String str, String str2) {
        return addFormDataPart(str, null, RequestBody.create((MediaType) null, str2));
    }

    public MultipartBuilder addPart(RequestBody requestBody) {
        return addPart(null, requestBody);
    }

    public RequestBody build() {
        if (this.partHeaders.isEmpty()) {
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
        return new a(this.type, this.boundary, this.partHeaders, this.partBodies);
    }

    public MultipartBuilder type(MediaType mediaType) {
        if (mediaType == null) {
            throw new NullPointerException("type == null");
        }
        if (mediaType.type().equals("multipart")) {
            this.type = mediaType;
            return this;
        }
        throw new IllegalArgumentException("multipart != " + mediaType);
    }

    public MultipartBuilder(String str) {
        this.type = MIXED;
        this.partHeaders = new ArrayList();
        this.partBodies = new ArrayList();
        this.boundary = kt.i(str);
    }

    public MultipartBuilder addFormDataPart(String str, String str2, RequestBody requestBody) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        StringBuilder sb = new StringBuilder("form-data; name=");
        appendQuotedString(sb, str);
        if (str2 != null) {
            sb.append("; filename=");
            appendQuotedString(sb, str2);
        }
        return addPart(Headers.of("Content-Disposition", sb.toString()), requestBody);
    }

    public MultipartBuilder addPart(Headers headers, RequestBody requestBody) {
        if (requestBody == null) {
            throw new NullPointerException("body == null");
        }
        if (headers != null && headers.get(FileTypes.HEADER_CONTENT_TYPE) != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        if (headers != null && headers.get("Content-Length") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
        this.partHeaders.add(headers);
        this.partBodies.add(requestBody);
        return this;
    }
}
