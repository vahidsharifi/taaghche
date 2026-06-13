package defpackage;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.ListIterator;
import nene.downloadmanager.core.a;
import nene.downloadmanager.exceptions.NeneRuntimeException;

/* JADX INFO: loaded from: classes3.dex */
public final class d82 {
    public a a;

    static {
        f72.b("Nene");
    }

    public d82(Context context, xb2 xb2Var, pm0 pm0Var, gn0 gn0Var) {
        if (e72.a == null) {
            e72.a = context.getApplicationContext();
            c82.h.getLooper();
            f82.a.getLooper();
        } else {
            context.getApplicationContext();
        }
        this.a = new a(TextUtils.isEmpty("neneDb") ? null : "neneDb", xb2Var, pm0Var, gn0Var);
    }

    public final wm0 a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Object obj, int i) {
        xm0 next;
        int iB;
        if (str3 != null && d(str3) != null) {
            StringBuilder sbA = p12.a("A download with given downloadKey exist, ");
            sbA.append(d(str3));
            throw new NeneRuntimeException(sbA.toString());
        }
        xm0 xm0Var = new xm0(str, str2, str3, obj);
        a aVar = this.a;
        if (aVar.h == null && (xm0Var.b == null || xm0Var.c == null)) {
            throw new IllegalArgumentException("If DownloadPreProcess is not set, both URL and file path should be provided");
        }
        int i2 = i == 200 ? 301 : 300;
        if (i == 201 || i == 202 || i == 200) {
            xm0Var.j(110);
        } else {
            if (i != 203) {
                throw new NeneRuntimeException("Download priority is wrong");
            }
            xm0Var.j(120);
        }
        aVar.c.a(xm0Var, i2);
        if (i == 202 && aVar.d.e() >= aVar.a.b) {
            List listE = aVar.c.e();
            listE.size();
            xm0 xm0Var2 = (xm0) listE.get(listE.size() - 1);
            aVar.d.d(xm0Var2, true);
            xm0Var2.j(110);
            ym0 ym0Var = aVar.c;
            ListIterator<xm0> listIteratorD = ym0Var.d(xm0Var2);
            if (listIteratorD.hasNext() && (iB = ym0.b(xm0Var2, (next = listIteratorD.next()))) >= 0 && iB == 0) {
                listIteratorD.remove();
                listIteratorD.previous();
                listIteratorD.add(next);
                ym0Var.g();
            }
            aVar.f(xm0Var2, 251);
        }
        aVar.f(xm0Var, 250);
        aVar.c();
        return xm0Var;
    }

    public final void b() {
        this.a.n = false;
    }

    public final void c() {
        this.a.n = true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.HashMap, java.util.Map<java.lang.String, xm0>] */
    public final wm0 d(String str) {
        return (xm0) this.a.c.f.get(str);
    }

    public final boolean e(int i) {
        a aVar = this.a;
        xm0 xm0VarC = aVar.c.c(i);
        aVar.getClass();
        if (!xm0VarC.h(120, "pauseDownload")) {
            return false;
        }
        if (xm0VarC.f == 100) {
            aVar.d.d(xm0VarC, true);
        }
        xm0VarC.j(120);
        aVar.c.f(xm0VarC, 300);
        aVar.f(xm0VarC, 251);
        aVar.c();
        return true;
    }

    public final boolean f(nm0 nm0Var) {
        dz dzVar = this.a.e;
        if (nm0Var == null) {
            throw new NullPointerException("Cannot register null listener");
        }
        if (dzVar.a.contains(nm0Var)) {
            nm0Var.toString();
            return false;
        }
        dzVar.a.add(nm0Var);
        dzVar.a.size();
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.HashMap, java.util.Map<java.lang.String, xm0>] */
    public final void g(String str) {
        a aVar = this.a;
        aVar.e((xm0) aVar.c.f.get(str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r7.h(110, "startDownload") == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(int r7, int r8) {
        /*
            r6 = this;
            nene.downloadmanager.core.a r0 = r6.a
            ym0 r1 = r0.c
            xm0 r7 = r1.c(r7)
            r0.getClass()
            int r1 = r7.f
            r2 = 1
            r3 = 100
            if (r1 != r3) goto L16
            r7.toString()
            goto L38
        L16:
            r3 = 203(0xcb, float:2.84E-43)
            if (r8 != r3) goto L1e
            r7.toString()
            goto L38
        L1e:
            r3 = 202(0xca, float:2.83E-43)
            r4 = 110(0x6e, float:1.54E-43)
            if (r1 != r4) goto L30
            if (r8 == r3) goto L3a
            defpackage.e72.c(r4)
            defpackage.e72.b(r3)
            r7.toString()
            goto L38
        L30:
            java.lang.String r1 = "startDownload"
            boolean r1 = r7.h(r4, r1)
            if (r1 != 0) goto L3a
        L38:
            r2 = 0
            goto La2
        L3a:
            r1 = 201(0xc9, float:2.82E-43)
            if (r8 == r1) goto L5f
            if (r8 != r3) goto L41
            goto L5f
        L41:
            r1 = 200(0xc8, float:2.8E-43)
            if (r8 != r1) goto L48
            r1 = 301(0x12d, float:4.22E-43)
            goto L61
        L48:
            nene.downloadmanager.exceptions.NeneRuntimeException r7 = new nene.downloadmanager.exceptions.NeneRuntimeException
            java.lang.String r0 = "Given download priority is not correct: "
            java.lang.StringBuilder r0 = defpackage.p12.a(r0)
            java.lang.String r8 = defpackage.e72.b(r8)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        L5f:
            r1 = 300(0x12c, float:4.2E-43)
        L61:
            r5 = 251(0xfb, float:3.52E-43)
            if (r8 != r3) goto L90
            o7 r8 = r0.d
            int r8 = r8.e()
            h82 r3 = r0.a
            int r3 = r3.b
            if (r8 < r3) goto L90
            ym0 r8 = r0.c
            java.util.List r8 = r8.e()
            r8.size()
            int r3 = r8.size()
            int r3 = r3 - r2
            java.lang.Object r8 = r8.get(r3)
            xm0 r8 = (defpackage.xm0) r8
            o7 r3 = r0.d
            r3.d(r8, r2)
            r8.j(r4)
            r0.f(r8, r5)
        L90:
            int r8 = r7.f
            if (r8 == r4) goto L97
            r7.j(r4)
        L97:
            ym0 r8 = r0.c
            r8.f(r7, r1)
            r0.f(r7, r5)
            r0.c()
        La2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d82.h(int, int):boolean");
    }
}
