package com.squareup.okhttp.internal.spdy;

import defpackage.dc3;
import defpackage.fs;
import defpackage.hd3;
import defpackage.js;
import defpackage.ll3;
import defpackage.p12;
import defpackage.ud;
import defpackage.v1;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class SpdyStream {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public long bytesLeftInWriteWindow;
    private final SpdyConnection connection;
    private final int id;
    private final List<Header> requestHeaders;
    private List<Header> responseHeaders;
    public final a sink;
    private final b source;
    public long unacknowledgedBytesRead = 0;
    private final c readTimeout = new c();
    private final c writeTimeout = new c();
    private ErrorCode errorCode = null;

    public final class a implements dc3 {
        public final fs a = new fs();
        public boolean b;
        public boolean c;

        public a() {
        }

        public final void a(boolean z) throws InterruptedIOException {
            long jMin;
            SpdyStream spdyStream;
            synchronized (SpdyStream.this) {
                SpdyStream.this.writeTimeout.i();
                while (true) {
                    try {
                        SpdyStream spdyStream2 = SpdyStream.this;
                        if (spdyStream2.bytesLeftInWriteWindow > 0 || this.c || this.b || spdyStream2.errorCode != null) {
                            break;
                        } else {
                            SpdyStream.this.waitForIo();
                        }
                    } finally {
                    }
                }
                SpdyStream.this.writeTimeout.o();
                SpdyStream.this.checkOutNotClosed();
                jMin = Math.min(SpdyStream.this.bytesLeftInWriteWindow, this.a.b);
                spdyStream = SpdyStream.this;
                spdyStream.bytesLeftInWriteWindow -= jMin;
            }
            spdyStream.writeTimeout.i();
            try {
                SpdyStream.this.connection.writeData(SpdyStream.this.id, z && jMin == this.a.b, this.a, jMin);
            } finally {
            }
        }

        @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws InterruptedIOException {
            synchronized (SpdyStream.this) {
                if (this.b) {
                    return;
                }
                SpdyStream spdyStream = SpdyStream.this;
                if (!spdyStream.sink.c) {
                    if (this.a.b > 0) {
                        while (this.a.b > 0) {
                            a(true);
                        }
                    } else {
                        spdyStream.connection.writeData(SpdyStream.this.id, true, null, 0L);
                    }
                }
                synchronized (SpdyStream.this) {
                    this.b = true;
                }
                SpdyStream.this.connection.flush();
                SpdyStream.this.cancelStreamIfNecessary();
            }
        }

        @Override // defpackage.dc3, java.io.Flushable
        public final void flush() throws InterruptedIOException {
            synchronized (SpdyStream.this) {
                SpdyStream.this.checkOutNotClosed();
            }
            while (this.a.b > 0) {
                a(false);
                SpdyStream.this.connection.flush();
            }
        }

        @Override // defpackage.dc3
        public final ll3 timeout() {
            return SpdyStream.this.writeTimeout;
        }

        @Override // defpackage.dc3
        public final void write(fs fsVar, long j) throws InterruptedIOException {
            this.a.write(fsVar, j);
            while (this.a.b >= 16384) {
                a(false);
            }
        }
    }

    public final class b implements hd3 {
        public final fs a = new fs();
        public final fs b = new fs();
        public final long c;
        public boolean d;
        public boolean e;

        public b(long j) {
            this.c = j;
        }

        public final void a() throws IOException {
            if (this.d) {
                throw new IOException("stream closed");
            }
            if (SpdyStream.this.errorCode == null) {
                return;
            }
            StringBuilder sbA = p12.a("stream was reset: ");
            sbA.append(SpdyStream.this.errorCode);
            throw new IOException(sbA.toString());
        }

        public final void b() throws InterruptedIOException {
            SpdyStream.this.readTimeout.i();
            while (this.b.b == 0 && !this.e && !this.d && SpdyStream.this.errorCode == null) {
                try {
                    SpdyStream.this.waitForIo();
                } finally {
                    SpdyStream.this.readTimeout.o();
                }
            }
        }

        @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            synchronized (SpdyStream.this) {
                this.d = true;
                this.b.b();
                SpdyStream.this.notifyAll();
            }
            SpdyStream.this.cancelStreamIfNecessary();
        }

        @Override // defpackage.hd3
        public final long f(fs fsVar, long j) {
            if (j < 0) {
                throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
            }
            synchronized (SpdyStream.this) {
                b();
                a();
                fs fsVar2 = this.b;
                long j2 = fsVar2.b;
                if (j2 == 0) {
                    return -1L;
                }
                long jF = fsVar2.f(fsVar, Math.min(j, j2));
                SpdyStream spdyStream = SpdyStream.this;
                long j3 = spdyStream.unacknowledgedBytesRead + jF;
                spdyStream.unacknowledgedBytesRead = j3;
                if (j3 >= spdyStream.connection.okHttpSettings.getInitialWindowSize(65536) / 2) {
                    SpdyStream.this.connection.writeWindowUpdateLater(SpdyStream.this.id, SpdyStream.this.unacknowledgedBytesRead);
                    SpdyStream.this.unacknowledgedBytesRead = 0L;
                }
                synchronized (SpdyStream.this.connection) {
                    SpdyStream.this.connection.unacknowledgedBytesRead += jF;
                    if (SpdyStream.this.connection.unacknowledgedBytesRead >= SpdyStream.this.connection.okHttpSettings.getInitialWindowSize(65536) / 2) {
                        SpdyStream.this.connection.writeWindowUpdateLater(0, SpdyStream.this.connection.unacknowledgedBytesRead);
                        SpdyStream.this.connection.unacknowledgedBytesRead = 0L;
                    }
                }
                return jF;
            }
        }

        @Override // defpackage.hd3
        public final ll3 timeout() {
            return SpdyStream.this.readTimeout;
        }
    }

    public class c extends ud {
        public c() {
        }

        @Override // defpackage.ud
        public final void n() {
            SpdyStream.this.closeLater(ErrorCode.CANCEL);
        }

        public final void o() throws InterruptedIOException {
            if (l()) {
                throw new InterruptedIOException("timeout");
            }
        }
    }

    public SpdyStream(int i, SpdyConnection spdyConnection, boolean z, boolean z2, List<Header> list) {
        if (spdyConnection == null) {
            throw new NullPointerException("connection == null");
        }
        if (list == null) {
            throw new NullPointerException("requestHeaders == null");
        }
        this.id = i;
        this.connection = spdyConnection;
        this.bytesLeftInWriteWindow = spdyConnection.peerSettings.getInitialWindowSize(65536);
        b bVar = new b(spdyConnection.okHttpSettings.getInitialWindowSize(65536));
        this.source = bVar;
        a aVar = new a();
        this.sink = aVar;
        bVar.e = z2;
        aVar.c = z;
        this.requestHeaders = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void cancelStreamIfNecessary() {
        /*
            r2 = this;
            monitor-enter(r2)
            com.squareup.okhttp.internal.spdy.SpdyStream$b r0 = r2.source     // Catch: java.lang.Throwable -> L2f
            boolean r1 = r0.e     // Catch: java.lang.Throwable -> L2f
            if (r1 != 0) goto L17
            boolean r0 = r0.d     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L17
            com.squareup.okhttp.internal.spdy.SpdyStream$a r0 = r2.sink     // Catch: java.lang.Throwable -> L2f
            boolean r1 = r0.c     // Catch: java.lang.Throwable -> L2f
            if (r1 != 0) goto L15
            boolean r0 = r0.b     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L17
        L15:
            r0 = 1
            goto L18
        L17:
            r0 = 0
        L18:
            boolean r1 = r2.isOpen()     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L25
            com.squareup.okhttp.internal.spdy.ErrorCode r0 = com.squareup.okhttp.internal.spdy.ErrorCode.CANCEL
            r2.close(r0)
            goto L2e
        L25:
            if (r1 != 0) goto L2e
            com.squareup.okhttp.internal.spdy.SpdyConnection r0 = r2.connection
            int r1 = r2.id
            r0.removeStream(r1)
        L2e:
            return
        L2f:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.SpdyStream.cancelStreamIfNecessary():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkOutNotClosed() throws IOException {
        a aVar = this.sink;
        if (aVar.b) {
            throw new IOException("stream closed");
        }
        if (aVar.c) {
            throw new IOException("stream finished");
        }
        if (this.errorCode == null) {
            return;
        }
        StringBuilder sbA = p12.a("stream was reset: ");
        sbA.append(this.errorCode);
        throw new IOException(sbA.toString());
    }

    private boolean closeInternal(ErrorCode errorCode) {
        synchronized (this) {
            if (this.errorCode != null) {
                return false;
            }
            if (this.source.e && this.sink.c) {
                return false;
            }
            this.errorCode = errorCode;
            notifyAll();
            this.connection.removeStream(this.id);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void waitForIo() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    public void addBytesToWriteWindow(long j) {
        this.bytesLeftInWriteWindow += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public void close(ErrorCode errorCode) {
        if (closeInternal(errorCode)) {
            this.connection.writeSynReset(this.id, errorCode);
        }
    }

    public void closeLater(ErrorCode errorCode) {
        if (closeInternal(errorCode)) {
            this.connection.writeSynResetLater(this.id, errorCode);
        }
    }

    public SpdyConnection getConnection() {
        return this.connection;
    }

    public synchronized ErrorCode getErrorCode() {
        return this.errorCode;
    }

    public int getId() {
        return this.id;
    }

    public List<Header> getRequestHeaders() {
        return this.requestHeaders;
    }

    public synchronized List<Header> getResponseHeaders() {
        List<Header> list;
        this.readTimeout.i();
        while (this.responseHeaders == null && this.errorCode == null) {
            try {
                waitForIo();
            } catch (Throwable th) {
                this.readTimeout.o();
                throw th;
            }
        }
        this.readTimeout.o();
        list = this.responseHeaders;
        if (list == null) {
            throw new IOException("stream was reset: " + this.errorCode);
        }
        return list;
    }

    public dc3 getSink() {
        synchronized (this) {
            if (this.responseHeaders == null && !isLocallyInitiated()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.sink;
    }

    public hd3 getSource() {
        return this.source;
    }

    public boolean isLocallyInitiated() {
        return this.connection.client == ((this.id & 1) == 1);
    }

    public synchronized boolean isOpen() {
        if (this.errorCode != null) {
            return false;
        }
        b bVar = this.source;
        if (bVar.e || bVar.d) {
            a aVar = this.sink;
            if (aVar.c || aVar.b) {
                if (this.responseHeaders != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public ll3 readTimeout() {
        return this.readTimeout;
    }

    public void receiveData(js jsVar, int i) {
        boolean z;
        boolean z2;
        b bVar = this.source;
        long j = i;
        bVar.getClass();
        while (j > 0) {
            synchronized (SpdyStream.this) {
                z = bVar.e;
                z2 = bVar.b.b + j > bVar.c;
            }
            if (z2) {
                jsVar.skip(j);
                SpdyStream.this.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
                return;
            }
            if (z) {
                jsVar.skip(j);
                return;
            }
            long jF = jsVar.f(bVar.a, j);
            if (jF == -1) {
                throw new EOFException();
            }
            j -= jF;
            synchronized (SpdyStream.this) {
                fs fsVar = bVar.b;
                boolean z3 = fsVar.b == 0;
                fsVar.v(bVar.a);
                if (z3) {
                    SpdyStream.this.notifyAll();
                }
            }
        }
    }

    public void receiveFin() {
        boolean zIsOpen;
        synchronized (this) {
            this.source.e = true;
            zIsOpen = isOpen();
            notifyAll();
        }
        if (zIsOpen) {
            return;
        }
        this.connection.removeStream(this.id);
    }

    public void receiveHeaders(List<Header> list, HeadersMode headersMode) {
        ErrorCode errorCode = null;
        boolean zIsOpen = true;
        synchronized (this) {
            if (this.responseHeaders == null) {
                if (headersMode.failIfHeadersAbsent()) {
                    errorCode = ErrorCode.PROTOCOL_ERROR;
                } else {
                    this.responseHeaders = list;
                    zIsOpen = isOpen();
                    notifyAll();
                }
            } else if (headersMode.failIfHeadersPresent()) {
                errorCode = ErrorCode.STREAM_IN_USE;
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.responseHeaders);
                arrayList.addAll(list);
                this.responseHeaders = arrayList;
            }
        }
        if (errorCode != null) {
            closeLater(errorCode);
        } else {
            if (zIsOpen) {
                return;
            }
            this.connection.removeStream(this.id);
        }
    }

    public synchronized void receiveRstStream(ErrorCode errorCode) {
        if (this.errorCode == null) {
            this.errorCode = errorCode;
            notifyAll();
        }
    }

    public void reply(List<Header> list, boolean z) {
        boolean z2 = false;
        synchronized (this) {
            try {
                if (list == null) {
                    throw new NullPointerException("responseHeaders == null");
                }
                if (this.responseHeaders != null) {
                    throw new IllegalStateException("reply already sent");
                }
                this.responseHeaders = list;
                if (!z) {
                    this.sink.c = true;
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.connection.writeSynReply(this.id, z2, list);
        if (z2) {
            this.connection.flush();
        }
    }

    public ll3 writeTimeout() {
        return this.writeTimeout;
    }
}
