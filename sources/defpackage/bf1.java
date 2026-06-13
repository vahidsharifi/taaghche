package defpackage;

import androidx.exifinterface.media.ExifInterface;
import defpackage.he1;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class bf1 implements Closeable {
    public static final Logger g = Logger.getLogger(ne1.class.getName());
    public final is a;
    public final boolean b;
    public final fs c;
    public int d;
    public boolean e;
    public final he1.b f;

    public bf1(is isVar, boolean z) {
        this.a = isVar;
        this.b = z;
        fs fsVar = new fs();
        this.c = fsVar;
        this.f = new he1.b(fsVar);
        this.d = 16384;
    }

    public final void E(int i, long j) {
        while (j > 0) {
            int iMin = (int) Math.min(this.d, j);
            long j2 = iMin;
            j -= j2;
            b(i, iMin, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
            this.a.write(this.c, j2);
        }
    }

    public final synchronized void a(se4 se4Var) {
        if (this.e) {
            throw new IOException("closed");
        }
        int i = this.d;
        int i2 = se4Var.a;
        if ((i2 & 32) != 0) {
            i = ((int[]) se4Var.b)[5];
        }
        this.d = i;
        int i3 = i2 & 2;
        if ((i3 != 0 ? ((int[]) se4Var.b)[1] : -1) != -1) {
            this.f.c(i3 != 0 ? ((int[]) se4Var.b)[1] : -1);
        }
        b(0, 0, (byte) 4, (byte) 1);
        this.a.flush();
    }

    public final void b(int i, int i2, byte b, byte b2) {
        Logger logger = g;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(ne1.a(false, i, i2, b, b2));
        }
        int i3 = this.d;
        if (i2 > i3) {
            ne1.b("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i3), Integer.valueOf(i2));
            throw null;
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            ne1.b("reserved bit set: %s", Integer.valueOf(i));
            throw null;
        }
        is isVar = this.a;
        isVar.r((i2 >>> 16) & 255);
        isVar.r((i2 >>> 8) & 255);
        isVar.r(i2 & 255);
        this.a.r(b & ExifInterface.MARKER);
        this.a.r(b2 & ExifInterface.MARKER);
        this.a.o(i & Integer.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.e = true;
        this.a.close();
    }

    public final synchronized void data(boolean z, int i, fs fsVar, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        b(i, i2, (byte) 0, z ? (byte) 1 : (byte) 0);
        if (i2 > 0) {
            this.a.write(fsVar, i2);
        }
    }

    public final synchronized void flush() {
        if (this.e) {
            throw new IOException("closed");
        }
        this.a.flush();
    }

    public final synchronized void g(int i, int i2, byte[] bArr) {
        if (this.e) {
            throw new IOException("closed");
        }
        if (b.b(i2) == -1) {
            ne1.b("errorCode.httpCode == -1", new Object[0]);
            throw null;
        }
        b(0, bArr.length + 8, (byte) 7, (byte) 0);
        this.a.o(i);
        this.a.o(b.b(i2));
        if (bArr.length > 0) {
            this.a.write(bArr);
        }
        this.a.flush();
    }

    public final synchronized void ping(boolean z, int i, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        b(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
        this.a.o(i);
        this.a.o(i2);
        this.a.flush();
    }

    public final synchronized void windowUpdate(int i, long j) {
        if (this.e) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            ne1.b("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
            throw null;
        }
        b(i, 4, (byte) 8, (byte) 0);
        this.a.o((int) j);
        this.a.flush();
    }

    public final void x(boolean z, int i, List<v81> list) throws IOException {
        if (this.e) {
            throw new IOException("closed");
        }
        this.f.e(list);
        long j = this.c.b;
        int iMin = (int) Math.min(this.d, j);
        long j2 = iMin;
        byte b = j == j2 ? (byte) 4 : (byte) 0;
        if (z) {
            b = (byte) (b | 1);
        }
        b(i, iMin, (byte) 1, b);
        this.a.write(this.c, j2);
        if (j > j2) {
            E(i, j - j2);
        }
    }

    public final synchronized void y(int i, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        if (b.b(i2) == -1) {
            throw new IllegalArgumentException();
        }
        b(i, 4, (byte) 3, (byte) 0);
        this.a.o(b.b(i2));
        this.a.flush();
    }
}
