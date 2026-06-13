package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class rt implements hd3 {
    public boolean a;
    public final /* synthetic */ js b;
    public final /* synthetic */ ut c;
    public final /* synthetic */ is d;

    public rt(js jsVar, ut utVar, is isVar) {
        this.b = jsVar;
        this.c = utVar;
        this.d = isVar;
    }

    @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.a) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (!ps3.l(this)) {
                this.a = true;
                this.c.abort();
            }
        }
        this.b.close();
    }

    @Override // defpackage.hd3
    public final long f(fs fsVar, long j) throws IOException {
        try {
            long jF = this.b.f(fsVar, j);
            if (jF != -1) {
                fsVar.I(this.d.h(), fsVar.b - jF, jF);
                this.d.w();
                return jF;
            }
            if (!this.a) {
                this.a = true;
                this.d.close();
            }
            return -1L;
        } catch (IOException e) {
            if (!this.a) {
                this.a = true;
                this.c.abort();
            }
            throw e;
        }
    }

    @Override // defpackage.hd3
    public final ll3 timeout() {
        return this.b.timeout();
    }
}
