package defpackage;

import ir.taaghche.native_libs.native_libsJNI;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class p53 extends InputStream {
    public wf2 a;

    public p53(String str, String str2) {
        this.a = new wf2(str, str2);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a.a()) {
            return;
        }
        wf2 wf2Var = this.a;
        native_libsJNI.Fe02c3524bed003769fc0cc27b545049f(wf2Var.a, wf2Var);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        wf2 wf2Var = this.a;
        return native_libsJNI.Fc6a945b2fced335b81b1e587db13fd9c(wf2Var.a, wf2Var);
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.a.a()) {
            throw new IOException("Broken Book Stream Object");
        }
        wf2 wf2Var = this.a;
        return native_libsJNI.F48ec53f579440e5fed6e68a4486429c0(wf2Var.a, wf2Var);
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        if (this.a.a()) {
            throw new IOException("Broken Book Stream Object");
        }
        wf2 wf2Var = this.a;
        native_libsJNI.F9ca6ba6162e6e70106649fae78dfd84c(wf2Var.a, wf2Var);
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        if (this.a.a()) {
            throw new IOException("Broken Book Stream Object");
        }
        wf2 wf2Var = this.a;
        return native_libsJNI.F4b3cae330171bf8380de822b3f75b4dc(wf2Var.a, wf2Var, j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        if (!this.a.a()) {
            wf2 wf2Var = this.a;
            return native_libsJNI.F8dbbc041e95a5e3aaa00986262480d1c(wf2Var.a, wf2Var, bArr, bArr != null ? bArr.length : 0);
        }
        throw new IOException("Broken Book Stream Object");
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (!this.a.a()) {
            wf2 wf2Var = this.a;
            return native_libsJNI.Fceafca22ffa7db769753f1c2561a8ef2(wf2Var.a, wf2Var, bArr, bArr != null ? bArr.length : 0, i, i2);
        }
        throw new IOException("Broken Book Stream Object");
    }
}
