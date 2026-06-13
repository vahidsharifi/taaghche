package com.radaee.view;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class GLLayoutHorz extends GLLayout {
    private boolean m_rtol;
    private boolean m_same_height;

    public GLLayoutHorz(Context context, boolean z, boolean z2) {
        super(context);
        this.m_rtol = z;
        this.m_same_height = z2;
    }

    private void layout_ltor(float f, boolean z) {
        float[] fArrGetPagesMaxSize = this.m_doc.GetPagesMaxSize();
        int i = this.m_vh;
        int i2 = this.m_page_gap;
        float f2 = (i - i2) / fArrGetPagesMaxSize[1];
        this.m_scale_min = f2;
        float f3 = GLLayout.m_max_zoom * f2;
        if (f < f2) {
            f = f2;
        }
        if (f <= f3) {
            f3 = f;
        }
        if (this.m_scale == f3) {
            return;
        }
        this.m_scale = f3;
        this.m_layh = ((int) (fArrGetPagesMaxSize[1] * f3)) + i2;
        int iGetPageWidth = i2 >> 1;
        for (int i3 = 0; i3 < this.m_page_cnt; i3++) {
            float f4 = this.m_scale;
            float fGetPageHeight = this.m_doc.GetPageHeight(i3);
            if (this.m_same_height) {
                f4 = (this.m_scale * fArrGetPagesMaxSize[1]) / fGetPageHeight;
            }
            this.m_pages[i3].gl_layout(iGetPageWidth, (this.m_layh - ((int) (this.m_doc.GetPageHeight(i3) * f4))) >> 1, f4);
            if (!z) {
                this.m_pages[i3].gl_alloc();
            }
            iGetPageWidth += ((int) (this.m_doc.GetPageWidth(i3) * f4)) + this.m_page_gap;
        }
        this.m_layw = iGetPageWidth - (this.m_page_gap >> 1);
    }

    private void layout_rtol(float f, boolean z) {
        float[] fArrGetPagesMaxSize = this.m_doc.GetPagesMaxSize();
        int i = this.m_vh;
        int i2 = this.m_page_gap;
        float f2 = (i - i2) / fArrGetPagesMaxSize[1];
        this.m_scale_min = f2;
        float f3 = GLLayout.m_max_zoom * f2;
        if (f < f2) {
            f = f2;
        }
        if (f <= f3) {
            f3 = f;
        }
        if (this.m_scale == f3) {
            return;
        }
        this.m_scale = f3;
        this.m_layh = ((int) (fArrGetPagesMaxSize[1] * f3)) + i2;
        int iGetPageWidth = i2 >> 1;
        for (int i3 = 0; i3 < this.m_page_cnt; i3++) {
            float f4 = this.m_scale;
            float fGetPageHeight = this.m_doc.GetPageHeight(i3);
            if (this.m_same_height) {
                f4 = (this.m_scale * fArrGetPagesMaxSize[1]) / fGetPageHeight;
            }
            iGetPageWidth += ((int) (this.m_doc.GetPageWidth(i3) * f4)) + this.m_page_gap;
        }
        int i4 = this.m_page_gap;
        int i5 = iGetPageWidth - (i4 >> 1);
        this.m_layw = i5;
        int i6 = i5 - (i4 >> 1);
        for (int i7 = 0; i7 < this.m_page_cnt; i7++) {
            float f5 = this.m_scale;
            float fGetPageHeight2 = this.m_doc.GetPageHeight(i7);
            if (this.m_same_height) {
                f5 = (this.m_scale * fArrGetPagesMaxSize[1]) / fGetPageHeight2;
            }
            int iGetPageWidth2 = (int) (this.m_doc.GetPageWidth(i7) * f5);
            this.m_pages[i7].gl_layout(i6 - iGetPageWidth2, (this.m_layh - ((int) (this.m_doc.GetPageHeight(i7) * f5))) >> 1, f5);
            if (!z) {
                this.m_pages[i7].gl_alloc();
            }
            i6 -= iGetPageWidth2 + this.m_page_gap;
        }
        vSetX(this.m_layw - this.m_vw);
    }

    @Override // com.radaee.view.GLLayout
    public void gl_layout(float f, boolean z) {
        if (this.m_vw <= 0 || this.m_vh <= 0) {
            return;
        }
        if (this.m_rtol) {
            layout_rtol(f, z);
        } else {
            layout_ltor(f, z);
        }
    }

    @Override // com.radaee.view.GLLayout
    public int vGetPage(int i, int i2) {
        if (this.m_vw <= 0 || this.m_vh <= 0) {
            return -1;
        }
        int iVGetX = vGetX() + i;
        int i3 = this.m_page_cnt - 1;
        int i4 = this.m_page_gap >> 1;
        if (this.m_rtol) {
            int i5 = 0;
            while (i3 >= i5) {
                int i6 = (i5 + i3) >> 1;
                GLPage gLPage = this.m_pages[i6];
                if (iVGetX < gLPage.GetLeft() - i4) {
                    i5 = i6 + 1;
                } else {
                    if (iVGetX < gLPage.GetRight() + i4) {
                        return i6;
                    }
                    i3 = i6 - 1;
                }
            }
            if (i3 < 0) {
                return 0;
            }
            return i3;
        }
        int i7 = 0;
        while (i3 >= i7) {
            int i8 = (i7 + i3) >> 1;
            GLPage gLPage2 = this.m_pages[i8];
            if (iVGetX < gLPage2.GetLeft() - i4) {
                i3 = i8 - 1;
            } else {
                if (iVGetX < gLPage2.GetRight() + i4) {
                    return i8;
                }
                i7 = i8 + 1;
            }
        }
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }
}
