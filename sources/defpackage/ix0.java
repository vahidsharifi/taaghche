package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class ix0 extends j21 {
    public boolean b;

    public ix0(dc3 dc3Var) {
        super(dc3Var);
    }

    public void a() {
        throw null;
    }

    @Override // defpackage.j21, defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        try {
            super.close();
        } catch (IOException unused) {
            this.b = true;
            a();
        }
    }

    @Override // defpackage.j21, defpackage.dc3, java.io.Flushable
    public final void flush() {
        if (this.b) {
            return;
        }
        try {
            super.flush();
        } catch (IOException unused) {
            this.b = true;
            a();
        }
    }

    @Override // defpackage.j21, defpackage.dc3
    public final void write(fs fsVar, long j) throws EOFException {
        if (this.b) {
            fsVar.skip(j);
            return;
        }
        try {
            super.write(fsVar, j);
        } catch (IOException unused) {
            this.b = true;
            a();
        }
    }
}
