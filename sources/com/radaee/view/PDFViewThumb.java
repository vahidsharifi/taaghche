package com.radaee.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.Scroller;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.view.PDFView;

/* JADX INFO: loaded from: classes2.dex */
public class PDFViewThumb extends PDFView {
    private int mThumbHeight;
    private int m_orientation;
    private int m_sel;
    private Paint m_sel_paint;
    private PDFThumbListener m_tlistener;

    public interface PDFThumbListener {
        void OnPageClicked(int i);
    }

    public PDFViewThumb(Context context) {
        super(context);
        this.m_orientation = 0;
        this.m_sel = 0;
        this.mThumbHeight = 0;
        this.m_sel_paint = new Paint();
        vSetLock(5);
    }

    public int getThumbHeight() {
        return this.mThumbHeight;
    }

    public void setThumbHeight(int i) {
        this.mThumbHeight = i;
    }

    @Override // com.radaee.view.PDFView
    public void vClose() {
        super.vClose();
        this.m_tlistener = null;
        this.m_sel = 0;
    }

    @Override // com.radaee.view.PDFView
    public void vDraw(Canvas canvas) {
        int i;
        if (this.m_pages == null) {
            return;
        }
        this.m_sel_paint.setColor(Global.selColor);
        int currX = this.m_scroller.getCurrX();
        int currY = this.m_scroller.getCurrY();
        int i2 = this.m_docw;
        int i3 = this.m_w;
        int i4 = currX > i2 - i3 ? i2 - i3 : currX;
        if (i4 < 0) {
            i4 = 0;
        }
        int i5 = this.m_doch;
        int i6 = this.m_h;
        int i7 = currY > i5 - i6 ? i5 - i6 : currY;
        int i8 = i7 >= 0 ? i7 : 0;
        if (i4 != currX) {
            this.m_scroller.setFinalX(i4);
            currX = i4;
        }
        if (i8 != currY) {
            this.m_scroller.setFinalY(i8);
            currY = i8;
        }
        vFlushRange();
        int i9 = this.m_prange_end;
        this.m_bmp.eraseColor(this.m_back);
        this.m_draw_bmp.Create(this.m_bmp);
        for (int i10 = this.m_prange_start; i10 < i9; i10++) {
            PDFVPage pDFVPage = this.m_pages[i10];
            this.m_thread.start_render_thumb(pDFVPage);
            pDFVPage.Draw(this.m_draw_bmp, currX, currY);
        }
        if (Global.dark_mode) {
            this.m_draw_bmp.Invert();
        }
        this.m_draw_bmp.Free(this.m_bmp);
        canvas.drawBitmap(this.m_bmp, 0.0f, 0.0f, (Paint) null);
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr == null || (i = this.m_sel) < 0 || i >= pDFVPageArr.length) {
            return;
        }
        canvas.drawRect(pDFVPageArr[i].GetVX(this.m_scroller.getCurrX()), this.m_pages[this.m_sel].GetVY(this.m_scroller.getCurrY()), this.m_pages[this.m_sel].GetWidth() + r0, this.m_pages[this.m_sel].GetHeight() + r1, this.m_sel_paint);
        if (this.m_listener != null) {
            int i11 = this.m_prange_end;
            for (int i12 = this.m_prange_start; i12 < i11; i12++) {
                this.m_listener.OnPDFPageDisplayed(canvas, this.m_pages[i12]);
            }
        }
    }

    @Override // com.radaee.view.PDFView
    public void vFlushRange() {
        int iVGetPage = vGetPage(0, 0);
        int iVGetPage2 = vGetPage(this.m_w, this.m_h);
        if (iVGetPage < 0 || iVGetPage2 < 0) {
            int i = this.m_prange_end;
            for (int i2 = this.m_prange_start; i2 < i; i2++) {
                this.m_thread.end_render(this.m_pages[i2]);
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
                    this.m_thread.end_render(this.m_pages[i4]);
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
                    this.m_thread.end_render(this.m_pages[i7]);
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
        PDFView.PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener == null || iVGetPage3 == this.m_pageno) {
            return;
        }
        this.m_pageno = iVGetPage3;
        pDFViewListener.OnPDFPageChanged(iVGetPage3);
    }

    public int vGetOrientation() {
        return this.m_orientation;
    }

    @Override // com.radaee.view.PDFView
    public int vGetPage(int i, int i2) {
        int length;
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr == null || pDFVPageArr.length <= 0) {
            return -1;
        }
        int i3 = this.m_orientation;
        if (i3 == 0) {
            int length2 = pDFVPageArr.length - 1;
            int currX = this.m_scroller.getCurrX() + i;
            int i4 = this.m_page_gap >> 1;
            int i5 = 0;
            while (i5 <= length2) {
                int i6 = (i5 + length2) >> 1;
                PDFVPage pDFVPage = this.m_pages[i6];
                if (currX < pDFVPage.GetX() - i4) {
                    length2 = i6 - 1;
                } else {
                    if (currX <= pDFVPage.GetWidth() + pDFVPage.GetX() + i4) {
                        return i6;
                    }
                    i5 = i6 + 1;
                }
            }
            if (length2 < 0) {
                return 0;
            }
            length = this.m_pages.length;
        } else if (i3 == 2) {
            int length3 = pDFVPageArr.length - 1;
            int currX2 = this.m_scroller.getCurrX() + i;
            int i7 = this.m_page_gap >> 1;
            int i8 = 0;
            while (i8 <= length3) {
                int i9 = (i8 + length3) >> 1;
                PDFVPage pDFVPage2 = this.m_pages[i9];
                if (currX2 < pDFVPage2.GetX() - i7) {
                    i8 = i9 + 1;
                } else {
                    if (currX2 <= pDFVPage2.GetWidth() + pDFVPage2.GetX() + i7) {
                        return i9;
                    }
                    length3 = i9 - 1;
                }
            }
            if (length3 < 0) {
                return 0;
            }
            length = this.m_pages.length;
        } else if (i3 == 3) {
            int i10 = (int) (this.m_doc.GetPagesMaxSize()[0] * this.m_scale);
            int i11 = Global.thumbGridViewMode == 0 ? this.m_w / (this.m_page_gap + i10) : this.m_w / ((this.m_page_gap + i10) * 2);
            int i12 = (this.m_w - (((i11 - 1) * this.m_page_gap) + (i10 * i11))) / 2;
            int length4 = this.m_pages.length - 1;
            int currX3 = this.m_scroller.getCurrX() + i;
            if (currX3 != 0) {
                i12 = currX3;
            }
            int currY = this.m_scroller.getCurrY() + i2;
            int i13 = this.m_page_gap >> 1;
            int i14 = 0;
            while (i14 <= length4) {
                int i15 = (i14 + length4) >> 1;
                PDFVPage pDFVPage3 = this.m_pages[i15];
                if (currY >= pDFVPage3.GetY() - i13) {
                    if (currY <= pDFVPage3.GetHeight() + pDFVPage3.GetY() + i13) {
                        if (i12 >= pDFVPage3.GetX() - i13) {
                            if (i12 <= pDFVPage3.GetWidth() + pDFVPage3.GetX() + i13) {
                                return i15;
                            }
                        }
                    }
                    i14 = i15 + 1;
                }
                length4 = i15 - 1;
            }
            if (length4 < 0) {
                return 0;
            }
            length = this.m_pages.length;
        } else {
            int length5 = pDFVPageArr.length - 1;
            int currY2 = this.m_scroller.getCurrY() + i2;
            int i16 = this.m_page_gap >> 1;
            int i17 = 0;
            while (i17 <= length5) {
                int i18 = (i17 + length5) >> 1;
                PDFVPage pDFVPage4 = this.m_pages[i18];
                if (currY2 < pDFVPage4.GetY() - i16) {
                    length5 = i18 - 1;
                } else {
                    if (currY2 <= pDFVPage4.GetHeight() + pDFVPage4.GetY() + i16) {
                        return i18;
                    }
                    i17 = i18 + 1;
                }
            }
            if (length5 < 0) {
                return 0;
            }
            length = this.m_pages.length;
        }
        return length - 1;
    }

    @Override // com.radaee.view.PDFView
    public void vLayout() {
        Document document = this.m_doc;
        if (document != null) {
            int i = this.m_w;
            int i2 = this.m_page_gap;
            if (i <= i2 || this.m_h <= i2) {
                return;
            }
            int iGetPageCount = document.GetPageCount();
            float[] fArrGetPagesMaxSize = this.m_doc.GetPagesMaxSize();
            int i3 = this.m_orientation;
            int i4 = 0;
            if (i3 == 0) {
                float f = fArrGetPagesMaxSize[1];
                int i5 = this.m_h;
                int i6 = this.m_page_gap;
                float f2 = (i5 - i6) / f;
                this.m_scale_min = f2;
                this.m_scale_max = Global.zoomLevel * f2;
                this.m_scale = f2;
                if (this.m_pages == null) {
                    this.m_pages = new PDFVPage[iGetPageCount];
                }
                int iGetWidth = this.m_w / 2;
                int i7 = i6 / 2;
                this.m_docw = 0;
                this.m_doch = 0;
                while (i4 < iGetPageCount) {
                    PDFVPage[] pDFVPageArr = this.m_pages;
                    if (pDFVPageArr[i4] == null) {
                        pDFVPageArr[i4] = new PDFVPage(this.m_doc, i4);
                    }
                    this.m_pages[i4].SetRect(iGetWidth, i7, this.m_scale);
                    iGetWidth += this.m_pages[i4].GetWidth() + this.m_page_gap;
                    if (this.m_doch < this.m_pages[i4].GetHeight()) {
                        this.m_doch = this.m_pages[i4].GetHeight();
                    }
                    i4++;
                }
                this.m_docw = (this.m_w / 2) + iGetWidth;
                return;
            }
            if (i3 == 2) {
                float f3 = fArrGetPagesMaxSize[1];
                int i8 = this.m_h;
                int i9 = this.m_page_gap;
                float f4 = (i8 - i9) / f3;
                this.m_scale_min = f4;
                this.m_scale_max = Global.zoomLevel * f4;
                this.m_scale = f4;
                if (this.m_pages == null) {
                    this.m_pages = new PDFVPage[iGetPageCount];
                }
                int iGetWidth2 = this.m_w / 2;
                int i10 = i9 / 2;
                this.m_docw = 0;
                this.m_doch = 0;
                for (int i11 = iGetPageCount - 1; i11 >= 0; i11--) {
                    PDFVPage[] pDFVPageArr2 = this.m_pages;
                    if (pDFVPageArr2[i11] == null) {
                        pDFVPageArr2[i11] = new PDFVPage(this.m_doc, i11);
                    }
                    this.m_pages[i11].SetRect(iGetWidth2, i10, this.m_scale);
                    iGetWidth2 += this.m_pages[i11].GetWidth() + this.m_page_gap;
                    if (this.m_doch < this.m_pages[i11].GetHeight()) {
                        this.m_doch = this.m_pages[i11].GetHeight();
                    }
                }
                this.m_docw = (this.m_w / 2) + iGetWidth2;
                return;
            }
            if (i3 == 1) {
                float f5 = fArrGetPagesMaxSize[0];
                int i12 = this.m_w;
                int i13 = this.m_page_gap;
                float f6 = (i12 - i13) / f5;
                this.m_scale_min = f6;
                this.m_scale_max = Global.zoomLevel * f6;
                this.m_scale = f6;
                if (this.m_pages == null) {
                    this.m_pages = new PDFVPage[iGetPageCount];
                }
                int i14 = i13 / 2;
                int iGetHeight = this.m_h / 2;
                this.m_docw = 0;
                this.m_doch = 0;
                while (i4 < iGetPageCount) {
                    PDFVPage[] pDFVPageArr3 = this.m_pages;
                    if (pDFVPageArr3[i4] == null) {
                        pDFVPageArr3[i4] = new PDFVPage(this.m_doc, i4);
                    }
                    this.m_pages[i4].SetRect(i14, iGetHeight, this.m_scale);
                    iGetHeight += this.m_pages[i4].GetHeight() + this.m_page_gap;
                    if (this.m_docw < this.m_pages[i4].GetWidth()) {
                        this.m_docw = this.m_pages[i4].GetWidth();
                    }
                    i4++;
                }
                this.m_doch = (this.m_h / 2) + iGetHeight;
                return;
            }
            if (i3 == 3) {
                float f7 = fArrGetPagesMaxSize[1];
                float f8 = this.mThumbHeight / f7;
                this.m_scale_min = f8;
                this.m_scale_max = Global.zoomLevel * f8;
                this.m_scale = f8;
                if (this.m_pages == null) {
                    this.m_pages = new PDFVPage[iGetPageCount];
                }
                int i15 = (int) (fArrGetPagesMaxSize[0] * f8);
                int i16 = Global.thumbGridViewMode == 0 ? this.m_w / (this.m_page_gap + i15) : this.m_w / ((this.m_page_gap + i15) * 2);
                int i17 = this.m_w;
                int i18 = i15 * i16;
                int i19 = this.m_page_gap;
                int i20 = (i17 - (((i16 - 1) * i19) + i18)) / 2;
                int iGetHeight2 = i19 / 2;
                this.m_docw = 0;
                this.m_doch = 0;
                int iGetWidth3 = i20;
                while (i4 < iGetPageCount) {
                    PDFVPage[] pDFVPageArr4 = this.m_pages;
                    if (pDFVPageArr4[i4] == null) {
                        pDFVPageArr4[i4] = new PDFVPage(this.m_doc, i4);
                    }
                    this.m_pages[i4].SetRect(iGetWidth3, iGetHeight2, this.m_scale);
                    if (this.m_pages[i4].GetWidth() + iGetWidth3 + this.m_page_gap > i18 + i20) {
                        iGetHeight2 = this.m_pages[i4].GetHeight() + this.m_page_gap + iGetHeight2;
                        iGetWidth3 = i20;
                    } else {
                        iGetWidth3 = this.m_pages[i4].GetWidth() + this.m_page_gap + iGetWidth3;
                    }
                    if (this.m_docw < this.m_pages[i4].GetWidth()) {
                        this.m_docw = this.m_pages[i4].GetWidth();
                    }
                    i4++;
                }
                if (iGetPageCount % i16 != 0 && i16 < iGetPageCount) {
                    iGetHeight2 = (int) (f7 + this.m_page_gap + iGetHeight2);
                }
                this.m_doch = iGetHeight2;
            }
        }
    }

    @Override // com.radaee.view.PDFView
    public boolean vOnFling(float f, float f2, float f3, float f4) {
        int i = 0;
        if (this.m_pages == null) {
            return false;
        }
        int currX = this.m_scroller.getCurrX();
        int currY = this.m_scroller.getCurrY();
        float f5 = Global.fling_dis;
        int i2 = (int) (currX - ((f3 * f5) / 2.0f));
        int i3 = (int) (currY - ((f4 * f5) / 2.0f));
        int i4 = this.m_orientation;
        if (i4 == 0) {
            while (true) {
                PDFVPage[] pDFVPageArr = this.m_pages;
                if (i >= pDFVPageArr.length) {
                    break;
                }
                if (i2 < pDFVPageArr[i].m_x + pDFVPageArr[i].m_w) {
                    int currX2 = (((pDFVPageArr[i].m_w / 2) + pDFVPageArr[i].m_x) - (this.m_w / 2)) - this.m_scroller.getCurrX();
                    Scroller scroller = this.m_scroller;
                    scroller.startScroll(scroller.getCurrX(), this.m_scroller.getCurrY(), currX2, 0, 3000);
                    break;
                }
                i++;
            }
            PDFVPage[] pDFVPageArr2 = this.m_pages;
            if (i != pDFVPageArr2.length) {
                return true;
            }
            int i5 = i - 1;
            int currX3 = (((pDFVPageArr2[i5].m_w / 2) + pDFVPageArr2[i5].m_x) - (this.m_w / 2)) - this.m_scroller.getCurrX();
            Scroller scroller2 = this.m_scroller;
            scroller2.startScroll(scroller2.getCurrX(), this.m_scroller.getCurrY(), currX3, 0, 3000);
            return true;
        }
        if (i4 == 2) {
            while (true) {
                PDFVPage[] pDFVPageArr3 = this.m_pages;
                if (i >= pDFVPageArr3.length) {
                    break;
                }
                if (i2 > pDFVPageArr3[i].m_x) {
                    int currX4 = (((pDFVPageArr3[i].m_w / 2) + pDFVPageArr3[i].m_x) - (this.m_w / 2)) - this.m_scroller.getCurrX();
                    Scroller scroller3 = this.m_scroller;
                    scroller3.startScroll(scroller3.getCurrX(), this.m_scroller.getCurrY(), currX4, 0, 3000);
                    break;
                }
                i++;
            }
            PDFVPage[] pDFVPageArr4 = this.m_pages;
            if (i != pDFVPageArr4.length) {
                return true;
            }
            int i6 = i - 1;
            int currX5 = (((pDFVPageArr4[i6].m_w / 2) + pDFVPageArr4[i6].m_x) - (this.m_w / 2)) - this.m_scroller.getCurrX();
            Scroller scroller4 = this.m_scroller;
            scroller4.startScroll(scroller4.getCurrX(), this.m_scroller.getCurrY(), currX5, 0, 3000);
            return true;
        }
        while (true) {
            PDFVPage[] pDFVPageArr5 = this.m_pages;
            if (i >= pDFVPageArr5.length) {
                break;
            }
            if (i3 < pDFVPageArr5[i].m_y + pDFVPageArr5[i].m_h) {
                int currY2 = (((pDFVPageArr5[i].m_h / 2) + pDFVPageArr5[i].m_y) - (this.m_h / 2)) - this.m_scroller.getCurrY();
                Scroller scroller5 = this.m_scroller;
                scroller5.startScroll(scroller5.getCurrX(), this.m_scroller.getCurrY(), 0, currY2, 3000);
                break;
            }
            i++;
        }
        PDFVPage[] pDFVPageArr6 = this.m_pages;
        if (i != pDFVPageArr6.length) {
            return true;
        }
        int i7 = i - 1;
        int currY3 = (((pDFVPageArr6[i7].m_h / 2) + pDFVPageArr6[i7].m_y) - (this.m_h / 2)) - this.m_scroller.getCurrY();
        Scroller scroller6 = this.m_scroller;
        scroller6.startScroll(scroller6.getCurrX(), this.m_scroller.getCurrY(), 0, currY3, 3000);
        return true;
    }

    @Override // com.radaee.view.PDFView
    public void vOnMoveEnd(int i, int i2) {
        int iVGetPage = vGetPage(this.m_w / 2, this.m_h / 2);
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr == null) {
            return;
        }
        int i3 = this.m_orientation;
        if (i3 == 0 || i3 == 2) {
            int i4 = ((pDFVPageArr[iVGetPage].m_w / 2) + pDFVPageArr[iVGetPage].m_x) - (this.m_w / 2);
            Scroller scroller = this.m_scroller;
            scroller.startScroll(scroller.getCurrX(), this.m_scroller.getCurrY(), i4 - i, 0, 1000);
            return;
        }
        if (i3 == 1) {
            int i5 = ((pDFVPageArr[iVGetPage].m_h / 2) + pDFVPageArr[iVGetPage].m_y) - (this.m_h / 2);
            Scroller scroller2 = this.m_scroller;
            scroller2.startScroll(scroller2.getCurrX(), this.m_scroller.getCurrY(), 0, i5 - i2, 1000);
        }
    }

    @Override // com.radaee.view.PDFView
    public void vOpen(Document document, int i, int i2, PDFView.PDFViewListener pDFViewListener) {
        super.vOpen(document, i, i2, pDFViewListener);
        this.m_sel_paint.setStyle(Paint.Style.FILL);
        if (this.m_orientation == 2) {
            this.m_scroller.setFinalX(this.m_docw);
            this.m_scroller.computeScrollOffset();
        }
    }

    @Override // com.radaee.view.PDFView
    public void vResize(int i, int i2) {
        boolean z = this.m_orientation == 2 && (this.m_w <= 0 || this.m_h <= 0);
        super.vResize(i, i2);
        if (z) {
            this.m_scroller.setFinalX(this.m_docw);
            this.m_scroller.computeScrollOffset();
        }
    }

    public void vSetOrientation(int i) {
        if (this.m_orientation == i) {
            return;
        }
        this.m_orientation = i;
        if (this.m_pages == null) {
            return;
        }
        vLayout();
        PDFView.PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
        }
    }

    public void vSetSel(int i) {
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr == null) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        if (i >= pDFVPageArr.length) {
            i = pDFVPageArr.length - 1;
        }
        this.m_sel = i;
        int i2 = this.m_orientation;
        if (i2 == 0 || i2 == 2) {
            int i3 = ((pDFVPageArr[i].m_w / 2) + pDFVPageArr[i].m_x) - (this.m_w / 2);
            int currX = this.m_scroller.getCurrX();
            Scroller scroller = this.m_scroller;
            scroller.startScroll(scroller.getCurrX(), this.m_scroller.getCurrY(), i3 - currX, 0, 1000);
        } else if (i2 == 3) {
            int i4 = ((pDFVPageArr[i].m_h / 2) + pDFVPageArr[i].m_y) - (this.m_h / 2);
            int currY = this.m_scroller.getCurrY();
            Scroller scroller2 = this.m_scroller;
            scroller2.startScroll(scroller2.getCurrX(), this.m_scroller.getCurrY(), 0, i4 - currY, 1000);
        } else if (i2 == 1) {
            int i5 = ((pDFVPageArr[i].m_h / 2) + pDFVPageArr[i].m_y) - (this.m_h / 2);
            int currY2 = this.m_scroller.getCurrY();
            Scroller scroller3 = this.m_scroller;
            scroller3.startScroll(scroller3.getCurrX(), this.m_scroller.getCurrY(), 0, i5 - currY2, 1000);
        }
        PDFView.PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
        }
    }

    public void vSetThumbListener(PDFThumbListener pDFThumbListener) {
        this.m_tlistener = pDFThumbListener;
    }

    @Override // com.radaee.view.PDFView
    public void vSingleTap(float f, float f2) {
        if (this.m_doc == null || this.m_pages == null) {
            return;
        }
        int iVGetPage = vGetPage((int) f, (int) f2);
        PDFVPage[] pDFVPageArr = this.m_pages;
        if ((f < pDFVPageArr[iVGetPage].m_x || f > pDFVPageArr[iVGetPage].m_x + pDFVPageArr[iVGetPage].m_w) && this.m_orientation == 3) {
            return;
        }
        this.m_sel = iVGetPage;
        PDFThumbListener pDFThumbListener = this.m_tlistener;
        if (pDFThumbListener != null) {
            pDFThumbListener.OnPageClicked(iVGetPage);
        }
        int i = this.m_orientation;
        if (i == 0 || i == 2) {
            PDFVPage[] pDFVPageArr2 = this.m_pages;
            int i2 = ((pDFVPageArr2[iVGetPage].m_w / 2) + pDFVPageArr2[iVGetPage].m_x) - (this.m_w / 2);
            int currX = this.m_scroller.getCurrX();
            Scroller scroller = this.m_scroller;
            scroller.startScroll(scroller.getCurrX(), this.m_scroller.getCurrY(), i2 - currX, 0, 1000);
        } else if (i == 3) {
            PDFVPage[] pDFVPageArr3 = this.m_pages;
            int i3 = ((pDFVPageArr3[iVGetPage].m_h / 2) + pDFVPageArr3[iVGetPage].m_y) - (this.m_h / 2);
            int currY = this.m_scroller.getCurrY();
            Scroller scroller2 = this.m_scroller;
            scroller2.startScroll(scroller2.getCurrX(), this.m_scroller.getCurrY(), 0, i3 - currY, 1000);
        } else if (i == 1) {
            PDFVPage[] pDFVPageArr4 = this.m_pages;
            int i4 = ((pDFVPageArr4[iVGetPage].m_h / 2) + pDFVPageArr4[iVGetPage].m_y) - (this.m_h / 2);
            int currY2 = this.m_scroller.getCurrY();
            Scroller scroller3 = this.m_scroller;
            scroller3.startScroll(scroller3.getCurrX(), this.m_scroller.getCurrY(), 0, i4 - currY2, 1000);
        }
        PDFView.PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
        }
    }
}
