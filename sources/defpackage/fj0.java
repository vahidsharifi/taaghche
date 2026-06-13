package defpackage;

import java.nio.charset.Charset;
import java.util.logging.Logger;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes3.dex */
public final class fj0 implements dc3 {
    public final is a;
    public final Deflater b;
    public boolean c;

    public fj0(dc3 dc3Var, Deflater deflater) {
        Logger logger = sb2.a;
        this.a = new sq2(dc3Var);
        this.b = deflater;
    }

    @IgnoreJRERequirement
    public final void a(boolean z) {
        t53 t53VarK0;
        int iDeflate;
        fs fsVarH = this.a.h();
        while (true) {
            t53VarK0 = fsVarH.k0(1);
            if (z) {
                Deflater deflater = this.b;
                byte[] bArr = t53VarK0.a;
                int i = t53VarK0.c;
                iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
            } else {
                Deflater deflater2 = this.b;
                byte[] bArr2 = t53VarK0.a;
                int i2 = t53VarK0.c;
                iDeflate = deflater2.deflate(bArr2, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                t53VarK0.c += iDeflate;
                fsVarH.b += (long) iDeflate;
                this.a.w();
            } else if (this.b.needsInput()) {
                break;
            }
        }
        if (t53VarK0.b == t53VarK0.c) {
            fsVarH.a = t53VarK0.a();
            y53.k(t53VarK0);
        }
    }

    @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.c) {
            return;
        }
        Throwable th = null;
        try {
            this.b.finish();
            a(false);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.b.end();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        try {
            this.a.close();
        } catch (Throwable th4) {
            if (th == null) {
                th = th4;
            }
        }
        this.c = true;
        if (th == null) {
            return;
        }
        Charset charset = qs3.a;
        throw th;
    }

    @Override // defpackage.dc3, java.io.Flushable
    public final void flush() {
        a(true);
        this.a.flush();
    }

    @Override // defpackage.dc3
    public final ll3 timeout() {
        return this.a.timeout();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("DeflaterSink(");
        sbA.append(this.a);
        sbA.append(")");
        return sbA.toString();
    }

    @Override // defpackage.dc3
    public final void write(fs fsVar, long j) {
        qs3.a(fsVar.b, 0L, j);
        while (j > 0) {
            t53 t53Var = fsVar.a;
            int iMin = (int) Math.min(j, t53Var.c - t53Var.b);
            this.b.setInput(t53Var.a, t53Var.b, iMin);
            a(false);
            long j2 = iMin;
            fsVar.b -= j2;
            int i = t53Var.b + iMin;
            t53Var.b = i;
            if (i == t53Var.c) {
                fsVar.a = t53Var.a();
                y53.k(t53Var);
            }
            j -= j2;
        }
    }
}
