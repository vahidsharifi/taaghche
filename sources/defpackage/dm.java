package defpackage;

import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import ir.taaghche.native_libs.StringVector;
import ir.taaghche.native_libs.epub_engine.Epub;

/* JADX INFO: loaded from: classes3.dex */
public final class dm {
    public qi a;
    public TextPaint b;
    public ae c;
    public ea0 d;
    public StringVector e;

    public dm(qi qiVar, TextPaint textPaint, ea0 ea0Var) {
        this.a = qiVar;
        this.b = textPaint;
        this.d = ea0Var;
        this.c = new zd(ea0Var);
    }

    public final cm a(xd xdVar) {
        return b(xdVar, this.c);
    }

    public final cm b(xd xdVar, ae aeVar) {
        SpannableStringBuilder spannableStringBuilder;
        Spannable spannableA = aeVar.a(xdVar);
        if (!xdVar.j()) {
            if (spannableA.length() == 0) {
                spannableStringBuilder = new SpannableStringBuilder(spannableA);
                spannableStringBuilder.append((CharSequence) " ");
            }
            return new cm(xdVar, new StaticLayout(spannableA, this.b, this.d.r, Layout.Alignment.ALIGN_NORMAL, 1.0f, r1.e, false), spannableA);
        }
        spannableStringBuilder = new SpannableStringBuilder(spannableA);
        spannableStringBuilder.append((CharSequence) "\n\u200b");
        spannableA = spannableStringBuilder;
        return new cm(xdVar, new StaticLayout(spannableA, this.b, this.d.r, Layout.Alignment.ALIGN_NORMAL, 1.0f, r1.e, false), spannableA);
    }

    public final cm c(int i, long j) {
        return a(this.a.f(d(i), i, j));
    }

    public final String d(int i) {
        if (this.e == null) {
            this.e = Epub.d.c();
        }
        return this.e.a(i);
    }

    public final cm e(cm cmVar) {
        qi qiVar = this.a;
        xd xdVar = cmVar.b;
        qiVar.getClass();
        xd xdVarF = xdVar.d() != -1 ? qiVar.f(xdVar.f, xdVar.e, xdVar.d()) : null;
        if (xdVarF == null) {
            return null;
        }
        return a(xdVarF);
    }

    public final cm f(cm cmVar) {
        qi qiVar = this.a;
        xd xdVar = cmVar.b;
        qiVar.getClass();
        xd xdVarF = xdVar.i() != -1 ? qiVar.f(xdVar.f, xdVar.e, xdVar.i()) : null;
        if (xdVarF == null) {
            return null;
        }
        return a(xdVarF);
    }

    public final boolean g(cm cmVar) {
        return h(cmVar) && ((long) cmVar.b.e) >= this.e.b() - 1;
    }

    public final boolean h(cm cmVar) {
        return cmVar.b.d() == -1;
    }

    public final boolean i(cm cmVar) {
        return cmVar.b.i() == -1;
    }
}
