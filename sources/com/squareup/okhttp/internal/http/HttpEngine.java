package com.squareup.okhttp.internal.http;

import androidx.webkit.ProxyConfig;
import com.google.android.exoplayer2.util.FileTypes;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.google.firebase.perf.FirebasePerformance;
import com.squareup.okhttp.Address;
import com.squareup.okhttp.CertificatePinner;
import com.squareup.okhttp.Connection;
import com.squareup.okhttp.ConnectionPool;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Interceptor;
import com.squareup.okhttp.MediaType;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.ResponseBody;
import com.squareup.okhttp.Route;
import com.squareup.okhttp.internal.Internal;
import com.squareup.okhttp.internal.InternalCache;
import com.squareup.okhttp.internal.Util;
import com.squareup.okhttp.internal.Version;
import com.squareup.okhttp.internal.http.CacheStrategy;
import defpackage.d81;
import defpackage.dc3;
import defpackage.fs;
import defpackage.hd3;
import defpackage.is;
import defpackage.js;
import defpackage.ll3;
import defpackage.sb2;
import defpackage.sq2;
import defpackage.tq2;
import defpackage.wc0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.CookieHandler;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class HttpEngine {
    private static final ResponseBody EMPTY_BODY = new a();
    public static final int MAX_FOLLOW_UPS = 20;
    private Address address;
    public final boolean bufferRequestBody;
    private is bufferedRequestBody;
    private Response cacheResponse;
    private CacheStrategy cacheStrategy;
    private final boolean callerWritesRequestBody;
    public final OkHttpClient client;
    private Connection connection;
    private final boolean forWebSocket;
    private Request networkRequest;
    private final Response priorResponse;
    private dc3 requestBodyOut;
    private Route route;
    private RouteSelector routeSelector;
    public long sentRequestMillis = -1;
    private CacheRequest storeRequest;
    private boolean transparentGzip;
    private Transport transport;
    private final Request userRequest;
    private Response userResponse;

    public static class a extends ResponseBody {
        @Override // com.squareup.okhttp.ResponseBody
        public final long contentLength() {
            return 0L;
        }

        @Override // com.squareup.okhttp.ResponseBody
        public final MediaType contentType() {
            return null;
        }

        @Override // com.squareup.okhttp.ResponseBody
        public final js source() {
            return new fs();
        }
    }

    public class b implements hd3 {
        public boolean a;
        public final /* synthetic */ js b;
        public final /* synthetic */ CacheRequest c;
        public final /* synthetic */ is d;

        public b(js jsVar, CacheRequest cacheRequest, is isVar) {
            this.b = jsVar;
            this.c = cacheRequest;
            this.d = isVar;
        }

        @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (!this.a && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                this.a = true;
                this.c.abort();
            }
            this.b.close();
        }

        @Override // defpackage.hd3
        public final long f(fs fsVar, long j) throws IOException {
            try {
                long jF = this.b.f(fsVar, j);
                if (jF != -1) {
                    fsVar.I(this.d.h(), fsVar.b - jF, jF);
                    this.d.w();
                    return jF;
                }
                if (!this.a) {
                    this.a = true;
                    this.d.close();
                }
                return -1L;
            } catch (IOException e) {
                if (!this.a) {
                    this.a = true;
                    this.c.abort();
                }
                throw e;
            }
        }

        @Override // defpackage.hd3
        public final ll3 timeout() {
            return this.b.timeout();
        }
    }

    public class c implements Interceptor.Chain {
        public final int a;
        public final Request b;
        public int c;

        public c(int i, Request request) {
            this.a = i;
            this.b = request;
        }

        @Override // com.squareup.okhttp.Interceptor.Chain
        public final Connection connection() {
            return HttpEngine.this.connection;
        }

        @Override // com.squareup.okhttp.Interceptor.Chain
        public final Response proceed(Request request) throws ProtocolException {
            this.c++;
            if (this.a > 0) {
                Interceptor interceptor = HttpEngine.this.client.networkInterceptors().get(this.a - 1);
                Address address = connection().getRoute().getAddress();
                if (!request.url().getHost().equals(address.getUriHost()) || Util.getEffectivePort(request.url()) != address.getUriPort()) {
                    throw new IllegalStateException("network interceptor " + interceptor + " must retain the same host and port");
                }
                if (this.c > 1) {
                    throw new IllegalStateException("network interceptor " + interceptor + " must call proceed() exactly once");
                }
            }
            if (this.a < HttpEngine.this.client.networkInterceptors().size()) {
                HttpEngine httpEngine = HttpEngine.this;
                c cVar = httpEngine.new c(this.a + 1, request);
                Interceptor interceptor2 = httpEngine.client.networkInterceptors().get(this.a);
                Response responseIntercept = interceptor2.intercept(cVar);
                if (cVar.c == 1) {
                    return responseIntercept;
                }
                throw new IllegalStateException("network interceptor " + interceptor2 + " must call proceed() exactly once");
            }
            HttpEngine.this.transport.writeRequestHeaders(request);
            HttpEngine.this.networkRequest = request;
            if (HttpEngine.this.permitsRequestBody() && request.body() != null) {
                dc3 dc3VarCreateRequestBody = HttpEngine.this.transport.createRequestBody(request, request.body().contentLength());
                Logger logger = sb2.a;
                sq2 sq2Var = new sq2(dc3VarCreateRequestBody);
                request.body().writeTo(sq2Var);
                sq2Var.close();
            }
            Response networkResponse = HttpEngine.this.readNetworkResponse();
            int iCode = networkResponse.code();
            if ((iCode != 204 && iCode != 205) || networkResponse.body().contentLength() <= 0) {
                return networkResponse;
            }
            StringBuilder sbE = wc0.e("HTTP ", iCode, " had non-zero Content-Length: ");
            sbE.append(networkResponse.body().contentLength());
            throw new ProtocolException(sbE.toString());
        }

        @Override // com.squareup.okhttp.Interceptor.Chain
        public final Request request() {
            return this.b;
        }
    }

    public HttpEngine(OkHttpClient okHttpClient, Request request, boolean z, boolean z2, boolean z3, Connection connection, RouteSelector routeSelector, RetryableSink retryableSink, Response response) {
        this.client = okHttpClient;
        this.userRequest = request;
        this.bufferRequestBody = z;
        this.callerWritesRequestBody = z2;
        this.forWebSocket = z3;
        this.connection = connection;
        this.routeSelector = routeSelector;
        this.requestBodyOut = retryableSink;
        this.priorResponse = response;
        if (connection == null) {
            this.route = null;
        } else {
            Internal.instance.setOwner(connection, this);
            this.route = connection.getRoute();
        }
    }

    private Response cacheWritingResponse(CacheRequest cacheRequest, Response response) {
        dc3 dc3VarBody;
        if (cacheRequest == null || (dc3VarBody = cacheRequest.body()) == null) {
            return response;
        }
        js jsVarSource = response.body().source();
        Logger logger = sb2.a;
        return response.newBuilder().body(new RealResponseBody(response.headers(), new tq2(new b(jsVarSource, cacheRequest, new sq2(dc3VarBody))))).build();
    }

    private static Headers combine(Headers headers, Headers headers2) {
        Headers.Builder builder = new Headers.Builder();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String strName = headers.name(i);
            String strValue = headers.value(i);
            if ((!"Warning".equalsIgnoreCase(strName) || !strValue.startsWith("1")) && (!OkHeaders.isEndToEnd(strName) || headers2.get(strName) == null)) {
                builder.add(strName, strValue);
            }
        }
        int size2 = headers2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            String strName2 = headers2.name(i2);
            if (!"Content-Length".equalsIgnoreCase(strName2) && OkHeaders.isEndToEnd(strName2)) {
                builder.add(strName2, headers2.value(i2));
            }
        }
        return builder.build();
    }

    private void connect() throws RouteException, RequestException {
        if (this.connection != null) {
            throw new IllegalStateException();
        }
        if (this.routeSelector == null) {
            Address addressCreateAddress = createAddress(this.client, this.networkRequest);
            this.address = addressCreateAddress;
            try {
                this.routeSelector = RouteSelector.get(addressCreateAddress, this.networkRequest, this.client);
            } catch (IOException e) {
                throw new RequestException(e);
            }
        }
        Connection connectionNextConnection = nextConnection();
        this.connection = connectionNextConnection;
        this.route = connectionNextConnection.getRoute();
    }

    private void connectFailed(RouteSelector routeSelector, IOException iOException) {
        if (Internal.instance.recycleCount(this.connection) > 0) {
            return;
        }
        routeSelector.connectFailed(this.connection.getRoute(), iOException);
    }

    private static Address createAddress(OkHttpClient okHttpClient, Request request) throws RequestException {
        SSLSocketFactory sslSocketFactory;
        HostnameVerifier hostnameVerifier;
        CertificatePinner certificatePinner;
        String host = request.url().getHost();
        if (host == null || host.length() == 0) {
            throw new RequestException(new UnknownHostException(request.url().toString()));
        }
        if (request.isHttps()) {
            sslSocketFactory = okHttpClient.getSslSocketFactory();
            hostnameVerifier = okHttpClient.getHostnameVerifier();
            certificatePinner = okHttpClient.getCertificatePinner();
        } else {
            sslSocketFactory = null;
            hostnameVerifier = null;
            certificatePinner = null;
        }
        return new Address(host, Util.getEffectivePort(request.url()), okHttpClient.getSocketFactory(), sslSocketFactory, hostnameVerifier, certificatePinner, okHttpClient.getAuthenticator(), okHttpClient.getProxy(), okHttpClient.getProtocols(), okHttpClient.getConnectionSpecs(), okHttpClient.getProxySelector());
    }

    private Connection createNextConnection() throws RouteException {
        Connection connection;
        ConnectionPool connectionPool = this.client.getConnectionPool();
        while (true) {
            connection = connectionPool.get(this.address);
            if (connection == null) {
                try {
                    return new Connection(connectionPool, this.routeSelector.next());
                } catch (IOException e) {
                    throw new RouteException(e);
                }
            }
            if (this.networkRequest.method().equals("GET") || Internal.instance.isReadable(connection)) {
                break;
            }
            Util.closeQuietly(connection.getSocket());
        }
        return connection;
    }

    public static boolean hasBody(Response response) {
        if (response.request().method().equals(FirebasePerformance.HttpMethod.HEAD)) {
            return false;
        }
        int iCode = response.code();
        return (((iCode >= 100 && iCode < 200) || iCode == 204 || iCode == 304) && OkHeaders.contentLength(response) == -1 && !"chunked".equalsIgnoreCase(response.header("Transfer-Encoding"))) ? false : true;
    }

    public static String hostHeader(URL url) {
        if (Util.getEffectivePort(url) == Util.getDefaultPort(url.getProtocol())) {
            return url.getHost();
        }
        return url.getHost() + ":" + url.getPort();
    }

    private boolean isRecoverable(RouteException routeException) {
        if (!this.client.getRetryOnConnectionFailure()) {
            return false;
        }
        IOException lastConnectException = routeException.getLastConnectException();
        if ((lastConnectException instanceof ProtocolException) || (lastConnectException instanceof InterruptedIOException)) {
            return false;
        }
        return (((lastConnectException instanceof SSLHandshakeException) && (lastConnectException.getCause() instanceof CertificateException)) || (lastConnectException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private void maybeCache() {
        InternalCache internalCache = Internal.instance.internalCache(this.client);
        if (internalCache == null) {
            return;
        }
        if (CacheStrategy.isCacheable(this.userResponse, this.networkRequest)) {
            this.storeRequest = internalCache.put(stripBody(this.userResponse));
        } else if (HttpMethod.invalidatesCache(this.networkRequest.method())) {
            try {
                internalCache.remove(this.networkRequest);
            } catch (IOException unused) {
            }
        }
    }

    private Request networkRequest(Request request) {
        Request.Builder builderNewBuilder = request.newBuilder();
        if (request.header("Host") == null) {
            builderNewBuilder.header("Host", hostHeader(request.url()));
        }
        Connection connection = this.connection;
        if ((connection == null || connection.getProtocol() != Protocol.HTTP_1_0) && request.header("Connection") == null) {
            builderNewBuilder.header("Connection", "Keep-Alive");
        }
        if (request.header("Accept-Encoding") == null) {
            this.transparentGzip = true;
            builderNewBuilder.header("Accept-Encoding", "gzip");
        }
        CookieHandler cookieHandler = this.client.getCookieHandler();
        if (cookieHandler != null) {
            OkHeaders.addCookies(builderNewBuilder, cookieHandler.get(request.uri(), OkHeaders.toMultimap(builderNewBuilder.build().headers(), null)));
        }
        if (request.header(AbstractSpiCall.HEADER_USER_AGENT) == null) {
            builderNewBuilder.header(AbstractSpiCall.HEADER_USER_AGENT, Version.userAgent());
        }
        return builderNewBuilder.build();
    }

    private Connection nextConnection() throws RouteException {
        Connection connectionCreateNextConnection = createNextConnection();
        Internal.instance.connectAndSetOwner(this.client, connectionCreateNextConnection, this, this.networkRequest);
        return connectionCreateNextConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Response readNetworkResponse() {
        this.transport.finishRequest();
        Response responseBuild = this.transport.readResponseHeaders().request(this.networkRequest).handshake(this.connection.getHandshake()).header(OkHeaders.SENT_MILLIS, Long.toString(this.sentRequestMillis)).header(OkHeaders.RECEIVED_MILLIS, Long.toString(System.currentTimeMillis())).build();
        if (!this.forWebSocket) {
            responseBuild = responseBuild.newBuilder().body(this.transport.openResponseBody(responseBuild)).build();
        }
        Internal.instance.setProtocol(this.connection, responseBuild.protocol());
        return responseBuild;
    }

    private static Response stripBody(Response response) {
        return (response == null || response.body() == null) ? response : response.newBuilder().body(null).build();
    }

    private Response unzip(Response response) {
        if (!this.transparentGzip || !"gzip".equalsIgnoreCase(this.userResponse.header("Content-Encoding")) || response.body() == null) {
            return response;
        }
        d81 d81Var = new d81(response.body().source());
        Headers headersBuild = response.headers().newBuilder().removeAll("Content-Encoding").removeAll("Content-Length").build();
        Response.Builder builderHeaders = response.newBuilder().headers(headersBuild);
        Logger logger = sb2.a;
        return builderHeaders.body(new RealResponseBody(headersBuild, new tq2(d81Var))).build();
    }

    private static boolean validate(Response response, Response response2) {
        Date date;
        if (response2.code() == 304) {
            return true;
        }
        Date date2 = response.headers().getDate("Last-Modified");
        return (date2 == null || (date = response2.headers().getDate("Last-Modified")) == null || date.getTime() >= date2.getTime()) ? false : true;
    }

    public Connection close() {
        is isVar = this.bufferedRequestBody;
        if (isVar != null) {
            Util.closeQuietly(isVar);
        } else {
            dc3 dc3Var = this.requestBodyOut;
            if (dc3Var != null) {
                Util.closeQuietly(dc3Var);
            }
        }
        Response response = this.userResponse;
        if (response == null) {
            Connection connection = this.connection;
            if (connection != null) {
                Util.closeQuietly(connection.getSocket());
            }
            this.connection = null;
            return null;
        }
        Util.closeQuietly(response.body());
        Transport transport = this.transport;
        if (transport != null && this.connection != null && !transport.canReuseConnection()) {
            Util.closeQuietly(this.connection.getSocket());
            this.connection = null;
            return null;
        }
        Connection connection2 = this.connection;
        if (connection2 != null && !Internal.instance.clearOwner(connection2)) {
            this.connection = null;
        }
        Connection connection3 = this.connection;
        this.connection = null;
        return connection3;
    }

    public void disconnect() {
        Transport transport = this.transport;
        if (transport != null) {
            try {
                transport.disconnect(this);
            } catch (IOException unused) {
            }
        }
    }

    public Request followUpRequest() {
        String strHeader;
        if (this.userResponse == null) {
            throw new IllegalStateException();
        }
        Proxy proxy = getRoute() != null ? getRoute().getProxy() : this.client.getProxy();
        int iCode = this.userResponse.code();
        if (iCode != 307 && iCode != 308) {
            if (iCode != 401) {
                if (iCode != 407) {
                    switch (iCode) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            break;
                        default:
                            return null;
                    }
                } else if (proxy.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
            }
            return OkHeaders.processAuthHeader(this.client.getAuthenticator(), this.userResponse, proxy);
        }
        if (!this.userRequest.method().equals("GET") && !this.userRequest.method().equals(FirebasePerformance.HttpMethod.HEAD)) {
            return null;
        }
        if (!this.client.getFollowRedirects() || (strHeader = this.userResponse.header("Location")) == null) {
            return null;
        }
        URL url = new URL(this.userRequest.url(), strHeader);
        if (!url.getProtocol().equals("https") && !url.getProtocol().equals(ProxyConfig.MATCH_HTTP)) {
            return null;
        }
        if (!url.getProtocol().equals(this.userRequest.url().getProtocol()) && !this.client.getFollowSslRedirects()) {
            return null;
        }
        Request.Builder builderNewBuilder = this.userRequest.newBuilder();
        if (HttpMethod.permitsRequestBody(this.userRequest.method())) {
            builderNewBuilder.method("GET", null);
            builderNewBuilder.removeHeader("Transfer-Encoding");
            builderNewBuilder.removeHeader("Content-Length");
            builderNewBuilder.removeHeader(FileTypes.HEADER_CONTENT_TYPE);
        }
        if (!sameConnection(url)) {
            builderNewBuilder.removeHeader("Authorization");
        }
        return builderNewBuilder.url(url).build();
    }

    public is getBufferedRequestBody() {
        is isVar = this.bufferedRequestBody;
        if (isVar != null) {
            return isVar;
        }
        dc3 requestBody = getRequestBody();
        if (requestBody == null) {
            return null;
        }
        Logger logger = sb2.a;
        sq2 sq2Var = new sq2(requestBody);
        this.bufferedRequestBody = sq2Var;
        return sq2Var;
    }

    public Connection getConnection() {
        return this.connection;
    }

    public Request getRequest() {
        return this.userRequest;
    }

    public dc3 getRequestBody() {
        if (this.cacheStrategy != null) {
            return this.requestBodyOut;
        }
        throw new IllegalStateException();
    }

    public Response getResponse() {
        Response response = this.userResponse;
        if (response != null) {
            return response;
        }
        throw new IllegalStateException();
    }

    public Route getRoute() {
        return this.route;
    }

    public boolean hasResponse() {
        return this.userResponse != null;
    }

    public boolean permitsRequestBody() {
        return HttpMethod.permitsRequestBody(this.userRequest.method());
    }

    public void readResponse() {
        Response networkResponse;
        if (this.userResponse != null) {
            return;
        }
        Request request = this.networkRequest;
        if (request == null && this.cacheResponse == null) {
            throw new IllegalStateException("call sendRequest() first!");
        }
        if (request == null) {
            return;
        }
        if (this.forWebSocket) {
            this.transport.writeRequestHeaders(request);
            networkResponse = readNetworkResponse();
        } else if (this.callerWritesRequestBody) {
            is isVar = this.bufferedRequestBody;
            if (isVar != null && isVar.h().b > 0) {
                this.bufferedRequestBody.m();
            }
            if (this.sentRequestMillis == -1) {
                if (OkHeaders.contentLength(this.networkRequest) == -1) {
                    dc3 dc3Var = this.requestBodyOut;
                    if (dc3Var instanceof RetryableSink) {
                        this.networkRequest = this.networkRequest.newBuilder().header("Content-Length", Long.toString(((RetryableSink) dc3Var).contentLength())).build();
                    }
                }
                this.transport.writeRequestHeaders(this.networkRequest);
            }
            dc3 dc3Var2 = this.requestBodyOut;
            if (dc3Var2 != null) {
                is isVar2 = this.bufferedRequestBody;
                if (isVar2 != null) {
                    isVar2.close();
                } else {
                    dc3Var2.close();
                }
                dc3 dc3Var3 = this.requestBodyOut;
                if (dc3Var3 instanceof RetryableSink) {
                    this.transport.writeRequestBody((RetryableSink) dc3Var3);
                }
            }
            networkResponse = readNetworkResponse();
        } else {
            networkResponse = new c(0, request).proceed(request);
        }
        receiveHeaders(networkResponse.headers());
        Response response = this.cacheResponse;
        if (response != null) {
            if (validate(response, networkResponse)) {
                this.userResponse = this.cacheResponse.newBuilder().request(this.userRequest).priorResponse(stripBody(this.priorResponse)).headers(combine(this.cacheResponse.headers(), networkResponse.headers())).cacheResponse(stripBody(this.cacheResponse)).networkResponse(stripBody(networkResponse)).build();
                networkResponse.body().close();
                releaseConnection();
                InternalCache internalCache = Internal.instance.internalCache(this.client);
                internalCache.trackConditionalCacheHit();
                internalCache.update(this.cacheResponse, stripBody(this.userResponse));
                this.userResponse = unzip(this.userResponse);
                return;
            }
            Util.closeQuietly(this.cacheResponse.body());
        }
        Response responseBuild = networkResponse.newBuilder().request(this.userRequest).priorResponse(stripBody(this.priorResponse)).cacheResponse(stripBody(this.cacheResponse)).networkResponse(stripBody(networkResponse)).build();
        this.userResponse = responseBuild;
        if (hasBody(responseBuild)) {
            maybeCache();
            this.userResponse = unzip(cacheWritingResponse(this.storeRequest, this.userResponse));
        }
    }

    public void receiveHeaders(Headers headers) throws IOException {
        CookieHandler cookieHandler = this.client.getCookieHandler();
        if (cookieHandler != null) {
            cookieHandler.put(this.userRequest.uri(), OkHeaders.toMultimap(headers, null));
        }
    }

    public HttpEngine recover(RouteException routeException) {
        RouteSelector routeSelector = this.routeSelector;
        if (routeSelector != null && this.connection != null) {
            connectFailed(routeSelector, routeException.getLastConnectException());
        }
        RouteSelector routeSelector2 = this.routeSelector;
        if (routeSelector2 == null && this.connection == null) {
            return null;
        }
        if ((routeSelector2 != null && !routeSelector2.hasNext()) || !isRecoverable(routeException)) {
            return null;
        }
        return new HttpEngine(this.client, this.userRequest, this.bufferRequestBody, this.callerWritesRequestBody, this.forWebSocket, close(), this.routeSelector, (RetryableSink) this.requestBodyOut, this.priorResponse);
    }

    public void releaseConnection() {
        Transport transport = this.transport;
        if (transport != null && this.connection != null) {
            transport.releaseConnectionOnIdle();
        }
        this.connection = null;
    }

    public boolean sameConnection(URL url) {
        URL url2 = this.userRequest.url();
        return url2.getHost().equals(url.getHost()) && Util.getEffectivePort(url2) == Util.getEffectivePort(url) && url2.getProtocol().equals(url.getProtocol());
    }

    public void sendRequest() {
        if (this.cacheStrategy != null) {
            return;
        }
        if (this.transport != null) {
            throw new IllegalStateException();
        }
        Request requestNetworkRequest = networkRequest(this.userRequest);
        InternalCache internalCache = Internal.instance.internalCache(this.client);
        Response response = internalCache != null ? internalCache.get(requestNetworkRequest) : null;
        CacheStrategy cacheStrategy = new CacheStrategy.Factory(System.currentTimeMillis(), requestNetworkRequest, response).get();
        this.cacheStrategy = cacheStrategy;
        this.networkRequest = cacheStrategy.networkRequest;
        this.cacheResponse = cacheStrategy.cacheResponse;
        if (internalCache != null) {
            internalCache.trackResponse(cacheStrategy);
        }
        if (response != null && this.cacheResponse == null) {
            Util.closeQuietly(response.body());
        }
        if (this.networkRequest == null) {
            if (this.connection != null) {
                Internal.instance.recycle(this.client.getConnectionPool(), this.connection);
                this.connection = null;
            }
            Response response2 = this.cacheResponse;
            if (response2 != null) {
                this.userResponse = response2.newBuilder().request(this.userRequest).priorResponse(stripBody(this.priorResponse)).cacheResponse(stripBody(this.cacheResponse)).build();
            } else {
                this.userResponse = new Response.Builder().request(this.userRequest).priorResponse(stripBody(this.priorResponse)).protocol(Protocol.HTTP_1_1).code(504).message("Unsatisfiable Request (only-if-cached)").body(EMPTY_BODY).build();
            }
            this.userResponse = unzip(this.userResponse);
            return;
        }
        if (this.connection == null) {
            connect();
        }
        this.transport = Internal.instance.newTransport(this.connection, this);
        if (this.callerWritesRequestBody && permitsRequestBody() && this.requestBodyOut == null) {
            long jContentLength = OkHeaders.contentLength(requestNetworkRequest);
            if (!this.bufferRequestBody) {
                this.transport.writeRequestHeaders(this.networkRequest);
                this.requestBodyOut = this.transport.createRequestBody(this.networkRequest, jContentLength);
            } else {
                if (jContentLength > 2147483647L) {
                    throw new IllegalStateException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for requests larger than 2 GiB.");
                }
                if (jContentLength == -1) {
                    this.requestBodyOut = new RetryableSink();
                } else {
                    this.transport.writeRequestHeaders(this.networkRequest);
                    this.requestBodyOut = new RetryableSink((int) jContentLength);
                }
            }
        }
    }

    public void writingRequestHeaders() {
        if (this.sentRequestMillis != -1) {
            throw new IllegalStateException();
        }
        this.sentRequestMillis = System.currentTimeMillis();
    }

    private boolean isRecoverable(IOException iOException) {
        return (!this.client.getRetryOnConnectionFailure() || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) ? false : true;
    }

    public HttpEngine recover(IOException iOException, dc3 dc3Var) {
        RouteSelector routeSelector = this.routeSelector;
        if (routeSelector != null && this.connection != null) {
            connectFailed(routeSelector, iOException);
        }
        boolean z = dc3Var == null || (dc3Var instanceof RetryableSink);
        RouteSelector routeSelector2 = this.routeSelector;
        if (routeSelector2 == null && this.connection == null) {
            return null;
        }
        if ((routeSelector2 == null || routeSelector2.hasNext()) && isRecoverable(iOException) && z) {
            return new HttpEngine(this.client, this.userRequest, this.bufferRequestBody, this.callerWritesRequestBody, this.forWebSocket, close(), this.routeSelector, (RetryableSink) dc3Var, this.priorResponse);
        }
        return null;
    }

    public HttpEngine recover(IOException iOException) {
        return recover(iOException, this.requestBodyOut);
    }
}
