package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;

/* JADX INFO: loaded from: classes3.dex */
public abstract class mt1 extends ClickableSpan {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public String l;
    public TextPaint m;

    public mt1(ea0 ea0Var, String str) {
        int i = ea0Var.p;
        int i2 = ea0Var.o;
        this.m = null;
        this.d = i;
        this.b = i2;
        this.e = i;
        this.c = i2;
        this.l = str;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        this.m = textPaint;
        textPaint.setColor(this.a ? this.e : this.d);
        textPaint.bgColor = this.a ? this.c : this.b;
        textPaint.setUnderlineText(true);
    }
}
