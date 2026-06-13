package defpackage;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.microsoft.appcenter.crashes.Crashes;
import defpackage.b63;
import defpackage.ck2;
import defpackage.f82;
import defpackage.ik2;
import defpackage.rm0;
import defpackage.v53;
import ir.taaghche.core.exception.TaghcheNeneException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException;
import nene.downloadmanager.exceptions.downloadfail.TaghcheNetworkTokenExpiredException;

/* JADX INFO: loaded from: classes3.dex */
public final class hn0 implements ik2.a, v53.a, ck2.a {
    public static final /* synthetic */ int r = 0;
    public final h82 a;
    public cg1 b;
    public bn0 c;
    public j80 d;
    public xm0 f;
    public final int n;
    public gn0 p;
    public b63 g = new b63();
    public ik2 h = null;
    public ck2 i = null;
    public long j = 0;
    public int k = 10;
    public String l = null;
    public NeneDownloadFailException m = null;
    public int o = 0;
    public a q = new a();
    public wn3 e = new wn3();

    public class a extends f82.a {
        public int c = 0;

        public a() {
        }

        @Override // f82.a
        public final void a() {
            hn0 hn0Var = hn0.this;
            int i = this.c + 1;
            this.c = i;
            hn0Var.k();
            hn0Var.e.a(0L);
            Math.round((hn0Var.e.c * 1000.0f) / 3000.0f);
            if (i % 15 == 0) {
                long j = hn0Var.f.i;
            }
            hn0Var.f.getClass();
            cg1 cg1Var = hn0Var.b;
            xm0 xm0Var = hn0Var.f;
            nene.downloadmanager.core.a aVar = (nene.downloadmanager.core.a) cg1Var;
            if (aVar.n) {
                Iterator<nm0> it = aVar.e.a.iterator();
                while (it.hasNext()) {
                    it.next().G0(xm0Var);
                }
            }
        }
    }

    static {
        f72.b("Downloader");
    }

    public hn0(cg1 cg1Var, h82 h82Var, xm0 xm0Var, bn0 bn0Var, j80 j80Var, gn0 gn0Var) {
        this.b = cg1Var;
        this.a = h82Var;
        this.f = xm0Var;
        this.c = bn0Var;
        this.d = j80Var;
        this.n = h82Var.a * 2;
        this.p = gn0Var;
    }

    public final void a(w53 w53Var, boolean z) {
        long j = w53Var.g;
        b63 b63Var = this.g;
        b63Var.a.size();
        b63.a aVar = new b63.a(w53Var);
        b63Var.a.add(aVar);
        if (z) {
            aVar.a(300);
        } else {
            f(aVar);
        }
    }

    public final void b() {
        k();
        int i = 1;
        this.q.a++;
        ik2 ik2Var = this.h;
        if (ik2Var != null) {
            ik2Var.a();
        } else {
            i = 0;
        }
        for (b63.a aVar : this.g.a) {
            v53 v53Var = aVar.b;
            if (v53Var != null && v53.n(aVar.c)) {
                i++;
                v53Var.a();
            }
        }
        ck2 ck2Var = this.i;
        if (ck2Var != null) {
            i++;
            ck2Var.a();
        }
        if (i == 0) {
            i();
        }
    }

    public final void c() {
        j(104);
        b63 b63Var = this.g;
        b63Var.getClass();
        ArrayList arrayList = new ArrayList(b63Var.a.size());
        Iterator<b63.a> it = b63Var.a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a);
        }
        ck2 ck2Var = new ck2(this, new xm0(this.f), this.l, arrayList, this.d, this.p);
        ck2Var.d(this.a.c, new Void[0]);
        this.i = ck2Var;
    }

    public final void d(@NonNull NeneDownloadFailException neneDownloadFailException) {
        String str;
        this.k = 400;
        b();
        cg1 cg1Var = this.b;
        xm0 xm0Var = this.f;
        nene.downloadmanager.core.a aVar = (nene.downloadmanager.core.a) cg1Var;
        aVar.d.d(xm0Var, false);
        xm0Var.j(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        xm0Var.i(neneDownloadFailException.b());
        xm0Var.k = neneDownloadFailException;
        aVar.c.f(xm0Var, 300);
        aVar.f(xm0Var, 251);
        aVar.c();
        pm0 pm0Var = aVar.b;
        if (pm0Var != null) {
            rm0.a aVar2 = (rm0.a) pm0Var;
            if (rm0.this.h(xm0Var).intValue() == 8 && (neneDownloadFailException instanceof TaghcheNetworkTokenExpiredException)) {
                zn znVarQ = ((he0) aVar2.a.c).q(rm0.this.d(xm0Var).intValue());
                if (rm0.h.contains(Integer.valueOf(znVarQ.getBook().getId()))) {
                    rm0 rm0Var = rm0.this;
                    wm0 wm0VarD = rm0Var.b.d(rm0Var.c(znVarQ.getBook(), znVarQ));
                    znVarQ.setDownloadId(-4);
                    znVarQ.setStoragePath(null);
                    ((he0) aVar2.a.c).c0(znVarQ);
                    if (wm0VarD != null) {
                        rm0.this.b.a.a((xm0) wm0VarD);
                        rm0.this.b.g(((xm0) wm0VarD).d);
                        return;
                    }
                    return;
                }
                jp book = znVarQ.getBook();
                rm0.h.add(Integer.valueOf(book.getId()));
                for (zn znVar : book.getAudioFilesOnLocal()) {
                    rm0 rm0Var2 = rm0.this;
                    wm0 wm0VarD2 = rm0Var2.b.d(rm0Var2.c(book, znVar));
                    if (wm0VarD2 != null) {
                        xm0 xm0Var2 = (xm0) wm0VarD2;
                        if (xm0Var2.f != 140) {
                            znVar.setDownloadId(-4);
                            znVar.setStoragePath(null);
                            ((he0) aVar2.a.c).c0(znVar);
                            rm0.this.b.a.a((xm0) wm0VarD2);
                            rm0.this.b.g(xm0Var2.d);
                        }
                    }
                }
                aVar2.b.d(new se(((he0) aVar2.a.c).p(book.getId())));
                aVar2.b.d(new ft2(book.getId()));
                return;
            }
            int iB = neneDownloadFailException.b();
            if ((iB == 132 || iB == 133 || iB == 137 || iB == 1331 || iB == 1332) ? false : true) {
                rm0.this.t();
                rm0 rm0Var3 = rm0.this;
                rm0Var3.getClass();
                StringBuilder sb = new StringBuilder();
                StringBuilder sbA = p12.a("id: ");
                sbA.append(xm0Var.a);
                sbA.append("\nsource: ");
                sbA.append(xm0Var.b);
                sbA.append("\ndestination: ");
                sbA.append(xm0Var.c);
                sbA.append("\ndetailStatus: ");
                sbA.append(xm0Var.g);
                sbA.append("\nstatus: ");
                sbA.append(xm0Var.f);
                sbA.append("\n\n");
                sb.append(sbA.toString());
                sb.append(mj0.a(rm0Var3.a, -1, false));
                String string = sb.toString();
                pa.c("DownloadHandler:downloadInfo=" + string);
                vs0 vs0VarF = vs0.f(string, "description");
                HashMap map = new HashMap();
                if (rm0Var3.m()) {
                    g1 g1VarD = rm0Var3.d.d();
                    str = !ma0.m(g1VarD.email) ? g1VarD.email : g1VarD.phone;
                } else {
                    str = "-1";
                }
                map.put("contact", str);
                Crashes.x(new TaghcheNeneException(neneDownloadFailException), map, Collections.singletonList(vs0VarF));
                pa.c("DownloadHandler:DownloadHandler");
                pa.d(neneDownloadFailException);
            }
        }
    }

    public final boolean e() {
        return this.k == 100;
    }

    public final void f(b63.a aVar) {
        v53 v53Var = new v53(this, new w53(aVar.a), this.p);
        aVar.b = v53Var;
        aVar.c = 10;
        aVar.a(100);
        v53Var.d(this.a.c, new Void[0]);
    }

    public final void g(v53 v53Var, NeneDownloadFailException neneDownloadFailException) {
        int i = 0;
        this.o = 0;
        NeneDownloadFailException neneDownloadFailException2 = this.m;
        if (neneDownloadFailException2 == null) {
            this.m = neneDownloadFailException;
        } else {
            String str = NeneDownloadFailException.a;
            int iB = neneDownloadFailException.b();
            int iB2 = neneDownloadFailException2.b();
            int i2 = -1;
            int i3 = -1;
            while (true) {
                if (i2 != -1 && i3 != -1) {
                    break;
                }
                int[] iArr = NeneDownloadFailException.b;
                if (i >= iArr.length) {
                    break;
                }
                if (iArr[i] == iB) {
                    i2 = i;
                }
                if (iArr[i] == iB2) {
                    i3 = i;
                }
                i++;
            }
            if (i2 - i3 <= 0) {
                this.m = neneDownloadFailException;
            }
        }
        l(v53Var.i, 400);
    }

    public final void h(v53 v53Var, long j) {
        this.o++;
        w53 w53Var = this.g.c(v53Var).a;
        long j2 = j - w53Var.g;
        w53Var.f(j);
        this.j += j2;
        this.e.a(j2);
        if (!this.g.a(400) || this.o < this.n) {
            return;
        }
        for (b63.a aVar : this.g.a) {
            if (aVar.c == 400 && aVar.d < 3) {
                int i = aVar.a.a;
                f(aVar);
            }
        }
        this.g.b();
    }

    public final void i() {
        this.k = 500;
        this.g.b();
        if (this.f.c != null) {
            jy0.d().e(this.f.c);
        }
    }

    public final void j(int i) {
        xm0 xm0Var = this.f;
        if (xm0Var.g != i) {
            xm0Var.i(i);
            if (i == 103) {
                a aVar = this.q;
                aVar.a();
                f82.a.postDelayed(new e82(aVar, aVar.a), aVar.b);
            } else {
                this.q.a++;
                k();
            }
            ((nene.downloadmanager.core.a) this.b).b(this.f, 251);
        }
    }

    public final void k() {
        long j = this.j;
        if (j <= 0) {
            return;
        }
        this.f.i += j;
        this.j = 0L;
    }

    public final void l(int i, int i2) {
        boolean z;
        b63.a aVar = this.g.a.get(i - 1);
        if (aVar.c != i2) {
            aVar.a(i2);
            if (!v53.n(i2)) {
                aVar.b = null;
            }
            if (this.g.a(200)) {
                if (e()) {
                    j(103);
                    return;
                }
                return;
            }
            if (this.g.a(100)) {
                if (e()) {
                    j(102);
                    return;
                }
                return;
            }
            Iterator<b63.a> it = this.g.a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                } else if (it.next().c != 300) {
                    z = false;
                    break;
                }
            }
            if (z) {
                c();
            } else if (this.g.a(500)) {
                i();
            } else {
                this.g.b();
                d(this.m);
            }
        }
    }
}
