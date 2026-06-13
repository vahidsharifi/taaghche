package com.radaee.view;

import android.content.Context;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.view.PDFLayout;
import defpackage.d;

/* JADX INFO: loaded from: classes2.dex */
public class PDFLayoutDual extends PDFLayout {
    public PDFCell[] m_cells;
    private boolean[] m_horz_dual;
    private boolean m_page_align_top;
    private boolean m_rtol;
    private boolean m_rtol_init;
    private boolean[] m_vert_dual;

    public class PDFCell {
        public int left;
        public int page_left;
        public int page_right;
        public int right;

        public PDFCell() {
        }
    }

    public PDFLayoutDual(Context context) {
        super(context);
        this.m_rtol = false;
        this.m_rtol_init = false;
        this.m_page_align_top = true;
    }

    public void do_scroll(int i, int i2, int i3, int i4) {
        float f = (i3 * 1000) / this.m_w;
        float f2 = (i4 * 1000) / this.m_h;
        this.m_scroller.startScroll(i, i2, i3, i4, (int) Global.sqrtf((f2 * f2) + (f * f)));
    }

    @Override // com.radaee.view.PDFLayout
    public void vClose() {
        super.vClose();
        this.m_rtol_init = false;
    }

    @Override // com.radaee.view.PDFLayout
    public boolean vFling(int i, int i2, float f, float f2, float f3, float f4) {
        if (this.m_cells == null) {
            return false;
        }
        float f5 = Global.fling_speed;
        float f6 = f3 * f5;
        float f7 = f4 * f5;
        int iVGetX = vGetX();
        int iVGetY = vGetY();
        int i3 = iVGetX - ((int) f6);
        int i4 = iVGetY - ((int) f7);
        int i5 = this.m_tw;
        int i6 = this.m_w;
        if (i3 > i5 - i6) {
            i3 = i5 - i6;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int i7 = this.m_th;
        int i8 = this.m_h;
        if (i4 > i7 - i8) {
            i4 = i7 - i8;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        int iVGetCell = vGetCell(iVGetX);
        int iVGetCell2 = vGetCell(i3);
        if (iVGetCell2 > iVGetCell) {
            iVGetCell2 = iVGetCell + 1;
        }
        if (iVGetCell2 < iVGetCell) {
            iVGetCell2 = iVGetCell - 1;
        }
        this.m_scroller.abortAnimation();
        this.m_scroller.forceFinished(true);
        if (this.m_rtol) {
            if (iVGetCell > iVGetCell2) {
                if (iVGetCell2 < 0) {
                    do_scroll(iVGetX, iVGetY, (this.m_cells[0].right - this.m_w) - iVGetX, 0);
                } else {
                    PDFCell[] pDFCellArr = this.m_cells;
                    int i9 = pDFCellArr[iVGetCell].right;
                    int i10 = this.m_w;
                    if (iVGetX < i9 - i10) {
                        do_scroll(iVGetX, iVGetY, (i9 - i10) - iVGetX, i4 - iVGetY);
                    } else {
                        do_scroll(iVGetX, iVGetY, pDFCellArr[iVGetCell2].left - iVGetX, i4 - iVGetY);
                    }
                }
            } else if (iVGetCell < iVGetCell2) {
                PDFCell[] pDFCellArr2 = this.m_cells;
                if (iVGetCell2 == pDFCellArr2.length) {
                    do_scroll(iVGetX, iVGetY, -iVGetX, i4 - iVGetY);
                } else {
                    int i11 = pDFCellArr2[iVGetCell].left;
                    if (iVGetX > i11) {
                        do_scroll(iVGetX, iVGetY, i11 - iVGetX, i4 - iVGetY);
                    } else {
                        do_scroll(iVGetX, iVGetY, (pDFCellArr2[iVGetCell2].right - this.m_w) - iVGetX, i4 - iVGetY);
                    }
                }
            } else {
                PDFCell[] pDFCellArr3 = this.m_cells;
                PDFCell pDFCell = pDFCellArr3[iVGetCell2];
                int i12 = this.m_w;
                int i13 = i3 + i12;
                int i14 = pDFCell.right;
                if (i13 <= i14) {
                    do_scroll(iVGetX, iVGetY, i3 - iVGetX, i4 - iVGetY);
                } else if (i3 + (i12 >> 1) > i14) {
                    int i15 = iVGetCell2 - 1;
                    if (i15 < 0) {
                        do_scroll(iVGetX, iVGetY, pDFCellArr3[i15 + 1].left - iVGetX, i4 - iVGetY);
                    } else {
                        do_scroll(iVGetX, iVGetY, (pDFCellArr3[i15].right - i12) - iVGetX, i4 - iVGetY);
                    }
                } else {
                    do_scroll(iVGetX, iVGetY, (pDFCellArr3[iVGetCell2].right - i12) - iVGetX, i4 - iVGetY);
                }
            }
        } else if (iVGetCell < iVGetCell2) {
            PDFCell[] pDFCellArr4 = this.m_cells;
            if (iVGetCell2 == pDFCellArr4.length) {
                do_scroll(iVGetX, iVGetY, (pDFCellArr4[iVGetCell2 - 1].right - this.m_w) - iVGetX, i4 - iVGetY);
            } else {
                int i16 = pDFCellArr4[iVGetCell].right;
                int i17 = this.m_w;
                if (iVGetX < i16 - i17) {
                    do_scroll(iVGetX, iVGetY, (i16 - i17) - iVGetX, i4 - iVGetY);
                } else {
                    do_scroll(iVGetX, iVGetY, pDFCellArr4[iVGetCell2].left - iVGetX, i4 - iVGetY);
                }
            }
        } else if (iVGetCell <= iVGetCell2) {
            PDFCell[] pDFCellArr5 = this.m_cells;
            PDFCell pDFCell2 = pDFCellArr5[iVGetCell2];
            int i18 = this.m_w;
            int i19 = i3 + i18;
            int i20 = pDFCell2.right;
            if (i19 <= i20) {
                do_scroll(iVGetX, iVGetY, i3 - iVGetX, i4 - iVGetY);
            } else if (i3 + (i18 >> 1) > i20) {
                int i21 = iVGetCell2 + 1;
                if (i21 == pDFCellArr5.length) {
                    do_scroll(iVGetX, iVGetY, (pDFCellArr5[i21 - 1].right - i18) - iVGetX, i4 - iVGetY);
                } else {
                    do_scroll(iVGetX, iVGetY, pDFCellArr5[i21].left - iVGetX, i4 - iVGetY);
                }
            } else {
                do_scroll(iVGetX, iVGetY, (pDFCellArr5[iVGetCell2].right - i18) - iVGetX, i4 - iVGetY);
            }
        } else if (iVGetCell2 < 0) {
            do_scroll(iVGetX, iVGetY, -iVGetX, 0);
        } else {
            PDFCell[] pDFCellArr6 = this.m_cells;
            int i22 = pDFCellArr6[iVGetCell].left;
            if (iVGetX > i22) {
                do_scroll(iVGetX, iVGetY, i22 - iVGetX, i4 - iVGetY);
            } else {
                do_scroll(iVGetX, iVGetY, (pDFCellArr6[iVGetCell2].right - this.m_w) - iVGetX, i4 - iVGetY);
            }
        }
        return true;
    }

    public int vGetCell(int i) {
        PDFCell[] pDFCellArr;
        VPage[] vPageArr = this.m_pages;
        if (vPageArr == null || vPageArr.length <= 0 || (pDFCellArr = this.m_cells) == null) {
            return -1;
        }
        int i2 = 0;
        int length = pDFCellArr.length - 1;
        if (this.m_rtol) {
            while (i2 <= length) {
                int i3 = (i2 + length) >> 1;
                PDFCell pDFCell = this.m_cells[i3];
                if (i < pDFCell.left) {
                    i2 = i3 + 1;
                } else {
                    if (i <= pDFCell.right) {
                        return i3;
                    }
                    length = i3 - 1;
                }
            }
        } else {
            while (i2 <= length) {
                int i4 = (i2 + length) >> 1;
                PDFCell pDFCell2 = this.m_cells[i4];
                if (i < pDFCell2.left) {
                    length = i4 - 1;
                } else {
                    if (i <= pDFCell2.right) {
                        return i4;
                    }
                    i2 = i4 + 1;
                }
            }
        }
        if (length < 0) {
            return -1;
        }
        return this.m_cells.length;
    }

    @Override // com.radaee.view.PDFLayout
    public int vGetPage(int i, int i2) {
        PDFCell[] pDFCellArr;
        VPage[] vPageArr = this.m_pages;
        if (vPageArr == null || vPageArr.length <= 0 || (pDFCellArr = this.m_cells) == null) {
            return -1;
        }
        int length = pDFCellArr.length - 1;
        int iVGetX = vGetX() + i;
        if (this.m_rtol) {
            int i3 = 0;
            while (i3 <= length) {
                int i4 = (i3 + length) >> 1;
                PDFCell pDFCell = this.m_cells[i4];
                if (iVGetX < pDFCell.left) {
                    i3 = i4 + 1;
                } else {
                    if (iVGetX <= pDFCell.right) {
                        VPage vPage = this.m_pages[pDFCell.page_left];
                        if (pDFCell.page_right >= 0) {
                            if (iVGetX > vPage.GetWidth() + vPage.GetX()) {
                                return pDFCell.page_right;
                            }
                        }
                        return pDFCell.page_left;
                    }
                    length = i4 - 1;
                }
            }
        } else {
            int i5 = 0;
            while (i5 <= length) {
                int i6 = (i5 + length) >> 1;
                PDFCell pDFCell2 = this.m_cells[i6];
                if (iVGetX < pDFCell2.left) {
                    length = i6 - 1;
                } else {
                    if (iVGetX <= pDFCell2.right) {
                        VPage vPage2 = this.m_pages[pDFCell2.page_left];
                        if (pDFCell2.page_right >= 0) {
                            if (iVGetX > vPage2.GetWidth() + vPage2.GetX()) {
                                return pDFCell2.page_right;
                            }
                        }
                        return pDFCell2.page_left;
                    }
                    i5 = i6 + 1;
                }
            }
        }
        if (length < 0) {
            return 0;
        }
        return this.m_pages.length - 1;
    }

    @Override // com.radaee.view.PDFLayout
    public void vGotoPage(int i) {
        PDFCell[] pDFCellArr;
        VPage[] vPageArr = this.m_pages;
        if (vPageArr == null || this.m_doc == null || this.m_w <= 0 || this.m_h <= 0 || i < 0 || i >= vPageArr.length) {
            return;
        }
        vScrollAbort();
        int i2 = 0;
        while (true) {
            pDFCellArr = this.m_cells;
            if (i2 >= pDFCellArr.length) {
                return;
            }
            PDFCell pDFCell = pDFCellArr[i2];
            if (i == pDFCell.page_left || i == pDFCell.page_right) {
                break;
            } else {
                i2++;
            }
        }
        int i3 = pDFCellArr[i2].left;
        this.m_scroller.setFinalX(d.a(pDFCellArr[i2].right - i3, this.m_w, 2, i3));
    }

    @Override // com.radaee.view.PDFLayout
    public void vLayout() {
        int i;
        int i2;
        boolean z;
        int i3;
        Document document = this.m_doc;
        if (document != null) {
            int i4 = this.m_w;
            int i5 = this.m_page_gap;
            if (i4 <= i5 || this.m_h <= i5) {
                return;
            }
            int iGetPageCount = document.GetPageCount();
            float f = this.m_scale;
            boolean z2 = Global.fit_different_page_size;
            if (z2 && this.m_scales == null) {
                this.m_scales = new float[iGetPageCount];
            }
            if (z2 && this.m_scales_min == null) {
                this.m_scales_min = new float[iGetPageCount];
            }
            if (this.m_h > this.m_w) {
                int i6 = 0;
                float f2 = 0.0f;
                float f3 = 0.0f;
                i = 0;
                while (i6 < iGetPageCount) {
                    boolean[] zArr = this.m_vert_dual;
                    if (zArr == null || i >= zArr.length || !zArr[i] || i6 >= iGetPageCount - 1) {
                        float fGetPageWidth = this.m_doc.GetPageWidth(i6);
                        if (f2 < fGetPageWidth) {
                            f2 = fGetPageWidth;
                        }
                        float fGetPageHeight = this.m_doc.GetPageHeight(i6);
                        if (f3 < fGetPageHeight) {
                            f3 = fGetPageHeight;
                        }
                        if (Global.fit_different_page_size) {
                            float[] fArr = this.m_scales;
                            if (fArr[i6] == 0.0f) {
                                int i7 = this.m_w;
                                int i8 = this.m_page_gap;
                                fArr[i6] = (i7 - i8) / fGetPageWidth;
                                this.m_scales_min[i6] = (i7 - i8) / fGetPageWidth;
                            }
                            if (f < fArr[i6]) {
                                f = fArr[i6];
                            }
                        }
                        i6++;
                    } else {
                        int i9 = i6 + 1;
                        float fGetPageWidth2 = this.m_doc.GetPageWidth(i9) + this.m_doc.GetPageWidth(i6);
                        if (f2 < fGetPageWidth2) {
                            f2 = fGetPageWidth2;
                        }
                        float fGetPageHeight2 = this.m_doc.GetPageHeight(i6);
                        if (f3 < fGetPageHeight2) {
                            f3 = fGetPageHeight2;
                        }
                        float fGetPageHeight3 = this.m_doc.GetPageHeight(i9);
                        if (f3 < fGetPageHeight3) {
                            f3 = fGetPageHeight3;
                        }
                        if (Global.fit_different_page_size) {
                            if (this.m_scales[i6] == 0.0f) {
                                int i10 = this.m_w;
                                int i11 = this.m_page_gap;
                                float f4 = (i10 - i11) / fGetPageWidth2;
                                float fGetPageHeight4 = (this.m_h - i11) / this.m_doc.GetPageHeight(i6);
                                if (f4 > fGetPageHeight4) {
                                    f4 = fGetPageHeight4;
                                }
                                this.m_scales[i6] = f4;
                                this.m_scales_min[i6] = f4;
                                float fGetPageHeight5 = (this.m_h - this.m_page_gap) / this.m_doc.GetPageHeight(i9);
                                if (f4 > fGetPageHeight5) {
                                    f4 = fGetPageHeight5;
                                }
                                this.m_scales[i9] = f4;
                                this.m_scales_min[i9] = f4;
                            }
                            float[] fArr2 = this.m_scales;
                            if (f < fArr2[i6]) {
                                f = fArr2[i6];
                            }
                            if (f < fArr2[i9]) {
                                f = fArr2[i9];
                            }
                        }
                        i6 += 2;
                    }
                    i++;
                }
                int i12 = this.m_w;
                int i13 = this.m_page_gap;
                float f5 = (i12 - i13) / f2;
                this.m_scale_min = f5;
                float f6 = (this.m_h - i13) / f3;
                if (f5 > f6) {
                    this.m_scale_min = f6;
                }
                float f7 = this.m_scale_min;
                float f8 = this.m_zoom_level * f7;
                this.m_scale_max = f8;
                if (this.m_scale < f7) {
                    this.m_scale = f7;
                }
                if (this.m_scale > f8) {
                    this.m_scale = f8;
                }
                float f9 = this.m_scale;
                boolean z3 = f9 / f7 > this.m_zoom_level_clip;
                boolean z4 = Global.fit_different_page_size;
                if (!z4) {
                    f = f9;
                }
                int i14 = (z4 && vGetScale() == vGetMinScale()) ? this.m_h : ((int) (f3 * f)) + this.m_page_gap;
                this.m_th = i14;
                int i15 = this.m_h;
                if (i14 < i15) {
                    this.m_th = i15;
                }
                this.m_cells = new PDFCell[i];
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                while (i16 < i) {
                    PDFCell pDFCell = new PDFCell();
                    boolean z5 = Global.fit_different_page_size;
                    boolean z6 = z5 ? this.m_scales[i18] / this.m_scales_min[i18] > this.m_zoom_level_clip : z3;
                    float f10 = z5 ? this.m_scales[i18] : this.m_scale;
                    boolean[] zArr2 = this.m_vert_dual;
                    if (zArr2 == null || i16 >= zArr2.length || !zArr2[i16] || i18 >= iGetPageCount - 1) {
                        z = z3;
                        int iGetPageWidth = (int) (this.m_doc.GetPageWidth(i18) * f10);
                        int i19 = this.m_page_gap;
                        int i20 = iGetPageWidth + i19;
                        int i21 = this.m_w;
                        i3 = i20 < i21 ? i21 : iGetPageWidth + i19;
                        pDFCell.page_left = i18;
                        pDFCell.page_right = -1;
                        pDFCell.left = i17;
                        pDFCell.right = i17 + i3;
                        if (this.m_page_align_top) {
                            this.m_pages[i18].vLayout(d.a(i3, iGetPageWidth, 2, i17), i19 / 2, f10, z6);
                        } else {
                            this.m_pages[i18].vLayout(d.a(i3, iGetPageWidth, 2, i17), ((int) (this.m_th - (this.m_doc.GetPageHeight(i18) * f10))) / 2, f10, z6);
                        }
                        i18++;
                    } else {
                        float f11 = z5 ? this.m_scales[i18 + 1] : this.m_scale;
                        int iGetPageWidth2 = (int) (z5 ? (this.m_doc.GetPageWidth(i18 + 1) * f11) + (this.m_doc.GetPageWidth(i18) * f10) : (this.m_doc.GetPageWidth(i18 + 1) + this.m_doc.GetPageWidth(i18)) * f10);
                        int i22 = this.m_page_gap;
                        int i23 = iGetPageWidth2 + i22;
                        i3 = this.m_w;
                        if (i23 >= i3) {
                            i3 = iGetPageWidth2 + i22;
                        }
                        pDFCell.page_left = i18;
                        int i24 = i18 + 1;
                        pDFCell.page_right = i24;
                        pDFCell.left = i17;
                        pDFCell.right = i17 + i3;
                        if (this.m_page_align_top) {
                            z = z3;
                            this.m_pages[i18].vLayout(d.a(i3, iGetPageWidth2, 2, i17), i22 / 2, f10, z6);
                            VPage[] vPageArr = this.m_pages;
                            vPageArr[i24].vLayout(this.m_pages[i18].GetWidth() + vPageArr[i18].GetX(), this.m_page_gap / 2, f11, z6);
                        } else {
                            z = z3;
                            this.m_pages[i18].vLayout(d.a(i3, iGetPageWidth2, 2, i17), ((int) (this.m_th - (this.m_doc.GetPageHeight(i18) * f10))) / 2, f10, z6);
                            VPage[] vPageArr2 = this.m_pages;
                            vPageArr2[i24].vLayout(this.m_pages[i18].GetWidth() + vPageArr2[i18].GetX(), ((int) (this.m_th - (this.m_doc.GetPageHeight(i24) * f11))) / 2, f11, z6);
                        }
                        i18 += 2;
                    }
                    i17 += i3;
                    this.m_cells[i16] = pDFCell;
                    i16++;
                    z3 = z;
                }
                this.m_tw = i17;
            } else {
                int i25 = 0;
                float f12 = 0.0f;
                float f13 = 0.0f;
                i = 0;
                while (i25 < iGetPageCount) {
                    boolean[] zArr3 = this.m_horz_dual;
                    if ((zArr3 == null || i >= zArr3.length) && i25 == 0) {
                        float fGetPageWidth3 = this.m_doc.GetPageWidth(i25);
                        if (f12 < fGetPageWidth3) {
                            f12 = fGetPageWidth3;
                        }
                        float fGetPageHeight6 = this.m_doc.GetPageHeight(i25);
                        if (f13 < fGetPageHeight6) {
                            f13 = fGetPageHeight6;
                        }
                        if (Global.fit_different_page_size) {
                            float[] fArr3 = this.m_scales;
                            if (fArr3[i25] == 0.0f) {
                                int i26 = this.m_h;
                                int i27 = this.m_page_gap;
                                fArr3[i25] = (i26 - i27) / fGetPageHeight6;
                                this.m_scales_min[i25] = (i26 - i27) / fGetPageHeight6;
                            }
                        }
                    } else if ((zArr3 == null || i >= zArr3.length || zArr3[i]) && i25 < iGetPageCount - 1) {
                        int i28 = i25 + 1;
                        float fGetPageWidth4 = this.m_doc.GetPageWidth(i28) + this.m_doc.GetPageWidth(i25);
                        if (f12 < fGetPageWidth4) {
                            f12 = fGetPageWidth4;
                        }
                        float fGetPageHeight7 = this.m_doc.GetPageHeight(i25);
                        if (f13 < fGetPageHeight7) {
                            f13 = fGetPageHeight7;
                        }
                        float fGetPageHeight8 = this.m_doc.GetPageHeight(i28);
                        if (f13 < fGetPageHeight8) {
                            f13 = fGetPageHeight8;
                        }
                        if (Global.fit_different_page_size && this.m_scales[i25] == 0.0f) {
                            int i29 = this.m_w;
                            int i30 = this.m_page_gap;
                            float f14 = (i29 - i30) / fGetPageWidth4;
                            float fGetPageHeight9 = (this.m_h - i30) / this.m_doc.GetPageHeight(i25);
                            if (f14 > fGetPageHeight9) {
                                f14 = fGetPageHeight9;
                            }
                            this.m_scales[i25] = f14;
                            this.m_scales_min[i25] = f14;
                            float fGetPageHeight10 = (this.m_h - this.m_page_gap) / this.m_doc.GetPageHeight(i28);
                            if (f14 > fGetPageHeight10) {
                                f14 = fGetPageHeight10;
                            }
                            this.m_scales[i28] = f14;
                            this.m_scales_min[i28] = f14;
                        }
                        i25 += 2;
                        i++;
                    } else {
                        float fGetPageWidth5 = this.m_doc.GetPageWidth(i25);
                        if (f12 < fGetPageWidth5) {
                            f12 = fGetPageWidth5;
                        }
                        float fGetPageHeight11 = this.m_doc.GetPageHeight(i25);
                        if (f13 < fGetPageHeight11) {
                            f13 = fGetPageHeight11;
                        }
                        if (Global.fit_different_page_size) {
                            float[] fArr4 = this.m_scales;
                            if (fArr4[i25] == 0.0f) {
                                int i31 = this.m_h;
                                int i32 = this.m_page_gap;
                                fArr4[i25] = (i31 - i32) / fGetPageHeight11;
                                this.m_scales_min[i25] = (i31 - i32) / fGetPageHeight11;
                            }
                        }
                    }
                    i25++;
                    i++;
                }
                int i33 = this.m_w;
                int i34 = this.m_page_gap;
                float f15 = (i33 - i34) / f12;
                this.m_scale_min = f15;
                float f16 = (this.m_h - i34) / f13;
                if (f15 > f16) {
                    this.m_scale_min = f16;
                }
                float f17 = this.m_scale_min;
                float f18 = this.m_zoom_level * f17;
                this.m_scale_max = f18;
                if (this.m_scale < f17) {
                    this.m_scale = f17;
                }
                if (this.m_scale > f18) {
                    this.m_scale = f18;
                }
                boolean z7 = this.m_scale / f17 > this.m_zoom_level_clip;
                int i35 = (Global.fit_different_page_size && vGetScale() == vGetMinScale()) ? this.m_h : ((int) (f13 * this.m_scale)) + this.m_page_gap;
                this.m_th = i35;
                int i36 = this.m_h;
                if (i35 < i36) {
                    this.m_th = i36;
                }
                this.m_cells = new PDFCell[i];
                int i37 = 0;
                int i38 = 0;
                for (int i39 = 0; i39 < i; i39++) {
                    PDFCell pDFCell2 = new PDFCell();
                    boolean z8 = Global.fit_different_page_size;
                    boolean z9 = z8 ? this.m_scales[i38] / this.m_scales_min[i38] > this.m_zoom_level_clip : z7;
                    float f19 = z8 ? this.m_scales[i38] : this.m_scale;
                    boolean[] zArr4 = this.m_horz_dual;
                    if ((zArr4 == null || i39 >= zArr4.length) && i38 == 0) {
                        int iGetPageWidth3 = (int) (this.m_doc.GetPageWidth(i38) * f19);
                        int i40 = this.m_page_gap;
                        int i41 = iGetPageWidth3 + i40;
                        i2 = this.m_w;
                        if (i41 >= i2) {
                            i2 = iGetPageWidth3 + i40;
                        }
                        pDFCell2.page_left = i38;
                        pDFCell2.page_right = -1;
                        pDFCell2.left = i37;
                        pDFCell2.right = i37 + i2;
                        if (this.m_page_align_top) {
                            this.m_pages[i38].vLayout(d.a(i2, iGetPageWidth3, 2, i37), i40 / 2, f19, z9);
                        } else {
                            this.m_pages[i38].vLayout(d.a(i2, iGetPageWidth3, 2, i37), ((int) (this.m_th - (this.m_doc.GetPageHeight(i38) * f19))) / 2, f19, z9);
                        }
                    } else if ((zArr4 == null || i39 >= zArr4.length || zArr4[i39]) && i38 < iGetPageCount - 1) {
                        float f20 = z8 ? this.m_scales[i38 + 1] : this.m_scale;
                        int iGetPageWidth4 = (int) (z8 ? (this.m_doc.GetPageWidth(i38 + 1) * f20) + (this.m_doc.GetPageWidth(i38) * f19) : (this.m_doc.GetPageWidth(i38 + 1) + this.m_doc.GetPageWidth(i38)) * f19);
                        int i42 = this.m_page_gap;
                        int i43 = iGetPageWidth4 + i42;
                        i2 = this.m_w;
                        if (i43 >= i2) {
                            i2 = iGetPageWidth4 + i42;
                        }
                        pDFCell2.page_left = i38;
                        int i44 = i38 + 1;
                        pDFCell2.page_right = i44;
                        pDFCell2.left = i37;
                        pDFCell2.right = i37 + i2;
                        if (this.m_page_align_top) {
                            this.m_pages[i38].vLayout(d.a(i2, iGetPageWidth4, 2, i37), i42 / 2, f19, z7);
                            VPage[] vPageArr3 = this.m_pages;
                            vPageArr3[i44].vLayout(this.m_pages[i38].GetWidth() + vPageArr3[i38].GetX(), this.m_page_gap / 2, f20, z7);
                        } else {
                            this.m_pages[i38].vLayout(d.a(i2, iGetPageWidth4, 2, i37), ((int) (this.m_th - (this.m_doc.GetPageHeight(i38) * f19))) / 2, f19, z7);
                            VPage[] vPageArr4 = this.m_pages;
                            vPageArr4[i44].vLayout(this.m_pages[i38].GetWidth() + vPageArr4[i38].GetX(), ((int) (this.m_th - (this.m_doc.GetPageHeight(i44) * f20))) / 2, f20, z7);
                        }
                        i38 += 2;
                        i37 += i2;
                        this.m_cells[i39] = pDFCell2;
                    } else {
                        int iGetPageWidth5 = (int) (this.m_doc.GetPageWidth(i38) * f19);
                        int i45 = this.m_page_gap;
                        int i46 = iGetPageWidth5 + i45;
                        i2 = this.m_w;
                        if (i46 >= i2) {
                            i2 = iGetPageWidth5 + i45;
                        }
                        pDFCell2.page_left = i38;
                        pDFCell2.page_right = -1;
                        pDFCell2.left = i37;
                        pDFCell2.right = i37 + i2;
                        if (this.m_page_align_top) {
                            this.m_pages[i38].vLayout(d.a(i2, iGetPageWidth5, 2, i37), i45 / 2, f19, z9);
                        } else {
                            this.m_pages[i38].vLayout(d.a(i2, iGetPageWidth5, 2, i37), ((int) (this.m_th - (this.m_doc.GetPageHeight(i38) * f19))) / 2, f19, z9);
                        }
                    }
                    i38++;
                    i37 += i2;
                    this.m_cells[i39] = pDFCell2;
                }
                this.m_tw = i37;
            }
            if (this.m_rtol) {
                for (int i47 = 0; i47 < i; i47++) {
                    PDFCell pDFCell3 = this.m_cells[i47];
                    int i48 = pDFCell3.left;
                    int i49 = this.m_tw;
                    pDFCell3.left = i49 - pDFCell3.right;
                    pDFCell3.right = i49 - i48;
                    int i50 = pDFCell3.page_right;
                    if (i50 >= 0) {
                        int i51 = pDFCell3.page_left;
                        pDFCell3.page_left = i50;
                        pDFCell3.page_right = i51;
                    }
                }
                for (int i52 = 0; i52 < iGetPageCount; i52++) {
                    VPage vPage = this.m_pages[i52];
                    vPage.SetX(this.m_tw - (vPage.GetWidth() + vPage.GetX()));
                }
                if (this.m_rtol_init) {
                    return;
                }
                this.m_scroller.setFinalX(this.m_tw - this.m_w);
                this.m_rtol_init = true;
            }
        }
    }

    @Override // com.radaee.view.PDFLayout
    public void vMoveEnd() {
        int iVGetX = vGetX();
        int iVGetY = vGetY();
        if (this.m_rtol) {
            int i = 0;
            while (true) {
                PDFCell[] pDFCellArr = this.m_cells;
                if (i >= pDFCellArr.length) {
                    return;
                }
                PDFCell pDFCell = pDFCellArr[i];
                if (iVGetX >= pDFCell.left) {
                    this.m_scroller.abortAnimation();
                    this.m_scroller.forceFinished(true);
                    int i2 = pDFCell.right;
                    int i3 = this.m_w;
                    if (iVGetX <= i2 - i3) {
                        return;
                    }
                    if (i2 - iVGetX > i3 / 2) {
                        this.m_scroller.startScroll(iVGetX, iVGetY, (i2 - iVGetX) - i3, 0);
                        return;
                    } else if (i < this.m_cells.length - 1) {
                        this.m_scroller.startScroll(iVGetX, iVGetY, i2 - iVGetX, 0);
                        return;
                    } else {
                        this.m_scroller.startScroll(iVGetX, iVGetY, (i2 - iVGetX) - i3, 0);
                        return;
                    }
                }
                i++;
            }
        } else {
            int i4 = 0;
            while (true) {
                PDFCell[] pDFCellArr2 = this.m_cells;
                if (i4 >= pDFCellArr2.length) {
                    return;
                }
                PDFCell pDFCell2 = pDFCellArr2[i4];
                if (iVGetX < pDFCell2.right) {
                    this.m_scroller.abortAnimation();
                    this.m_scroller.forceFinished(true);
                    int i5 = pDFCell2.right;
                    int i6 = this.m_w;
                    if (iVGetX <= i5 - i6) {
                        return;
                    }
                    if (i5 - iVGetX > i6 / 2) {
                        this.m_scroller.startScroll(iVGetX, iVGetY, (i5 - iVGetX) - i6, 0);
                        return;
                    } else if (i4 < this.m_cells.length - 1) {
                        this.m_scroller.startScroll(iVGetX, iVGetY, i5 - iVGetX, 0);
                        return;
                    } else {
                        this.m_scroller.startScroll(iVGetX, iVGetY, (i5 - iVGetX) - i6, 0);
                        return;
                    }
                }
                i4++;
            }
        }
    }

    @Override // com.radaee.view.PDFLayout
    public void vOpen(Document document, PDFLayout.LayoutListener layoutListener) {
        super.vOpen(document, layoutListener);
    }

    @Override // com.radaee.view.PDFLayout
    public void vScrolltoPage(int i) {
        PDFCell[] pDFCellArr;
        VPage[] vPageArr = this.m_pages;
        if (vPageArr == null || this.m_doc == null || this.m_w <= 0 || this.m_h <= 0 || i < 0 || i >= vPageArr.length) {
            return;
        }
        vScrollAbort();
        int i2 = 0;
        while (true) {
            pDFCellArr = this.m_cells;
            if (i2 >= pDFCellArr.length) {
                return;
            }
            PDFCell pDFCell = pDFCellArr[i2];
            if (i == pDFCell.page_left || i == pDFCell.page_right) {
                break;
            } else {
                i2++;
            }
        }
        int i3 = pDFCellArr[i2].left;
        int iA = d.a(pDFCellArr[i2].right - i3, this.m_w, 2, i3);
        float currX = this.m_scroller.getCurrX();
        this.m_scroller.startScroll((int) currX, this.m_scroller.getCurrY(), (int) (iA - currX), 0);
    }

    public void vSetLayoutPara(boolean[] zArr, boolean[] zArr2, boolean z, boolean z2) {
        this.m_vert_dual = zArr;
        this.m_horz_dual = zArr2;
        this.m_rtol = z;
        this.m_page_align_top = z2;
        vLayout();
    }
}
