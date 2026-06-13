package defpackage;

import androidx.core.app.NotificationCompat;
import defpackage.tf1;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class uq2 implements bu {
    public final qb2 a;
    public final iy2 b;
    public final a c;
    public wt0 d;
    public final yv2 e;
    public final boolean f;
    public boolean g;

    public class a extends ud {
        public a() {
        }

        @Override // defpackage.ud
        public final void n() {
            uq2.this.cancel();
        }
    }

    public final class b extends h72 {
        public final iu b;

        public b(iu iuVar) {
            super("OkHttp %s", uq2.this.e());
            this.b = iuVar;
        }

        @Override // defpackage.h72
        public final void a() {
            IOException e;
            boolean z;
            uq2.this.c.i();
            boolean z2 = false;
            try {
                try {
                    z = true;
                } catch (Throwable th) {
                    uq2.this.a.a.a(this);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                z = false;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.b.onResponse(uq2.this, uq2.this.d());
            } catch (IOException e3) {
                e = e3;
                IOException iOExceptionF = uq2.this.f(e);
                if (z) {
                    kg2.a.m(4, "Callback failure for " + uq2.this.h(), iOExceptionF);
                } else {
                    uq2.this.d.getClass();
                    this.b.onFailure(uq2.this, iOExceptionF);
                }
            } catch (Throwable th3) {
                th = th3;
                z2 = true;
                uq2.this.cancel();
                if (!z2) {
                    this.b.onFailure(uq2.this, new IOException("canceled due to " + th));
                }
                throw th;
            }
            uq2.this.a.a.a(this);
        }
    }

    public uq2(qb2 qb2Var, yv2 yv2Var, boolean z) {
        this.a = qb2Var;
        this.e = yv2Var;
        this.f = z;
        this.b = new iy2(qb2Var);
        a aVar = new a();
        this.c = aVar;
        long j = qb2Var.B;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        aVar.g(j);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayDeque, java.util.Deque<uq2$b>] */
    public final void b(iu iuVar) {
        synchronized (this) {
            if (this.g) {
                throw new IllegalStateException("Already Executed");
            }
            this.g = true;
        }
        this.b.c = kg2.a.j();
        this.d.getClass();
        nl0 nl0Var = this.a.a;
        b bVar = new b(iuVar);
        synchronized (nl0Var) {
            nl0Var.b.add(bVar);
        }
        nl0Var.c();
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayDeque, java.util.Deque<uq2>] */
    public final nx2 c() {
        synchronized (this) {
            if (this.g) {
                throw new IllegalStateException("Already Executed");
            }
            this.g = true;
        }
        this.b.c = kg2.a.j();
        this.c.i();
        this.d.getClass();
        try {
            try {
                nl0 nl0Var = this.a.a;
                synchronized (nl0Var) {
                    nl0Var.d.add(this);
                }
                nx2 nx2VarD = d();
                if (nx2VarD != null) {
                    return nx2VarD;
                }
                throw new IOException("Canceled");
            } catch (IOException e) {
                IOException iOExceptionF = f(e);
                this.d.getClass();
                throw iOExceptionF;
            }
        } finally {
            nl0 nl0Var2 = this.a.a;
            nl0Var2.b(nl0Var2.d, this);
        }
    }

    public final void cancel() {
        hf1 hf1Var;
        vq2 vq2Var;
        iy2 iy2Var = this.b;
        iy2Var.d = true;
        if3 if3Var = iy2Var.b;
        if (if3Var != null) {
            synchronized (if3Var.d) {
                if3Var.m = true;
                hf1Var = if3Var.n;
                vq2Var = if3Var.j;
            }
            if (hf1Var != null) {
                hf1Var.cancel();
            } else if (vq2Var != null) {
                ps3.g(vq2Var.d);
            }
        }
    }

    public final Object clone() {
        qb2 qb2Var = this.a;
        uq2 uq2Var = new uq2(qb2Var, this.e, this.f);
        uq2Var.d = ((xt0) qb2Var.g).a;
        return uq2Var;
    }

    public final nx2 d() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.a.e);
        arrayList.add(this.b);
        arrayList.add(new zr(this.a.i));
        arrayList.add(new st(this.a.j));
        arrayList.add(new y70(this.a));
        if (!this.f) {
            arrayList.addAll(this.a.f);
        }
        arrayList.add(new fu(this.f));
        yv2 yv2Var = this.e;
        wt0 wt0Var = this.d;
        qb2 qb2Var = this.a;
        nx2 nx2VarA = new wq2(arrayList, null, null, null, 0, yv2Var, this, wt0Var, qb2Var.C, qb2Var.D, qb2Var.E).a(yv2Var);
        if (!this.b.d) {
            return nx2VarA;
        }
        ps3.f(nx2VarA);
        throw new IOException("Canceled");
    }

    public final String e() {
        tf1.a aVarM = this.e.a.m("/...");
        aVarM.f();
        aVarM.e();
        return aVarM.b().i;
    }

    public final IOException f(IOException iOException) {
        if (!this.c.l()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final String h() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.d ? "canceled " : "");
        sb.append(this.f ? "web socket" : NotificationCompat.CATEGORY_CALL);
        sb.append(" to ");
        sb.append(e());
        return sb.toString();
    }
}
