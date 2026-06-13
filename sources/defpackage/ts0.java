package defpackage;

import android.content.Context;
import android.text.Layout;
import android.text.Spannable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import ir.taaghche.taaghche_epub.highlight.HighlightClickedEvent;
import ir.taaghche.taaghche_epub.view.EpubReaderView;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class ts0 extends GestureDetector.SimpleOnGestureListener {
    public GestureDetector a;
    public de2 b;
    public eg1 c;
    public boolean d = false;
    public boolean e = false;
    public boolean f = false;
    public xg1 g;
    public Spannable h;

    public ts0(Context context) {
        this.a = new GestureDetector(context, this);
    }

    public final boolean a(MotionEvent motionEvent) {
        if (this.b != null) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int totalPaddingLeft = x - this.b.getTotalPaddingLeft();
            int totalPaddingTop = y - this.b.getTotalPaddingTop();
            int scrollX = this.b.getScrollX() + totalPaddingLeft;
            int scrollY = this.b.getScrollY() + totalPaddingTop;
            Layout layout = this.b.getLayout();
            int lineForVertical = layout.getLineForVertical(scrollY);
            if (layout.getLineTop(lineForVertical) <= scrollY && layout.getLineBottom(lineForVertical) >= scrollY) {
                float f = scrollX;
                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
                int iMin = Math.min(1, Math.abs(layout.getLineStart(lineForVertical) - offsetForHorizontal));
                int iMin2 = Math.min(1, Math.abs(layout.getLineEnd(lineForVertical) - offsetForHorizontal));
                layout.getLineStart(lineForVertical);
                try {
                    if ((offsetForHorizontal >= layout.getLineEnd(lineForVertical) - 1 || offsetForHorizontal <= layout.getLineStart(lineForVertical)) && Math.abs(f - layout.getPrimaryHorizontal(offsetForHorizontal)) >= 15.0f) {
                        return false;
                    }
                    q91[] q91VarArr = (q91[]) this.h.getSpans(offsetForHorizontal - iMin, offsetForHorizontal + iMin2, q91.class);
                    if (q91VarArr.length != 0) {
                        q91 q91Var = q91VarArr[q91VarArr.length - 1];
                        q91Var.getClass();
                        lt0.b().e(new HighlightClickedEvent(q91Var, q91Var.a));
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        xg1 xg1Var = this.g;
        if (xg1Var != null) {
            xg1Var.a();
        }
        return super.onDoubleTap(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a8  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onDown(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts0.onDown(android.view.MotionEvent):boolean");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return super.onFling(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        if (this.g == null && !a(motionEvent)) {
            EpubReaderView epubReaderView = (EpubReaderView) this.c;
            epubReaderView.getClass();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            Iterator<ks0> it = epubReaderView.h.iterator();
            while (it.hasNext()) {
                it.next().c(epubReaderView, x, y);
            }
            this.f = true;
        }
        super.onLongPress(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.d || this.f) {
            return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
        EpubReaderView epubReaderView = (EpubReaderView) this.c;
        epubReaderView.getClass();
        float x = motionEvent2.getX();
        float y = motionEvent2.getY();
        boolean z = false;
        if (epubReaderView.b || epubReaderView.c) {
            if (!epubReaderView.d) {
                Iterator<mm3> it = epubReaderView.i.iterator();
                while (it.hasNext()) {
                    if (it.next().d(x, y)) {
                        z = true;
                    }
                }
            }
            if (!z) {
                if (!epubReaderView.d) {
                    epubReaderView.d = true;
                    epubReaderView.e(x, y);
                }
                epubReaderView.f(x, y);
            }
        } else {
            float fAbs = Math.abs(epubReaderView.e - x);
            float fAbs2 = Math.abs(epubReaderView.f - y);
            float scaledTouchSlop = ViewConfiguration.get(epubReaderView.getContext()).getScaledTouchSlop();
            boolean z2 = fAbs > scaledTouchSlop;
            epubReaderView.b = z2;
            boolean z3 = fAbs2 > scaledTouchSlop;
            epubReaderView.c = z3;
            if (z3 || z2) {
                for (mm3 mm3Var : epubReaderView.i) {
                    if (mm3Var != null && mm3Var.c(epubReaderView, x, y)) {
                        z = true;
                    }
                }
                if (!z) {
                    epubReaderView.d = true;
                    epubReaderView.e(epubReaderView.e, epubReaderView.f);
                    epubReaderView.f(x, y);
                }
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        if (!this.e && this.g != null) {
            ((EpubReaderView) this.c).k(motionEvent);
            this.e = true;
        }
        return super.onSingleTapConfirmed(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x011d  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onSingleTapUp(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts0.onSingleTapUp(android.view.MotionEvent):boolean");
    }
}
