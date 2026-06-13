package com.radaee.view;

import android.content.Context;
import android.widget.Scroller;
import com.radaee.pdf.Global;
import com.radaee.view.GLLayout;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes2.dex */
public class GLLayoutDual extends GLLayout {
    public static final int ALIGN_BOTTOM = 2;
    public static final int ALIGN_CENTER = 0;
    public static final int ALIGN_TOP = 1;
    public static final int SCALE_FIT = 3;
    public static final int SCALE_NONE = 0;
    public static final int SCALE_SAME_HEIGHT = 2;
    public static final int SCALE_SAME_WIDTH = 1;
    private int m_align_type;
    private a[] m_cells;
    private boolean[] m_horz_dual;
    private boolean m_rtol;
    private int m_scale_mode;
    private boolean[] m_vert_dual;
    private a m_zoom_cell;

    public class a {
        public int a;
        public int b;
        public float c;
        public int d;
        public int e;
    }

    public GLLayoutDual(Context context, int i, int i2, boolean z, boolean[] zArr, boolean[] zArr2) {
        super(context);
        this.m_horz_dual = zArr;
        this.m_vert_dual = zArr2;
        this.m_align_type = i;
        this.m_scale_mode = i2;
        this.m_rtol = z;
    }

    private void do_scroll(int i, int i2, int i3, int i4) {
        float f = (i3 * 512) / this.m_vw;
        float f2 = (i4 * 512) / this.m_vh;
        this.m_scroller.startScroll(i, i2, i3, i4, (int) Global.sqrtf((f2 * f2) + (f * f)));
    }

    private static final boolean dual_at(boolean[] zArr, int i) {
        if (zArr == null || i >= zArr.length) {
            return false;
        }
        return zArr[i];
    }

    private int get_cell(int i) {
        a[] aVarArr;
        GLPage[] gLPageArr = this.m_pages;
        if (gLPageArr == null || gLPageArr.length <= 0 || (aVarArr = this.m_cells) == null) {
            return -1;
        }
        int i2 = 0;
        int length = aVarArr.length - 1;
        while (i2 <= length) {
            int i3 = (i2 + length) >> 1;
            a aVar = this.m_cells[i3];
            if (i < aVar.a) {
                length = i3 - 1;
            } else {
                if (i <= aVar.b) {
                    return i3;
                }
                i2 = i3 + 1;
            }
        }
        if (length < 0) {
            return -1;
        }
        return this.m_cells.length;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void layout_ltor(float r19, boolean r20, boolean[] r21) {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.view.GLLayoutDual.layout_ltor(float, boolean, boolean[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void layout_rtol(float r20, boolean r21, boolean[] r22) {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.radaee.view.GLLayoutDual.layout_rtol(float, boolean, boolean[]):void");
    }

    @Override // com.radaee.view.GLLayout
    public boolean gl_fling(int i, int i2, float f, float f2, float f3, float f4) {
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
        int i5 = this.m_layw;
        int i6 = this.m_vw;
        if (i3 > i5 - i6) {
            i3 = i5 - i6;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        int i7 = this.m_layh;
        int i8 = this.m_vh;
        if (i4 > i7 - i8) {
            i4 = i7 - i8;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        int i9 = get_cell((i6 / 2) + iVGetX);
        int i10 = get_cell((this.m_vw / 2) + i3);
        if (i10 > i9) {
            i10 = i9 + 1;
        }
        if (i10 < i9) {
            i10 = i9 - 1;
        }
        this.m_scroller.computeScrollOffset();
        this.m_scroller.forceFinished(true);
        if (i9 < i10) {
            a[] aVarArr = this.m_cells;
            if (i10 == aVarArr.length) {
                do_scroll(iVGetX, iVGetY, (aVarArr[i10 - 1].b - this.m_vw) - iVGetX, i4 - iVGetY);
            } else {
                int i11 = aVarArr[i9].b;
                int i12 = this.m_vw;
                if (iVGetX < i11 - i12) {
                    do_scroll(iVGetX, iVGetY, (i11 - i12) - iVGetX, i4 - iVGetY);
                } else {
                    do_scroll(iVGetX, iVGetY, aVarArr[i10].a - iVGetX, i4 - iVGetY);
                }
            }
        } else if (i9 <= i10) {
            a[] aVarArr2 = this.m_cells;
            a aVar = aVarArr2[i10];
            int i13 = this.m_vw;
            int i14 = i3 + i13;
            int i15 = aVar.b;
            if (i14 <= i15) {
                int i16 = aVar.a;
                if (i3 >= i16) {
                    int i17 = iVGetX - ((int) (f6 * 0.3f));
                    int i18 = iVGetY - ((int) (f7 * 0.3f));
                    int i19 = this.m_layw;
                    if (i17 > i19 - i13) {
                        i17 = i19 - i13;
                    }
                    if (i17 < 0) {
                        i17 = 0;
                    }
                    int i20 = this.m_layh;
                    int i21 = this.m_vh;
                    if (i18 > i20 - i21) {
                        i18 = i20 - i21;
                    }
                    do_scroll(iVGetX, iVGetY, i17 - iVGetX, (i18 >= 0 ? i18 : 0) - iVGetY);
                } else if ((i13 / 2) + i3 < i16) {
                    int i22 = i10 - 1;
                    if (i22 == -1) {
                        do_scroll(iVGetX, iVGetY, (aVarArr2[i22 + 1].b - i13) - iVGetX, i4 - iVGetY);
                    } else {
                        do_scroll(iVGetX, iVGetY, aVarArr2[i22].a - iVGetX, i4 - iVGetY);
                    }
                } else {
                    do_scroll(iVGetX, iVGetY, aVarArr2[i10].a - iVGetX, i4 - iVGetY);
                }
            } else if ((i13 / 2) + i3 > i15) {
                int i23 = i10 + 1;
                if (i23 == aVarArr2.length) {
                    do_scroll(iVGetX, iVGetY, (aVarArr2[i23 - 1].b - i13) - iVGetX, i4 - iVGetY);
                } else {
                    do_scroll(iVGetX, iVGetY, aVarArr2[i23].a - iVGetX, i4 - iVGetY);
                }
            } else {
                do_scroll(iVGetX, iVGetY, (aVarArr2[i10].b - i13) - iVGetX, i4 - iVGetY);
            }
        } else if (i10 < 0) {
            do_scroll(iVGetX, iVGetY, -iVGetX, 0);
        } else {
            a[] aVarArr3 = this.m_cells;
            int i24 = aVarArr3[i9].a;
            if (iVGetX > i24) {
                do_scroll(iVGetX, iVGetY, i24 - iVGetX, i4 - iVGetY);
            } else {
                do_scroll(iVGetX, iVGetY, (aVarArr3[i10].b - this.m_vw) - iVGetX, i4 - iVGetY);
            }
        }
        return true;
    }

    @Override // com.radaee.view.GLLayout
    public void gl_layout(float f, boolean z) {
        if (this.m_vw > this.m_vh) {
            if (this.m_rtol) {
                layout_rtol(f, z, this.m_horz_dual);
                return;
            } else {
                layout_ltor(f, z, this.m_horz_dual);
                return;
            }
        }
        if (this.m_rtol) {
            layout_rtol(f, z, this.m_vert_dual);
        } else {
            layout_ltor(f, z, this.m_vert_dual);
        }
    }

    @Override // com.radaee.view.GLLayout
    public void gl_move_end() {
        int iVGetX = vGetX();
        int iVGetY = vGetY();
        int i = 0;
        while (true) {
            a[] aVarArr = this.m_cells;
            if (i >= aVarArr.length) {
                return;
            }
            a aVar = aVarArr[i];
            if (iVGetX < aVar.b) {
                this.m_scroller.abortAnimation();
                this.m_scroller.forceFinished(true);
                int i2 = aVar.b;
                int i3 = this.m_vw;
                if (iVGetX <= i2 - i3) {
                    return;
                }
                if (i2 - iVGetX > (i3 >> 1)) {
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
    }

    @Override // com.radaee.view.GLLayout
    public void gl_zoom_confirm(GL10 gl10) {
        int i;
        a aVar;
        this.m_zoom_cell = null;
        super.gl_zoom_confirm(gl10);
        this.m_scroller.computeScrollOffset();
        GLLayout.PDFPos pDFPosVGetPos = vGetPos(this.m_vw / 2, this.m_vh / 2);
        if (this.m_pages == null || this.m_doc == null || this.m_vw <= 0 || this.m_vh <= 0 || (i = pDFPosVGetPos.pageno) < 0 || i >= this.m_cells.length) {
            return;
        }
        gl_abort_scroll();
        int i2 = 0;
        while (true) {
            a[] aVarArr = this.m_cells;
            if (i2 >= aVarArr.length) {
                return;
            }
            aVar = aVarArr[i2];
            int i3 = pDFPosVGetPos.pageno;
            if (i3 == aVar.d || i3 == aVar.e) {
                break;
            } else {
                i2++;
            }
        }
        int i4 = aVar.a;
        int i5 = aVar.b - i4;
        int currX = this.m_scroller.getCurrX();
        int currY = this.m_scroller.getCurrY();
        int i6 = this.m_vw;
        if (i5 <= i6) {
            int i7 = ((i5 - i6) >> 1) + i4;
            if (currX < i4 || i6 + currX > aVar.b) {
                this.m_scroller.startScroll(currX, currY, i7 - currX, 0);
                return;
            }
            return;
        }
        int i8 = this.m_page_gap;
        int i9 = i4 - (i8 / 2);
        int i10 = (i8 / 2) + aVar.b;
        if (currX < i9) {
            this.m_scroller.startScroll(currX, currY, i9 - currX, 0);
        } else if (currX + i6 > i10) {
            this.m_scroller.startScroll(currX, currY, i10 - (i6 + currX), 0);
        }
    }

    @Override // com.radaee.view.GLLayout
    public void gl_zoom_set_pos(int i, int i2, GLLayout.PDFPos pDFPos) {
        int i3;
        if (pDFPos == null || this.m_cells == null || (i3 = pDFPos.pageno) < 0) {
            return;
        }
        GLPage gLPage = this.m_pages[i3];
        if (this.m_zoom_cell == null) {
            int length = get_cell(gLPage.GetVX(pDFPos.x));
            if (length < 0) {
                length = 0;
            }
            a[] aVarArr = this.m_cells;
            if (length >= aVarArr.length) {
                length = aVarArr.length - 1;
            }
            this.m_zoom_cell = aVarArr[length];
        }
        int iGetVX = gLPage.GetVX(pDFPos.x) - i;
        a aVar = this.m_zoom_cell;
        int i4 = aVar.a;
        if (iGetVX < i4) {
            iGetVX = i4;
        }
        int i5 = this.m_vw;
        int i6 = iGetVX + i5;
        int i7 = aVar.b;
        if (i6 > i7) {
            iGetVX = i7 - i5;
        }
        vSetX(iGetVX);
        vSetY(gLPage.GetVY(pDFPos.y) - i2);
        this.m_scroller.computeScrollOffset();
        if (this.m_scroller.isFinished()) {
            Scroller scroller = this.m_scroller;
            scroller.setFinalY(scroller.getCurrY());
        }
    }

    @Override // com.radaee.view.GLLayout
    public int vGetPage(int i, int i2) {
        int i3;
        int i4;
        if (this.m_vw <= 0 || this.m_vh <= 0) {
            return -1;
        }
        int iVGetX = vGetX() + i;
        int length = this.m_cells.length - 1;
        int i5 = this.m_page_gap >> 1;
        int i6 = 0;
        while (length >= i6) {
            int i7 = (i6 + length) >> 1;
            a aVar = this.m_cells[i7];
            if (iVGetX < aVar.a - i5) {
                length = i7 - 1;
            } else {
                if (iVGetX < aVar.b + i5) {
                    return (iVGetX < this.m_pages[aVar.d].GetRight() || (i4 = aVar.e) < 0) ? aVar.d : i4;
                }
                i6 = i7 + 1;
            }
        }
        a aVar2 = this.m_cells[length >= 0 ? length : 0];
        return (iVGetX < this.m_pages[aVar2.d].GetRight() || (i3 = aVar2.e) < 0) ? aVar2.d : i3;
    }

    @Override // com.radaee.view.GLLayout
    public void vGotoPage(int i) {
        if (this.m_pages == null || this.m_doc == null || this.m_vw <= 0 || this.m_vh <= 0 || i < 0 || i >= this.m_cells.length) {
            return;
        }
        gl_abort_scroll();
        GLPage gLPage = this.m_pages[i];
        int length = get_cell((gLPage.GetRight() + gLPage.GetLeft()) >> 1);
        if (length < 0) {
            length = 0;
        }
        a[] aVarArr = this.m_cells;
        if (length >= aVarArr.length) {
            length = aVarArr.length - 1;
        }
        a aVar = aVarArr[length];
        int i2 = aVar.a;
        this.m_scroller.setFinalX(i2 + (((aVar.b - i2) - this.m_vw) >> 1));
    }

    @Override // com.radaee.view.GLLayout
    public void vScrolltoPage(int i) {
        if (this.m_pages == null || this.m_doc == null || this.m_vw <= 0 || this.m_vh <= 0 || i < 0 || i >= this.m_cells.length) {
            return;
        }
        gl_abort_scroll();
        GLPage gLPage = this.m_pages[i];
        int length = get_cell((gLPage.GetRight() + gLPage.GetLeft()) >> 1);
        if (length < 0) {
            length = 0;
        }
        a[] aVarArr = this.m_cells;
        if (length >= aVarArr.length) {
            length = aVarArr.length - 1;
        }
        a aVar = aVarArr[length];
        int i2 = aVar.a;
        int i3 = i2 + (((aVar.b - i2) - this.m_vw) >> 1);
        int currX = this.m_scroller.getCurrX();
        this.m_scroller.startScroll(currX, this.m_scroller.getCurrY(), i3 - currX, 0);
    }
}
