package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.spdy.ErrorCode;
import com.squareup.okhttp.internal.spdy.Header;
import com.squareup.okhttp.internal.spdy.SpdyConnection;
import com.squareup.okhttp.internal.spdy.SpdyStream;
import defpackage.dc3;
import defpackage.hd3;
import defpackage.kt;
import defpackage.ll3;
import defpackage.sb2;
import defpackage.tq2;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class SpdyTransport implements Transport {
    private final HttpEngine httpEngine;
    private final SpdyConnection spdyConnection;
    private SpdyStream stream;
    private static final List<kt> SPDY_3_PROHIBITED_HEADERS = Util.immutableList(kt.i("connection"), kt.i("host"), kt.i("keep-alive"), kt.i("proxy-connection"), kt.i("transfer-encoding"));
    private static final List<kt> HTTP_2_PROHIBITED_HEADERS = Util.immutableList(kt.i("connection"), kt.i("host"), kt.i("keep-alive"), kt.i("proxy-connection"), kt.i("te"), kt.i("transfer-encoding"), kt.i("encoding"), kt.i("upgrade"));

    public SpdyTransport(HttpEngine httpEngine, SpdyConnection spdyConnection) {
        this.httpEngine = httpEngine;
        this.spdyConnection = spdyConnection;
    }

    private static boolean isProhibitedHeader(Protocol protocol, kt ktVar) {
        if (protocol == Protocol.SPDY_3) {
            return SPDY_3_PROHIBITED_HEADERS.contains(ktVar);
        }
        if (protocol == Protocol.HTTP_2) {
            return HTTP_2_PROHIBITED_HEADERS.contains(ktVar);
        }
        throw new AssertionError(protocol);
    }

    private static String joinOnNull(String str, String str2) {
        return str + (char) 0 + str2;
    }

    public static Response.Builder readNameValueBlock(List<Header> list, Protocol protocol) throws ProtocolException {
        Headers.Builder builder = new Headers.Builder();
        builder.set(OkHeaders.SELECTED_PROTOCOL, protocol.toString());
        int size = list.size();
        String str = null;
        String str2 = "HTTP/1.1";
        for (int i = 0; i < size; i++) {
            kt ktVar = list.get(i).name;
            String strO0 = list.get(i).value.o0();
            int i2 = 0;
            while (i2 < strO0.length()) {
                int iIndexOf = strO0.indexOf(0, i2);
                if (iIndexOf == -1) {
                    iIndexOf = strO0.length();
                }
                String strSubstring = strO0.substring(i2, iIndexOf);
                if (ktVar.equals(Header.RESPONSE_STATUS)) {
                    str = strSubstring;
                } else if (ktVar.equals(Header.VERSION)) {
                    str2 = strSubstring;
                } else if (!isProhibitedHeader(protocol, ktVar)) {
                    builder.add(ktVar.o0(), strSubstring);
                }
                i2 = iIndexOf + 1;
            }
        }
        if (str == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        StatusLine statusLine = StatusLine.parse(str2 + " " + str);
        return new Response.Builder().protocol(protocol).code(statusLine.code).message(statusLine.message).headers(builder.build());
    }

    public static List<Header> writeNameValueBlock(Request request, Protocol protocol, String str) {
        Headers headers = request.headers();
        ArrayList arrayList = new ArrayList(headers.size() + 10);
        arrayList.add(new Header(Header.TARGET_METHOD, request.method()));
        arrayList.add(new Header(Header.TARGET_PATH, RequestLine.requestPath(request.url())));
        String strHostHeader = HttpEngine.hostHeader(request.url());
        if (Protocol.SPDY_3 == protocol) {
            arrayList.add(new Header(Header.VERSION, str));
            arrayList.add(new Header(Header.TARGET_HOST, strHostHeader));
        } else {
            if (Protocol.HTTP_2 != protocol) {
                throw new AssertionError();
            }
            arrayList.add(new Header(Header.TARGET_AUTHORITY, strHostHeader));
        }
        arrayList.add(new Header(Header.TARGET_SCHEME, request.url().getProtocol()));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            kt ktVarI = kt.i(headers.name(i).toLowerCase(Locale.US));
            String strValue = headers.value(i);
            if (!isProhibitedHeader(protocol, ktVarI) && !ktVarI.equals(Header.TARGET_METHOD) && !ktVarI.equals(Header.TARGET_PATH) && !ktVarI.equals(Header.TARGET_SCHEME) && !ktVarI.equals(Header.TARGET_AUTHORITY) && !ktVarI.equals(Header.TARGET_HOST) && !ktVarI.equals(Header.VERSION)) {
                if (linkedHashSet.add(ktVarI)) {
                    arrayList.add(new Header(ktVarI, strValue));
                } else {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        if (((Header) arrayList.get(i2)).name.equals(ktVarI)) {
                            arrayList.set(i2, new Header(ktVarI, joinOnNull(((Header) arrayList.get(i2)).value.o0(), strValue)));
                            break;
                        }
                        i2++;
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.squareup.okhttp.internal.http.Transport
    public boolean canReuseConnection() {
        return true;
    }

    @Override // com.squareup.okhttp.internal.http.Transport
    public dc3 createRequestBody(Request request, long j) {
        return this.stream.getSink();
    }

    @Override // com.squareup.okhttp.internal.http.Transport
    public void disconnect(HttpEngine httpEngine) {
        SpdyStream spdyStream = this.stream;
        if (spdyStream != null) {
            spdyStream.close(ErrorCode.CANCEL);
        }
    }

    @Override // com.squareup.okhttp.internal.http.Transport
    public void finishRequest() {
        this.stream.getSink().close();
    }

    @Override // com.squareup.okhttp.internal.http.Transport
    public ResponseBody openResponseBody(Response response) {
        Headers headers = response.headers();
        hd3 source = this.stream.getSource();
        Logger logger = sb2.a;
        return new RealResponseBody(headers, new tq2(source));
    }

    @Override // com.squareup.okhttp.internal.http.Transport
    public Response.Builder readResponseHeaders() {
        return readNameValueBlock(this.stream.getResponseHeaders(), this.spdyConnection.getProtocol());
    }

    @Override // com.squareup.okhttp.internal.http.Transport
    public void releaseConnectionOnIdle() {
    }

    @Override // com.squareup.okhttp.internal.http.Transport
    public void writeRequestBody(RetryableSink retryableSink) {
        retryableSink.writeToSocket(this.stream.getSink());
    }

    @Override // com.squareup.okhttp.internal.http.Transport
    public void writeRequestHeaders(Request request) {
        if (this.stream != null) {
            return;
        }
        this.httpEngine.writingRequestHeaders();
        boolean zPermitsRequestBody = this.httpEngine.permitsRequestBody();
        String strVersion = RequestLine.version(this.httpEngine.getConnection().getProtocol());
        SpdyConnection spdyConnection = this.spdyConnection;
        SpdyStream spdyStreamNewStream = spdyConnection.newStream(writeNameValueBlock(request, spdyConnection.getProtocol(), strVersion), zPermitsRequestBody, true);
        this.stream = spdyStreamNewStream;
        ll3 timeout = spdyStreamNewStream.readTimeout();
        long readTimeout = this.httpEngine.client.getReadTimeout();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeout.g(readTimeout);
    }
}
