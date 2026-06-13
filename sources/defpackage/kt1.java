package defpackage;

import android.text.TextPaint;
import android.view.View;
import ir.taaghche.partial_reader.link.ClickableSpanEvent;

/* JADX INFO: loaded from: classes3.dex */
public final class kt1 extends mt1 {
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt1(ea0 ea0Var, String str, String str2) {
        super(ea0Var, str);
        this.n = str2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.a = true;
        ClickableSpanEvent clickableSpanEvent = !this.n.contains("#") ? new ClickableSpanEvent(3) : this.n.split("#")[1].toLowerCase().contains("back") ? new ClickableSpanEvent(2) : new ClickableSpanEvent(1);
        clickableSpanEvent.b = this.f;
        clickableSpanEvent.c = this.g;
        clickableSpanEvent.d = this.h;
        clickableSpanEvent.e = this.i;
        clickableSpanEvent.h = this.n;
        clickableSpanEvent.f = this.k;
        TextPaint textPaint = this.m;
        clickableSpanEvent.g = textPaint != null ? (textPaint.getFontMetricsInt().leading - this.m.getFontMetricsInt().top) + this.m.getFontMetricsInt().descent : this.j;
        lt0.b().e(clickableSpanEvent);
    }
}
