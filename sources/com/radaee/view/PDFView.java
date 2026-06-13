package com.radaee.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.Scroller;
import com.radaee.pdf.BMP;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import defpackage.d;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PDFView {
    public static final int STA_CURLING = 4;
    public static final int STA_MOVING = 1;
    public static final int STA_NONE = 0;
    public static final int STA_SELECT = 3;
    public static final int STA_ZOOM = 2;
    public Bitmap m_bmp;
    public int m_doch;
    public int m_docw;
    public PDFVFinder m_finder;
    private GestureDetector m_gesture;
    public int m_h;
    public float m_holdsx;
    public float m_holdsy;
    public float m_holdx;
    public float m_holdy;
    private float m_movex;
    private float m_movey;
    public float m_scale;
    public float m_scale_max;
    public float m_scale_min;
    public Scroller m_scroller;
    public int m_selx1;
    public int m_selx2;
    public int m_sely1;
    public int m_sely2;
    public PDFVThread m_thread;
    public int m_w;
    private float m_zoom_dis1;
    private float m_zoom_dis2;
    private PDFPos m_zoom_pos;
    private float m_zoom_scale;
    public Bitmap.Config m_bmp_format = Bitmap.Config.ARGB_8888;
    public Document m_doc = null;
    public int m_lock = 0;
    public int m_page_gap = 4;
    public PDFVPage[] m_pages = null;
    public int m_back = -3355444;
    public int m_status = 0;
    public boolean m_drawbmp = false;
    public PDFViewListener m_listener = null;
    public Handler m_hand_ui = new a();
    public int m_prange_start = 0;
    public int m_prange_end = 0;
    public int m_pageno = -1;
    public BMP m_draw_bmp = new BMP();

    public class PDFPos {
        public int pageno;
        public float x;
        public float y;

        public PDFPos() {
        }
    }

    public interface PDFViewListener {
        boolean OnPDFDoubleTapped(float f, float f2);

        void OnPDFFound(boolean z);

        void OnPDFInvalidate(boolean z);

        void OnPDFLongPressed(float f, float f2);

        void OnPDFPageChanged(int i);

        void OnPDFPageDisplayed(Canvas canvas, PDFVPage pDFVPage);

        void OnPDFPageRendered(int i);

        void OnPDFSelectEnd();

        void OnPDFSelecting(Canvas canvas, int[] iArr, int[] iArr2);

        void OnPDFShowPressed(float f, float f2);

        boolean OnPDFSingleTapped(float f, float f2);

        void OnPDFZoomEnd();

        void OnPDFZoomStart();
    }

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                PDFViewListener pDFViewListener = PDFView.this.m_listener;
                if (pDFViewListener != null) {
                    pDFViewListener.OnPDFInvalidate(false);
                    PDFView.this.m_listener.OnPDFPageRendered(((PDFVCache) message.obj).m_pageno);
                }
            } else if (i != 1) {
                if (i == 100 && PDFView.this.m_scroller.isFinished()) {
                    PDFView pDFView = PDFView.this;
                    if (pDFView.m_pages != null && pDFView.m_status != 2) {
                        pDFView.vOnTimer(message.obj);
                    }
                }
            } else if (message.arg1 == 1) {
                PDFView.this.vFindGoto();
                PDFViewListener pDFViewListener2 = PDFView.this.m_listener;
                if (pDFViewListener2 != null) {
                    pDFViewListener2.OnPDFFound(true);
                }
            } else {
                PDFViewListener pDFViewListener3 = PDFView.this.m_listener;
                if (pDFViewListener3 != null) {
                    pDFViewListener3.OnPDFFound(false);
                }
            }
            super.handleMessage(message);
        }
    }

    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
            PDFView pDFView = PDFView.this;
            PDFViewListener pDFViewListener = pDFView.m_listener;
            if (pDFViewListener == null || pDFView.m_status != 1 || !pDFViewListener.OnPDFDoubleTapped(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
            PDFView.this.m_status = 0;
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            PDFView pDFView = PDFView.this;
            if (pDFView.m_status == 1 && pDFView.m_lock != 3) {
                float x = motionEvent2.getX() - motionEvent.getX();
                float y = motionEvent2.getY() - motionEvent.getY();
                PDFView pDFView2 = PDFView.this;
                int i = pDFView2.m_lock;
                if (i == 1) {
                    f = 0.0f;
                    x = 0.0f;
                }
                if (i == 2) {
                    y = 0.0f;
                    f2 = 0.0f;
                }
                if (pDFView2.vOnFling(x, y, f, f2)) {
                    PDFView pDFView3 = PDFView.this;
                    pDFView3.m_status = 0;
                    PDFViewListener pDFViewListener = pDFView3.m_listener;
                    if (pDFViewListener != null) {
                        pDFViewListener.OnPDFInvalidate(false);
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            PDFViewListener pDFViewListener = PDFView.this.m_listener;
            if (pDFViewListener != null) {
                pDFViewListener.OnPDFLongPressed(motionEvent.getX(), motionEvent.getY());
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            PDFViewListener pDFViewListener = PDFView.this.m_listener;
            if (pDFViewListener != null) {
                pDFViewListener.OnPDFShowPressed(motionEvent.getX(), motionEvent.getY());
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            PDFView.this.vSingleTap(motionEvent.getX(), motionEvent.getY());
            PDFView pDFView = PDFView.this;
            PDFViewListener pDFViewListener = pDFView.m_listener;
            if (pDFViewListener == null || pDFView.m_status != 1 || !pDFViewListener.OnPDFSingleTapped(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
            PDFView.this.m_status = 0;
            return true;
        }
    }

    public PDFView(Context context) {
        this.m_scroller = null;
        this.m_gesture = null;
        this.m_scroller = new Scroller(context);
        this.m_gesture = new GestureDetector(context, new b());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean motionSelect(android.view.MotionEvent r5) {
        /*
            r4 = this;
            int r0 = r5.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L43
            if (r0 == r1) goto L26
            r2 = 2
            if (r0 == r2) goto L10
            r2 = 3
            if (r0 == r2) goto L26
            goto L52
        L10:
            float r0 = r5.getX()
            r4.m_movex = r0
            float r5 = r5.getY()
            r4.m_movey = r5
            float r0 = r4.m_holdx
            float r2 = r4.m_holdy
            float r3 = r4.m_movex
            r4.vSetSel(r0, r2, r3, r5)
            goto L52
        L26:
            float r0 = r5.getX()
            r4.m_movex = r0
            float r5 = r5.getY()
            r4.m_movey = r5
            float r0 = r4.m_holdx
            float r2 = r4.m_holdy
            float r3 = r4.m_movex
            r4.vSetSel(r0, r2, r3, r5)
            com.radaee.view.PDFView$PDFViewListener r5 = r4.m_listener
            if (r5 == 0) goto L52
            r5.OnPDFSelectEnd()
            goto L52
        L43:
            float r0 = r5.getX()
            r4.m_holdx = r0
            float r5 = r5.getY()
            r4.m_holdy = r5
            r4.vClearSel()
        L52:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.view.PDFView.motionSelect(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean motionZoom(android.view.MotionEvent r11) {
        /*
            r10 = this;
            int r0 = r11.getActionMasked()
            r1 = 4607173411600762667(0x3feff7ced916872b, double:0.999)
            r3 = 4607182869159980145(0x3ff00068db8bac71, double:1.0001)
            r5 = 2
            r6 = 0
            r7 = 1
            if (r0 == r7) goto L65
            if (r0 == r5) goto L1d
            r8 = 3
            if (r0 == r8) goto L65
            r8 = 6
            if (r0 == r8) goto L65
            goto Lbd
        L1d:
            int r0 = r10.m_status
            if (r0 != r5) goto Lbd
            float r0 = r11.getX(r6)
            float r5 = r11.getX(r7)
            float r0 = r0 - r5
            float r5 = r11.getY(r6)
            float r11 = r11.getY(r7)
            float r5 = r5 - r11
            float r0 = r0 * r0
            float r5 = r5 * r5
            float r5 = r5 + r0
            float r11 = com.radaee.pdf.Global.sqrtf(r5)
            r10.m_zoom_dis2 = r11
            float r0 = r10.m_zoom_scale
            float r0 = r0 * r11
            float r11 = r10.m_zoom_dis1
            float r0 = r0 / r11
            float r11 = r10.m_scale
            float r5 = r11 / r0
            double r5 = (double) r5
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 > 0) goto L54
            float r11 = r11 / r0
            double r3 = (double) r11
            int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r11 >= 0) goto Lbd
        L54:
            r10.m_scale = r0
            r10.vLayout()
            com.radaee.view.PDFView$PDFPos r11 = r10.m_zoom_pos
            float r0 = r10.m_holdx
            int r0 = (int) r0
            float r1 = r10.m_holdy
            int r1 = (int) r1
            r10.vSetPos(r11, r0, r1)
            goto Lbd
        L65:
            int r0 = r10.m_status
            if (r0 != r5) goto Lbd
            r10.m_status = r6
            float r0 = r11.getX(r6)
            float r5 = r11.getX(r7)
            float r0 = r0 - r5
            float r5 = r11.getY(r6)
            float r11 = r11.getY(r7)
            float r5 = r5 - r11
            float r0 = r0 * r0
            float r5 = r5 * r5
            float r5 = r5 + r0
            float r11 = com.radaee.pdf.Global.sqrtf(r5)
            r10.m_zoom_dis2 = r11
            float r0 = r10.m_zoom_scale
            float r0 = r0 * r11
            float r11 = r10.m_zoom_dis1
            float r0 = r0 / r11
            float r11 = r10.m_scale
            float r5 = r11 / r0
            double r8 = (double) r5
            int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r5 > 0) goto L9e
            float r11 = r11 / r0
            double r3 = (double) r11
            int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r11 >= 0) goto Lae
        L9e:
            r10.m_scale = r0
            r10.vLayout()
            com.radaee.view.PDFView$PDFPos r11 = r10.m_zoom_pos
            float r0 = r10.m_holdx
            int r0 = (int) r0
            float r1 = r10.m_holdy
            int r1 = (int) r1
            r10.vSetPos(r11, r0, r1)
        Lae:
            com.radaee.view.PDFView$PDFViewListener r11 = r10.m_listener
            if (r11 == 0) goto Lba
            r11.OnPDFInvalidate(r6)
            com.radaee.view.PDFView$PDFViewListener r11 = r10.m_listener
            r11.OnPDFZoomEnd()
        Lba:
            r10.vOnZoomEnd()
        Lbd:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.view.PDFView.motionZoom(android.view.MotionEvent):boolean");
    }

    public void finalize() throws Throwable {
        vClose();
        super.finalize();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean motionNormal(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.view.PDFView.motionNormal(android.view.MotionEvent):boolean");
    }

    public void vCenterPage(int i) {
        if (this.m_pages == null || this.m_doc == null || this.m_w <= 0 || this.m_h <= 0) {
            return;
        }
        this.m_scroller.forceFinished(true);
        this.m_scroller.abortAnimation();
        PDFVPage[] pDFVPageArr = this.m_pages;
        int i2 = pDFVPageArr[i].m_x;
        int i3 = this.m_page_gap;
        int i4 = pDFVPageArr[i].m_y - (i3 / 2);
        int i5 = pDFVPageArr[i].m_w + i3;
        int i6 = pDFVPageArr[i].m_h + i3;
        int iA = d.a(i5, this.m_w, 2, i2 - (i3 / 2));
        int iA2 = d.a(i6, this.m_h, 2, i4);
        int currX = this.m_scroller.getCurrX();
        int currY = this.m_scroller.getCurrY();
        this.m_scroller.startScroll(currX, currY, iA - currX, iA2 - currY);
    }

    public void vClearSel() {
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr == null) {
            return;
        }
        int length = pDFVPageArr.length;
        for (int i = 0; i < length; i++) {
            this.m_pages[i].ClearSel();
        }
        PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
        }
    }

    public void vClose() {
        PDFVFinder pDFVFinder = this.m_finder;
        if (pDFVFinder != null) {
            pDFVFinder.find_end();
            this.m_finder = null;
        }
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr != null) {
            int length = pDFVPageArr.length;
            for (int i = 0; i < length; i++) {
                PDFVPage[] pDFVPageArr2 = this.m_pages;
                if (pDFVPageArr2[i] != null) {
                    this.m_thread.end_render(pDFVPageArr2[i]);
                }
            }
            this.m_pages = null;
        }
        PDFVThread pDFVThread = this.m_thread;
        if (pDFVThread != null) {
            pDFVThread.destroy();
            this.m_thread = null;
        }
        Bitmap bitmap = this.m_bmp;
        if (bitmap != null) {
            bitmap.recycle();
            this.m_bmp = null;
        }
        vSetX(0);
        vSetY(0);
        this.m_scroller.computeScrollOffset();
        this.m_prange_start = 0;
        this.m_prange_end = 0;
        this.m_pageno = -1;
        this.m_drawbmp = false;
    }

    public void vComputeScroll() {
        PDFViewListener pDFViewListener;
        if (!this.m_scroller.computeScrollOffset() || (pDFViewListener = this.m_listener) == null) {
            return;
        }
        pDFViewListener.OnPDFInvalidate(true);
    }

    public void vDraw(Canvas canvas) {
        int[] iArrGetSelRect1;
        int[] iArrGetSelRect2;
        if (this.m_pages == null) {
            return;
        }
        int currX = this.m_scroller.getCurrX();
        int currY = this.m_scroller.getCurrY();
        int i = this.m_docw;
        int i2 = this.m_w;
        int i3 = currX > i - i2 ? i - i2 : currX;
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = this.m_doch;
        int i5 = this.m_h;
        int i6 = currY > i4 - i5 ? i4 - i5 : currY;
        int i7 = i6 >= 0 ? i6 : 0;
        if (i3 != currX) {
            vSetX(i3);
            currX = i3;
        }
        if (i7 != currY) {
            vSetY(i7);
            currY = i7;
        }
        vFlushRange();
        int i8 = this.m_prange_start;
        int i9 = this.m_prange_end;
        int[] iArrGetSelRect12 = null;
        if (!this.m_drawbmp) {
            this.m_bmp.eraseColor(this.m_back);
            this.m_draw_bmp.Create(this.m_bmp);
            iArrGetSelRect1 = null;
            iArrGetSelRect2 = null;
            while (i8 < i9) {
                PDFVPage pDFVPage = this.m_pages[i8];
                this.m_thread.start_render(pDFVPage);
                if (iArrGetSelRect1 == null || iArrGetSelRect2 == null) {
                    iArrGetSelRect1 = pDFVPage.GetSelRect1(currX, currY);
                    iArrGetSelRect2 = pDFVPage.GetSelRect2(currX, currY);
                }
                pDFVPage.Draw(this.m_draw_bmp, currX, currY);
                if (this.m_finder.find_get_page() == i8) {
                    this.m_finder.find_draw(this.m_draw_bmp, pDFVPage, currX, currY);
                }
                i8++;
            }
            if (Global.dark_mode) {
                this.m_draw_bmp.Invert();
            }
            this.m_draw_bmp.Free(this.m_bmp);
            canvas.drawBitmap(this.m_bmp, 0.0f, 0.0f, (Paint) null);
        } else if (Global.dark_mode) {
            this.m_bmp.eraseColor(this.m_back);
            Canvas canvas2 = new Canvas(this.m_bmp);
            iArrGetSelRect1 = null;
            iArrGetSelRect2 = null;
            while (i8 < i9) {
                PDFVPage pDFVPage2 = this.m_pages[i8];
                if (this.m_status != 2) {
                    this.m_thread.start_render(pDFVPage2);
                }
                pDFVPage2.Draw(canvas2, currX, currY);
                if (iArrGetSelRect1 == null || iArrGetSelRect2 == null) {
                    iArrGetSelRect1 = pDFVPage2.GetSelRect1(currX, currY);
                    iArrGetSelRect2 = pDFVPage2.GetSelRect2(currX, currY);
                }
                if (this.m_finder.find_get_page() == i8) {
                    this.m_finder.find_draw(canvas2, pDFVPage2, currX, currY);
                }
                i8++;
            }
            this.m_draw_bmp.Create(this.m_bmp);
            this.m_draw_bmp.Invert();
            this.m_draw_bmp.Free(this.m_bmp);
            canvas.drawBitmap(this.m_bmp, 0.0f, 0.0f, (Paint) null);
        } else {
            canvas.drawColor(this.m_back);
            int[] iArrGetSelRect22 = null;
            while (i8 < i9) {
                PDFVPage pDFVPage3 = this.m_pages[i8];
                if (this.m_status != 2) {
                    this.m_thread.start_render(pDFVPage3);
                }
                if (iArrGetSelRect12 == null || iArrGetSelRect22 == null) {
                    iArrGetSelRect12 = pDFVPage3.GetSelRect1(currX, currY);
                    iArrGetSelRect22 = pDFVPage3.GetSelRect2(currX, currY);
                }
                pDFVPage3.Draw(canvas, currX, currY);
                if (this.m_finder.find_get_page() == i8) {
                    this.m_finder.find_draw(canvas, pDFVPage3, currX, currY);
                }
                i8++;
            }
            iArrGetSelRect2 = iArrGetSelRect22;
            iArrGetSelRect1 = iArrGetSelRect12;
        }
        if (this.m_listener != null) {
            int i10 = this.m_prange_end;
            for (int i11 = this.m_prange_start; i11 < i10; i11++) {
                this.m_listener.OnPDFPageDisplayed(canvas, this.m_pages[i11]);
            }
            if (iArrGetSelRect1 == null || iArrGetSelRect2 == null) {
                return;
            }
            this.m_listener.OnPDFSelecting(canvas, iArrGetSelRect1, iArrGetSelRect2);
        }
    }

    public int vFind(int i) {
        if (this.m_pages == null) {
            return -1;
        }
        int iFind_prepare = this.m_finder.find_prepare(i);
        if (iFind_prepare == 1) {
            PDFViewListener pDFViewListener = this.m_listener;
            if (pDFViewListener != null) {
                pDFViewListener.OnPDFFound(true);
            }
            vFindGoto();
            return 0;
        }
        if (iFind_prepare != 0) {
            this.m_thread.start_find(this.m_finder);
            return 1;
        }
        PDFViewListener pDFViewListener2 = this.m_listener;
        if (pDFViewListener2 != null) {
            pDFViewListener2.OnPDFFound(false);
        }
        return -1;
    }

    public void vFindEnd() {
        if (this.m_pages == null) {
            return;
        }
        this.m_finder.find_end();
    }

    public void vFindGoto() {
        int iFind_get_page;
        float[] fArrFind_get_pos;
        if (this.m_pages != null && (iFind_get_page = this.m_finder.find_get_page()) >= 0 && iFind_get_page < this.m_doc.GetPageCount() && (fArrFind_get_pos = this.m_finder.find_get_pos()) != null) {
            fArrFind_get_pos[0] = this.m_pages[iFind_get_page].ToDIBX(fArrFind_get_pos[0]) + this.m_pages[iFind_get_page].GetX();
            fArrFind_get_pos[1] = this.m_pages[iFind_get_page].ToDIBY(fArrFind_get_pos[1]) + this.m_pages[iFind_get_page].GetY();
            fArrFind_get_pos[2] = this.m_pages[iFind_get_page].ToDIBX(fArrFind_get_pos[2]) + this.m_pages[iFind_get_page].GetX();
            fArrFind_get_pos[3] = this.m_pages[iFind_get_page].ToDIBY(fArrFind_get_pos[3]) + this.m_pages[iFind_get_page].GetY();
            float currX = this.m_scroller.getCurrX();
            float currY = this.m_scroller.getCurrY();
            float f = fArrFind_get_pos[0];
            int i = this.m_w;
            if (currX > f - (i / 8)) {
                currX = fArrFind_get_pos[0] - (i / 8);
            }
            if (currX < fArrFind_get_pos[2] - ((i * 7) / 8)) {
                currX = fArrFind_get_pos[2] - ((i * 7) / 8);
            }
            float f2 = fArrFind_get_pos[1];
            int i2 = this.m_h;
            if (currY > f2 - (i2 / 8)) {
                currY = fArrFind_get_pos[1] - (i2 / 8);
            }
            if (currY < fArrFind_get_pos[3] - ((i2 * 7) / 8)) {
                currY = fArrFind_get_pos[3] - ((i2 * 7) / 8);
            }
            this.m_scroller.forceFinished(true);
            this.m_scroller.abortAnimation();
            vSetX((int) currX);
            vSetY((int) currY);
            this.m_scroller.computeScrollOffset();
            PDFViewListener pDFViewListener = this.m_listener;
            if (pDFViewListener != null) {
                pDFViewListener.OnPDFInvalidate(false);
            }
        }
    }

    public void vFindStart(String str, boolean z, boolean z2) {
        if (this.m_pages == null) {
            return;
        }
        int iVGetPage = vGetPage(0, 0);
        this.m_finder.find_end();
        this.m_finder.find_start(this.m_doc, iVGetPage, str, z, z2);
    }

    public void vFlushRange() {
        if (this.m_status == 2) {
            return;
        }
        int iVGetPage = vGetPage(0, 0);
        int iVGetPage2 = vGetPage(this.m_w, this.m_h);
        if (iVGetPage < 0 || iVGetPage2 < 0) {
            int i = this.m_prange_end;
            for (int i2 = this.m_prange_start; i2 < i; i2++) {
                PDFVPage pDFVPage = this.m_pages[i2];
                this.m_thread.end_render(pDFVPage);
                pDFVPage.DeleteBmp();
            }
        } else {
            if (iVGetPage <= iVGetPage2) {
                iVGetPage2 = iVGetPage;
                iVGetPage = iVGetPage2;
            }
            int i3 = iVGetPage + 1;
            int i4 = this.m_prange_start;
            if (i4 < iVGetPage2) {
                int i5 = this.m_prange_end;
                if (iVGetPage2 <= i5) {
                    i5 = iVGetPage2;
                }
                while (i4 < i5) {
                    PDFVPage pDFVPage2 = this.m_pages[i4];
                    this.m_thread.end_render(pDFVPage2);
                    pDFVPage2.DeleteBmp();
                    i4++;
                }
            }
            int i6 = this.m_prange_end;
            if (i6 > i3) {
                int i7 = this.m_prange_start;
                if (i3 >= i7) {
                    i7 = i3;
                }
                while (i7 < i6) {
                    PDFVPage pDFVPage3 = this.m_pages[i7];
                    this.m_thread.end_render(pDFVPage3);
                    pDFVPage3.DeleteBmp();
                    i7++;
                }
            }
            int i8 = iVGetPage2;
            iVGetPage2 = i3;
            iVGetPage = i8;
        }
        this.m_prange_start = iVGetPage;
        this.m_prange_end = iVGetPage2;
        int iVGetPage3 = vGetPage(this.m_w / 4, this.m_h / 4);
        PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener == null || iVGetPage3 == this.m_pageno) {
            return;
        }
        this.m_pageno = iVGetPage3;
        pDFViewListener.OnPDFPageChanged(iVGetPage3);
    }

    public final int vGetDocH() {
        return this.m_doch;
    }

    public final int vGetDocW() {
        return this.m_docw;
    }

    public int vGetLock() {
        return this.m_lock;
    }

    public float vGetMaxScale() {
        return this.m_scale_max;
    }

    public float vGetMinScale() {
        return this.m_scale_min;
    }

    public int vGetPage(int i, int i2) {
        return 0;
    }

    public PDFVPage vGetPage(int i) {
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr != null && i >= 0 && i < pDFVPageArr.length) {
            return pDFVPageArr[i];
        }
        return null;
    }

    public PDFPos vGetPos(int i, int i2) {
        int iVGetPage;
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr == null || pDFVPageArr.length <= 0 || (iVGetPage = vGetPage(i, i2)) < 0) {
            return null;
        }
        PDFPos pDFPos = new PDFPos();
        pDFPos.pageno = iVGetPage;
        pDFPos.x = this.m_pages[iVGetPage].ToPDFX(i, this.m_scroller.getCurrX());
        pDFPos.y = this.m_pages[iVGetPage].ToPDFY(i2, this.m_scroller.getCurrY());
        return pDFPos;
    }

    public float vGetScale() {
        return this.m_scale;
    }

    public String vGetSel() {
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr == null) {
            return null;
        }
        int length = pDFVPageArr.length;
        for (int i = 0; i < length; i++) {
            String strGetSel = this.m_pages[i].GetSel();
            if (strGetSel != null) {
                return strGetSel;
            }
        }
        return null;
    }

    public final int vGetWinH() {
        return this.m_h;
    }

    public final int vGetWinW() {
        return this.m_w;
    }

    public final int vGetX() {
        return this.m_scroller.getCurrX();
    }

    public final int vGetY() {
        return this.m_scroller.getCurrY();
    }

    public void vGotoPage(int i) {
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr == null || i < 0 || i >= pDFVPageArr.length) {
            return;
        }
        float fGetX = pDFVPageArr[i].GetX();
        float fGetY = this.m_pages[i].GetY();
        this.m_scroller.forceFinished(true);
        this.m_scroller.abortAnimation();
        vSetX((int) fGetX);
        vSetY((int) fGetY);
        this.m_scroller.computeScrollOffset();
        PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
        }
    }

    public void vLayout() {
    }

    public boolean vMovingFinished() {
        return this.m_status == 0 && this.m_scroller.isFinished();
    }

    public boolean vOnFling(float f, float f2, float f3, float f4) {
        if (this.m_pages == null || this.m_lock == 3) {
            return false;
        }
        float f5 = Global.fling_dis;
        Scroller scroller = this.m_scroller;
        scroller.fling(scroller.getCurrX(), this.m_scroller.getCurrY(), (int) (((-f3) * f5) / 2.0f), (int) (((-f4) * f5) / 2.0f), 0, this.m_docw - this.m_w, 0, this.m_doch - this.m_h);
        return true;
    }

    public void vOnMoveEnd(int i, int i2) {
    }

    public void vOnTimer(Object obj) {
        int i = this.m_prange_start;
        int i2 = this.m_prange_end;
        if (!this.m_drawbmp) {
            while (i < i2) {
                if (!this.m_pages[i].IsFinished()) {
                    PDFViewListener pDFViewListener = this.m_listener;
                    if (pDFViewListener != null) {
                        pDFViewListener.OnPDFInvalidate(false);
                        return;
                    }
                    return;
                }
                i++;
            }
            return;
        }
        while (i < i2 && !this.m_pages[i].NeedBmp()) {
            i++;
        }
        if (i >= i2) {
            this.m_drawbmp = false;
            for (int i3 = 0; i3 < i2; i3++) {
                this.m_pages[i3].DeleteBmp();
            }
            PDFViewListener pDFViewListener2 = this.m_listener;
            if (pDFViewListener2 != null) {
                pDFViewListener2.OnPDFInvalidate(false);
            }
        }
    }

    public void vOnZoomEnd() {
    }

    public void vOpen(Document document, int i, int i2, PDFViewListener pDFViewListener) {
        vClose();
        this.m_doc = document;
        PDFVThread pDFVThread = new PDFVThread(this.m_hand_ui);
        this.m_thread = pDFVThread;
        pDFVThread.start();
        this.m_page_gap = i;
        this.m_back = i2;
        this.m_finder = new PDFVFinder();
        this.m_listener = pDFViewListener;
        vLayout();
        PDFViewListener pDFViewListener2 = this.m_listener;
        if (pDFViewListener2 != null) {
            pDFViewListener2.OnPDFInvalidate(false);
        }
    }

    public void vRenderAsync(PDFVPage pDFVPage) {
        if (this.m_pages == null || pDFVPage == null) {
            return;
        }
        this.m_thread.end_render(pDFVPage);
        this.m_thread.start_render(pDFVPage);
    }

    public void vRenderSync(PDFVPage pDFVPage) {
        if (this.m_pages == null || pDFVPage == null) {
            return;
        }
        this.m_thread.end_render(pDFVPage);
        pDFVPage.RenderPrepare();
        pDFVPage.m_cache.Render();
        PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
        }
    }

    public void vResize(int i, int i2) {
        if (i == 0 || i2 == 0 || this.m_lock == 4) {
            return;
        }
        Bitmap bitmap = this.m_bmp;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.m_bmp = Bitmap.createBitmap(i, i2, this.m_bmp_format);
        this.m_w = i;
        this.m_h = i2;
        vLayout();
        PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
        }
    }

    public void vSetBackColor(int i) {
        this.m_back = i;
        PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
        }
    }

    public void vSetBmpFormat(Bitmap.Config config) {
        if (this.m_bmp_format == config || config == Bitmap.Config.ALPHA_8) {
            return;
        }
        this.m_bmp_format = config;
        Bitmap bitmap = this.m_bmp;
        if (bitmap != null) {
            bitmap.recycle();
            this.m_bmp = Bitmap.createBitmap(this.m_w, this.m_h, config);
            this.m_listener.OnPDFInvalidate(false);
        }
    }

    public void vSetLock(int i) {
        this.m_lock = i;
    }

    public void vSetPageGap(int i) {
        this.m_page_gap = i;
        PDFPos pDFPosVGetPos = vGetPos(0, 0);
        vLayout();
        vSetPos(pDFPosVGetPos, 0, 0);
        PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
        }
    }

    public void vSetPos(PDFPos pDFPos, int i, int i2) {
        PDFVPage[] pDFVPageArr;
        int i3;
        if (pDFPos == null || (pDFVPageArr = this.m_pages) == null || (i3 = pDFPos.pageno) < 0 || i3 >= pDFVPageArr.length) {
            return;
        }
        float fGetX = ((pDFPos.x * this.m_scale) + pDFVPageArr[i3].GetX()) - i;
        float fGetPageHeight = (((this.m_doc.GetPageHeight(pDFPos.pageno) - pDFPos.y) * this.m_scale) + this.m_pages[pDFPos.pageno].GetY()) - i2;
        this.m_scroller.forceFinished(true);
        this.m_scroller.abortAnimation();
        vSetX((int) fGetX);
        vSetY((int) fGetPageHeight);
        this.m_scroller.computeScrollOffset();
        PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
        }
    }

    public void vSetScale(float f, float f2, float f3) {
        if (this.m_pages == null) {
            return;
        }
        int i = (int) f2;
        int i2 = (int) f3;
        PDFPos pDFPosVGetPos = vGetPos(i, i2);
        int length = this.m_pages.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.m_pages[i3].CreateBmp(this.m_bmp_format);
            this.m_thread.end_render(this.m_pages[i3]);
        }
        this.m_drawbmp = true;
        this.m_scale = f;
        vLayout();
        vSetPos(pDFPosVGetPos, i, i2);
        PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
        }
    }

    public void vSetSel(float f, float f2, float f3, float f4) {
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr == null) {
            return;
        }
        int length = pDFVPageArr.length;
        for (int i = 0; i < length; i++) {
            this.m_pages[i].ClearSel();
        }
        this.m_pages[vGetPos((int) f, (int) f2).pageno].SetSel(f, f2, f3, f4, this.m_scroller.getCurrX(), this.m_scroller.getCurrY());
        PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
        }
    }

    public boolean vSetSelMarkup(int i) {
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr == null) {
            return false;
        }
        int length = pDFVPageArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.m_pages[i2].SetSelMarkup(i)) {
                vRenderSync(this.m_pages[i2]);
                return true;
            }
        }
        return false;
    }

    public void vSetSelStatus(boolean z) {
        if (z) {
            this.m_status = 3;
        } else {
            this.m_status = 0;
        }
    }

    public void vSetX(int i) {
        int i2 = this.m_docw;
        int i3 = this.m_w;
        if (i > i2 - i3) {
            i = i2 - i3;
        }
        if (i < 0) {
            i = 0;
        }
        this.m_scroller.setFinalX(i);
    }

    public void vSetY(int i) {
        int i2 = this.m_doch;
        int i3 = this.m_h;
        if (i > i2 - i3) {
            i = i2 - i3;
        }
        if (i < 0) {
            i = 0;
        }
        this.m_scroller.setFinalY(i);
    }

    public void vSingleTap(float f, float f2) {
    }

    public boolean vTouchEvent(MotionEvent motionEvent) {
        int i = this.m_status;
        if (i == 0 || i == 1) {
            return motionNormal(motionEvent);
        }
        if (i == 2 && this.m_lock != 5) {
            return motionZoom(motionEvent);
        }
        if (i == 3) {
            return motionSelect(motionEvent);
        }
        return true;
    }
}
