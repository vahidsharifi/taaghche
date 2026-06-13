package defpackage;

import android.text.Layout;
import android.text.Spannable;
import android.view.View;
import android.view.animation.TranslateAnimation;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.mybook.reader.epub.ui.EpubNoteDialogFragment;
import ir.taaghche.taaghche_epub.view.EpubReaderView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zd2 {
    public kc3 a;
    public or0 b;
    public l8 c;
    public EpubReaderView d;
    public EpubReaderView e;
    public yd2 f;
    public yd2 g;
    public boolean i;
    public yd2 h = null;
    public a k = new a();
    public boolean l = false;
    public b m = new b();
    public c n = new c();
    public int j = 1;

    public class a implements ks0 {
        public a() {
        }

        @Override // defpackage.ks0
        public final void a(View view, int i) {
            EpubReaderActivity.n nVar = (EpubReaderActivity.n) zd2.this;
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            if (epubReaderActivity.K) {
                return;
            }
            epubReaderActivity.f0();
            EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
            epubReaderActivity2.k0 = ((he0) epubReaderActivity2.d.c).t(i);
            EpubReaderActivity.this.l0 = (e91) view.getTag();
            EpubReaderActivity epubReaderActivity3 = EpubReaderActivity.this;
            if (epubReaderActivity3.k0 == null) {
                epubReaderActivity3.l0.r();
                EpubReaderActivity.this.H.d.l(i);
                return;
            }
            if (epubReaderActivity3.panelTop.o()) {
                EpubReaderActivity.this.o0(true);
            }
            EpubReaderActivity epubReaderActivity4 = EpubReaderActivity.this;
            EpubReaderActivity.I(epubReaderActivity4, epubReaderActivity4.k0.getId());
            EpubReaderActivity epubReaderActivity5 = EpubReaderActivity.this;
            EpubReaderActivity.J(epubReaderActivity5, epubReaderActivity5.k0, false);
        }

        @Override // defpackage.ks0
        public final void b() {
            zd2 zd2Var = zd2.this;
            if (zd2Var.i) {
                if (zd2Var.c()) {
                    return;
                }
                ((EpubReaderActivity.l) zd2.this.c).a();
            } else {
                if (zd2Var.b()) {
                    return;
                }
                ((EpubReaderActivity.l) zd2.this.c).a();
            }
        }

        @Override // defpackage.ks0
        public final void c(EpubReaderView epubReaderView, float f, float f2) {
            q91 q91Var;
            EpubReaderActivity.n nVar = (EpubReaderActivity.n) zd2.this;
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            if (!epubReaderActivity.K && epubReaderView == epubReaderActivity.H.d) {
                epubReaderActivity.f0();
                EpubReaderActivity.this.l0 = new e91(epubReaderView.getEpubReaderView(), EpubReaderActivity.this.w0);
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                epubReaderActivity2.l0.b = epubReaderActivity2.l.F();
                EpubReaderActivity epubReaderActivity3 = EpubReaderActivity.this;
                e91 e91Var = epubReaderActivity3.l0;
                yd2 yd2Var = epubReaderActivity3.H.f;
                e91Var.getClass();
                Spannable spannable = (Spannable) yd2Var.a;
                int i = e91Var.i(e91Var.r, (int) f, (int) f2);
                boolean z = false;
                int[] iArr = {i, i + 1};
                e91Var.t(spannable, i, iArr);
                int i2 = iArr[0];
                int i3 = iArr[1];
                Spannable spannable2 = e91Var.v;
                if (spannable2 != null && (q91Var = e91Var.w) != null) {
                    spannable2.removeSpan(q91Var);
                }
                e91Var.n = false;
                e91Var.o = false;
                e91Var.p = true;
                e91Var.v = (Spannable) e91Var.q.getText();
                e91Var.w = new q91(e91Var.b);
                e91Var.u = yd2Var;
                e91Var.i = e91Var.j(e91Var.r, e91Var.v, i2, true);
                Layout layout = e91Var.r;
                Spannable spannable3 = e91Var.v;
                int iJ = e91Var.j(layout, spannable3, Math.min(i3, spannable3.length()), false);
                e91Var.j = iJ;
                int i4 = e91Var.i;
                e91Var.e = i4;
                e91Var.f = iJ;
                if (i4 < iJ) {
                    e91Var.k = e91Var.g(i4, true);
                    ak2 ak2VarG = e91Var.g(e91Var.j, false);
                    e91Var.l = ak2VarG;
                    ak2 ak2Var = e91Var.k;
                    e91Var.g = new ak2(ak2Var.a, ak2Var.b, ak2Var.c);
                    e91Var.h = new ak2(ak2VarG.a, ak2VarG.b, ak2VarG.c);
                    e91Var.n(e91Var.i, e91Var.j);
                    e91Var.q.getLocationInWindow(e91Var.s);
                    e91Var.d(e91Var.r, e91Var.i, e91Var.t);
                    hc0 hc0Var = e91Var.c;
                    int[] iArr2 = e91Var.t;
                    hc0Var.e(iArr2[0], iArr2[1], iArr2[2]);
                    e91Var.d(e91Var.r, e91Var.j, e91Var.t);
                    hc0 hc0Var2 = e91Var.d;
                    int[] iArr3 = e91Var.t;
                    hc0Var2.e(iArr3[0], iArr3[1], iArr3[2]);
                    z = true;
                }
                if (!z) {
                    EpubReaderActivity.this.l0 = null;
                    return;
                }
                if (EpubReaderActivity.this.panelTop.o()) {
                    EpubReaderActivity.this.o0(true);
                }
                EpubReaderActivity.this.k0 = null;
            }
        }

        @Override // defpackage.ks0
        public final void d() {
            zd2 zd2Var = zd2.this;
            if (zd2Var.i) {
                if (zd2Var.b()) {
                    return;
                }
                ((EpubReaderActivity.l) zd2.this.c).a();
            } else {
                if (zd2Var.c()) {
                    return;
                }
                ((EpubReaderActivity.l) zd2.this.c).a();
            }
        }

        @Override // defpackage.ks0
        public final void e() {
            EpubReaderActivity.n nVar = (EpubReaderActivity.n) zd2.this;
            if (EpubReaderActivity.this.K || yl3.a()) {
                return;
            }
            EpubNoteDialogFragment epubNoteDialogFragment = EpubReaderActivity.this.u0;
            if (epubNoteDialogFragment == null || !epubNoteDialogFragment.isVisible()) {
                j91 j91Var = EpubReaderActivity.this.m0;
                if (j91Var != null && j91Var.f()) {
                    EpubReaderActivity.this.f0();
                } else {
                    EpubReaderActivity.this.f0();
                    EpubReaderActivity.this.o0(true);
                }
            }
        }

        @Override // defpackage.ks0
        public final void f() {
            EpubReaderActivity.n nVar = (EpubReaderActivity.n) zd2.this;
            if (EpubReaderActivity.this.K || yl3.a()) {
                return;
            }
            j91 j91Var = EpubReaderActivity.this.m0;
            if (j91Var != null && j91Var.f()) {
                EpubReaderActivity.this.f0();
                return;
            }
            if (EpubReaderActivity.this.panelTop.o()) {
                EpubReaderActivity.this.o0(true);
                return;
            }
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            dr0 dr0Var = epubReaderActivity.c0;
            if (dr0Var.i == 1) {
                dr0Var.i = 0;
            } else {
                dr0Var.i = 1;
            }
            EpubReaderActivity.O(epubReaderActivity, epubReaderActivity.H.d.getEpubReaderView(), EpubReaderActivity.this.H.f, true);
        }

        @Override // defpackage.ks0
        public final void g() {
            EpubReaderActivity.n nVar = (EpubReaderActivity.n) zd2.this;
            if (EpubReaderActivity.this.K || yl3.a()) {
                return;
            }
            j91 j91Var = EpubReaderActivity.this.m0;
            if (j91Var != null && j91Var.f()) {
                EpubReaderActivity.this.f0();
                return;
            }
            if (EpubReaderActivity.this.panelTop.o()) {
                EpubReaderActivity.this.o0(true);
                return;
            }
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            dr0 dr0Var = epubReaderActivity.c0;
            int i = dr0Var.h;
            if (i == 0) {
                dr0Var.h = 1;
            } else if (i == 1) {
                dr0Var.h = 2;
            } else {
                dr0Var.h = 0;
            }
            EpubReaderActivity.N(epubReaderActivity, epubReaderActivity.H.d.getEpubReaderView(), fm1.g(EpubReaderActivity.this.H.f), true);
        }
    }

    public class b implements ls0 {
        public b() {
        }

        @Override // defpackage.ls0
        public final void a(float f) {
            zd2 zd2Var = zd2.this;
            zd2Var.l = zd2Var.a();
            zd2 zd2Var2 = zd2.this;
            if (zd2Var2.l) {
                kc3 kc3Var = zd2Var2.a;
                if (kc3Var.i) {
                    kc3Var.j = true;
                } else {
                    kc3Var.a = f;
                    kc3Var.e = false;
                }
            }
        }

        @Override // defpackage.ls0
        public final void b(float f) {
            zd2 zd2Var = zd2.this;
            if (zd2Var.l) {
                kc3 kc3Var = zd2Var.a;
                if (kc3Var.i) {
                    return;
                }
                if (kc3Var.j) {
                    kc3Var.j = false;
                    return;
                }
                if (!kc3Var.h) {
                    kc3Var.a();
                    return;
                }
                kc3Var.i = true;
                boolean z = kc3Var.g;
                float f2 = f - kc3Var.a;
                float f3 = z ? f2 - kc3Var.c : kc3Var.c + f2;
                if (Math.abs(f2) >= 50) {
                    kc3Var.h(f3, zd2.this.d.getWidth() * (z ? 1 : -1), z, zd2.this.d);
                    return;
                }
                float f4 = z ? -kc3Var.c : kc3Var.c;
                EpubReaderView epubReaderView = zd2.this.d;
                if (Math.abs(f3 - f4) <= kc3Var.c) {
                    kc3Var.a();
                    return;
                }
                TranslateAnimation translateAnimation = new TranslateAnimation(f3, f4, 0.0f, 0.0f);
                translateAnimation.setDuration((int) ((Math.abs(r4) * 200) / epubReaderView.getWidth()));
                translateAnimation.setFillAfter(true);
                translateAnimation.setAnimationListener(new jc3(kc3Var));
                epubReaderView.startAnimation(translateAnimation);
            }
        }

        @Override // defpackage.ls0
        public final void c(EpubReaderView epubReaderView, float f, float f2) {
            e91 e91Var;
            int i;
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            if (epubReaderActivity.K || epubReaderView != epubReaderActivity.H.d || (e91Var = epubReaderActivity.l0) == null) {
                return;
            }
            int i2 = (int) f;
            int i3 = (int) f2;
            e91Var.B = i2;
            if (!e91Var.z) {
                e91Var.z = e91Var.l(null, e91Var.s[1] + i3);
            } else if (e91Var.p(e91Var.s[1] + i3)) {
                return;
            } else {
                e91Var.z = false;
            }
            if (e91Var.z) {
                return;
            }
            e91Var.y.removeCallbacks(e91Var.C);
            e91Var.y.removeCallbacks(e91Var.D);
            e91Var.a = 300;
            int iK = e91Var.k(e91Var.r, e91Var.v, i2, i3, e91Var.i(e91Var.r, i2, i3) <= e91Var.e);
            int i4 = e91Var.e;
            if (iK >= i4 && iK <= (i = e91Var.f)) {
                e91Var.n(i4, i);
            } else if (iK < i4) {
                int[] iArr = {iK, iK + 1};
                e91Var.t(e91Var.v, iK, iArr);
                e91Var.n(e91Var.j(e91Var.r, e91Var.v, iArr[0], true), e91Var.f);
            } else if (iK > e91Var.f) {
                int[] iArr2 = {Math.max(0, iK - 1), iK};
                e91Var.t(e91Var.v, iK, iArr2);
                e91Var.n(e91Var.e, e91Var.j(e91Var.r, e91Var.v, iArr2[1], false));
            }
            ak2 ak2VarG = e91Var.g(e91Var.i, true);
            e91Var.k = ak2VarG;
            if (e91Var.g.b(ak2VarG) < 0) {
                e91Var.k = e91Var.g;
            }
            ak2 ak2VarG2 = e91Var.g(e91Var.j, false);
            e91Var.l = ak2VarG2;
            if (e91Var.h.b(ak2VarG2) > 0) {
                e91Var.l = e91Var.h;
            }
            e91Var.d(e91Var.r, e91Var.i, e91Var.t);
            hc0 hc0Var = e91Var.c;
            int[] iArr3 = e91Var.t;
            hc0Var.e(iArr3[0], iArr3[1], iArr3[2]);
            e91Var.d(e91Var.r, e91Var.j, e91Var.t);
            hc0 hc0Var2 = e91Var.d;
            int[] iArr4 = e91Var.t;
            hc0Var2.e(iArr4[0], iArr4[1], iArr4[2]);
        }

        @Override // defpackage.ls0
        public final void d(EpubReaderView epubReaderView) {
            e91 e91Var;
            EpubReaderActivity.n nVar = (EpubReaderActivity.n) zd2.this;
            EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
            if (epubReaderView == epubReaderActivity.H.d && (e91Var = epubReaderActivity.l0) != null) {
                e91Var.o = true;
                e91Var.p = false;
                e91Var.z = false;
                e91Var.y.removeCallbacks(e91Var.C);
                e91Var.y.removeCallbacks(e91Var.D);
                if (!e91Var.c.c() && e91Var.e(e91Var.k, e91Var.u) >= 0) {
                    e91Var.d(e91Var.r, e91Var.i, e91Var.t);
                    hc0 hc0Var = e91Var.c;
                    int[] iArr = e91Var.t;
                    hc0Var.f(iArr[0], iArr[1], iArr[2]);
                }
                if (!e91Var.d.c() && e91Var.e(e91Var.l, e91Var.u) >= 0) {
                    e91Var.d(e91Var.r, e91Var.j, e91Var.t);
                    hc0 hc0Var2 = e91Var.d;
                    int[] iArr2 = e91Var.t;
                    hc0Var2.f(iArr2[0], iArr2[1], iArr2[2]);
                }
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                EpubReaderActivity.M(epubReaderActivity2, null, epubReaderActivity2.c0.f);
            }
        }

        @Override // defpackage.ls0
        public final void e(float f) {
            zd2 zd2Var = zd2.this;
            if (zd2Var.l) {
                kc3 kc3Var = zd2Var.a;
                if (kc3Var.i || kc3Var.j) {
                    return;
                }
                boolean z = false;
                if (!kc3Var.e) {
                    float f2 = kc3Var.a;
                    if (f == f2) {
                        return;
                    }
                    kc3Var.e = true;
                    boolean z2 = f > f2;
                    kc3Var.g = z2;
                    if (kc3Var.k) {
                        z = z2;
                    } else if (!z2) {
                        z = true;
                    }
                    kc3Var.f = z;
                    kc3Var.b(z);
                    return;
                }
                boolean z3 = kc3Var.g;
                if (z3 && f < kc3Var.a) {
                    kc3Var.g = false;
                    boolean z4 = !kc3Var.k;
                    kc3Var.f = z4;
                    kc3Var.b(z4);
                } else if (!z3 && f > kc3Var.a) {
                    kc3Var.g = true;
                    boolean z5 = kc3Var.k;
                    kc3Var.f = z5;
                    kc3Var.b(z5);
                }
                if (!kc3Var.h || kc3Var.i) {
                    return;
                }
                boolean z6 = kc3Var.g;
                float fAbs = Math.abs(f - kc3Var.a);
                float f3 = kc3Var.c;
                if (fAbs >= f3) {
                    float f4 = f - kc3Var.a;
                    float f5 = z6 ? f4 - f3 : f4 + f3;
                    if (kc3Var.l != f5) {
                        kc3Var.l = f5;
                        kc3Var.g(zd2.this.d, f5);
                    }
                    kc3Var.f(0.0f);
                    kc3Var.e(z6 ? kc3Var.c : -kc3Var.c);
                    return;
                }
                float f6 = f - kc3Var.a;
                kc3Var.e(f6);
                kc3Var.f(z6 ? -(kc3Var.c - f6) : kc3Var.c - Math.abs(f6));
                if (kc3Var.l != 0.0f) {
                    kc3Var.l = 0.0f;
                    kc3Var.g(zd2.this.d, 0.0f);
                }
            }
        }
    }

    public class c implements g8 {
        public c() {
        }
    }

    public class d implements be2 {
        public d() {
        }

        public final boolean a() {
            zd2 zd2Var = zd2.this;
            if (((fr0) zd2Var.b).o(zd2Var.f)) {
                return false;
            }
            zd2 zd2Var2 = zd2.this;
            or0 or0Var = zd2Var2.b;
            yd2 yd2Var = zd2Var2.f;
            de2 epubReaderView = zd2Var2.e.getEpubReaderView();
            fr0 fr0Var = (fr0) or0Var;
            fr0Var.getClass();
            System.currentTimeMillis();
            ae2 ae2Var = fr0Var.c;
            ae2Var.getClass();
            yd2 yd2VarC = ae2Var.c(yd2Var.c, yd2Var.c(), false);
            ((EpubReaderActivity.k) fr0Var.e).b(epubReaderView);
            epubReaderView.setContent(yd2VarC.a);
            System.currentTimeMillis();
            ((EpubReaderActivity.k) fr0Var.e).a(epubReaderView, yd2VarC);
            zd2Var2.g = yd2VarC;
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:61:0x018c  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x01c2  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x01de  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean b() {
            /*
                Method dump skipped, instruction units count: 675
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: zd2.d.b():boolean");
        }

        public final void c() {
            d(false);
            l8 l8Var = zd2.this.c;
            if (l8Var != null) {
                ((EpubReaderActivity.l) l8Var).a();
                ((EpubReaderActivity.l) zd2.this.c).b();
            }
        }

        public final void d(boolean z) {
            zd2 zd2Var = zd2.this;
            EpubReaderView epubReaderView = zd2Var.d;
            EpubReaderView epubReaderView2 = zd2Var.e;
            zd2Var.d = epubReaderView2;
            zd2Var.e = epubReaderView;
            epubReaderView2.bringToFront();
            if (z) {
                zd2 zd2Var2 = zd2.this;
                zd2Var2.h = zd2Var2.f;
            } else {
                zd2.this.h = null;
            }
            zd2 zd2Var3 = zd2.this;
            zd2Var3.f = zd2Var3.g;
        }
    }

    public zd2(or0 or0Var, EpubReaderView epubReaderView, EpubReaderView epubReaderView2, boolean z, l8 l8Var) {
        if (t6.b(1) != 0) {
            this.a = new kc3(z);
        } else {
            this.a = new kc3(z);
        }
        this.b = or0Var;
        this.c = l8Var;
        this.d = epubReaderView;
        this.e = epubReaderView2;
        this.i = z;
        d();
    }

    public abstract boolean a();

    public final boolean b() {
        boolean z;
        be2 be2Var;
        if (!a()) {
            return false;
        }
        kc3 kc3Var = this.a;
        if (!kc3Var.i && (((be2Var = kc3Var.d) == null || ((d) be2Var).a()) && kc3Var.b != null)) {
            kc3Var.f = true;
            kc3Var.i = true;
            kc3Var.d(kc3Var.k);
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public final boolean c() {
        boolean z;
        be2 be2Var;
        if (a()) {
            kc3 kc3Var = this.a;
            if (!kc3Var.i && (((be2Var = kc3Var.d) == null || ((d) be2Var).b()) && kc3Var.b != null)) {
                kc3Var.f = false;
                kc3Var.i = true;
                kc3Var.d(!kc3Var.k);
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final void d() {
        kc3 kc3Var = this.a;
        kc3Var.b = this.n;
        kc3Var.d = new d();
        EpubReaderView epubReaderView = this.d;
        epubReaderView.g.add(this.m);
        EpubReaderView epubReaderView2 = this.d;
        epubReaderView2.h.add(this.k);
        EpubReaderView epubReaderView3 = this.e;
        epubReaderView3.g.add(this.m);
        EpubReaderView epubReaderView4 = this.e;
        epubReaderView4.h.add(this.k);
    }

    public final void e(yd2 yd2Var) {
        this.h = null;
        this.f = ((fr0) this.b).r(yd2Var, this.d.getEpubReaderView());
        l8 l8Var = this.c;
        if (l8Var != null) {
            ((EpubReaderActivity.l) l8Var).b();
        }
    }

    public final void f() {
        this.h = null;
        this.f = ((fr0) this.b).r(this.f, this.d.getEpubReaderView());
        l8 l8Var = this.c;
        if (l8Var != null) {
            ((EpubReaderActivity.l) l8Var).b();
        }
    }

    public final void g(yd2 yd2Var) {
        this.f = yd2Var;
        this.h = null;
    }
}
