package defpackage;

import ir.taaghche.native_libs.ddcache;
import ir.taaghche.native_libs.native_libsJNI;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class q53 extends OutputStream {
    public ddcache a;

    public q53(String str, String str2) {
        this.a = new ddcache(str, str2);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ddcache ddcacheVar = this.a;
        native_libsJNI.F43a6bac6ee37673b9f7b039f95ca4076(ddcacheVar.a, ddcacheVar);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        ddcache ddcacheVar = this.a;
        native_libsJNI.Fb985e36a0a7e565e4aca791c53521d2a(ddcacheVar.a, ddcacheVar);
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        ddcache ddcacheVar = this.a;
        native_libsJNI.F1184b983b6504201a95b081354fea0b4(ddcacheVar.a, ddcacheVar, (char) i);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        ddcache ddcacheVar = this.a;
        native_libsJNI.F4327cf1a683316ba56793ccee9118fd1(ddcacheVar.a, ddcacheVar, bArr, bArr != null ? bArr.length : 0);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        ddcache ddcacheVar = this.a;
        native_libsJNI.Fcd13eeafd9e9f7f495598b03688bbe1a(ddcacheVar.a, ddcacheVar, bArr, bArr != null ? bArr.length : 0, i, i2);
    }
}
