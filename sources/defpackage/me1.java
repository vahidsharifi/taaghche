package defpackage;

import com.google.android.exoplayer2.util.FileTypes;
import defpackage.nx2;
import defpackage.z81;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class me1 implements hf1 {
    public final qb2 a;
    public final if3 b;
    public final js c;
    public final is d;
    public int e = 0;
    public long f = 262144;

    public abstract class a implements hd3 {
        public final l21 a;
        public boolean b;
        public long c = 0;

        public a() {
            this.a = new l21(me1.this.c.timeout());
        }

        public final void a(boolean z, IOException iOException) {
            me1 me1Var = me1.this;
            int i = me1Var.e;
            if (i == 6) {
                return;
            }
            if (i != 5) {
                StringBuilder sbA = p12.a("state: ");
                sbA.append(me1.this.e);
                throw new IllegalStateException(sbA.toString());
            }
            me1Var.f(this.a);
            me1 me1Var2 = me1.this;
            me1Var2.e = 6;
            if3 if3Var = me1Var2.b;
            if (if3Var != null) {
                if3Var.i(!z, me1Var2, iOException);
            }
        }

        @Override // defpackage.hd3
        public long f(fs fsVar, long j) throws IOException {
            try {
                long jF = me1.this.c.f(fsVar, j);
                if (jF > 0) {
                    this.c += jF;
                }
                return jF;
            } catch (IOException e) {
                a(false, e);
                throw e;
            }
        }

        @Override // defpackage.hd3
        public final ll3 timeout() {
            return this.a;
        }
    }

    public final class b implements dc3 {
        public final l21 a;
        public boolean b;

        public b() {
            this.a = new l21(me1.this.d.timeout());
        }

        @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.b) {
                return;
            }
            this.b = true;
            me1.this.d.C("0\r\n\r\n");
            me1.this.f(this.a);
            me1.this.e = 3;
        }

        @Override // defpackage.dc3, java.io.Flushable
        public final synchronized void flush() {
            if (this.b) {
                return;
            }
            me1.this.d.flush();
        }

        @Override // defpackage.dc3
        public final ll3 timeout() {
            return this.a;
        }

        @Override // defpackage.dc3
        public final void write(fs fsVar, long j) {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            me1.this.d.H(j);
            me1.this.d.C("\r\n");
            me1.this.d.write(fsVar, j);
            me1.this.d.C("\r\n");
        }
    }

    public class c extends a {
        public final tf1 e;
        public long f;
        public boolean g;

        public c(tf1 tf1Var) {
            super();
            this.f = -1L;
            this.g = true;
            this.e = tf1Var;
        }

        @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.b) {
                return;
            }
            if (this.g) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (!ps3.l(this)) {
                    a(false, null);
                }
            }
            this.b = true;
        }

        @Override // me1.a, defpackage.hd3
        public final long f(fs fsVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (!this.g) {
                return -1L;
            }
            long j2 = this.f;
            if (j2 == 0 || j2 == -1) {
                if (j2 != -1) {
                    me1.this.c.K();
                }
                try {
                    this.f = me1.this.c.U();
                    String strTrim = me1.this.c.K().trim();
                    if (this.f < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f + strTrim + "\"");
                    }
                    if (this.f == 0) {
                        this.g = false;
                        me1 me1Var = me1.this;
                        nf1.d(me1Var.a.i, this.e, me1Var.h());
                        a(true, null);
                    }
                    if (!this.g) {
                        return -1L;
                    }
                } catch (NumberFormatException e) {
                    throw new ProtocolException(e.getMessage());
                }
            }
            long jF = super.f(fsVar, Math.min(j, this.f));
            if (jF != -1) {
                this.f -= jF;
                return jF;
            }
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a(false, protocolException);
            throw protocolException;
        }
    }

    public final class d implements dc3 {
        public final l21 a;
        public boolean b;
        public long c;

        public d(long j) {
            this.a = new l21(me1.this.d.timeout());
            this.c = j;
        }

        @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws ProtocolException {
            if (this.b) {
                return;
            }
            this.b = true;
            if (this.c > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            me1.this.f(this.a);
            me1.this.e = 3;
        }

        @Override // defpackage.dc3, java.io.Flushable
        public final void flush() {
            if (this.b) {
                return;
            }
            me1.this.d.flush();
        }

        @Override // defpackage.dc3
        public final ll3 timeout() {
            return this.a;
        }

        @Override // defpackage.dc3
        public final void write(fs fsVar, long j) throws ProtocolException {
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            ps3.e(fsVar.b, 0L, j);
            if (j <= this.c) {
                me1.this.d.write(fsVar, j);
                this.c -= j;
            } else {
                StringBuilder sbA = p12.a("expected ");
                sbA.append(this.c);
                sbA.append(" bytes but received ");
                sbA.append(j);
                throw new ProtocolException(sbA.toString());
            }
        }
    }

    public class e extends a {
        public long e;

        public e(me1 me1Var, long j) {
            super();
            this.e = j;
            if (j == 0) {
                a(true, null);
            }
        }

        @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.b) {
                return;
            }
            if (this.e != 0) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (!ps3.l(this)) {
                    a(false, null);
                }
            }
            this.b = true;
        }

        @Override // me1.a, defpackage.hd3
        public final long f(fs fsVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.e;
            if (j2 == 0) {
                return -1L;
            }
            long jF = super.f(fsVar, Math.min(j2, j));
            if (jF == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
            long j3 = this.e - jF;
            this.e = j3;
            if (j3 == 0) {
                a(true, null);
            }
            return jF;
        }
    }

    public class f extends a {
        public boolean e;

        public f(me1 me1Var) {
            super();
        }

        @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.b) {
                return;
            }
            if (!this.e) {
                a(false, null);
            }
            this.b = true;
        }

        @Override // me1.a, defpackage.hd3
        public final long f(fs fsVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (this.e) {
                return -1L;
            }
            long jF = super.f(fsVar, j);
            if (jF != -1) {
                return jF;
            }
            this.e = true;
            a(true, null);
            return -1L;
        }
    }

    public me1(qb2 qb2Var, if3 if3Var, js jsVar, is isVar) {
        this.a = qb2Var;
        this.b = if3Var;
        this.c = jsVar;
        this.d = isVar;
    }

    @Override // defpackage.hf1
    public final void a(yv2 yv2Var) {
        Proxy.Type type = this.b.b().c.b.type();
        StringBuilder sb = new StringBuilder();
        sb.append(yv2Var.b);
        sb.append(' ');
        if (!yv2Var.a.a.equals("https") && type == Proxy.Type.HTTP) {
            sb.append(yv2Var.a);
        } else {
            sb.append(mw2.a(yv2Var.a));
        }
        sb.append(" HTTP/1.1");
        i(yv2Var.c, sb.toString());
    }

    @Override // defpackage.hf1
    public final dc3 b(yv2 yv2Var, long j) {
        if ("chunked".equalsIgnoreCase(yv2Var.b("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = 2;
                return new b();
            }
            StringBuilder sbA = p12.a("state: ");
            sbA.append(this.e);
            throw new IllegalStateException(sbA.toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.e == 1) {
            this.e = 2;
            return new d(j);
        }
        StringBuilder sbA2 = p12.a("state: ");
        sbA2.append(this.e);
        throw new IllegalStateException(sbA2.toString());
    }

    @Override // defpackage.hf1
    public final nx2.a c(boolean z) {
        int i = this.e;
        if (i != 1 && i != 3) {
            StringBuilder sbA = p12.a("state: ");
            sbA.append(this.e);
            throw new IllegalStateException(sbA.toString());
        }
        try {
            String strA = this.c.A(this.f);
            this.f -= (long) strA.length();
            pr3 pr3VarA = pr3.a(strA);
            nx2.a aVar = new nx2.a();
            aVar.b = (sl2) pr3VarA.c;
            aVar.c = pr3VarA.b;
            aVar.d = (String) pr3VarA.d;
            aVar.f = h().e();
            if (z && pr3VarA.b == 100) {
                return null;
            }
            if (pr3VarA.b == 100) {
                this.e = 3;
                return aVar;
            }
            this.e = 4;
            return aVar;
        } catch (EOFException e2) {
            StringBuilder sbA2 = p12.a("unexpected end of stream on ");
            sbA2.append(this.b);
            IOException iOException = new IOException(sbA2.toString());
            iOException.initCause(e2);
            throw iOException;
        }
    }

    @Override // defpackage.hf1
    public final void cancel() {
        vq2 vq2VarB = this.b.b();
        if (vq2VarB != null) {
            ps3.g(vq2VarB.d);
        }
    }

    @Override // defpackage.hf1
    public final void d() {
        this.d.flush();
    }

    @Override // defpackage.hf1
    public final qx2 e(nx2 nx2Var) {
        this.b.f.getClass();
        String strB = nx2Var.b(FileTypes.HEADER_CONTENT_TYPE);
        if (!nf1.b(nx2Var)) {
            hd3 hd3VarG = g(0L);
            Logger logger = sb2.a;
            return new xq2(strB, 0L, new tq2(hd3VarG));
        }
        if ("chunked".equalsIgnoreCase(nx2Var.b("Transfer-Encoding"))) {
            tf1 tf1Var = nx2Var.a.a;
            if (this.e != 4) {
                StringBuilder sbA = p12.a("state: ");
                sbA.append(this.e);
                throw new IllegalStateException(sbA.toString());
            }
            this.e = 5;
            c cVar = new c(tf1Var);
            Logger logger2 = sb2.a;
            return new xq2(strB, -1L, new tq2(cVar));
        }
        long jA = nf1.a(nx2Var);
        if (jA != -1) {
            hd3 hd3VarG2 = g(jA);
            Logger logger3 = sb2.a;
            return new xq2(strB, jA, new tq2(hd3VarG2));
        }
        if (this.e != 4) {
            StringBuilder sbA2 = p12.a("state: ");
            sbA2.append(this.e);
            throw new IllegalStateException(sbA2.toString());
        }
        if3 if3Var = this.b;
        if (if3Var == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.e = 5;
        if3Var.f();
        f fVar = new f(this);
        Logger logger4 = sb2.a;
        return new xq2(strB, -1L, new tq2(fVar));
    }

    public final void f(l21 l21Var) {
        ll3 ll3Var = l21Var.e;
        l21Var.e = ll3.d;
        ll3Var.a();
        ll3Var.b();
    }

    @Override // defpackage.hf1
    public final void finishRequest() {
        this.d.flush();
    }

    public final hd3 g(long j) {
        if (this.e == 4) {
            this.e = 5;
            return new e(this, j);
        }
        StringBuilder sbA = p12.a("state: ");
        sbA.append(this.e);
        throw new IllegalStateException(sbA.toString());
    }

    public final z81 h() {
        z81.a aVar = new z81.a();
        while (true) {
            String strA = this.c.A(this.f);
            this.f -= (long) strA.length();
            if (strA.length() == 0) {
                return new z81(aVar);
            }
            oj1.a.getClass();
            int iIndexOf = strA.indexOf(":", 1);
            if (iIndexOf != -1) {
                aVar.b(strA.substring(0, iIndexOf), strA.substring(iIndexOf + 1));
            } else if (strA.startsWith(":")) {
                aVar.b("", strA.substring(1));
            } else {
                aVar.b("", strA);
            }
        }
    }

    public final void i(z81 z81Var, String str) {
        if (this.e != 0) {
            StringBuilder sbA = p12.a("state: ");
            sbA.append(this.e);
            throw new IllegalStateException(sbA.toString());
        }
        this.d.C(str).C("\r\n");
        int length = z81Var.a.length / 2;
        for (int i = 0; i < length; i++) {
            this.d.C(z81Var.d(i)).C(": ").C(z81Var.g(i)).C("\r\n");
        }
        this.d.C("\r\n");
        this.e = 1;
    }
}
