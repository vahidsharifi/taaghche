package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ef1 implements cf1 {
    public final cf1 a;

    public ef1(cf1 cf1Var) {
        this.a = cf1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // defpackage.cf1
    public void i() {
        this.a.i();
    }
}
