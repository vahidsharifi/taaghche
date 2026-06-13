package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.Connection;
import com.squareup.okhttp.ConnectionPool;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.Response;
import com.squareup.okhttp.internal.Internal;
import com.squareup.okhttp.internal.Util;
import defpackage.dc3;
import defpackage.fs;
import defpackage.hd3;
import defpackage.is;
import defpackage.js;
import defpackage.l21;
import defpackage.ll3;
import defpackage.p12;
import defpackage.sb2;
import defpackage.sq2;
import defpackage.tq2;
import defpackage.v1;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class HttpConnection {
    private static final int ON_IDLE_CLOSE = 2;
    private static final int ON_IDLE_HOLD = 0;
    private static final int ON_IDLE_POOL = 1;
    private static final int STATE_CLOSED = 6;
    private static final int STATE_IDLE = 0;
    private static final int STATE_OPEN_REQUEST_BODY = 1;
    private static final int STATE_OPEN_RESPONSE_BODY = 4;
    private static final int STATE_READING_RESPONSE_BODY = 5;
    private static final int STATE_READ_RESPONSE_HEADERS = 3;
    private static final int STATE_WRITING_REQUEST_BODY = 2;
    private final Connection connection;
    private final ConnectionPool pool;
    private final is sink;
    private final Socket socket;
    private final js source;
    private int state = 0;
    private int onIdle = 0;

    public abstract class a implements hd3 {
        public final l21 a;
        public boolean b;

        public a() {
            this.a = new l21(HttpConnection.this.source.timeout());
        }

        public final void a(boolean z) throws IOException {
            if (HttpConnection.this.state != 5) {
                StringBuilder sbA = p12.a("state: ");
                sbA.append(HttpConnection.this.state);
                throw new IllegalStateException(sbA.toString());
            }
            HttpConnection.this.detachTimeout(this.a);
            HttpConnection.this.state = 0;
            if (z && HttpConnection.this.onIdle == 1) {
                HttpConnection.this.onIdle = 0;
                Internal.instance.recycle(HttpConnection.this.pool, HttpConnection.this.connection);
            } else if (HttpConnection.this.onIdle == 2) {
                HttpConnection.this.state = 6;
                HttpConnection.this.connection.getSocket().close();
            }
        }

        public final void b() {
            Util.closeQuietly(HttpConnection.this.connection.getSocket());
            HttpConnection.this.state = 6;
        }

        @Override // defpackage.hd3
        public final ll3 timeout() {
            return this.a;
        }
    }

    public final class b implements dc3 {
        public final l21 a;
        public boolean b;

        public b() {
            this.a = new l21(HttpConnection.this.sink.timeout());
        }

        @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.b) {
                return;
            }
            this.b = true;
            HttpConnection.this.sink.C("0\r\n\r\n");
            HttpConnection.this.detachTimeout(this.a);
            HttpConnection.this.state = 3;
        }

        @Override // defpackage.dc3, java.io.Flushable
        public final synchronized void flush() {
            if (this.b) {
                return;
            }
            HttpConnection.this.sink.flush();
        }

        @Override // defpackage.dc3
        public final ll3 timeout() {
            return this.a;
        }

        @Override // defpackage.dc3
        public final void write(fs fsVar, long j) {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            HttpConnection.this.sink.H(j);
            HttpConnection.this.sink.C("\r\n");
            HttpConnection.this.sink.write(fsVar, j);
            HttpConnection.this.sink.C("\r\n");
        }
    }

    public class c extends a {
        public long d;
        public boolean e;
        public final HttpEngine f;

        public c(HttpEngine httpEngine) {
            super();
            this.d = -1L;
            this.e = true;
            this.f = httpEngine;
        }

        @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.b) {
                return;
            }
            if (this.e && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                b();
            }
            this.b = true;
        }

        @Override // defpackage.hd3
        public final long f(fs fsVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (!this.e) {
                return -1L;
            }
            long j2 = this.d;
            if (j2 == 0 || j2 == -1) {
                if (j2 != -1) {
                    HttpConnection.this.source.K();
                }
                try {
                    this.d = HttpConnection.this.source.U();
                    String strTrim = HttpConnection.this.source.K().trim();
                    if (this.d < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.d + strTrim + "\"");
                    }
                    if (this.d == 0) {
                        this.e = false;
                        Headers.Builder builder = new Headers.Builder();
                        HttpConnection.this.readHeaders(builder);
                        this.f.receiveHeaders(builder.build());
                        a(true);
                    }
                    if (!this.e) {
                        return -1L;
                    }
                } catch (NumberFormatException e) {
                    throw new ProtocolException(e.getMessage());
                }
            }
            long jF = HttpConnection.this.source.f(fsVar, Math.min(j, this.d));
            if (jF != -1) {
                this.d -= jF;
                return jF;
            }
            b();
            throw new IOException("unexpected end of stream");
        }
    }

    public final class d implements dc3 {
        public final l21 a;
        public boolean b;
        public long c;

        public d(long j) {
            this.a = new l21(HttpConnection.this.sink.timeout());
            this.c = j;
        }

        @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws ProtocolException {
            if (this.b) {
                return;
            }
            this.b = true;
            if (this.c > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            HttpConnection.this.detachTimeout(this.a);
            HttpConnection.this.state = 3;
        }

        @Override // defpackage.dc3, java.io.Flushable
        public final void flush() {
            if (this.b) {
                return;
            }
            HttpConnection.this.sink.flush();
        }

        @Override // defpackage.dc3
        public final ll3 timeout() {
            return this.a;
        }

        @Override // defpackage.dc3
        public final void write(fs fsVar, long j) throws ProtocolException {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            Util.checkOffsetAndCount(fsVar.b, 0L, j);
            if (j <= this.c) {
                HttpConnection.this.sink.write(fsVar, j);
                this.c -= j;
            } else {
                StringBuilder sbA = p12.a("expected ");
                sbA.append(this.c);
                sbA.append(" bytes but received ");
                sbA.append(j);
                throw new ProtocolException(sbA.toString());
            }
        }
    }

    public class e extends a {
        public long d;

        public e(long j) throws IOException {
            super();
            this.d = j;
            if (j == 0) {
                a(true);
            }
        }

        @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.b) {
                return;
            }
            if (this.d != 0 && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                b();
            }
            this.b = true;
        }

        @Override // defpackage.hd3
        public final long f(fs fsVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (this.d == 0) {
                return -1L;
            }
            long jF = HttpConnection.this.source.f(fsVar, Math.min(this.d, j));
            if (jF == -1) {
                b();
                throw new ProtocolException("unexpected end of stream");
            }
            long j2 = this.d - jF;
            this.d = j2;
            if (j2 == 0) {
                a(true);
            }
            return jF;
        }
    }

    public class f extends a {
        public boolean d;

        public f() {
            super();
        }

        @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.b) {
                return;
            }
            if (!this.d) {
                b();
            }
            this.b = true;
        }

        @Override // defpackage.hd3
        public final long f(fs fsVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (this.d) {
                return -1L;
            }
            long jF = HttpConnection.this.source.f(fsVar, j);
            if (jF != -1) {
                return jF;
            }
            this.d = true;
            a(false);
            return -1L;
        }
    }

    public HttpConnection(ConnectionPool connectionPool, Connection connection, Socket socket) {
        this.pool = connectionPool;
        this.connection = connection;
        this.socket = socket;
        this.source = new tq2(sb2.i(socket));
        this.sink = new sq2(sb2.e(socket));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void detachTimeout(l21 l21Var) {
        ll3 ll3Var = l21Var.e;
        l21Var.e = ll3.d;
        ll3Var.a();
        ll3Var.b();
    }

    public long bufferSize() {
        return this.source.h().b;
    }

    public void closeIfOwnedBy(Object obj) {
        Internal.instance.closeIfOwnedBy(this.connection, obj);
    }

    public void closeOnIdle() throws IOException {
        this.onIdle = 2;
        if (this.state == 0) {
            this.state = 6;
            this.connection.getSocket().close();
        }
    }

    public void flush() {
        this.sink.flush();
    }

    public boolean isClosed() {
        return this.state == 6;
    }

    public boolean isReadable() {
        try {
            int soTimeout = this.socket.getSoTimeout();
            try {
                this.socket.setSoTimeout(1);
                return !this.source.q();
            } finally {
                this.socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public dc3 newChunkedSink() {
        if (this.state == 1) {
            this.state = 2;
            return new b();
        }
        StringBuilder sbA = p12.a("state: ");
        sbA.append(this.state);
        throw new IllegalStateException(sbA.toString());
    }

    public hd3 newChunkedSource(HttpEngine httpEngine) {
        if (this.state == 4) {
            this.state = 5;
            return new c(httpEngine);
        }
        StringBuilder sbA = p12.a("state: ");
        sbA.append(this.state);
        throw new IllegalStateException(sbA.toString());
    }

    public dc3 newFixedLengthSink(long j) {
        if (this.state == 1) {
            this.state = 2;
            return new d(j);
        }
        StringBuilder sbA = p12.a("state: ");
        sbA.append(this.state);
        throw new IllegalStateException(sbA.toString());
    }

    public hd3 newFixedLengthSource(long j) {
        if (this.state == 4) {
            this.state = 5;
            return new e(j);
        }
        StringBuilder sbA = p12.a("state: ");
        sbA.append(this.state);
        throw new IllegalStateException(sbA.toString());
    }

    public hd3 newUnknownLengthSource() {
        if (this.state == 4) {
            this.state = 5;
            return new f();
        }
        StringBuilder sbA = p12.a("state: ");
        sbA.append(this.state);
        throw new IllegalStateException(sbA.toString());
    }

    public void poolOnIdle() {
        this.onIdle = 1;
        if (this.state == 0) {
            this.onIdle = 0;
            Internal.instance.recycle(this.pool, this.connection);
        }
    }

    public is rawSink() {
        return this.sink;
    }

    public js rawSource() {
        return this.source;
    }

    public void readHeaders(Headers.Builder builder) {
        while (true) {
            String strK = this.source.K();
            if (strK.length() == 0) {
                return;
            } else {
                Internal.instance.addLenient(builder, strK);
            }
        }
    }

    public Response.Builder readResponse() throws IOException {
        StatusLine statusLine;
        Response.Builder builderMessage;
        int i = this.state;
        if (i != 1 && i != 3) {
            StringBuilder sbA = p12.a("state: ");
            sbA.append(this.state);
            throw new IllegalStateException(sbA.toString());
        }
        do {
            try {
                statusLine = StatusLine.parse(this.source.K());
                builderMessage = new Response.Builder().protocol(statusLine.protocol).code(statusLine.code).message(statusLine.message);
                Headers.Builder builder = new Headers.Builder();
                readHeaders(builder);
                builder.add(OkHeaders.SELECTED_PROTOCOL, statusLine.protocol.toString());
                builderMessage.headers(builder.build());
            } catch (EOFException e2) {
                StringBuilder sbA2 = p12.a("unexpected end of stream on ");
                sbA2.append(this.connection);
                sbA2.append(" (recycle count=");
                sbA2.append(Internal.instance.recycleCount(this.connection));
                sbA2.append(")");
                IOException iOException = new IOException(sbA2.toString());
                iOException.initCause(e2);
                throw iOException;
            }
        } while (statusLine.code == 100);
        this.state = 4;
        return builderMessage;
    }

    public void setTimeouts(int i, int i2) {
        if (i != 0) {
            ll3 ll3VarTimeout = this.source.timeout();
            long j = i;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            ll3VarTimeout.g(j);
        }
        if (i2 != 0) {
            ll3 ll3VarTimeout2 = this.sink.timeout();
            long j2 = i2;
            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
            ll3VarTimeout2.g(j2);
        }
    }

    public void writeRequest(Headers headers, String str) {
        if (this.state != 0) {
            StringBuilder sbA = p12.a("state: ");
            sbA.append(this.state);
            throw new IllegalStateException(sbA.toString());
        }
        this.sink.C(str).C("\r\n");
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            this.sink.C(headers.name(i)).C(": ").C(headers.value(i)).C("\r\n");
        }
        this.sink.C("\r\n");
        this.state = 1;
    }

    public void writeRequestBody(RetryableSink retryableSink) {
        if (this.state == 1) {
            this.state = 3;
            retryableSink.writeToSocket(this.sink);
        } else {
            StringBuilder sbA = p12.a("state: ");
            sbA.append(this.state);
            throw new IllegalStateException(sbA.toString());
        }
    }
}
