package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import ir.mservices.mybook.viewholder.QuoteViewHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class co2 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ QuoteViewHolder a;

    public co2(QuoteViewHolder quoteViewHolder) {
        this.a = quoteViewHolder;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        Runnable runnable = this.a.f;
        if (runnable == null) {
            return false;
        }
        runnable.run();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        QuoteViewHolder quoteViewHolder = this.a;
        return (quoteViewHolder.f == null && quoteViewHolder.g == null) ? false : true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        Runnable runnable = this.a.g;
        if (runnable == null) {
            return false;
        }
        runnable.run();
        return true;
    }
}
