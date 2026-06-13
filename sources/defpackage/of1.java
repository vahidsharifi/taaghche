package defpackage;

import com.google.android.exoplayer2.util.FileTypes;
import defpackage.nj1;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class of1 implements nj1 {
    public static final Charset d = Charset.forName("UTF-8");
    public final a a;
    public volatile Set<String> b;
    public volatile int c;

    public interface a {
        public static final C0164a a = new C0164a();

        /* JADX INFO: renamed from: of1$a$a, reason: collision with other inner class name */
        public class C0164a implements a {
            public final void a(String str) {
                kg2.a.m(4, str, null);
            }
        }
    }

    public of1() {
        a.C0164a c0164a = a.a;
        this.b = Collections.emptySet();
        this.c = 1;
        this.a = c0164a;
    }

    public static boolean b(z81 z81Var) {
        String strC = z81Var.c("Content-Encoding");
        return (strC == null || strC.equalsIgnoreCase("identity") || strC.equalsIgnoreCase("gzip")) ? false : true;
    }

    public static boolean c(fs fsVar) {
        try {
            fs fsVar2 = new fs();
            long j = fsVar.b;
            fsVar.I(fsVar2, 0L, j < 64 ? j : 64L);
            for (int i = 0; i < 16; i++) {
                if (fsVar2.q()) {
                    return true;
                }
                int iG0 = fsVar2.g0();
                if (Character.isISOControl(iG0) && !Character.isWhitespace(iG0)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // defpackage.nj1
    public final nx2 a(nj1.a aVar) throws Exception {
        String string;
        long j;
        char c;
        String string2;
        int i = this.c;
        wq2 wq2Var = (wq2) aVar;
        yv2 yv2Var = wq2Var.f;
        if (i == 1) {
            return wq2Var.a(yv2Var);
        }
        boolean z = i == 4;
        boolean z2 = z || i == 3;
        dw2 dw2Var = yv2Var.d;
        boolean z3 = dw2Var != null;
        vq2 vq2Var = wq2Var.d;
        StringBuilder sbA = p12.a("--> ");
        sbA.append(yv2Var.b);
        sbA.append(' ');
        sbA.append(yv2Var.a);
        if (vq2Var != null) {
            StringBuilder sbA2 = p12.a(" ");
            sbA2.append(vq2Var.g);
            string = sbA2.toString();
        } else {
            string = "";
        }
        sbA.append(string);
        String string3 = sbA.toString();
        if (!z2 && z3) {
            StringBuilder sbE = v1.e(string3, " (");
            sbE.append(dw2Var.a());
            sbE.append("-byte body)");
            string3 = sbE.toString();
        }
        ((a.C0164a) this.a).a(string3);
        if (z2) {
            if (z3) {
                if (dw2Var.b() != null) {
                    a aVar2 = this.a;
                    StringBuilder sbA3 = p12.a("Content-Type: ");
                    sbA3.append(dw2Var.b());
                    ((a.C0164a) aVar2).a(sbA3.toString());
                }
                if (dw2Var.a() != -1) {
                    a aVar3 = this.a;
                    StringBuilder sbA4 = p12.a("Content-Length: ");
                    sbA4.append(dw2Var.a());
                    ((a.C0164a) aVar3).a(sbA4.toString());
                }
            }
            z81 z81Var = yv2Var.c;
            int length = z81Var.a.length / 2;
            for (int i2 = 0; i2 < length; i2++) {
                String strD = z81Var.d(i2);
                if (!FileTypes.HEADER_CONTENT_TYPE.equalsIgnoreCase(strD) && !"Content-Length".equalsIgnoreCase(strD)) {
                    d(z81Var, i2);
                }
            }
            if (!z || !z3) {
                a aVar4 = this.a;
                StringBuilder sbA5 = p12.a("--> END ");
                sbA5.append(yv2Var.b);
                ((a.C0164a) aVar4).a(sbA5.toString());
            } else if (b(yv2Var.c)) {
                ((a.C0164a) this.a).a(h0.a(p12.a("--> END "), yv2Var.b, " (encoded body omitted)"));
            } else {
                fs fsVar = new fs();
                dw2Var.d(fsVar);
                Charset charsetA = d;
                g22 g22VarB = dw2Var.b();
                if (g22VarB != null) {
                    charsetA = g22VarB.a(charsetA);
                }
                ((a.C0164a) this.a).a("");
                if (c(fsVar)) {
                    ((a.C0164a) this.a).a(fsVar.F(charsetA));
                    a aVar5 = this.a;
                    StringBuilder sbA6 = p12.a("--> END ");
                    sbA6.append(yv2Var.b);
                    sbA6.append(" (");
                    sbA6.append(dw2Var.a());
                    sbA6.append("-byte body)");
                    ((a.C0164a) aVar5).a(sbA6.toString());
                } else {
                    a aVar6 = this.a;
                    StringBuilder sbA7 = p12.a("--> END ");
                    sbA7.append(yv2Var.b);
                    sbA7.append(" (binary ");
                    sbA7.append(dw2Var.a());
                    sbA7.append("-byte body omitted)");
                    ((a.C0164a) aVar6).a(sbA7.toString());
                }
            }
        }
        long jNanoTime = System.nanoTime();
        try {
            nx2 nx2VarA = ((wq2) aVar).a(yv2Var);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            qx2 qx2Var = nx2VarA.g;
            long jA = qx2Var.a();
            String str = jA != -1 ? jA + "-byte" : "unknown-length";
            a aVar7 = this.a;
            StringBuilder sbA8 = p12.a("<-- ");
            sbA8.append(nx2VarA.c);
            if (nx2VarA.d.isEmpty()) {
                string2 = "";
                j = jA;
                c = ' ';
            } else {
                StringBuilder sb = new StringBuilder();
                j = jA;
                c = ' ';
                sb.append(' ');
                sb.append(nx2VarA.d);
                string2 = sb.toString();
            }
            sbA8.append(string2);
            sbA8.append(c);
            sbA8.append(nx2VarA.a.a);
            sbA8.append(" (");
            sbA8.append(millis);
            sbA8.append("ms");
            ((a.C0164a) aVar7).a(b7.a(sbA8, !z2 ? ze.d(", ", str, " body") : "", ')'));
            if (z2) {
                z81 z81Var2 = nx2VarA.f;
                int length2 = z81Var2.a.length / 2;
                for (int i3 = 0; i3 < length2; i3++) {
                    d(z81Var2, i3);
                }
                if (!z || !nf1.b(nx2VarA)) {
                    ((a.C0164a) this.a).a("<-- END HTTP");
                } else if (b(nx2VarA.f)) {
                    ((a.C0164a) this.a).a("<-- END HTTP (encoded body omitted)");
                } else {
                    js jsVarG = qx2Var.g();
                    jsVarG.c(Long.MAX_VALUE);
                    fs fsVarH = jsVarG.h();
                    Long l = null;
                    d81 d81Var = null;
                    if ("gzip".equalsIgnoreCase(z81Var2.c("Content-Encoding"))) {
                        Long lValueOf = Long.valueOf(fsVarH.b);
                        try {
                            d81 d81Var2 = new d81(fsVarH.clone());
                            try {
                                fsVarH = new fs();
                                fsVarH.v(d81Var2);
                                d81Var2.close();
                                l = lValueOf;
                            } catch (Throwable th) {
                                th = th;
                                d81Var = d81Var2;
                                if (d81Var != null) {
                                    d81Var.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    Charset charsetA2 = d;
                    g22 g22VarB2 = qx2Var.b();
                    if (g22VarB2 != null) {
                        charsetA2 = g22VarB2.a(charsetA2);
                    }
                    if (!c(fsVarH)) {
                        ((a.C0164a) this.a).a("");
                        ((a.C0164a) this.a).a(v1.d(p12.a("<-- END HTTP (binary "), fsVarH.b, "-byte body omitted)"));
                        return nx2VarA;
                    }
                    if (j != 0) {
                        ((a.C0164a) this.a).a("");
                        ((a.C0164a) this.a).a(fsVarH.clone().F(charsetA2));
                    }
                    if (l != null) {
                        a aVar8 = this.a;
                        StringBuilder sbA9 = p12.a("<-- END HTTP (");
                        sbA9.append(fsVarH.b);
                        sbA9.append("-byte, ");
                        sbA9.append(l);
                        sbA9.append("-gzipped-byte body)");
                        ((a.C0164a) aVar8).a(sbA9.toString());
                    } else {
                        ((a.C0164a) this.a).a(v1.d(p12.a("<-- END HTTP ("), fsVarH.b, "-byte body)"));
                    }
                }
            }
            return nx2VarA;
        } catch (Exception e) {
            ((a.C0164a) this.a).a("<-- HTTP FAILED: " + e);
            throw e;
        }
    }

    public final void d(z81 z81Var, int i) {
        String strG = this.b.contains(z81Var.d(i)) ? "██" : z81Var.g(i);
        ((a.C0164a) this.a).a(z81Var.d(i) + ": " + strG);
    }
}
