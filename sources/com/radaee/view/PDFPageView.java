package com.radaee.view;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import com.radaee.pdf.BMP;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;

/* JADX INFO: loaded from: classes2.dex */
public class PDFPageView extends View {
    public static final int STA_NONE = 0;
    public static final int STA_ZOOM = 1;
    private static int m_page_gap = 10;
    private ActivityManager m_amgr;
    private Bitmap m_bmp;
    private Document m_doc;
    private int m_fit_type;
    private GestureDetector m_gesture;
    private int m_h;
    private float m_hold_px;
    private float m_hold_py;
    private float m_hold_x;
    private float m_hold_y;
    private ActivityManager.MemoryInfo m_info;
    private Paint m_info_paint;
    private int m_margin_left;
    private int m_margin_top;
    private int m_pageno;
    private int m_ph;
    private int m_pw;
    private float m_scale;
    private float m_scale_max;
    private float m_scale_min;
    private Scroller m_scroller;
    private int m_status;
    private VThread m_thread;
    private VThread m_thread_cache;
    public VPage m_vpage;
    private int m_w;
    private int m_x;
    private int m_y;
    private float m_zoom_dis0;
    private float m_zoom_pdfx;
    private float m_zoom_pdfy;
    private float m_zoom_scale;
    private boolean m_zooming;

    public interface PageListener {
    }

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (PDFPageView.this.m_status != 0 || PDFPageView.this.m_x <= 0 || PDFPageView.this.m_x >= PDFPageView.this.m_pw - PDFPageView.this.m_w) {
                return false;
            }
            motionEvent2.getX();
            motionEvent.getX();
            motionEvent2.getY();
            motionEvent.getY();
            PDFPageView.this.m_scroller.fling(PDFPageView.this.m_x, PDFPageView.this.m_y, (int) (-f), (int) (-f2), 0, PDFPageView.this.m_pw, 0, PDFPageView.this.m_ph);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public PDFPageView(Context context) {
        super(context);
        this.m_status = 0;
        this.m_info = new ActivityManager.MemoryInfo();
        this.m_info_paint = new Paint();
        this.m_gesture = null;
        this.m_hold_x = -10000.0f;
        this.m_hold_y = -10000.0f;
        this.m_zooming = false;
        init();
        if (Global.debug_mode) {
            this.m_amgr = (ActivityManager) context.getSystemService("activity");
            this.m_info_paint.setARGB(255, 255, 0, 0);
            this.m_info_paint.setTextSize(30.0f);
        }
    }

    private float GetPDFX(float f) {
        return ((f + this.m_x) - this.m_margin_left) / this.m_scale;
    }

    private float GetPDFY(float f) {
        return this.m_doc.GetPageHeight(this.m_pageno) - (((f + this.m_y) - this.m_margin_top) / this.m_scale);
    }

    private void SetPDFX(float f, float f2) {
        SetX((int) (((f2 * this.m_scale) + this.m_margin_left) - f));
    }

    private void SetPDFY(float f, float f2) {
        SetY((int) ((((this.m_doc.GetPageHeight(this.m_pageno) - f2) * this.m_scale) + this.m_margin_top) - f));
    }

    private void SetScale(float f) {
        float fGetPageWidth = this.m_doc.GetPageWidth(this.m_pageno);
        float fGetPageHeight = this.m_doc.GetPageHeight(this.m_pageno);
        float f2 = this.m_scale_min;
        if (f < f2) {
            f = f2;
        }
        float f3 = this.m_scale_max;
        if (f > f3) {
            f = f3;
        }
        this.m_scale = f;
        int i = (int) (fGetPageWidth * f);
        int i2 = (int) (f * fGetPageHeight);
        int i3 = m_page_gap;
        int i4 = i + i3;
        this.m_pw = i4;
        int i5 = i2 + i3;
        this.m_ph = i5;
        int i6 = this.m_w;
        if (i6 >= i4) {
            this.m_margin_left = ((i6 - i4) + i3) / 2;
        } else {
            this.m_margin_left = i3 / 2;
        }
        int i7 = this.m_h;
        if (i7 >= i5) {
            this.m_margin_top = ((i7 - i5) + i3) / 2;
        } else {
            this.m_margin_top = i3 / 2;
        }
        SetX(this.m_x);
        SetY(this.m_y);
        this.m_vpage.vLayout(this.m_margin_left, this.m_margin_top, this.m_scale, true);
        this.m_vpage.vClips(this.m_thread, true);
    }

    private void SetX(int i) {
        this.m_x = i;
        int i2 = this.m_pw;
        int i3 = this.m_w;
        if (i > i2 - i3) {
            this.m_x = i2 - i3;
        }
        if (this.m_x < 0) {
            this.m_x = 0;
        }
    }

    private void SetY(int i) {
        this.m_y = i;
        int i2 = this.m_ph;
        int i3 = this.m_h;
        if (i > i2 - i3) {
            this.m_y = i2 - i3;
        }
        if (this.m_y < 0) {
            this.m_y = 0;
        }
    }

    private final void init() {
        this.m_scroller = new Scroller(getContext());
        this.m_gesture = new GestureDetector(getContext(), new a());
        if (this.m_info_paint == null) {
            Paint paint = new Paint();
            this.m_info_paint = paint;
            paint.setARGB(255, 255, 0, 0);
            this.m_info_paint.setTextSize(30.0f);
        }
        this.m_scale = 0.0f;
        this.m_x = 0;
        this.m_y = 0;
        this.m_w = 0;
        this.m_h = 0;
        this.m_thread = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean onTouchZoom(android.view.MotionEvent r10) {
        /*
            r9 = this;
            int r0 = r9.m_status
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L7
            return r2
        L7:
            int r0 = r10.getActionMasked()
            r3 = 2
            if (r0 == r1) goto L63
            if (r0 == r3) goto L1f
            r4 = 3
            if (r0 == r4) goto L63
            r4 = 6
            if (r0 == r4) goto L63
            int r10 = r10.getPointerCount()
            if (r10 >= r3) goto Lbb
            r9.m_status = r2
            return r2
        L1f:
            int r0 = r10.getPointerCount()
            if (r0 >= r3) goto L28
            r9.m_status = r2
            return r2
        L28:
            int r0 = r9.m_status
            if (r0 != r1) goto Lbb
            float r0 = r10.getX(r2)
            float r3 = r10.getX(r1)
            float r0 = r0 - r3
            float r2 = r10.getY(r2)
            float r10 = r10.getY(r1)
            float r2 = r2 - r10
            float r0 = r0 * r0
            float r2 = r2 * r2
            float r2 = r2 + r0
            float r10 = com.radaee.pdf.Global.sqrtf(r2)
            float r0 = r9.m_zoom_scale
            float r0 = r0 * r10
            float r10 = r9.m_zoom_dis0
            float r0 = r0 / r10
            r9.SetScale(r0)
            float r10 = r9.m_hold_x
            float r0 = r9.m_zoom_pdfx
            r9.SetPDFX(r10, r0)
            float r10 = r9.m_hold_y
            float r0 = r9.m_zoom_pdfy
            r9.SetPDFY(r10, r0)
            r9.invalidate()
            goto Lbb
        L63:
            int r0 = r9.m_status
            if (r0 != r1) goto Lbb
            int r0 = r10.getPointerCount()
            if (r0 > r3) goto Lbb
            float r0 = r10.getX(r2)
            float r3 = r10.getX(r1)
            float r0 = r0 - r3
            float r3 = r10.getY(r2)
            float r10 = r10.getY(r1)
            float r3 = r3 - r10
            float r0 = r0 * r0
            float r3 = r3 * r3
            float r3 = r3 + r0
            float r10 = com.radaee.pdf.Global.sqrtf(r3)
            float r0 = r9.m_zoom_scale
            float r0 = r0 * r10
            float r10 = r9.m_zoom_dis0
            float r0 = r0 / r10
            r9.SetScale(r0)
            float r10 = r9.m_hold_x
            float r0 = r9.m_zoom_pdfx
            r9.SetPDFX(r10, r0)
            float r10 = r9.m_hold_y
            float r0 = r9.m_zoom_pdfy
            r9.SetPDFY(r10, r0)
            com.radaee.view.VPage r3 = r9.m_vpage
            com.radaee.view.VThread r4 = r9.m_thread
            int r5 = r9.m_x
            int r6 = r9.m_y
            int r7 = r9.m_w
            int r8 = r9.m_h
            r3.vZoomConfirmed(r4, r5, r6, r7, r8)
            r10 = -971227136(0xffffffffc61c4000, float:-10000.0)
            r9.m_hold_x = r10
            r9.m_hold_y = r10
            r9.m_status = r2
            r9.invalidate()
        Lbb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.view.PDFPageView.onTouchZoom(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean touchNone(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.view.PDFPageView.touchNone(android.view.MotionEvent):boolean");
    }

    private void vDrawNormal(Canvas canvas, int i, int i2) {
        BMP bmp = new BMP();
        bmp.Create(this.m_bmp);
        this.m_vpage.vDraw(this.m_thread, bmp, i, i2);
        bmp.Free(this.m_bmp);
        this.m_vpage.vDrawStep1(this.m_thread, new Canvas(this.m_bmp));
        bmp.Create(this.m_bmp);
        this.m_vpage.vDrawStep2(bmp);
        if (Global.dark_mode) {
            bmp.Invert();
        }
        bmp.Free(this.m_bmp);
        canvas.drawBitmap(this.m_bmp, 0.0f, 0.0f, (Paint) null);
        this.m_vpage.vDrawEnd();
    }

    private void vDrawZoom(Canvas canvas, int i, int i2) {
        this.m_vpage.vDraw(this.m_thread, new Canvas(this.m_bmp), i, i2);
        if (Global.dark_mode) {
            BMP bmp = new BMP();
            bmp.Create(this.m_bmp);
            bmp.Invert();
            bmp.Free(this.m_bmp);
        }
        canvas.drawBitmap(this.m_bmp, 0.0f, 0.0f, (Paint) null);
    }

    private void vLayout() {
        Document document;
        if (this.m_w <= 0 || this.m_h <= 0 || (document = this.m_doc) == null) {
            return;
        }
        float fGetPageWidth = document.GetPageWidth(this.m_pageno);
        float fGetPageHeight = this.m_doc.GetPageHeight(this.m_pageno);
        int i = this.m_w;
        int i2 = m_page_gap;
        float f = (i - i2) / fGetPageWidth;
        float f2 = (this.m_h - i2) / fGetPageHeight;
        int i3 = this.m_fit_type;
        if (i3 == 1) {
            this.m_scale_min = f;
        } else if (i3 != 2) {
            if (f > f2) {
                f = f2;
            }
            this.m_scale_min = f;
        } else {
            this.m_scale_min = f2;
        }
        this.m_scale_max = f * 12.0f;
        if (this.m_vpage == null) {
            int i4 = fGetPageWidth > fGetPageHeight ? (int) (fGetPageWidth * this.m_scale_min) : (int) (fGetPageHeight * this.m_scale_min);
            this.m_vpage = new VPage(this.m_doc, this.m_pageno, i4, i4, Bitmap.Config.ARGB_8888);
        }
        SetScale(this.m_scale_min);
    }

    public final int PDFGetPageNO() {
        return this.m_pageno;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.m_vpage == null || !this.m_scroller.computeScrollOffset()) {
            return;
        }
        SetX(this.m_scroller.getCurrX());
        SetY(this.m_scroller.getCurrY());
        invalidate();
    }

    public void finalize() throws Throwable {
        vClose();
        super.finalize();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        ActivityManager activityManager;
        if (this.m_doc == null || this.m_vpage == null || (i = this.m_w) <= 0 || (i2 = this.m_h) <= 0) {
            return;
        }
        if (this.m_bmp == null) {
            this.m_bmp = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        }
        this.m_bmp.eraseColor(-3355444);
        this.m_vpage.vCacheStart1(this.m_thread_cache);
        if (this.m_zooming) {
            vDrawZoom(canvas, this.m_x, this.m_y);
        } else {
            vDrawNormal(canvas, this.m_x, this.m_y);
        }
        if (!Global.debug_mode || (activityManager = this.m_amgr) == null) {
            return;
        }
        try {
            activityManager.getMemoryInfo(this.m_info);
            canvas.drawText("AvialMem:" + (this.m_info.availMem / 1048576) + " M", 20.0f, 150.0f, this.m_info_paint);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.m_x = 0;
        this.m_y = 0;
        this.m_w = i;
        this.m_h = i2;
        VPage vPage = this.m_vpage;
        if (vPage != null) {
            vPage.vCacheEnd(this.m_thread_cache);
            this.m_vpage.vDestroy(this.m_thread);
            this.m_vpage = null;
        }
        Bitmap bitmap = this.m_bmp;
        if (bitmap != null) {
            bitmap.recycle();
            this.m_bmp = null;
        }
        vLayout();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            if (onTouchZoom(motionEvent)) {
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
            boolean z = touchNone(motionEvent);
            getParent().requestDisallowInterceptTouchEvent(z);
            return z;
        } catch (Exception unused) {
            return false;
        }
    }

    public void vClose() {
        VPage vPage = this.m_vpage;
        if (vPage != null) {
            vPage.vCacheEnd(this.m_thread_cache);
            this.m_vpage.vDestroy(this.m_thread);
            this.m_vpage = null;
        }
        Bitmap bitmap = this.m_bmp;
        if (bitmap != null) {
            bitmap.recycle();
            this.m_bmp = null;
        }
        this.m_thread = null;
        this.m_thread_cache = null;
        this.m_doc = null;
    }

    public void vFreeCache() {
        float fGetPageWidth = this.m_doc.GetPageWidth(this.m_pageno);
        float fGetPageHeight = this.m_doc.GetPageHeight(this.m_pageno);
        float f = this.m_scale_min;
        this.m_scale = f;
        int i = (int) (fGetPageWidth * f);
        int i2 = (int) (f * fGetPageHeight);
        int i3 = m_page_gap;
        int i4 = i + i3;
        this.m_pw = i4;
        int i5 = i2 + i3;
        this.m_ph = i5;
        int i6 = this.m_w;
        if (i6 >= i4) {
            this.m_margin_left = ((i6 - i4) + i3) / 2;
        } else {
            this.m_margin_left = i3 / 2;
        }
        int i7 = this.m_h;
        if (i7 >= i5) {
            this.m_margin_top = ((i7 - i5) + i3) / 2;
        } else {
            this.m_margin_top = i3 / 2;
        }
        SetX(0);
        SetY(0);
        VPage vPage = this.m_vpage;
        if (vPage != null) {
            vPage.vCacheEnd(this.m_thread);
            this.m_vpage.vEndPage(this.m_thread);
        }
        Bitmap bitmap = this.m_bmp;
        if (bitmap != null) {
            bitmap.recycle();
            this.m_bmp = null;
        }
        this.m_doc = null;
    }

    public boolean vIsOpened() {
        return this.m_doc != null;
    }

    public boolean vIsRenderFinish() {
        VPage vPage = this.m_vpage;
        if (vPage == null) {
            return false;
        }
        return vPage.vFinished();
    }

    public void vOpen(VThread vThread, VThread vThread2, Document document, int i, int i2) {
        vClose();
        this.m_scale = 0.0f;
        this.m_x = 0;
        this.m_y = 0;
        this.m_doc = document;
        this.m_pageno = i;
        this.m_thread = vThread;
        this.m_thread_cache = vThread2;
        this.m_fit_type = i2;
        vLayout();
    }

    public void vRenderFinish() {
        VPage vPage = this.m_vpage;
        if (vPage == null) {
            return;
        }
        vPage.vZoomEnd();
        this.m_zooming = false;
        invalidate();
    }

    public PDFPageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m_status = 0;
        this.m_info = new ActivityManager.MemoryInfo();
        this.m_info_paint = new Paint();
        this.m_gesture = null;
        this.m_hold_x = -10000.0f;
        this.m_hold_y = -10000.0f;
        this.m_zooming = false;
        init();
        if (Global.debug_mode) {
            this.m_amgr = (ActivityManager) context.getSystemService("activity");
            this.m_info_paint.setARGB(255, 255, 0, 0);
            this.m_info_paint.setTextSize(30.0f);
        }
    }
}
