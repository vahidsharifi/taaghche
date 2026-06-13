package com.radaee.view;

import android.content.Context;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PDFViewVert extends PDFView {
    private int m_align;

    public PDFViewVert(Context context) {
        super(context);
        this.m_align = 0;
    }

    @Override // com.radaee.view.PDFView
    public int vGetPage(int i, int i2) {
        PDFVPage[] pDFVPageArr = this.m_pages;
        if (pDFVPageArr == null || pDFVPageArr.length <= 0) {
            return -1;
        }
        int length = pDFVPageArr.length - 1;
        int currY = this.m_scroller.getCurrY() + i2;
        int i3 = this.m_page_gap >> 1;
        int i4 = 0;
        while (i4 <= length) {
            int i5 = (i4 + length) >> 1;
            PDFVPage pDFVPage = this.m_pages[i5];
            if (currY < pDFVPage.GetY() - i3) {
                length = i5 - 1;
            } else {
                if (currY <= pDFVPage.GetHeight() + pDFVPage.GetY() + i3) {
                    return i5;
                }
                i4 = i5 + 1;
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
            int i3 = 0;
            float f = this.m_doc.GetPagesMaxSize()[0];
            int i4 = this.m_w;
            int i5 = this.m_page_gap;
            float f2 = (i4 - i5) / f;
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
            int i6 = i5 / 2;
            int iGetHeight = i5 / 2;
            this.m_docw = ((int) (this.m_scale * f)) + i5;
            int i7 = this.m_align;
            if (i7 == 1) {
                this.m_doch = 0;
                while (i3 < iGetPageCount) {
                    PDFVPage[] pDFVPageArr = this.m_pages;
                    if (pDFVPageArr[i3] == null) {
                        pDFVPageArr[i3] = new PDFVPage(this.m_doc, i3);
                    }
                    int i8 = this.m_docw;
                    float fGetPageWidth = this.m_doc.GetPageWidth(i3);
                    float f4 = this.m_scale;
                    this.m_pages[i3].SetRect((i8 - ((int) (fGetPageWidth * f4))) / 2, iGetHeight, f4);
                    iGetHeight += this.m_pages[i3].GetHeight() + this.m_page_gap;
                    i3++;
                }
                this.m_doch = iGetHeight;
                return;
            }
            if (i7 != 2) {
                this.m_doch = 0;
                while (i3 < iGetPageCount) {
                    PDFVPage[] pDFVPageArr2 = this.m_pages;
                    if (pDFVPageArr2[i3] == null) {
                        pDFVPageArr2[i3] = new PDFVPage(this.m_doc, i3);
                    }
                    this.m_pages[i3].SetRect(i6, iGetHeight, this.m_scale);
                    iGetHeight += this.m_pages[i3].GetHeight() + this.m_page_gap;
                    i3++;
                }
                this.m_doch = iGetHeight;
                return;
            }
            this.m_doch = 0;
            while (i3 < iGetPageCount) {
                PDFVPage[] pDFVPageArr3 = this.m_pages;
                if (pDFVPageArr3[i3] == null) {
                    pDFVPageArr3[i3] = new PDFVPage(this.m_doc, i3);
                }
                int i9 = this.m_docw;
                float fGetPageWidth2 = this.m_doc.GetPageWidth(i3);
                float f5 = this.m_scale;
                this.m_pages[i3].SetRect((i9 - ((int) (fGetPageWidth2 * f5))) - (this.m_page_gap / 2), iGetHeight, f5);
                iGetHeight += this.m_pages[i3].GetHeight() + this.m_page_gap;
                i3++;
            }
            this.m_doch = iGetHeight;
        }
    }

    public void vSetPageAlign(int i) {
        this.m_align = i;
    }
}
