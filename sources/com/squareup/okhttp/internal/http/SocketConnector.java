package com.squareup.okhttp.internal.http;

import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import com.squareup.okhttp.Connection;
import com.squareup.okhttp.ConnectionPool;
import com.squareup.okhttp.Handshake;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.Route;
import com.squareup.okhttp.internal.Platform;
import com.squareup.okhttp.internal.Util;
import defpackage.hd3;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public class SocketConnector {
    private final Connection connection;
    private final ConnectionPool connectionPool;

    public SocketConnector(Connection connection, ConnectionPool connectionPool) {
        this.connection = connection;
        this.connectionPool = connectionPool;
    }

    private Socket connectRawSocket(int i, int i2, Route route) throws RouteException {
        Platform platform = Platform.get();
        try {
            Proxy proxy = route.getProxy();
            Socket socketCreateSocket = (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) ? route.getAddress().getSocketFactory().createSocket() : new Socket(proxy);
            socketCreateSocket.setSoTimeout(i);
            platform.connectSocket(socketCreateSocket, route.getSocketAddress(), i2);
            return socketCreateSocket;
        } catch (IOException e) {
            throw new RouteException(e);
        }
    }

    private void createTunnel(int i, int i2, Request request, Route route, Socket socket) throws RouteException {
        try {
            Request requestCreateTunnelRequest = createTunnelRequest(request);
            HttpConnection httpConnection = new HttpConnection(this.connectionPool, this.connection, socket);
            httpConnection.setTimeouts(i, i2);
            URL url = requestCreateTunnelRequest.url();
            String str = "CONNECT " + url.getHost() + ":" + Util.getEffectivePort(url) + " HTTP/1.1";
            do {
                httpConnection.writeRequest(requestCreateTunnelRequest.headers(), str);
                httpConnection.flush();
                Response responseBuild = httpConnection.readResponse().request(requestCreateTunnelRequest).build();
                long jContentLength = OkHeaders.contentLength(responseBuild);
                if (jContentLength == -1) {
                    jContentLength = 0;
                }
                hd3 hd3VarNewFixedLengthSource = httpConnection.newFixedLengthSource(jContentLength);
                Util.skipAll(hd3VarNewFixedLengthSource, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
                hd3VarNewFixedLengthSource.close();
                int iCode = responseBuild.code();
                if (iCode == 200) {
                    if (httpConnection.bufferSize() > 0) {
                        throw new IOException("TLS tunnel buffered too many bytes!");
                    }
                    return;
                } else {
                    if (iCode != 407) {
                        throw new IOException("Unexpected response code for CONNECT: " + responseBuild.code());
                    }
                    requestCreateTunnelRequest = OkHeaders.processAuthHeader(route.getAddress().getAuthenticator(), responseBuild, route.getProxy());
                }
            } while (requestCreateTunnelRequest != null);
            throw new IOException("Failed to authenticate with proxy");
        } catch (IOException e) {
            throw new RouteException(e);
        }
    }

    private Request createTunnelRequest(Request request) {
        String str;
        String host = request.url().getHost();
        int effectivePort = Util.getEffectivePort(request.url());
        if (effectivePort == Util.getDefaultPort("https")) {
            str = host;
        } else {
            str = host + ":" + effectivePort;
        }
        Request.Builder builderHeader = new Request.Builder().url(new URL("https", host, effectivePort, "/")).header("Host", str).header("Proxy-Connection", "Keep-Alive");
        String strHeader = request.header(AbstractSpiCall.HEADER_USER_AGENT);
        if (strHeader != null) {
            builderHeader.header(AbstractSpiCall.HEADER_USER_AGENT, strHeader);
        }
        String strHeader2 = request.header("Proxy-Authorization");
        if (strHeader2 != null) {
            builderHeader.header("Proxy-Authorization", strHeader2);
        }
        return builderHeader.build();
    }

    public ConnectedSocket connectCleartext(int i, int i2, Route route) {
        return new ConnectedSocket(route, connectRawSocket(i2, i, route));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008d A[Catch: IOException -> 0x00fb, TryCatch #2 {IOException -> 0x00fb, blocks: (B:8:0x0042, B:19:0x0078, B:21:0x008d, B:23:0x00a2, B:24:0x00f5, B:26:0x00f7, B:27:0x00fa, B:9:0x004a, B:11:0x0050, B:12:0x005b, B:14:0x006c, B:16:0x0072), top: B:50:0x0042, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2 A[Catch: IOException -> 0x00fb, TryCatch #2 {IOException -> 0x00fb, blocks: (B:8:0x0042, B:19:0x0078, B:21:0x008d, B:23:0x00a2, B:24:0x00f5, B:26:0x00f7, B:27:0x00fa, B:9:0x004a, B:11:0x0050, B:12:0x005b, B:14:0x006c, B:16:0x0072), top: B:50:0x0042, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.squareup.okhttp.internal.http.SocketConnector.ConnectedSocket connectTls(int r17, int r18, int r19, com.squareup.okhttp.Request r20, com.squareup.okhttp.Route r21, java.util.List<com.squareup.okhttp.ConnectionSpec> r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.http.SocketConnector.connectTls(int, int, int, com.squareup.okhttp.Request, com.squareup.okhttp.Route, java.util.List, boolean):com.squareup.okhttp.internal.http.SocketConnector$ConnectedSocket");
    }

    public static class ConnectedSocket {
        public final Protocol alpnProtocol;
        public final Handshake handshake;
        public final Route route;
        public final Socket socket;

        public ConnectedSocket(Route route, Socket socket) {
            this.route = route;
            this.socket = socket;
            this.alpnProtocol = null;
            this.handshake = null;
        }

        public ConnectedSocket(Route route, SSLSocket sSLSocket, Protocol protocol, Handshake handshake) {
            this.route = route;
            this.socket = sSLSocket;
            this.alpnProtocol = protocol;
            this.handshake = handshake;
        }
    }
}
