package ir.taaghche.partial_reader.span;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import defpackage.p12;
import defpackage.v11;

/* JADX INFO: loaded from: classes3.dex */
public class FontFamilySpan extends TypefaceSpan {
    public final v11 a;
    public boolean b;
    public boolean c;

    public FontFamilySpan(v11 v11Var) {
        super(v11Var.e);
        this.a = v11Var;
    }

    public final void a(Paint paint, v11 v11Var) {
        Typeface typeface;
        paint.setAntiAlias(true);
        paint.setTypeface(v11Var.a);
        if (this.b) {
            Typeface typeface2 = v11Var.b;
            if (typeface2 == null) {
                paint.setFakeBoldText(true);
            } else {
                paint.setTypeface(typeface2);
            }
        }
        if (this.c) {
            Typeface typeface3 = v11Var.c;
            if (typeface3 == null) {
                paint.setTextSkewX(-0.25f);
            } else {
                paint.setTypeface(typeface3);
            }
        }
        if (this.b && this.c && (typeface = v11Var.d) != null) {
            paint.setTypeface(typeface);
        }
    }

    @Override // android.text.style.TypefaceSpan
    public final String toString() {
        StringBuilder sb = new StringBuilder("{\n");
        StringBuilder sbA = p12.a("  font-family: ");
        sbA.append(this.a.e);
        sbA.append("\n");
        sb.append(sbA.toString());
        sb.append("  bold: " + this.b + "\n");
        sb.append("  italic: " + this.c + "\n");
        sb.append("}");
        return sb.toString();
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        a(textPaint, this.a);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        a(textPaint, this.a);
    }
}
