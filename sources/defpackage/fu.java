package defpackage;

import defpackage.nj1;
import defpackage.nx2;
import java.net.ProtocolException;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class fu implements nj1 {
    public final boolean a;

    public static final class a extends j21 {
        public a(dc3 dc3Var) {
            super(dc3Var);
        }

        @Override // defpackage.j21, defpackage.dc3
        public final void write(fs fsVar, long j) {
            super.write(fsVar, j);
        }
    }

    public fu(boolean z) {
        this.a = z;
    }

    @Override // defpackage.nj1
    public final nx2 a(nj1.a aVar) throws ProtocolException {
        nx2 nx2VarA;
        wq2 wq2Var = (wq2) aVar;
        hf1 hf1Var = wq2Var.c;
        if3 if3Var = wq2Var.b;
        vq2 vq2Var = wq2Var.d;
        yv2 yv2Var = wq2Var.f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        wq2Var.h.getClass();
        hf1Var.a(yv2Var);
        wq2Var.h.getClass();
        nx2.a aVarC = null;
        if (m80.g(yv2Var.b) && yv2Var.d != null) {
            if ("100-continue".equalsIgnoreCase(yv2Var.b("Expect"))) {
                hf1Var.d();
                wq2Var.h.getClass();
                aVarC = hf1Var.c(true);
            }
            if (aVarC == null) {
                wq2Var.h.getClass();
                a aVar2 = new a(hf1Var.b(yv2Var, yv2Var.d.a()));
                Logger logger = sb2.a;
                sq2 sq2Var = new sq2(aVar2);
                yv2Var.d.d(sq2Var);
                sq2Var.close();
                wq2Var.h.getClass();
            } else if (!vq2Var.h()) {
                if3Var.f();
            }
        }
        hf1Var.finishRequest();
        if (aVarC == null) {
            wq2Var.h.getClass();
            aVarC = hf1Var.c(false);
        }
        aVarC.a = yv2Var;
        aVarC.e = if3Var.b().f;
        aVarC.k = jCurrentTimeMillis;
        aVarC.l = System.currentTimeMillis();
        nx2 nx2VarA2 = aVarC.a();
        int i = nx2VarA2.c;
        if (i == 100) {
            nx2.a aVarC2 = hf1Var.c(false);
            aVarC2.a = yv2Var;
            aVarC2.e = if3Var.b().f;
            aVarC2.k = jCurrentTimeMillis;
            aVarC2.l = System.currentTimeMillis();
            nx2VarA2 = aVarC2.a();
            i = nx2VarA2.c;
        }
        wq2Var.h.getClass();
        if (this.a && i == 101) {
            nx2.a aVar3 = new nx2.a(nx2VarA2);
            aVar3.g = ps3.c;
            nx2VarA = aVar3.a();
        } else {
            nx2.a aVar4 = new nx2.a(nx2VarA2);
            aVar4.g = hf1Var.e(nx2VarA2);
            nx2VarA = aVar4.a();
        }
        if ("close".equalsIgnoreCase(nx2VarA.a.b("Connection")) || "close".equalsIgnoreCase(nx2VarA.b("Connection"))) {
            if3Var.f();
        }
        if ((i != 204 && i != 205) || nx2VarA.g.a() <= 0) {
            return nx2VarA;
        }
        StringBuilder sbE = wc0.e("HTTP ", i, " had non-zero Content-Length: ");
        sbE.append(nx2VarA.g.a());
        throw new ProtocolException(sbE.toString());
    }
}
