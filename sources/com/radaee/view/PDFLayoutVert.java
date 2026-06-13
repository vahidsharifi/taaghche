package com.radaee.view;

import android.content.Context;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;

/* JADX INFO: loaded from: classes2.dex */
public class PDFLayoutVert extends PDFLayout {
    public PDFLayoutVert(Context context) {
        super(context);
    }

    @Override // com.radaee.view.PDFLayout
    public int vGetPage(int i, int i2) {
        if (this.m_pages == null) {
            return -1;
        }
        vGetX();
        int iVGetY = vGetY() + i2;
        VPage[] vPageArr = this.m_pages;
        int length = vPageArr.length - 1;
        int i3 = 0;
        if (iVGetY < vPageArr[0].GetY()) {
            return 0;
        }
        if (iVGetY > this.m_pages[length].GetY()) {
            return length;
        }
        while (i3 <= length) {
            int i4 = (i3 + length) >> 1;
            VPage vPage = this.m_pages[i4];
            int iLocVert = vPage.LocVert(iVGetY, this.m_page_gap >> 1);
            if (iLocVert == -1) {
                length = i4 - 1;
            } else {
                if (iLocVert != 1) {
                    if (vPage.GetWidth() <= 0 || vPage.GetHeight() <= 0) {
                        return -1;
                    }
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    @Override // com.radaee.view.PDFLayout
    public void vLayout() {
        Document document;
        if (this.m_w <= 0 || this.m_h <= 0 || (document = this.m_doc) == null || this.m_pages == null) {
            return;
        }
        int iGetPageCount = document.GetPageCount();
        boolean z = Global.fit_different_page_size;
        if (z && this.m_scales == null) {
            this.m_scales = new float[iGetPageCount];
        }
        if (z && this.m_scales_min == null) {
            this.m_scales_min = new float[iGetPageCount];
        }
        int i = this.m_w;
        int i2 = this.m_page_gap;
        float f = this.m_page_maxw;
        float f2 = (i - i2) / f;
        this.m_scale_min = f2;
        float f3 = this.m_zoom_level * f2;
        this.m_scale_max = f3;
        if (this.m_scale < f2) {
            this.m_scale = f2;
        }
        if (this.m_scale > f3) {
            this.m_scale = f3;
        }
        float f4 = this.m_scale;
        this.m_tw = (int) (f * f4);
        this.m_th = 0;
        int i3 = i2 >> 1;
        boolean z2 = f4 / f2 > this.m_zoom_level_clip;
        for (int i4 = 0; i4 < iGetPageCount; i4++) {
            if (Global.fit_different_page_size) {
                float[] fArr = this.m_scales;
                if (fArr[i4] == 0.0f) {
                    fArr[i4] = (this.m_w - this.m_page_gap) / this.m_doc.GetPageWidth(i4);
                    this.m_scales_min[i4] = (this.m_w - this.m_page_gap) / this.m_doc.GetPageWidth(i4);
                }
            }
            float f5 = Global.fit_different_page_size ? this.m_scales[i4] : this.m_scale;
            int iGetPageWidth = (int) (this.m_doc.GetPageWidth(i4) * f5);
            int iGetPageHeight = (int) (this.m_doc.GetPageHeight(i4) * f5);
            boolean z3 = Global.fit_different_page_size;
            this.m_pages[i4].vLayout(z3 ? this.m_page_gap >> 1 : ((((int) (this.m_page_maxw * f5)) + this.m_page_gap) - iGetPageWidth) >> 1, i3, f5, z3 ? f5 / this.m_scales_min[i4] > this.m_zoom_level_clip : z2);
            i3 += iGetPageHeight + this.m_page_gap;
        }
        this.m_th = i3 - (this.m_page_gap >> 1);
    }
}
