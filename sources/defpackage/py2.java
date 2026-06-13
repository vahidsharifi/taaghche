package defpackage;

import android.view.View;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes2.dex */
public class py2 extends mm3 {
    public qm3 h;
    public boolean i = false;

    public py2(qm3 qm3Var) {
        this.h = qm3Var;
    }

    @Override // defpackage.mm3
    public final boolean c(View view, float f, float f2) {
        if ((this.i || f < (view.getWidth() * 9) / 10) && (!this.i || f > view.getWidth() / 10)) {
            return false;
        }
        a(view, f, f2);
        return true;
    }

    @Override // defpackage.mm3
    public final boolean d(float f, float f2) {
        if (!this.a) {
            return false;
        }
        if ((!this.i && f < (this.g.getWidth() * 4) / 5) || (this.i && f > this.g.getWidth() / 5)) {
            e(f, f2);
            return false;
        }
        if (this.b) {
            float fAbs = Math.abs(f2 - this.d);
            qm3 qm3Var = this.h;
            if (fAbs < qm3Var.a) {
                return true;
            }
            if (f2 > this.d) {
                EpubReaderActivity.g gVar = (EpubReaderActivity.g) qm3Var;
                EpubReaderActivity epubReaderActivity = EpubReaderActivity.this;
                if (!epubReaderActivity.K && !epubReaderActivity.D.p(epubReaderActivity.H.f)) {
                    j91 j91Var = EpubReaderActivity.this.m0;
                    if (j91Var != null) {
                        j91Var.d();
                    }
                    EpubReaderActivity.P(EpubReaderActivity.this);
                }
            } else {
                EpubReaderActivity.g gVar2 = (EpubReaderActivity.g) qm3Var;
                EpubReaderActivity epubReaderActivity2 = EpubReaderActivity.this;
                if (!epubReaderActivity2.K && !epubReaderActivity2.D.o(epubReaderActivity2.H.f)) {
                    j91 j91Var2 = EpubReaderActivity.this.m0;
                    if (j91Var2 != null) {
                        j91Var2.d();
                    }
                    EpubReaderActivity epubReaderActivity3 = EpubReaderActivity.this;
                    if (epubReaderActivity3.D.c.f(epubReaderActivity3.H.f)) {
                        EpubReaderActivity.G(EpubReaderActivity.this);
                    }
                }
            }
            this.d = f2;
        } else {
            if (Math.abs(f - this.c) >= Math.abs(f2 - this.d) * 2.0f && Math.abs(f - this.c) >= 5.0f) {
                b();
                return false;
            }
            if (Math.abs(f2 - this.d) < this.h.a) {
                return true;
            }
            this.b = true;
        }
        return super.d(f, f2);
    }

    @Override // defpackage.mm3
    public boolean e(float f, float f2) {
        throw null;
    }

    public py2(qm3 qm3Var, boolean z) {
        this.h = qm3Var;
    }
}
