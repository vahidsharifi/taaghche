package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import ir.taaghche.partial_reader.link.ClickableSpanEvent;

/* JADX INFO: loaded from: classes3.dex */
public final class yd extends xg1 {
    public final /* synthetic */ Bitmap f;

    public yd(Bitmap bitmap) {
        this.f = bitmap;
    }

    @Override // defpackage.xg1
    public final void a() {
        ClickableSpanEvent clickableSpanEvent = new ClickableSpanEvent(4);
        clickableSpanEvent.i = this.f;
        clickableSpanEvent.b = this.a;
        clickableSpanEvent.c = this.b;
        clickableSpanEvent.f = this.d;
        clickableSpanEvent.g = this.c;
        clickableSpanEvent.e = this.e;
        lt0.b().e(clickableSpanEvent);
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
