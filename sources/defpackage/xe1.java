package defpackage;

import defpackage.qe1;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class xe1 extends h72 {
    public final /* synthetic */ boolean b = false;
    public final /* synthetic */ se4 c;
    public final /* synthetic */ qe1.f d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe1(qe1.f fVar, Object[] objArr, se4 se4Var) {
        super("OkHttp %s ACK Settings", objArr);
        this.d = fVar;
        this.c = se4Var;
    }

    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, af1>] */
    @Override // defpackage.h72
    public final void a() {
        af1[] af1VarArr;
        long j;
        qe1.f fVar = this.d;
        boolean z = this.b;
        se4 se4Var = this.c;
        synchronized (qe1.this.z) {
            synchronized (qe1.this) {
                int iA = qe1.this.s.a();
                if (z) {
                    se4 se4Var2 = qe1.this.s;
                    se4Var2.a = 0;
                    Arrays.fill((int[]) se4Var2.b, 0);
                }
                se4 se4Var3 = qe1.this.s;
                se4Var3.getClass();
                int i = 0;
                while (true) {
                    boolean z2 = true;
                    if (i >= 10) {
                        break;
                    }
                    if (((1 << i) & se4Var.a) == 0) {
                        z2 = false;
                    }
                    if (z2) {
                        se4Var3.c(i, ((int[]) se4Var.b)[i]);
                    }
                    i++;
                }
                int iA2 = qe1.this.s.a();
                af1VarArr = null;
                if (iA2 == -1 || iA2 == iA) {
                    j = 0;
                } else {
                    j = iA2 - iA;
                    if (!qe1.this.c.isEmpty()) {
                        af1VarArr = (af1[]) qe1.this.c.values().toArray(new af1[qe1.this.c.size()]);
                    }
                }
            }
            try {
                qe1 qe1Var = qe1.this;
                qe1Var.z.a(qe1Var.s);
            } catch (IOException unused) {
                qe1.a(qe1.this);
            }
        }
        if (af1VarArr != null) {
            for (af1 af1Var : af1VarArr) {
                synchronized (af1Var) {
                    af1Var.b += j;
                    if (j > 0) {
                        af1Var.notifyAll();
                    }
                }
            }
        }
        qe1.C.execute(new ye1(fVar, qe1.this.d));
    }
}
