package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public interface hd3 extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    long f(fs fsVar, long j);

    ll3 timeout();
}
