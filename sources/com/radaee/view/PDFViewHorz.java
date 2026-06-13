package com.radaee.view;

import android.content.Context;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.view.PDFView;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PDFViewHorz extends PDFView {
    private boolean m_rtol;

    public PDFViewHorz(Context context) {
        super(context);
        this.m_rtol = false;
    }

    @Override // com.radaee.view.PDFView
    public int vGetPage(int i, int i2) {
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr == null || pDFVPageArr.length <= 0) {
            return -1;
        }
        int length = pDFVPageArr.length - 1;
        int i3 = this.m_page_gap >> 1;
        int currX = this.m_scroller.getCurrX() + i;
        if (this.m_rtol) {
            int i4 = 0;
            while (i4 <= length) {
                int i5 = (i4 + length) >> 1;
                PDFVPage pDFVPage = this.m_pages[i5];
                if (currX < pDFVPage.GetX() - i3) {
                    i4 = i5 + 1;
                } else {
                    if (currX <= pDFVPage.GetWidth() + pDFVPage.GetX() + i3) {
                        return i5;
                    }
                    length = i5 - 1;
                }
            }
        } else {
            int i6 = 0;
            while (i6 <= length) {
                int i7 = (i6 + length) >> 1;
                PDFVPage pDFVPage2 = this.m_pages[i7];
                if (currX < pDFVPage2.GetX() - i3) {
                    length = i7 - 1;
                } else {
                    if (currX <= pDFVPage2.GetWidth() + pDFVPage2.GetX() + i3) {
                        return i7;
                    }
                    i6 = i7 + 1;
                }
            }
        }
        if (length < 0) {
            return 0;
        }
        return this.m_pages.length - 1;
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
            float f = this.m_doc.GetPagesMaxSize()[1];
            int i3 = this.m_h;
            int i4 = this.m_page_gap;
            float f2 = (i3 - i4) / f;
            this.m_scale_min = f2;
            float f3 = Global.zoomLevel * f2;
            this.m_scale_max = f3;
            if (this.m_scale < f2) {
                this.m_scale = f2;
            }
            if (this.m_scale > f3) {
                this.m_scale = f3;
            }
            if (this.m_pages == null) {
                this.m_pages = new PDFVPage[iGetPageCount];
            }
            int iGetWidth = i4 / 2;
            int i5 = i4 / 2;
            this.m_docw = 0;
            this.m_doch = 0;
            if (this.m_rtol) {
                for (int i6 = iGetPageCount - 1; i6 >= 0; i6--) {
                    PDFVPage[] pDFVPageArr = this.m_pages;
                    if (pDFVPageArr[i6] == null) {
                        pDFVPageArr[i6] = new PDFVPage(this.m_doc, i6);
                    }
                    this.m_pages[i6].SetRect(iGetWidth, i5, this.m_scale);
                    iGetWidth += this.m_pages[i6].GetWidth() + this.m_page_gap;
                    if (this.m_doch < this.m_pages[i6].GetHeight()) {
                        this.m_doch = this.m_pages[i6].GetHeight();
                    }
                }
            } else {
                for (int i7 = 0; i7 < iGetPageCount; i7++) {
                    PDFVPage[] pDFVPageArr2 = this.m_pages;
                    if (pDFVPageArr2[i7] == null) {
                        pDFVPageArr2[i7] = new PDFVPage(this.m_doc, i7);
                    }
                    this.m_pages[i7].SetRect(iGetWidth, i5, this.m_scale);
                    iGetWidth += this.m_pages[i7].GetWidth() + this.m_page_gap;
                    if (this.m_doch < this.m_pages[i7].GetHeight()) {
                        this.m_doch = this.m_pages[i7].GetHeight();
                    }
                }
            }
            this.m_docw = iGetWidth;
        }
    }

    @Override // com.radaee.view.PDFView
    public void vOpen(Document document, int i, int i2, PDFView.PDFViewListener pDFViewListener) {
        super.vOpen(document, i, i2, pDFViewListener);
        if (this.m_rtol) {
            this.m_scroller.setFinalX(this.m_docw);
            this.m_scroller.computeScrollOffset();
        }
    }

    @Override // com.radaee.view.PDFView
    public void vResize(int i, int i2) {
        boolean z = this.m_rtol && (this.m_w <= 0 || this.m_h <= 0);
        super.vResize(i, i2);
        if (z) {
            this.m_scroller.setFinalX(this.m_docw);
            this.m_scroller.computeScrollOffset();
        }
    }

    public void vSetDirection(boolean z) {
        this.m_rtol = z;
    }
}
