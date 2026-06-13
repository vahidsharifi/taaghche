package com.webengage.sdk.android.utils.htmlspanner.m;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class e extends TypefaceSpan {
    private final com.webengage.sdk.android.utils.htmlspanner.a a;
    private boolean b;
    private boolean c;

    public e(com.webengage.sdk.android.utils.htmlspanner.a aVar) {
        super(aVar == null ? null : aVar.e());
        this.a = aVar;
    }

    private void a(Paint paint, com.webengage.sdk.android.utils.htmlspanner.a aVar) {
        paint.setAntiAlias(true);
        paint.setTypeface(aVar.c());
        if (this.b) {
            if (aVar.f()) {
                paint.setFakeBoldText(true);
            } else {
                paint.setTypeface(aVar.b());
            }
        }
        if (this.c) {
            if (aVar.g()) {
                paint.setTextSkewX(-0.25f);
            } else {
                paint.setTypeface(aVar.d());
            }
        }
        if (this.b && this.c && aVar.a() != null) {
            paint.setTypeface(aVar.a());
        }
    }

    public com.webengage.sdk.android.utils.htmlspanner.a a() {
        return this.a;
    }

    public void a(boolean z) {
        this.b = z;
    }

    public void b(boolean z) {
        this.c = z;
    }

    public boolean b() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }

    @Override // android.text.style.TypefaceSpan
    public String toString() {
        StringBuilder sb = new StringBuilder("{\n");
        if (this.a != null) {
            StringBuilder sbA = p12.a("  font-family: ");
            sbA.append(this.a.e());
            sbA.append("\n");
            sb.append(sbA.toString());
        }
        StringBuilder sbA2 = p12.a("  bold: ");
        sbA2.append(b());
        sbA2.append("\n");
        sb.append(sbA2.toString());
        sb.append("  italic: " + c() + "\n");
        sb.append("}");
        return sb.toString();
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        a(textPaint, this.a);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        a(textPaint, this.a);
    }
}
