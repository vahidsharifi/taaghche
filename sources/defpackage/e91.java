package defpackage;

import android.graphics.Color;
import android.os.Handler;
import android.text.Layout;
import android.text.Spannable;
import android.widget.TextView;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class e91 {
    public int B;
    public hc0 c;
    public hc0 d;
    public int e;
    public int f;
    public ak2 g;
    public ak2 h;
    public int i;
    public int j;
    public ak2 k;
    public ak2 l;
    public TextView q;
    public Layout r;
    public yd2 u;
    public Spannable v;
    public q91 w;
    public i91 x;
    public int a = 300;
    public int b = Color.argb(51, 41, 128, 185);
    public boolean m = false;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public int[] s = new int[2];
    public int[] t = new int[3];
    public Handler y = new Handler();
    public boolean z = false;
    public boolean A = false;
    public a C = new a();
    public b D = new b();
    public c E = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            e91 e91Var = e91.this;
            e91Var.A = true;
            i91 i91Var = e91Var.x;
            if (i91Var != null) {
                EpubReaderActivity.m mVar = (EpubReaderActivity.m) i91Var;
                EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                if (!epubReaderActivity.D.c.e(epubReaderActivity.H.f)) {
                    EpubReaderActivity.G(EpubReaderActivity.this);
                }
                e91.this.y.postDelayed(this, r0.a);
                e91.this.a = Math.max(100, r0.a - 30);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            e91 e91Var = e91.this;
            e91Var.A = false;
            i91 i91Var = e91Var.x;
            if (i91Var != null) {
                EpubReaderActivity.P(EpubReaderActivity.this);
                e91.this.y.postDelayed(this, r0.a);
                e91.this.a = Math.max(100, r0.a - 30);
            }
        }
    }

    public class c implements ic0 {
        public c() {
        }
    }

    public e91(TextView textView, i91 i91Var) {
        this.q = textView;
        this.r = textView.getLayout();
        this.q.getLocationInWindow(this.s);
        this.x = i91Var;
        this.c = new hc0(textView, this.E, false);
        this.d = new hc0(textView, this.E, true);
    }

    public final void a(int i) {
        q91 q91Var = this.w;
        if (q91Var != null) {
            this.v.removeSpan(q91Var);
            q91 q91Var2 = this.w;
            q91Var2.b = i;
            q91Var2.c = false;
            n(this.i, this.j);
        }
    }

    public final void b(Spannable spannable, int[] iArr) {
        String string = spannable.toString();
        int i = 0;
        while (i < spannable.length() && string.charAt(i) == ' ') {
            i++;
        }
        int iIndexOf = string.indexOf(32, i);
        int iIndexOf2 = string.indexOf(10, i);
        iArr[0] = i;
        if (iIndexOf == -1 && iIndexOf2 == -1) {
            iArr[1] = string.trim().length();
            return;
        }
        if (iIndexOf == -1) {
            iArr[1] = iIndexOf2;
        } else if (iIndexOf2 == -1) {
            iArr[1] = iIndexOf;
        } else {
            iArr[1] = Math.min(iIndexOf, iIndexOf2);
        }
    }

    public final void c(Spannable spannable, int[] iArr) {
        String strTrim = spannable.toString().trim();
        int iLastIndexOf = strTrim.lastIndexOf(32);
        int iLastIndexOf2 = strTrim.lastIndexOf(10);
        iArr[1] = strTrim.length();
        if (iLastIndexOf == -1 && iLastIndexOf2 == -1) {
            iArr[0] = 0;
            return;
        }
        if (iLastIndexOf == -1) {
            iArr[0] = iLastIndexOf2 + 1;
        } else if (iLastIndexOf2 == -1) {
            iArr[0] = iLastIndexOf + 1;
        } else {
            iArr[0] = Math.max(iLastIndexOf, iLastIndexOf2) + 1;
        }
    }

    public final void d(Layout layout, int i, int[] iArr) {
        int lineForOffset = layout.getLineForOffset(i);
        iArr[0] = this.q.getPaddingLeft() + ((int) layout.getPrimaryHorizontal(i)) + this.s[0];
        iArr[1] = this.q.getPaddingTop() + layout.getLineTop(lineForOffset) + this.s[1];
        iArr[2] = this.q.getPaddingTop() + layout.getLineBottom(lineForOffset) + this.s[1];
    }

    public final int e(ak2 ak2Var, yd2 yd2Var) {
        long j = ak2Var.b;
        ak2 ak2Var2 = yd2Var.b;
        long j2 = ak2Var2.b;
        if (j >= j2) {
            ak2 ak2Var3 = yd2Var.c;
            long j3 = ak2Var3.b;
            if (j <= j3) {
                if (j == j2 && ak2Var.c < ak2Var2.c) {
                    return -1;
                }
                if (j == j3 && ak2Var.c > ak2Var3.c) {
                    return -1;
                }
                int i = 0;
                int iE = 0;
                while (true) {
                    if (i >= yd2Var.b()) {
                        break;
                    }
                    cm cmVarA = yd2Var.a(i);
                    if (cmVarA.a != ak2Var.b) {
                        if (i == 0) {
                            iE = yd2Var.e(i) + (cmVarA.d.length() - yd2Var.b.c);
                        } else {
                            iE = yd2Var.e(i) + cmVarA.d.length() + iE;
                        }
                        i++;
                    } else if (i == 0) {
                        iE = yd2Var.e(i) + (ak2Var.c - yd2Var.b.c);
                    } else {
                        iE += yd2Var.e(i) + ak2Var.c;
                    }
                }
                if (iE > this.v.length()) {
                    return -1;
                }
                return iE;
            }
        }
        return -1;
    }

    public final ak2 f() {
        return this.d.c() ? g(this.j, false) : this.l;
    }

    public final ak2 g(int i, boolean z) {
        Object[] spans;
        be[] beVarArr = z ? (be[]) this.v.getSpans(i, i + 1, be.class) : (be[]) this.v.getSpans(i - 1, i, be.class);
        for (int i2 = 0; beVarArr.length == 0 && i2 < 5; i2++) {
            if (z) {
                i++;
                if (i == this.v.length()) {
                    break;
                }
                spans = this.v.getSpans(i, i + 1, be.class);
                beVarArr = (be[]) spans;
            } else {
                i--;
                if (i == 0) {
                    break;
                }
                spans = this.v.getSpans(i - 1, i, be.class);
                beVarArr = (be[]) spans;
            }
        }
        if (beVarArr.length == 0) {
            return z ? this.k : this.l;
        }
        long j = beVarArr[0].a;
        yd2 yd2Var = this.u;
        ak2 ak2Var = yd2Var.b;
        if (j == ak2Var.b) {
            return new ak2(ak2Var.a, j, (i + ak2Var.c) - yd2Var.e(0));
        }
        int length = yd2Var.a(0).d.length();
        yd2 yd2Var2 = this.u;
        int iE = i - (yd2Var2.e(0) + (length - yd2Var2.b.c));
        for (int i3 = 1; i3 < this.u.b(); i3++) {
            iE -= this.u.e(i3);
            if (this.u.a(i3).a == j) {
                break;
            }
            iE -= this.u.a(i3).d.length();
        }
        return new ak2(this.u.g, j, iE);
    }

    public final ak2 h() {
        return this.c.c() ? g(this.i, true) : this.k;
    }

    public final int i(Layout layout, int i, int i2) {
        return layout.getOffsetForHorizontal(layout.getLineForVertical(i2 - this.q.getPaddingTop()), i - this.q.getPaddingLeft());
    }

    public final int j(Layout layout, Spannable spannable, int i, boolean z) {
        int lineForOffset = layout.getLineForOffset(i);
        if (!z) {
            if (i == layout.getLineStart(lineForOffset)) {
                i = layout.getLineEnd(lineForOffset - 1) - 1;
            }
            be[] beVarArr = (be[]) spannable.getSpans(i - 1, i, be.class);
            while (true) {
                if (beVarArr != null && beVarArr.length != 0 && !beVarArr[0].b) {
                    break;
                }
                i--;
                if (i <= 1) {
                    return 0;
                }
                beVarArr = (be[]) spannable.getSpans(i - 1, i, be.class);
            }
        } else {
            if (i >= layout.getLineEnd(lineForOffset) - 1) {
                i = layout.getLineStart(lineForOffset + 1);
            }
            be[] beVarArr2 = (be[]) spannable.getSpans(i, i + 1, be.class);
            while (true) {
                if (beVarArr2 != null && beVarArr2.length != 0 && !beVarArr2[0].b) {
                    break;
                }
                i++;
                if (i >= spannable.length()) {
                    return spannable.length();
                }
                beVarArr2 = (be[]) spannable.getSpans(i, i + 1, be.class);
            }
        }
        return (i <= 0 || i >= spannable.length() || spannable.charAt(i + (-1)) != 1604 || spannable.charAt(i) != 1575) ? i : i + 1;
    }

    public final int k(Layout layout, Spannable spannable, int i, int i2, boolean z) {
        return j(layout, spannable, i(layout, i, i2), z);
    }

    public final boolean l(hc0 hc0Var, int i) {
        boolean zP = hc0Var == null ? p(i) : q(hc0Var, i);
        if (zP) {
            if (i < this.q.getHeight() / 2) {
                this.y.post(this.D);
            } else {
                this.y.post(this.C);
            }
        }
        return zP;
    }

    public final void m() {
        this.c.b();
        this.d.b();
        this.o = false;
    }

    public final void n(int i, int i2) {
        this.i = i;
        this.j = i2;
        this.v.setSpan(this.w, i, i2, 33);
    }

    public final boolean o() {
        return this.k.b(this.u.c) < 0 && this.l.b(this.u.b) > 0;
    }

    public final boolean p(int i) {
        return this.s[1] - i >= 10 || i - (this.q.getHeight() + this.s[1]) >= 10;
    }

    public final boolean q(hc0 hc0Var, int i) {
        if (hc0Var == this.c && this.s[1] - i >= 10) {
            return true;
        }
        if (hc0Var == this.d) {
            return hc0Var.getArrowHeight() + (i - (this.q.getHeight() + this.s[1])) >= 10;
        }
        return false;
    }

    public final void r() {
        this.n = false;
        this.o = false;
        q91 q91Var = this.w;
        if (q91Var != null) {
            this.v.removeSpan(q91Var);
            m();
        }
    }

    public final void s(yd2 yd2Var, long j, int i, long j2, int i2, q91 q91Var) {
        q91 q91Var2;
        Spannable spannable = this.v;
        if (spannable != null && (q91Var2 = this.w) != null) {
            spannable.removeSpan(q91Var2);
        }
        this.v = (Spannable) this.q.getText();
        this.u = yd2Var;
        this.r = this.q.getLayout();
        int i3 = yd2Var.g;
        ak2 ak2Var = new ak2(i3, j, i);
        this.k = ak2Var;
        this.l = new ak2(i3, j2, i2);
        int iE = e(ak2Var, yd2Var);
        this.i = iE;
        if (iE >= yd2Var.a.length()) {
            return;
        }
        if (this.i < 0) {
            this.i = 0;
        }
        int iE2 = e(this.l, yd2Var);
        this.j = iE2;
        if (iE2 == -1) {
            this.j = yd2Var.a.length();
        }
        this.q.getLocationInWindow(this.s);
        d(this.r, this.i, this.t);
        hc0 hc0Var = this.c;
        int[] iArr = this.t;
        hc0Var.e(iArr[0], iArr[1], iArr[2]);
        d(this.r, this.j, this.t);
        hc0 hc0Var2 = this.d;
        int[] iArr2 = this.t;
        hc0Var2.e(iArr2[0], iArr2[1], iArr2[2]);
        this.c.b();
        this.d.b();
        this.w = q91Var;
        n(this.i, this.j);
        this.n = true;
        this.o = false;
    }

    public final void t(Spannable spannable, int i, int[] iArr) {
        boolean z;
        String string = spannable.toString();
        if (i == spannable.length()) {
            i--;
        }
        int iMin = i + 1;
        int i2 = i - 1;
        while (true) {
            if (iMin < i) {
                z = true;
                break;
            }
            if (i2 <= 0) {
                z = spannable.charAt(0) == ' ' || spannable.charAt(0) == '\n';
                iMin = 0;
            } else {
                int iIndexOf = string.indexOf(32, i2);
                int iIndexOf2 = string.indexOf(10, i2);
                if (iIndexOf != -1) {
                    iMin = iIndexOf2 == -1 ? iIndexOf : (iIndexOf >= i || iIndexOf2 >= i) ? Math.min(iIndexOf, iIndexOf2) : Math.max(iIndexOf, iIndexOf2);
                }
                i2 -= 2;
            }
        }
        if (z) {
            iMin++;
        }
        int iIndexOf3 = string.indexOf(32, iMin);
        int iIndexOf4 = string.indexOf(10, iMin);
        if (iIndexOf4 == -1 && iIndexOf3 == -1) {
            iIndexOf3 = string.length();
        } else if (iIndexOf4 != -1) {
            iIndexOf3 = iIndexOf3 == -1 ? iIndexOf4 : Math.min(iIndexOf3, iIndexOf4);
        }
        iArr[0] = iMin;
        iArr[1] = iIndexOf3;
    }

    public final void u(int i) {
        this.n = true;
        q91 q91Var = this.w;
        if (q91Var != null) {
            this.v.removeSpan(q91Var);
            q91 q91Var2 = this.w;
            q91Var2.a = i;
            this.v.setSpan(q91Var2, this.i, this.j, 33);
        }
    }
}
