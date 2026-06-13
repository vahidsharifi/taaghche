package defpackage;

import com.google.android.exoplayer2.util.FileTypes;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import defpackage.ga0;
import defpackage.nj1;
import defpackage.nx2;
import defpackage.yv2;
import defpackage.z81;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class zr implements nj1 {
    public final ga0 a;

    public zr(ga0 ga0Var) {
        this.a = ga0Var;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    @Override // defpackage.nj1
    public final nx2 a(nj1.a aVar) {
        boolean z;
        wq2 wq2Var = (wq2) aVar;
        yv2 yv2Var = wq2Var.f;
        yv2Var.getClass();
        yv2.a aVar2 = new yv2.a(yv2Var);
        dw2 dw2Var = yv2Var.d;
        if (dw2Var != null) {
            g22 g22VarB = dw2Var.b();
            if (g22VarB != null) {
                aVar2.c(FileTypes.HEADER_CONTENT_TYPE, g22VarB.a);
            }
            long jA = dw2Var.a();
            if (jA != -1) {
                aVar2.c("Content-Length", Long.toString(jA));
                aVar2.e("Transfer-Encoding");
            } else {
                aVar2.c("Transfer-Encoding", "chunked");
                aVar2.e("Content-Length");
            }
        }
        if (yv2Var.b("Host") == null) {
            aVar2.c("Host", ps3.o(yv2Var.a, false));
        }
        if (yv2Var.b("Connection") == null) {
            aVar2.c("Connection", "Keep-Alive");
        }
        if (yv2Var.b("Accept-Encoding") == null && yv2Var.b("Range") == null) {
            aVar2.c("Accept-Encoding", "gzip");
            z = true;
        } else {
            z = false;
        }
        ((ga0.a) this.a).getClass();
        List listEmptyList = Collections.emptyList();
        if (!listEmptyList.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = listEmptyList.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append("; ");
                }
                fa0 fa0Var = (fa0) listEmptyList.get(i);
                sb.append(fa0Var.a);
                sb.append('=');
                sb.append(fa0Var.b);
            }
            aVar2.c("Cookie", sb.toString());
        }
        if (yv2Var.b(AbstractSpiCall.HEADER_USER_AGENT) == null) {
            aVar2.c(AbstractSpiCall.HEADER_USER_AGENT, "okhttp/3.12.12");
        }
        nx2 nx2VarA = wq2Var.a(aVar2.b());
        nf1.d(this.a, yv2Var.a, nx2VarA.f);
        nx2.a aVar3 = new nx2.a(nx2VarA);
        aVar3.a = yv2Var;
        if (z && "gzip".equalsIgnoreCase(nx2VarA.b("Content-Encoding")) && nf1.b(nx2VarA)) {
            d81 d81Var = new d81(nx2VarA.g.g());
            z81.a aVarE = nx2VarA.f.e();
            aVarE.c("Content-Encoding");
            aVarE.c("Content-Length");
            ?? r0 = aVarE.a;
            String[] strArr = (String[]) r0.toArray(new String[r0.size()]);
            z81.a aVar4 = new z81.a();
            Collections.addAll(aVar4.a, strArr);
            aVar3.f = aVar4;
            String strB = nx2VarA.b(FileTypes.HEADER_CONTENT_TYPE);
            Logger logger = sb2.a;
            aVar3.g = new xq2(strB, -1L, new tq2(d81Var));
        }
        return aVar3.a();
    }
}
