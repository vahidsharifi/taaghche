package defpackage;

import com.google.android.exoplayer2.util.FileTypes;
import defpackage.bu;
import defpackage.d21;
import defpackage.fw2;
import defpackage.k52;
import defpackage.nx2;
import defpackage.tf1;
import defpackage.yv2;
import defpackage.z81;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class pb2<T> implements cu<T> {
    public final kw2 a;
    public final Object[] b;
    public final bu.a c;
    public final da0<qx2, T> d;
    public volatile boolean e;
    public bu f;
    public Throwable g;
    public boolean h;

    public class a implements iu {
        public final /* synthetic */ hu a;

        public a(hu huVar) {
            this.a = huVar;
        }

        @Override // defpackage.iu
        public final void onFailure(bu buVar, IOException iOException) {
            try {
                this.a.b(pb2.this, iOException);
            } catch (Throwable th) {
                xs3.n(th);
                th.printStackTrace();
            }
        }

        @Override // defpackage.iu
        public final void onResponse(bu buVar, nx2 nx2Var) {
            try {
                try {
                    this.a.a(pb2.this, pb2.this.d(nx2Var));
                } catch (Throwable th) {
                    xs3.n(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                xs3.n(th2);
                try {
                    this.a.b(pb2.this, th2);
                } catch (Throwable th3) {
                    xs3.n(th3);
                    th3.printStackTrace();
                }
            }
        }
    }

    public static final class b extends qx2 {
        public final qx2 b;
        public final tq2 c;
        public IOException d;

        public class a extends k21 {
            public a(hd3 hd3Var) {
                super(hd3Var);
            }

            @Override // defpackage.k21, defpackage.hd3
            public final long f(fs fsVar, long j) throws IOException {
                try {
                    return super.f(fsVar, j);
                } catch (IOException e) {
                    b.this.d = e;
                    throw e;
                }
            }
        }

        public b(qx2 qx2Var) {
            this.b = qx2Var;
            a aVar = new a(qx2Var.g());
            Logger logger = sb2.a;
            this.c = new tq2(aVar);
        }

        @Override // defpackage.qx2
        public final long a() {
            return this.b.a();
        }

        @Override // defpackage.qx2
        public final g22 b() {
            return this.b.b();
        }

        @Override // defpackage.qx2, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.b.close();
        }

        @Override // defpackage.qx2
        public final js g() {
            return this.c;
        }
    }

    public static final class c extends qx2 {
        public final g22 b;
        public final long c;

        public c(g22 g22Var, long j) {
            this.b = g22Var;
            this.c = j;
        }

        @Override // defpackage.qx2
        public final long a() {
            return this.c;
        }

        @Override // defpackage.qx2
        public final g22 b() {
            return this.b;
        }

        @Override // defpackage.qx2
        public final js g() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public pb2(kw2 kw2Var, Object[] objArr, bu.a aVar, da0<qx2, T> da0Var) {
        this.a = kw2Var;
        this.b = objArr;
        this.c = aVar;
        this.d = da0Var;
    }

    @Override // defpackage.cu
    /* JADX INFO: renamed from: E */
    public final cu clone() {
        return new pb2(this.a, this.b, this.c, this.d);
    }

    @Override // defpackage.cu
    public final void a(hu<T> huVar) {
        bu buVar;
        Throwable th;
        synchronized (this) {
            if (this.h) {
                throw new IllegalStateException("Already executed.");
            }
            this.h = true;
            buVar = this.f;
            th = this.g;
            if (buVar == null && th == null) {
                try {
                    bu buVarB = b();
                    this.f = buVarB;
                    buVar = buVarB;
                } catch (Throwable th2) {
                    th = th2;
                    xs3.n(th);
                    this.g = th;
                }
            }
        }
        if (th != null) {
            huVar.b(this, th);
            return;
        }
        if (this.e) {
            ((uq2) buVar).cancel();
        }
        ((uq2) buVar).b(new a(huVar));
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    public final bu b() {
        tf1 tf1VarB;
        bu.a aVar = this.c;
        kw2 kw2Var = this.a;
        Object[] objArr = this.b;
        we2<?>[] we2VarArr = kw2Var.j;
        int length = objArr.length;
        if (length != we2VarArr.length) {
            throw new IllegalArgumentException(o12.a(wc0.e("Argument count (", length, ") doesn't match expected count ("), we2VarArr.length, ")"));
        }
        fw2 fw2Var = new fw2(kw2Var.c, kw2Var.b, kw2Var.d, kw2Var.e, kw2Var.f, kw2Var.g, kw2Var.h, kw2Var.i);
        if (kw2Var.k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            we2VarArr[i].a(fw2Var, objArr[i]);
        }
        tf1.a aVar2 = fw2Var.d;
        if (aVar2 != null) {
            tf1VarB = aVar2.b();
        } else {
            tf1.a aVarM = fw2Var.b.m(fw2Var.c);
            tf1VarB = aVarM != null ? aVarM.b() : null;
            if (tf1VarB == null) {
                StringBuilder sbA = p12.a("Malformed URL. Base: ");
                sbA.append(fw2Var.b);
                sbA.append(", Relative: ");
                sbA.append(fw2Var.c);
                throw new IllegalArgumentException(sbA.toString());
            }
        }
        dw2 aVar3 = fw2Var.k;
        if (aVar3 == null) {
            d21.a aVar4 = fw2Var.j;
            if (aVar4 != null) {
                aVar3 = new d21(aVar4.a, aVar4.b);
            } else {
                k52.a aVar5 = fw2Var.i;
                if (aVar5 != null) {
                    aVar3 = aVar5.b();
                } else if (fw2Var.h) {
                    aVar3 = dw2.c(null, new byte[0]);
                }
            }
        }
        g22 g22Var = fw2Var.g;
        if (g22Var != null) {
            if (aVar3 != null) {
                aVar3 = new fw2.a(aVar3, g22Var);
            } else {
                fw2Var.f.a(FileTypes.HEADER_CONTENT_TYPE, g22Var.a);
            }
        }
        yv2.a aVar6 = fw2Var.e;
        aVar6.g(tf1VarB);
        ?? r2 = fw2Var.f.a;
        String[] strArr = (String[]) r2.toArray(new String[r2.size()]);
        z81.a aVar7 = new z81.a();
        Collections.addAll(aVar7.a, strArr);
        aVar6.c = aVar7;
        aVar6.d(fw2Var.a, aVar3);
        aVar6.f(nl1.class, new nl1(kw2Var.a, arrayList));
        bu buVarB = aVar.b(aVar6.b());
        if (buVarB != null) {
            return buVarB;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    public final bu c() throws IOException {
        bu buVar = this.f;
        if (buVar != null) {
            return buVar;
        }
        Throwable th = this.g;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            bu buVarB = b();
            this.f = buVarB;
            return buVarB;
        } catch (IOException | Error | RuntimeException e) {
            xs3.n(e);
            this.g = e;
            throw e;
        }
    }

    @Override // defpackage.cu
    public final void cancel() {
        bu buVar;
        this.e = true;
        synchronized (this) {
            buVar = this.f;
        }
        if (buVar != null) {
            ((uq2) buVar).cancel();
        }
    }

    public final Object clone() {
        return new pb2(this.a, this.b, this.c, this.d);
    }

    public final ox2<T> d(nx2 nx2Var) throws IOException {
        qx2 qx2Var = nx2Var.g;
        nx2.a aVar = new nx2.a(nx2Var);
        aVar.g = new c(qx2Var.b(), qx2Var.a());
        nx2 nx2VarA = aVar.a();
        int i = nx2VarA.c;
        if (i < 200 || i >= 300) {
            try {
                return ox2.a(xs3.a(qx2Var), nx2VarA);
            } finally {
                qx2Var.close();
            }
        }
        if (i == 204 || i == 205) {
            qx2Var.close();
            return ox2.c(null, nx2VarA);
        }
        b bVar = new b(qx2Var);
        try {
            return ox2.c(this.d.convert(bVar), nx2VarA);
        } catch (RuntimeException e) {
            IOException iOException = bVar.d;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    @Override // defpackage.cu
    public final ox2<T> execute() {
        bu buVarC;
        synchronized (this) {
            if (this.h) {
                throw new IllegalStateException("Already executed.");
            }
            this.h = true;
            buVarC = c();
        }
        if (this.e) {
            ((uq2) buVarC).cancel();
        }
        return d(((uq2) buVarC).c());
    }

    @Override // defpackage.cu
    public final boolean g() {
        boolean z = true;
        if (this.e) {
            return true;
        }
        synchronized (this) {
            bu buVar = this.f;
            if (buVar == null || !((uq2) buVar).b.d) {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.cu
    public final synchronized yv2 request() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return ((uq2) c()).e;
    }
}
