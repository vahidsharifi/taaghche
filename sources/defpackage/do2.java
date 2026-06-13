package defpackage;

import android.view.MotionEvent;
import android.view.View;
import ir.mservices.mybook.viewholder.QuoteViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class do2 implements View.OnTouchListener {
    public final /* synthetic */ QuoteViewHolder a;

    public do2(QuoteViewHolder quoteViewHolder) {
        this.a = quoteViewHolder;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.a.e.onTouchEvent(motionEvent);
    }
}
