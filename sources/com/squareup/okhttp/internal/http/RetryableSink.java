package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.internal.Util;
import defpackage.dc3;
import defpackage.fs;
import defpackage.ll3;
import defpackage.o12;
import defpackage.p12;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes2.dex */
public final class RetryableSink implements dc3 {
    private boolean closed;
    private final fs content;
    private final int limit;

    public RetryableSink(int i) {
        this.content = new fs();
        this.limit = i;
    }

    @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws ProtocolException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        if (this.content.b >= this.limit) {
            return;
        }
        StringBuilder sbA = p12.a("content-length promised ");
        sbA.append(this.limit);
        sbA.append(" bytes, but received ");
        sbA.append(this.content.b);
        throw new ProtocolException(sbA.toString());
    }

    public long contentLength() {
        return this.content.b;
    }

    @Override // defpackage.dc3, java.io.Flushable
    public void flush() {
    }

    @Override // defpackage.dc3
    public ll3 timeout() {
        return ll3.d;
    }

    @Override // defpackage.dc3
    public void write(fs fsVar, long j) throws ProtocolException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        Util.checkOffsetAndCount(fsVar.b, 0L, j);
        int i = this.limit;
        if (i != -1 && this.content.b > ((long) i) - j) {
            throw new ProtocolException(o12.a(p12.a("exceeded content-length limit of "), this.limit, " bytes"));
        }
        this.content.write(fsVar, j);
    }

    public void writeToSocket(dc3 dc3Var) {
        fs fsVar = new fs();
        fs fsVar2 = this.content;
        fsVar2.I(fsVar, 0L, fsVar2.b);
        dc3Var.write(fsVar, fsVar.b);
    }

    public RetryableSink() {
        this(-1);
    }
}
