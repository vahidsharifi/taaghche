package com.radaee.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.widget.Scroller;
import com.radaee.pdf.BMP;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.pdf.VNBlock;
import com.radaee.pdf.VNCache;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PDFLayout {
    private Context m_ctx;
    public float m_page_maxh;
    public float m_page_maxw;
    public Scroller m_scroller;
    public int m_zoom_page0;
    public int m_zoom_page1;
    public Bitmap.Config m_bmp_format = Bitmap.Config.ARGB_8888;
    public Bitmap m_bmp = null;
    public Document m_doc = null;
    public VPage[] m_pages = null;
    public VThread m_thread = null;
    public VFinder m_finder = null;
    public int m_w = 0;
    public int m_h = 0;
    public int m_tw = 0;
    public int m_th = 0;
    public float m_scale = 0.0f;
    public float m_scale_min = 1.0f;
    public float m_scale_max = 1.0f;
    public float m_zoom_level = Global.layoutZoomLevel;
    public float m_zoom_level_clip = Global.layoutZoomLevelClip;
    public int m_disp_page1 = 0;
    public int m_disp_page2 = 0;
    public int m_cache_page1 = 0;
    public int m_cache_page2 = 0;
    public int m_page_gap = 4;
    public int m_back_color = Global.readerViewBgColor;
    public LayoutListener m_listener = null;
    public Handler m_hand_ui = new a();
    public float[] m_scales = null;
    public float[] m_scales_min = null;
    private BMP m_dbmp = new BMP();
    public int m_pageno = -1;

    public interface LayoutListener {
        void OnCacheRendered(int i);

        void OnFound(boolean z);

        void OnPageChanged(int i);

        void OnPageDisplayed(Canvas canvas, VPage vPage);

        void OnPageRendered(int i);

        void OnTimer();
    }

    public static class PDFPos {
        public float x = 0.0f;
        public float y = 0.0f;
        public int pageno = 0;
    }

    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            LayoutListener layoutListener;
            PDFLayout pDFLayout = PDFLayout.this;
            if (pDFLayout.m_thread == null) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                long j = (4294967295L & ((long) message.arg2)) | (((long) message.arg1) << 32);
                LayoutListener layoutListener2 = pDFLayout.m_listener;
                if (layoutListener2 != null) {
                    layoutListener2.OnCacheRendered(VNCache.getNO(j));
                }
            } else if (i != 1) {
                if (i == 2) {
                    long j2 = (4294967295L & ((long) message.arg2)) | (((long) message.arg1) << 32);
                    LayoutListener layoutListener3 = pDFLayout.m_listener;
                    if (layoutListener3 != null) {
                        layoutListener3.OnPageRendered(VNBlock.getPageNO(j2));
                    }
                } else if (i == 100 && (layoutListener = pDFLayout.m_listener) != null) {
                    layoutListener.OnTimer();
                }
            } else if (message.arg1 == 1) {
                pDFLayout.vFindGoto();
                LayoutListener layoutListener4 = PDFLayout.this.m_listener;
                if (layoutListener4 != null) {
                    layoutListener4.OnFound(true);
                }
            } else {
                LayoutListener layoutListener5 = pDFLayout.m_listener;
                if (layoutListener5 != null) {
                    layoutListener5.OnFound(false);
                }
            }
            super.handleMessage(message);
        }
    }

    public PDFLayout(Context context) {
        this.m_scroller = null;
        this.m_ctx = context;
        this.m_scroller = new Scroller(context);
    }

    private void vDrawNormal(Canvas canvas, int i, int i2) {
        int i3 = this.m_disp_page1;
        int i4 = this.m_disp_page2;
        boolean z = this.m_scale > this.m_zoom_level_clip * this.m_scale_min;
        this.m_bmp.eraseColor(this.m_back_color);
        this.m_dbmp.Create(this.m_bmp);
        while (i3 < i4) {
            boolean z2 = Global.fit_different_page_size ? this.m_scales[i3] / this.m_scales_min[i3] > this.m_zoom_level_clip : z;
            int i5 = i3 + 1;
            VPage vPage = this.m_pages[i3];
            vPage.vClips(this.m_thread, z2);
            vPage.vDraw(this.m_thread, this.m_dbmp, i, i2);
            i3 = i5;
        }
        if (!Global.dark_mode) {
            if (Global.cacheEnabled) {
                this.m_dbmp.Free(this.m_bmp);
                canvas.drawBitmap(this.m_bmp, 0.0f, 0.0f, (Paint) null);
                int i6 = this.m_disp_page1;
                while (i6 < i4) {
                    int i7 = i6 + 1;
                    VPage vPage2 = this.m_pages[i6];
                    vPage2.vDrawStep1(this.m_thread, canvas);
                    vPage2.vDrawEnd();
                    i6 = i7;
                }
                return;
            }
            int i8 = this.m_disp_page1;
            while (i8 < i4) {
                int i9 = i8 + 1;
                VPage vPage3 = this.m_pages[i8];
                vPage3.vDrawStep2(this.m_dbmp);
                vPage3.vDrawEnd();
                i8 = i9;
            }
            this.m_dbmp.Free(this.m_bmp);
            canvas.drawBitmap(this.m_bmp, 0.0f, 0.0f, (Paint) null);
            return;
        }
        if (Global.cacheEnabled) {
            this.m_dbmp.Free(this.m_bmp);
            Canvas canvas2 = new Canvas(this.m_bmp);
            int i10 = this.m_disp_page1;
            while (i10 < i4) {
                int i11 = i10 + 1;
                VPage vPage4 = this.m_pages[i10];
                vPage4.vDrawStep1(this.m_thread, canvas2);
                vPage4.vDrawEnd();
                i10 = i11;
            }
            this.m_dbmp.Create(this.m_bmp);
        } else {
            int i12 = this.m_disp_page1;
            while (i12 < i4) {
                int i13 = i12 + 1;
                VPage vPage5 = this.m_pages[i12];
                vPage5.vDrawStep2(this.m_dbmp);
                vPage5.vDrawEnd();
                i12 = i13;
            }
        }
        this.m_dbmp.Invert();
        this.m_dbmp.Free(this.m_bmp);
        canvas.drawBitmap(this.m_bmp, 0.0f, 0.0f, (Paint) null);
    }

    private void vDrawZoom(Canvas canvas, int i, int i2) {
        int i3 = this.m_disp_page1;
        int i4 = this.m_disp_page2;
        if (!Global.dark_mode) {
            canvas.drawColor(this.m_back_color);
            while (i3 < i4) {
                this.m_pages[i3].vDraw(this.m_thread, canvas, i, i2);
                i3++;
            }
            return;
        }
        this.m_bmp.eraseColor(this.m_back_color);
        Canvas canvas2 = new Canvas(this.m_bmp);
        while (i3 < i4) {
            this.m_pages[i3].vDraw(this.m_thread, canvas2, i, i2);
            i3++;
        }
        this.m_dbmp.Create(this.m_bmp);
        this.m_dbmp.Invert();
        this.m_dbmp.Free(this.m_bmp);
        canvas.drawBitmap(this.m_bmp, 0.0f, 0.0f, (Paint) null);
    }

    public void finalize() throws Throwable {
        vClose();
        super.finalize();
    }

    public void vClose() {
        if (this.m_pages == null) {
            return;
        }
        vScrollAbort();
        VFinder vFinder = this.m_finder;
        if (vFinder != null) {
            vFinder.find_end();
            this.m_finder = null;
        }
        int length = this.m_pages.length;
        for (int i = 0; i < length; i++) {
            VPage[] vPageArr = this.m_pages;
            if (vPageArr[i] == null) {
                break;
            }
            vPageArr[i].vCacheEnd(this.m_thread);
            this.m_pages[i].vDestroy(this.m_thread);
        }
        this.m_thread.destroy();
        this.m_thread = null;
        this.m_pages = null;
        this.m_scales = null;
        this.m_scales_min = null;
        Bitmap bitmap = this.m_bmp;
        if (bitmap != null) {
            bitmap.recycle();
            this.m_bmp = null;
        }
    }

    public void vDraw(Canvas canvas, boolean z) {
        if (this.m_doc == null) {
            return;
        }
        vFlushRange();
        int i = this.m_disp_page1;
        int i2 = this.m_disp_page2;
        if (i < 0 || i2 < 0 || i2 <= i) {
            return;
        }
        int iVGetX = vGetX();
        int iVGetY = vGetY();
        if (z) {
            vDrawZoom(canvas, iVGetX, iVGetY);
        } else {
            vDrawNormal(canvas, iVGetX, iVGetY);
        }
        int iFind_get_page = this.m_finder.find_get_page();
        if (iFind_get_page >= this.m_disp_page1 && iFind_get_page < this.m_disp_page2) {
            this.m_finder.find_draw(canvas, this.m_pages[iFind_get_page], iVGetX, iVGetY);
        }
        if (this.m_listener != null) {
            for (int i3 = this.m_disp_page1; i3 < i2; i3++) {
                this.m_listener.OnPageDisplayed(canvas, this.m_pages[i3]);
            }
        }
    }

    public int vFind(int i) {
        if (this.m_pages == null) {
            return -1;
        }
        int iFind_prepare = this.m_finder.find_prepare(i);
        if (iFind_prepare == 1) {
            LayoutListener layoutListener = this.m_listener;
            if (layoutListener != null) {
                layoutListener.OnFound(true);
            }
            vFindGoto();
            return 0;
        }
        if (iFind_prepare != 0) {
            this.m_thread.start_find(this.m_finder);
            return 1;
        }
        LayoutListener layoutListener2 = this.m_listener;
        if (layoutListener2 != null) {
            layoutListener2.OnFound(false);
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
        if (this.m_pages != null && (iFind_get_page = this.m_finder.find_get_page()) >= 0 && iFind_get_page < this.m_doc.GetPageCount()) {
            int iVGetX = vGetX();
            int iVGetY = vGetY();
            float[] fArrFind_get_pos = this.m_finder.find_get_pos();
            if (fArrFind_get_pos == null) {
                return;
            }
            fArrFind_get_pos[0] = this.m_pages[iFind_get_page].ToDIBX(fArrFind_get_pos[0]) + this.m_pages[iFind_get_page].GetX();
            fArrFind_get_pos[1] = this.m_pages[iFind_get_page].ToDIBY(fArrFind_get_pos[1]) + this.m_pages[iFind_get_page].GetY();
            fArrFind_get_pos[2] = this.m_pages[iFind_get_page].ToDIBX(fArrFind_get_pos[2]) + this.m_pages[iFind_get_page].GetX();
            fArrFind_get_pos[3] = this.m_pages[iFind_get_page].ToDIBY(fArrFind_get_pos[3]) + this.m_pages[iFind_get_page].GetY();
            float f = iVGetX;
            float f2 = fArrFind_get_pos[0];
            int i = this.m_w;
            if (f > f2 - (i / 8)) {
                iVGetX = ((int) fArrFind_get_pos[0]) - (i / 8);
            }
            if (iVGetX < fArrFind_get_pos[2] - ((i * 7) / 8)) {
                iVGetX = ((int) fArrFind_get_pos[2]) - ((i * 7) / 8);
            }
            float f3 = iVGetY;
            float f4 = fArrFind_get_pos[1];
            int i2 = this.m_h;
            if (f3 > f4 - (i2 / 8)) {
                iVGetY = ((int) fArrFind_get_pos[1]) - (i2 / 8);
            }
            if (iVGetY < fArrFind_get_pos[3] - ((i2 * 7) / 8)) {
                iVGetY = ((int) fArrFind_get_pos[3]) - ((i2 * 7) / 8);
            }
            int i3 = this.m_tw;
            if (iVGetX > i3 - i) {
                iVGetX = i3 - i;
            }
            if (iVGetX < 0) {
                iVGetX = 0;
            }
            int i4 = this.m_th;
            if (iVGetY > i4 - i2) {
                iVGetY = i4 - i2;
            }
            int i5 = iVGetY >= 0 ? iVGetY : 0;
            vScrollAbort();
            this.m_scroller.setFinalX(iVGetX);
            this.m_scroller.setFinalY(i5);
            if (this instanceof PDFLayoutDual) {
                vGotoPage(iFind_get_page);
            }
        }
    }

    public void vFindStart(String str, boolean z, boolean z2) {
        vFindStart(str, z, z2, false);
    }

    public boolean vFling(int i, int i2, float f, float f2, float f3, float f4) {
        this.m_scroller.abortAnimation();
        this.m_scroller.forceFinished(true);
        this.m_scroller.fling(vGetX(), vGetY(), (int) (-f3), (int) (-f4), -this.m_w, this.m_tw, -this.m_h, this.m_th);
        return true;
    }

    public void vFlushCacheRange() {
        float f;
        float f2;
        int i;
        if (Global.fit_different_page_size) {
            float[] fArr = this.m_scales;
            int i2 = this.m_pageno;
            f = fArr[i2];
            f2 = this.m_scales_min[i2];
        } else {
            f = this.m_scale;
            f2 = this.m_scale_min;
        }
        float f3 = f / f2;
        PDFPos pDFPosVGetPos = vGetPos((int) ((-this.m_w) * f3), (int) ((-this.m_h) * f3));
        int i3 = this.m_w;
        int i4 = this.m_h;
        PDFPos pDFPosVGetPos2 = vGetPos(i3 + ((int) (i3 * f3)), i4 + ((int) (i4 * f3)));
        if (pDFPosVGetPos == null || pDFPosVGetPos2 == null) {
            return;
        }
        int i5 = pDFPosVGetPos.pageno;
        int i6 = pDFPosVGetPos2.pageno;
        if (i5 < 0 || i6 < 0) {
            int i7 = this.m_disp_page2;
            for (int i8 = this.m_disp_page1; i8 < i7; i8++) {
                this.m_pages[i8].vCacheEnd(this.m_thread);
            }
        } else {
            if (i5 <= i6) {
                i6 = i5;
                i5 = i6;
            }
            int i9 = i5 + 1;
            int i10 = this.m_cache_page1;
            if (i10 < i6) {
                int i11 = this.m_cache_page2;
                if (i6 <= i11) {
                    i11 = i6;
                }
                while (i10 < i11) {
                    this.m_pages[i10].vCacheEnd(this.m_thread);
                    i10++;
                }
            }
            int i12 = this.m_cache_page2;
            if (i12 > i9) {
                int i13 = this.m_cache_page1;
                if (i9 >= i13) {
                    i13 = i9;
                }
                while (i13 < i12) {
                    this.m_pages[i13].vCacheEnd(this.m_thread);
                    i13++;
                }
            }
            int i14 = i6;
            i6 = i9;
            i5 = i14;
        }
        this.m_cache_page1 = i5;
        this.m_cache_page2 = i6;
        int i15 = this.m_pageno;
        int i16 = i15 + 1;
        while (i15 > pDFPosVGetPos.pageno && i16 < pDFPosVGetPos2.pageno) {
            VPage[] vPageArr = this.m_pages;
            VPage vPage = vPageArr[i15];
            VPage vPage2 = vPageArr[i16];
            vPage.vCacheStart1(this.m_thread);
            vPage2.vCacheStart1(this.m_thread);
            i15--;
            i16++;
        }
        while (i15 >= pDFPosVGetPos.pageno) {
            this.m_pages[i15].vCacheStart1(this.m_thread);
            i15--;
        }
        while (true) {
            i = pDFPosVGetPos2.pageno;
            if (i16 >= i) {
                break;
            }
            this.m_pages[i16].vCacheStart1(this.m_thread);
            i16++;
        }
        VPage[] vPageArr2 = this.m_pages;
        VPage vPage3 = vPageArr2[pDFPosVGetPos.pageno];
        VPage vPage4 = vPageArr2[i];
        if (vPage3 == vPage4) {
            vPage3.vCacheStart(this.m_thread, pDFPosVGetPos.x, pDFPosVGetPos.y, pDFPosVGetPos2.x, pDFPosVGetPos2.y);
            return;
        }
        vPage4.vCacheStart2(this.m_thread, pDFPosVGetPos2.x, pDFPosVGetPos2.y);
        vPage3.vCacheStart0(this.m_thread, pDFPosVGetPos.x, pDFPosVGetPos.y);
        int i17 = pDFPosVGetPos2.pageno;
        int i18 = pDFPosVGetPos.pageno;
        if (i17 > i18) {
            while (true) {
                i18++;
                if (i18 >= pDFPosVGetPos2.pageno) {
                    return;
                } else {
                    this.m_pages[i18].vCacheStart1(this.m_thread);
                }
            }
        } else {
            while (true) {
                i17++;
                if (i17 >= pDFPosVGetPos.pageno) {
                    return;
                } else {
                    this.m_pages[i17].vCacheStart1(this.m_thread);
                }
            }
        }
    }

    public void vFlushRange() {
        int iVGetPage;
        int iVGetPage2 = vGetPage(0, 0);
        int iVGetPage3 = vGetPage(this.m_w, this.m_h);
        if (iVGetPage2 < 0 || iVGetPage3 < 0) {
            int i = this.m_disp_page2;
            for (int i2 = this.m_disp_page1; i2 < i; i2++) {
                this.m_pages[i2].vEndPage(this.m_thread);
            }
        } else {
            if (iVGetPage2 <= iVGetPage3) {
                iVGetPage3 = iVGetPage2;
                iVGetPage2 = iVGetPage3;
            }
            int i3 = iVGetPage2 + 1;
            int i4 = this.m_disp_page1;
            if (i4 < iVGetPage3) {
                int i5 = this.m_disp_page2;
                if (iVGetPage3 <= i5) {
                    i5 = iVGetPage3;
                }
                while (i4 < i5) {
                    this.m_pages[i4].vEndPage(this.m_thread);
                    i4++;
                }
            }
            int i6 = this.m_disp_page2;
            if (i6 > i3) {
                int i7 = this.m_disp_page1;
                if (i3 >= i7) {
                    i7 = i3;
                }
                while (i7 < i6) {
                    this.m_pages[i7].vEndPage(this.m_thread);
                    i7++;
                }
            }
            int i8 = iVGetPage3;
            iVGetPage3 = i3;
            iVGetPage2 = i8;
        }
        this.m_disp_page1 = iVGetPage2;
        this.m_disp_page2 = iVGetPage3;
        if (this.m_listener != null && (iVGetPage = vGetPage(this.m_w / 4, this.m_h / 4)) != this.m_pageno) {
            LayoutListener layoutListener = this.m_listener;
            this.m_pageno = iVGetPage;
            layoutListener.OnPageChanged(iVGetPage);
        }
        if (Global.cacheEnabled) {
            vFlushCacheRange();
        }
    }

    public final int vGetHeight() {
        return this.m_h;
    }

    public final float vGetMaxScale() {
        return this.m_scale_max;
    }

    public final float vGetMinScale() {
        float[] fArr;
        int i;
        return (!Global.fit_different_page_size || (fArr = this.m_scales_min) == null || (i = this.m_pageno) <= -1) ? this.m_scale_min : fArr[i];
    }

    public abstract int vGetPage(int i, int i2);

    public final VPage vGetPage(int i) {
        if (i < 0) {
            i = 0;
        }
        VPage[] vPageArr = this.m_pages;
        if (i > vPageArr.length - 1) {
            i = vPageArr.length - 1;
        }
        return vPageArr[i];
    }

    public PDFPos vGetPos(int i, int i2) {
        int iVGetPage;
        if (this.m_w <= 0 || this.m_h <= 0 || (iVGetPage = vGetPage(i, i2)) < 0) {
            return null;
        }
        int iVGetX = vGetX() + i;
        int iVGetY = vGetY() + i2;
        VPage vPage = this.m_pages[iVGetPage];
        PDFPos pDFPos = new PDFPos();
        pDFPos.x = vPage.GetPDFX(iVGetX);
        pDFPos.y = vPage.GetPDFY(iVGetY);
        pDFPos.pageno = iVGetPage;
        return pDFPos;
    }

    public final float vGetScale() {
        float[] fArr;
        int i;
        return (!Global.fit_different_page_size || (fArr = this.m_scales) == null || (i = this.m_pageno) <= -1) ? this.m_scale : fArr[i];
    }

    public final int vGetTHeight() {
        return this.m_th;
    }

    public final int vGetTWidth() {
        return this.m_tw;
    }

    public final int vGetWidth() {
        return this.m_w;
    }

    public final int vGetX() {
        int currX = this.m_scroller.getCurrX();
        int i = this.m_tw;
        int i2 = this.m_w;
        if (currX > i - i2) {
            currX = i - i2;
        }
        if (currX < 0) {
            return 0;
        }
        return currX;
    }

    public final int vGetY() {
        int currY = this.m_scroller.getCurrY();
        int i = this.m_th;
        int i2 = this.m_h;
        if (currY > i - i2) {
            currY = i - i2;
        }
        if (currY < 0) {
            return 0;
        }
        return currY;
    }

    public final float vGetZoom() {
        if (Global.fit_different_page_size) {
            int i = this.m_pageno;
            float[] fArr = this.m_scales;
            if (i < fArr.length) {
                return fArr[i] / this.m_scales_min[i];
            }
        }
        return this.m_scale / this.m_scale_min;
    }

    public void vGotoPage(int i) {
        VPage[] vPageArr = this.m_pages;
        if (vPageArr == null || i < 0 || i >= vPageArr.length) {
            return;
        }
        float fGetX = vPageArr[i].GetX() - (this.m_page_gap / 2);
        float fGetY = this.m_pages[i].GetY() - (this.m_page_gap / 2);
        int i2 = this.m_tw;
        int i3 = this.m_w;
        if (fGetX > i2 - i3) {
            fGetX = i2 - i3;
        }
        if (fGetX < 0.0f) {
            fGetX = 0.0f;
        }
        int i4 = this.m_th;
        int i5 = this.m_h;
        if (fGetY > i4 - i5) {
            fGetY = i4 - i5;
        }
        float f = fGetY >= 0.0f ? fGetY : 0.0f;
        this.m_scroller.setFinalX((int) fGetX);
        this.m_scroller.setFinalY((int) f);
        this.m_scroller.computeScrollOffset();
    }

    public abstract void vLayout();

    public void vMoveEnd() {
    }

    public void vOpen(Document document, LayoutListener layoutListener) {
        int iGetPageCount;
        int i;
        if (document != null && (iGetPageCount = document.GetPageCount()) > 0) {
            this.m_listener = layoutListener;
            this.m_doc = document;
            float[] fArrGetPagesMaxSize = document.GetPagesMaxSize();
            this.m_page_maxw = fArrGetPagesMaxSize[0];
            this.m_page_maxh = fArrGetPagesMaxSize[1];
            this.m_finder = new VFinder();
            this.m_pages = new VPage[iGetPageCount];
            VThread vThread = new VThread(this.m_hand_ui);
            this.m_thread = vThread;
            vThread.start();
            this.m_scroller.setFinalX(0);
            this.m_scroller.setFinalY(0);
            int i2 = this.m_w;
            if (i2 <= 0 || (i = this.m_h) <= 0) {
                return;
            }
            this.m_bmp = Bitmap.createBitmap(i2, i, this.m_bmp_format);
            this.m_scale = 0.0f;
            int i3 = this.m_w;
            int i4 = this.m_h;
            if (i3 <= i4) {
                i4 = i3 - this.m_page_gap;
            }
            for (int i5 = 0; i5 < iGetPageCount; i5++) {
                VPage[] vPageArr = this.m_pages;
                if (vPageArr[i5] != null) {
                    vPageArr[i5].vCacheEnd(this.m_thread);
                    this.m_pages[i5].vDestroy(this.m_thread);
                }
                this.m_pages[i5] = new VPage(this.m_doc, i5, i4, i4, this.m_bmp_format);
            }
            vLayout();
        }
    }

    public void vRenderAsync(VPage vPage) {
        if (this.m_pages == null || vPage == null) {
            return;
        }
        vPage.vCacheEnd(this.m_thread);
        vFlushCacheRange();
        vPage.vRenderAsync(this.m_thread, vPage.GetX() - vGetX(), vPage.GetY() - vGetY(), this.m_w, this.m_h);
    }

    public final boolean vRenderFinished() {
        int i = this.m_disp_page1;
        int i2 = this.m_disp_page2;
        if (i >= 0 && i2 >= 0) {
            while (i < i2) {
                if (!this.m_pages[i].vFinished()) {
                    return false;
                }
                i++;
            }
        }
        return true;
    }

    public void vRenderSync(VPage vPage) {
        if (this.m_pages == null || vPage == null) {
            return;
        }
        vPage.vCacheEnd(this.m_thread);
        vFlushCacheRange();
        this.m_thread.wait_pending();
        vPage.vRenderSync(this.m_thread, vPage.GetX() - vGetX(), vPage.GetY() - vGetY(), this.m_w, this.m_h);
    }

    public void vResize(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if ((i == this.m_w && i2 == this.m_h) || this.m_pages == null) {
            return;
        }
        vScrollAbort();
        PDFPos pDFPosVGetPos = vGetPos(this.m_w / 2, this.m_h / 2);
        this.m_w = i;
        this.m_h = i2;
        Bitmap bitmap = this.m_bmp;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.m_bmp = Bitmap.createBitmap(this.m_w, this.m_h, this.m_bmp_format);
        int length = this.m_pages.length;
        int i3 = this.m_w;
        int i4 = this.m_h;
        if (i3 <= i4) {
            i4 = i3 - this.m_page_gap;
        }
        for (int i5 = 0; i5 < length; i5++) {
            VPage[] vPageArr = this.m_pages;
            if (vPageArr[i5] != null) {
                vPageArr[i5].vCacheEnd(this.m_thread);
                this.m_pages[i5].vDestroy(this.m_thread);
            }
            this.m_pages[i5] = new VPage(this.m_doc, i5, i4, i4, this.m_bmp_format);
        }
        this.m_scales = null;
        this.m_scales_min = null;
        vLayout();
        vSetPos(this.m_w / 2, this.m_h / 2, pDFPosVGetPos);
    }

    public final void vScrollAbort() {
        if (this.m_doc == null || this.m_scroller.isFinished() || this.m_listener == null) {
            return;
        }
        Scroller scroller = new Scroller(this.m_ctx);
        scroller.setFinalX(this.m_scroller.getCurrX());
        scroller.setFinalY(this.m_scroller.getCurrY());
        this.m_scroller = scroller;
        scroller.computeScrollOffset();
    }

    public final boolean vScrollCompute() {
        return this.m_doc != null && this.m_scroller.computeScrollOffset();
    }

    public void vScrolltoPage(int i) {
        VPage[] vPageArr = this.m_pages;
        if (vPageArr == null || i < 0 || i >= vPageArr.length) {
            return;
        }
        float fGetX = vPageArr[i].GetX() - (this.m_page_gap / 2);
        float fGetY = this.m_pages[i].GetY() - (this.m_page_gap / 2);
        int i2 = this.m_tw;
        int i3 = this.m_w;
        if (fGetX > i2 - i3) {
            fGetX = i2 - i3;
        }
        if (fGetX < 0.0f) {
            fGetX = 0.0f;
        }
        int i4 = this.m_th;
        int i5 = this.m_h;
        if (fGetY > i4 - i5) {
            fGetY = i4 - i5;
        }
        float f = fGetY >= 0.0f ? fGetY : 0.0f;
        float currX = this.m_scroller.getCurrX();
        float currY = this.m_scroller.getCurrY();
        this.m_scroller.startScroll((int) currX, (int) currY, (int) (fGetX - currX), (int) (f - currY));
        this.m_scroller.computeScrollOffset();
    }

    public void vSetBackColor(int i) {
        this.m_back_color = i;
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
        }
    }

    public void vSetPageGap(int i) {
        if (i < 0) {
            i = 0;
        }
        this.m_page_gap = (i >> 1) << 1;
        vLayout();
    }

    public void vSetPos(int i, int i2, PDFPos pDFPos) {
        if (pDFPos == null) {
            return;
        }
        VPage vPage = this.m_pages[pDFPos.pageno];
        vSetX(vPage.GetVX(pDFPos.x) - i);
        vSetY(vPage.GetVY(pDFPos.y) - i2);
        this.m_scroller.computeScrollOffset();
    }

    public void vSetX(int i) {
        int i2 = this.m_tw;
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
        int i2 = this.m_th;
        int i3 = this.m_h;
        if (i > i2 - i3) {
            i = i2 - i3;
        }
        if (i < 0) {
            i = 0;
        }
        this.m_scroller.setFinalY(i);
    }

    public void vZoomConfirmed() {
        int iVGetX = vGetX();
        int iVGetY = vGetY();
        for (int i = this.m_zoom_page0; i < this.m_zoom_page1; i++) {
            this.m_pages[i].vZoomConfirmed(this.m_thread, iVGetX, iVGetY, this.m_w, this.m_h);
        }
    }

    public boolean vZoomEnd() {
        int i = this.m_zoom_page0;
        if (i >= this.m_zoom_page1) {
            this.m_zoom_page0 = 0;
            this.m_zoom_page1 = -1;
            return true;
        }
        while (i < this.m_zoom_page1) {
            if (!this.m_pages[i].vFinished()) {
                return false;
            }
            i++;
        }
        for (int i2 = this.m_zoom_page0; i2 < this.m_zoom_page1; i2++) {
            this.m_pages[i2].vZoomEnd();
        }
        this.m_zoom_page0 = 0;
        this.m_zoom_page1 = -1;
        return true;
    }

    public void vZoomSet(int i, int i2, PDFPos pDFPos, float f) {
        this.m_scale = this.m_scale_min * f;
        if (Global.fit_different_page_size) {
            int iGetPageCount = this.m_doc.GetPageCount();
            for (int i3 = 0; i3 < iGetPageCount; i3++) {
                float[] fArr = this.m_scales_min;
                float fVGetMaxScale = fArr[i3] * f;
                if (fVGetMaxScale < fArr[i3]) {
                    fVGetMaxScale = fArr[i3];
                }
                if (fVGetMaxScale > vGetMaxScale()) {
                    fVGetMaxScale = vGetMaxScale();
                }
                this.m_scales[i3] = fVGetMaxScale;
            }
        }
        vLayout();
        vSetPos(i, i2, pDFPos);
    }

    public void vZoomStart() {
        vFlushRange();
        if (this.m_disp_page1 < 0 || this.m_disp_page2 < 0) {
            return;
        }
        vScrollAbort();
        int i = this.m_disp_page1;
        this.m_zoom_page0 = i;
        this.m_zoom_page1 = this.m_disp_page2;
        while (i < this.m_zoom_page1) {
            this.m_pages[i].vZoomStart(this.m_bmp_format);
            i++;
        }
    }

    public void vFindStart(String str, boolean z, boolean z2, boolean z3) {
        if (this.m_pages == null) {
            return;
        }
        int iVGetPage = vGetPage(this.m_w / 4, this.m_h / 4);
        this.m_finder.find_end();
        this.m_finder.find_start(this.m_doc, iVGetPage, str, z, z2, z3);
    }
}
