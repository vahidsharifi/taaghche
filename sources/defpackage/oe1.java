package defpackage;

import com.google.android.exoplayer2.util.FileTypes;
import defpackage.af1;
import defpackage.nj1;
import defpackage.nx2;
import defpackage.z81;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: loaded from: classes3.dex */
public final class oe1 implements hf1 {
    public static final List<String> f = ps3.q("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List<String> g = ps3.q("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final nj1.a a;
    public final if3 b;
    public final qe1 c;
    public af1 d;
    public final sl2 e;

    public class a extends k21 {
        public boolean b;
        public long c;

        public a(hd3 hd3Var) {
            super(hd3Var);
            this.b = false;
            this.c = 0L;
        }

        @Override // defpackage.k21, defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            super.close();
            if (this.b) {
                return;
            }
            this.b = true;
            oe1 oe1Var = oe1.this;
            oe1Var.b.i(false, oe1Var, null);
        }

        @Override // defpackage.k21, defpackage.hd3
        public final long f(fs fsVar, long j) throws IOException {
            try {
                long jF = this.a.f(fsVar, j);
                if (jF > 0) {
                    this.c += jF;
                }
                return jF;
            } catch (IOException e) {
                if (!this.b) {
                    this.b = true;
                    oe1 oe1Var = oe1.this;
                    oe1Var.b.i(false, oe1Var, e);
                }
                throw e;
            }
        }
    }

    public oe1(qb2 qb2Var, nj1.a aVar, if3 if3Var, qe1 qe1Var) {
        this.a = aVar;
        this.b = if3Var;
        this.c = qe1Var;
        List<sl2> list = qb2Var.c;
        sl2 sl2Var = sl2.H2_PRIOR_KNOWLEDGE;
        this.e = list.contains(sl2Var) ? sl2Var : sl2.HTTP_2;
    }

    @Override // defpackage.hf1
    public final void a(yv2 yv2Var) {
        int i;
        af1 af1Var;
        boolean z;
        if (this.d != null) {
            return;
        }
        boolean z2 = yv2Var.d != null;
        z81 z81Var = yv2Var.c;
        ArrayList arrayList = new ArrayList((z81Var.a.length / 2) + 4);
        arrayList.add(new v81(v81.f, yv2Var.b));
        arrayList.add(new v81(v81.g, mw2.a(yv2Var.a)));
        String strB = yv2Var.b("Host");
        if (strB != null) {
            arrayList.add(new v81(v81.i, strB));
        }
        arrayList.add(new v81(v81.h, yv2Var.a.a));
        int length = z81Var.a.length / 2;
        for (int i2 = 0; i2 < length; i2++) {
            kt ktVarI = kt.i(z81Var.d(i2).toLowerCase(Locale.US));
            if (!f.contains(ktVarI.o0())) {
                arrayList.add(new v81(ktVarI, z81Var.g(i2)));
            }
        }
        qe1 qe1Var = this.c;
        boolean z3 = !z2;
        synchronized (qe1Var.z) {
            synchronized (qe1Var) {
                if (qe1Var.f > 1073741823) {
                    qe1Var.N(5);
                }
                if (qe1Var.g) {
                    throw new ConnectionShutdownException();
                }
                i = qe1Var.f;
                qe1Var.f = i + 2;
                af1Var = new af1(i, qe1Var, z3, false, null);
                z = !z2 || qe1Var.q == 0 || af1Var.b == 0;
                if (af1Var.h()) {
                    qe1Var.c.put(Integer.valueOf(i), af1Var);
                }
            }
            bf1 bf1Var = qe1Var.z;
            synchronized (bf1Var) {
                if (bf1Var.e) {
                    throw new IOException("closed");
                }
                bf1Var.x(z3, i, arrayList);
            }
        }
        if (z) {
            qe1Var.z.flush();
        }
        this.d = af1Var;
        af1.c cVar = af1Var.i;
        long j = ((wq2) this.a).j;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        cVar.g(j);
        this.d.j.g(((wq2) this.a).k);
    }

    @Override // defpackage.hf1
    public final dc3 b(yv2 yv2Var, long j) {
        return this.d.f();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayDeque, java.util.Deque<z81>] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayDeque, java.util.Deque<z81>] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayDeque, java.util.Deque<z81>] */
    @Override // defpackage.hf1
    public final nx2.a c(boolean z) throws ProtocolException {
        z81 z81Var;
        af1 af1Var = this.d;
        synchronized (af1Var) {
            af1Var.i.i();
            while (af1Var.e.isEmpty() && af1Var.k == 0) {
                try {
                    af1Var.j();
                } catch (Throwable th) {
                    af1Var.i.o();
                    throw th;
                }
            }
            af1Var.i.o();
            if (af1Var.e.isEmpty()) {
                throw new StreamResetException(af1Var.k);
            }
            z81Var = (z81) af1Var.e.removeFirst();
        }
        sl2 sl2Var = this.e;
        ArrayList arrayList = new ArrayList(20);
        int length = z81Var.a.length / 2;
        pr3 pr3VarA = null;
        for (int i = 0; i < length; i++) {
            String strD = z81Var.d(i);
            String strG = z81Var.g(i);
            if (strD.equals(":status")) {
                pr3VarA = pr3.a("HTTP/1.1 " + strG);
            } else if (!g.contains(strD)) {
                oj1.a.getClass();
                arrayList.add(strD);
                arrayList.add(strG.trim());
            }
        }
        if (pr3VarA == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        nx2.a aVar = new nx2.a();
        aVar.b = sl2Var;
        aVar.c = pr3VarA.b;
        aVar.d = (String) pr3VarA.d;
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        z81.a aVar2 = new z81.a();
        Collections.addAll(aVar2.a, strArr);
        aVar.f = aVar2;
        if (z) {
            oj1.a.getClass();
            if (aVar.c == 100) {
                return null;
            }
        }
        return aVar;
    }

    @Override // defpackage.hf1
    public final void cancel() {
        af1 af1Var = this.d;
        if (af1Var != null) {
            af1Var.e(6);
        }
    }

    @Override // defpackage.hf1
    public final void d() {
        this.c.flush();
    }

    @Override // defpackage.hf1
    public final qx2 e(nx2 nx2Var) {
        this.b.f.getClass();
        String strB = nx2Var.b(FileTypes.HEADER_CONTENT_TYPE);
        long jA = nf1.a(nx2Var);
        a aVar = new a(this.d.g);
        Logger logger = sb2.a;
        return new xq2(strB, jA, new tq2(aVar));
    }

    @Override // defpackage.hf1
    public final void finishRequest() throws IOException {
        ((af1.a) this.d.f()).close();
    }
}
