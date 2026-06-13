package defpackage;

import androidx.exifinterface.media.ExifInterface;
import defpackage.he1;
import defpackage.qe1;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import qe1.e;

/* JADX INFO: loaded from: classes3.dex */
public final class ze1 implements Closeable {
    public static final Logger e = Logger.getLogger(ne1.class.getName());
    public final js a;
    public final a b;
    public final boolean c;
    public final he1.a d;

    public static final class a implements hd3 {
        public final js a;
        public int b;
        public byte c;
        public int d;
        public int e;
        public short f;

        public a(js jsVar) {
            this.a = jsVar;
        }

        @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // defpackage.hd3
        public final long f(fs fsVar, long j) {
            int i;
            int i2;
            do {
                int i3 = this.e;
                if (i3 != 0) {
                    long jF = this.a.f(fsVar, Math.min(j, i3));
                    if (jF == -1) {
                        return -1L;
                    }
                    this.e = (int) (((long) this.e) - jF);
                    return jF;
                }
                this.a.skip(this.f);
                this.f = (short) 0;
                if ((this.c & 4) != 0) {
                    return -1L;
                }
                i = this.d;
                int iE = ze1.E(this.a);
                this.e = iE;
                this.b = iE;
                byte b = (byte) (this.a.readByte() & ExifInterface.MARKER);
                this.c = (byte) (this.a.readByte() & ExifInterface.MARKER);
                Logger logger = ze1.e;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(ne1.a(true, this.d, this.b, b, this.c));
                }
                i2 = this.a.readInt() & Integer.MAX_VALUE;
                this.d = i2;
                if (b != 9) {
                    ne1.c("%s != TYPE_CONTINUATION", Byte.valueOf(b));
                    throw null;
                }
            } while (i2 == i);
            ne1.c("TYPE_CONTINUATION streamId changed", new Object[0]);
            throw null;
        }

        @Override // defpackage.hd3
        public final ll3 timeout() {
            return this.a.timeout();
        }
    }

    public interface b {
    }

    public ze1(js jsVar, boolean z) {
        this.a = jsVar;
        this.c = z;
        a aVar = new a(jsVar);
        this.b = aVar;
        this.d = new he1.a(aVar);
    }

    public static int E(js jsVar) {
        return (jsVar.readByte() & ExifInterface.MARKER) | ((jsVar.readByte() & ExifInterface.MARKER) << 16) | ((jsVar.readByte() & ExifInterface.MARKER) << 8);
    }

    public static int a(int i, byte b2, short s) {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        ne1.c("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }

    public final void I(b bVar, int i, byte b2, int i2) {
        if (i != 8) {
            ne1.c("TYPE_PING length != 8: %s", Integer.valueOf(i));
            throw null;
        }
        if (i2 != 0) {
            ne1.c("TYPE_PING streamId != 0", new Object[0]);
            throw null;
        }
        int i3 = this.a.readInt();
        int i4 = this.a.readInt();
        boolean z = (b2 & 1) != 0;
        qe1.f fVar = (qe1.f) bVar;
        fVar.getClass();
        if (!z) {
            try {
                qe1 qe1Var = qe1.this;
                qe1Var.h.execute(qe1Var.new e(i3, i4));
                return;
            } catch (RejectedExecutionException unused) {
                return;
            }
        }
        synchronized (qe1.this) {
            try {
                if (i3 == 1) {
                    qe1.this.l++;
                } else if (i3 == 2) {
                    qe1.this.n++;
                } else if (i3 == 3) {
                    qe1 qe1Var2 = qe1.this;
                    qe1Var2.getClass();
                    qe1Var2.notifyAll();
                }
            } finally {
            }
        }
    }

    public final void N(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            ne1.c("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
            throw null;
        }
        short s = (b2 & 8) != 0 ? (short) (this.a.readByte() & ExifInterface.MARKER) : (short) 0;
        int i3 = this.a.readInt() & Integer.MAX_VALUE;
        List<v81> listY = y(a(i - 4, b2, s), s, b2, i2);
        qe1 qe1Var = qe1.this;
        synchronized (qe1Var) {
            if (qe1Var.B.contains(Integer.valueOf(i3))) {
                qe1Var.Z(i3, 2);
                return;
            }
            qe1Var.B.add(Integer.valueOf(i3));
            try {
                qe1Var.y(new se1(qe1Var, new Object[]{qe1Var.d, Integer.valueOf(i3)}, i3, listY));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    public final void R(b bVar, int i, int i2) {
        int i3;
        if (i != 4) {
            ne1.c("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
            throw null;
        }
        if (i2 == 0) {
            ne1.c("TYPE_RST_STREAM streamId == 0", new Object[0]);
            throw null;
        }
        int i4 = this.a.readInt();
        int[] iArrA = defpackage.b.a();
        int length = iArrA.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                i3 = 0;
                break;
            }
            i3 = iArrA[i5];
            if (defpackage.b.b(i3) == i4) {
                break;
            } else {
                i5++;
            }
        }
        if (i3 == 0) {
            ne1.c("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i4));
            throw null;
        }
        qe1.f fVar = (qe1.f) bVar;
        if (qe1.this.E(i2)) {
            qe1 qe1Var = qe1.this;
            qe1Var.y(new ve1(qe1Var, new Object[]{qe1Var.d, Integer.valueOf(i2)}, i2, i3));
            return;
        }
        af1 af1VarI = qe1.this.I(i2);
        if (af1VarI != null) {
            synchronized (af1VarI) {
                if (af1VarI.k == 0) {
                    af1VarI.k = i3;
                    af1VarI.notifyAll();
                }
            }
        }
    }

    public final void V(b bVar, int i, int i2) {
        if (i != 4) {
            ne1.c("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
            throw null;
        }
        long j = ((long) this.a.readInt()) & 2147483647L;
        if (j == 0) {
            ne1.c("windowSizeIncrement was 0", Long.valueOf(j));
            throw null;
        }
        qe1.f fVar = (qe1.f) bVar;
        if (i2 == 0) {
            synchronized (qe1.this) {
                qe1 qe1Var = qe1.this;
                qe1Var.q += j;
                qe1Var.notifyAll();
            }
            return;
        }
        af1 af1VarG = qe1.this.g(i2);
        if (af1VarG != null) {
            synchronized (af1VarG) {
                af1VarG.b += j;
                if (j > 0) {
                    af1VarG.notifyAll();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:197:0x0357, code lost:
    
        if (r18 == false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0359, code lost:
    
        r7.i();
     */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.ArrayDeque, java.util.Deque<z81>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(boolean r21, ze1.b r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 926
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ze1.b(boolean, ze1$b):boolean");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final void g(b bVar) {
        if (this.c) {
            if (b(true, bVar)) {
                return;
            }
            ne1.c("Required SETTINGS preface not received", new Object[0]);
            throw null;
        }
        js jsVar = this.a;
        kt ktVar = ne1.a;
        kt ktVarD = jsVar.d(ktVar.a.length);
        Logger logger = e;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(ps3.n("<< CONNECTION %s", ktVarD.l()));
        }
        if (ktVar.equals(ktVarD)) {
            return;
        }
        ne1.c("Expected a connection header but was %s", ktVarD.o0());
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, af1>] */
    public final void x(b bVar, int i, int i2) {
        int i3;
        af1[] af1VarArr;
        if (i < 8) {
            ne1.c("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
            throw null;
        }
        if (i2 != 0) {
            ne1.c("TYPE_GOAWAY streamId != 0", new Object[0]);
            throw null;
        }
        int i4 = this.a.readInt();
        int i5 = this.a.readInt();
        int i6 = i - 8;
        int[] iArrA = defpackage.b.a();
        int length = iArrA.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                i3 = 0;
                break;
            }
            i3 = iArrA[i7];
            if (defpackage.b.b(i3) == i5) {
                break;
            } else {
                i7++;
            }
        }
        if (i3 == 0) {
            ne1.c("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i5));
            throw null;
        }
        kt ktVarD = kt.e;
        if (i6 > 0) {
            ktVarD = this.a.d(i6);
        }
        qe1.f fVar = (qe1.f) bVar;
        fVar.getClass();
        ktVarD.V();
        synchronized (qe1.this) {
            af1VarArr = (af1[]) qe1.this.c.values().toArray(new af1[qe1.this.c.size()]);
            qe1.this.g = true;
        }
        for (af1 af1Var : af1VarArr) {
            if (af1Var.c > i4 && af1Var.g()) {
                synchronized (af1Var) {
                    if (af1Var.k == 0) {
                        af1Var.k = 5;
                        af1Var.notifyAll();
                    }
                }
                qe1.this.I(af1Var.c);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList, java.util.List<v81>] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.ArrayList, java.util.List<v81>] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList, java.util.List<v81>] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.ArrayList, java.util.List<v81>] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList, java.util.List<v81>] */
    public final List<v81> y(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.b;
        aVar.e = i;
        aVar.b = i;
        aVar.f = s;
        aVar.c = b2;
        aVar.d = i2;
        he1.a aVar2 = this.d;
        while (!aVar2.b.q()) {
            int i3 = aVar2.b.readByte() & ExifInterface.MARKER;
            if (i3 == 128) {
                throw new IOException("index == 0");
            }
            boolean z = false;
            if ((i3 & 128) == 128) {
                int iE = aVar2.e(i3, 127) - 1;
                if (iE >= 0 && iE <= he1.a.length - 1) {
                    z = true;
                }
                if (!z) {
                    int length = aVar2.f + 1 + (iE - he1.a.length);
                    if (length >= 0) {
                        v81[] v81VarArr = aVar2.e;
                        if (length < v81VarArr.length) {
                            aVar2.a.add(v81VarArr[length]);
                        }
                    }
                    StringBuilder sbA = p12.a("Header index too large ");
                    sbA.append(iE + 1);
                    throw new IOException(sbA.toString());
                }
                aVar2.a.add(he1.a[iE]);
            } else if (i3 == 64) {
                kt ktVarD = aVar2.d();
                he1.a(ktVarD);
                aVar2.c(new v81(ktVarD, aVar2.d()));
            } else if ((i3 & 64) == 64) {
                aVar2.c(new v81(aVar2.b(aVar2.e(i3, 63) - 1), aVar2.d()));
            } else if ((i3 & 32) == 32) {
                int iE2 = aVar2.e(i3, 31);
                aVar2.d = iE2;
                if (iE2 < 0 || iE2 > aVar2.c) {
                    StringBuilder sbA2 = p12.a("Invalid dynamic table size update ");
                    sbA2.append(aVar2.d);
                    throw new IOException(sbA2.toString());
                }
                int i4 = aVar2.h;
                if (iE2 < i4) {
                    if (iE2 == 0) {
                        Arrays.fill(aVar2.e, (Object) null);
                        aVar2.f = aVar2.e.length - 1;
                        aVar2.g = 0;
                        aVar2.h = 0;
                    } else {
                        aVar2.a(i4 - iE2);
                    }
                }
            } else if (i3 == 16 || i3 == 0) {
                kt ktVarD2 = aVar2.d();
                he1.a(ktVarD2);
                aVar2.a.add(new v81(ktVarD2, aVar2.d()));
            } else {
                aVar2.a.add(new v81(aVar2.b(aVar2.e(i3, 15) - 1), aVar2.d()));
            }
        }
        he1.a aVar3 = this.d;
        aVar3.getClass();
        ArrayList arrayList = new ArrayList(aVar3.a);
        aVar3.a.clear();
        return arrayList;
    }
}
