package com.radaee.view;

import android.graphics.Bitmap;
import com.radaee.pdf.Document;
import com.radaee.pdf.Matrix;
import com.radaee.pdf.Page;
import com.radaee.view.ILayoutView;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes2.dex */
public class GLPage implements ILayoutView.IVPage {
    private static int size_limit;
    private int m_bottom;
    private boolean m_curl;
    private Document m_doc;
    private int m_left;
    private int m_pageno;
    private int m_ph;
    private int m_pw;
    private int m_right;
    private float m_scale;
    private int m_top;
    private GLBlock[] m_blks = null;
    private GLBlock[] m_blks_zoom = null;
    private boolean m_dirty = false;

    public GLPage(Document document, int i) {
        this.m_doc = document;
        this.m_pageno = i;
    }

    @Override // com.radaee.view.ILayoutView.IVPage
    public final Matrix CreateInvertMatrix(float f, float f2) {
        if (this.m_curl) {
            float f3 = this.m_scale;
            Matrix matrix = new Matrix(f3, -f3, ((this.m_right + this.m_left) - this.m_pw) >> 1, ((this.m_bottom + this.m_top) + this.m_ph) >> 1);
            matrix.Invert();
            return matrix;
        }
        float f4 = this.m_scale;
        Matrix matrix2 = new Matrix(f4, -f4, this.m_left - f, this.m_bottom - f2);
        matrix2.Invert();
        return matrix2;
    }

    public final int GetBottom() {
        return this.m_bottom;
    }

    public final int GetHeight() {
        return this.m_bottom - this.m_top;
    }

    public final int GetLeft() {
        return this.m_left;
    }

    public final float GetPDFX(int i) {
        return (i - (((this.m_right + this.m_left) - this.m_pw) >> 1)) / this.m_scale;
    }

    public final float GetPDFY(int i) {
        return ((((this.m_bottom + this.m_top) + this.m_ph) >> 1) - i) / this.m_scale;
    }

    @Override // com.radaee.view.ILayoutView.IVPage
    public final int GetPageNo() {
        return this.m_pageno;
    }

    public final int GetRight() {
        return this.m_right;
    }

    public final float GetScale() {
        return this.m_scale;
    }

    public final int GetTop() {
        return this.m_top;
    }

    @Override // com.radaee.view.ILayoutView.IVPage
    public final int GetVX(float f) {
        return (((this.m_right + this.m_left) - this.m_pw) >> 1) + ((int) (f * this.m_scale));
    }

    @Override // com.radaee.view.ILayoutView.IVPage
    public final int GetVY(float f) {
        return (((this.m_bottom + this.m_top) + this.m_ph) >> 1) - ((int) (f * this.m_scale));
    }

    public final int GetWidth() {
        return this.m_right - this.m_left;
    }

    public GLReflowCanvas Reflow(int i, float f, int i2) {
        return new GLReflowCanvas(this.m_doc, this.m_pageno, f, i, GLBlock.m_cell_size, i2);
    }

    @Override // com.radaee.view.ILayoutView.IVPage
    public final float ToDIBX(float f) {
        return f * this.m_scale;
    }

    @Override // com.radaee.view.ILayoutView.IVPage
    public final float ToDIBY(float f) {
        return this.m_ph - (f * this.m_scale);
    }

    @Override // com.radaee.view.ILayoutView.IVPage
    public final float ToPDFSize(float f) {
        return f / this.m_scale;
    }

    @Override // com.radaee.view.ILayoutView.IVPage
    public final float ToPDFX(float f, float f2) {
        return this.m_curl ? GetPDFY((int) f) : ((f + f2) - this.m_left) / this.m_scale;
    }

    @Override // com.radaee.view.ILayoutView.IVPage
    public final float ToPDFY(float f, float f2) {
        return this.m_curl ? GetPDFY((int) f) : ((this.m_bottom - f) - f2) / this.m_scale;
    }

    public final void gl_alloc() {
        int i = this.m_right - this.m_left;
        int i2 = this.m_bottom - this.m_top;
        int i3 = GLBlock.m_cell_size;
        int i4 = i3 << 1;
        if (this.m_curl || i3 <= 0 || (i < i4 && i2 < i4)) {
            this.m_blks = new GLBlock[]{new GLBlock(this.m_doc, this.m_pageno, this.m_scale, 0, 0, this.m_right - this.m_left, this.m_bottom - this.m_top, i2)};
            return;
        }
        int i5 = ((i + i3) - 1) / i3;
        int i6 = ((i2 + i3) - 1) / i3;
        this.m_blks = new GLBlock[i5 * i6];
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6) {
            int i9 = i7 < i6 + (-1) ? GLBlock.m_cell_size : i2 - i8;
            int i10 = 0;
            int i11 = 0;
            while (i10 < i5) {
                int i12 = i10 < i5 + (-1) ? GLBlock.m_cell_size : i - i11;
                this.m_blks[(i7 * i5) + i10] = new GLBlock(this.m_doc, this.m_pageno, this.m_scale, i11, i8, i12, i9, i2);
                i11 += i12;
                i10++;
            }
            i8 += i9;
            i7++;
        }
    }

    public final void gl_draw(GL10 gl10, GLThread gLThread, int i, int i2, int i3, int i4, int i5) {
        if (this.m_dirty) {
            this.m_dirty = false;
            gl_zoom_start(gl10, gLThread);
            gl_alloc();
        }
        int i6 = this.m_left - i2;
        int i7 = this.m_top - i3;
        int i8 = this.m_right - i2;
        int i9 = this.m_bottom - i3;
        if (i6 < 0) {
            i6 = 0;
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i8 > i4) {
            i8 = i4;
        }
        if (i9 > i5) {
            i9 = i5;
        }
        if (i8 > i6 && i9 > i7) {
            int i10 = i6 << 16;
            int i11 = i7 << 16;
            int i12 = i8 << 16;
            int i13 = i9 << 16;
            GLBlock.drawQuadColor(gl10, i, i10, i11, i12, i11, i10, i13, i12, i13, 1.0f, 1.0f, 1.0f);
        }
        int i14 = this.m_left - i2;
        int i15 = this.m_top - i3;
        GLBlock[] gLBlockArr = this.m_blks_zoom;
        boolean z = true;
        if (gLBlockArr != null) {
            GLBlock gLBlock = gLBlockArr[gLBlockArr.length - 1];
            int iGetRight = gLBlock.GetRight();
            int iGetBottom = gLBlock.GetBottom();
            int i16 = this.m_right - this.m_left;
            int i17 = this.m_bottom - this.m_top;
            int i18 = 0;
            while (true) {
                GLBlock[] gLBlockArr2 = this.m_blks_zoom;
                if (i18 >= gLBlockArr2.length) {
                    break;
                }
                GLBlock gLBlock2 = gLBlockArr2[i18];
                int iGetX = ((gLBlock2.GetX() * i16) / iGetRight) + i14;
                int iGetY = ((gLBlock2.GetY() * i17) / iGetBottom) + i15;
                int iGetRight2 = ((gLBlock2.GetRight() * i16) / iGetRight) + i14;
                int iGetBottom2 = ((gLBlock2.GetBottom() * i17) / iGetBottom) + i15;
                if (iGetRight2 > 0 && iGetX < i4 && iGetBottom2 > 0 && iGetY < i5 && gLBlock2.gl_make_text()) {
                    gLBlock2.gl_draw(gl10, -1, iGetX, iGetY, iGetRight2, iGetBottom2);
                }
                i18++;
            }
        }
        if (this.m_blks == null) {
            return;
        }
        int i19 = GLBlock.m_cell_size;
        int i20 = (-i14) - i19;
        int i21 = (-i15) - i19;
        int i22 = (i4 - i14) + i19;
        int i23 = (i5 - i15) + i19;
        int i24 = 0;
        while (true) {
            GLBlock[] gLBlockArr3 = this.m_blks;
            if (i24 >= gLBlockArr3.length) {
                break;
            }
            GLBlock gLBlock3 = gLBlockArr3[i24];
            if (!gLBlock3.isCross(i20, i21, i22, i23)) {
                gLThread.render_end(gl10, gLBlock3);
            } else if (gLBlock3.gl_make_text()) {
                gLBlock3.gl_draw(gl10, i, gLBlock3.GetX() + i14, gLBlock3.GetY() + i15, gLBlock3.GetRight() + i14, gLBlock3.GetBottom() + i15);
            } else {
                gLThread.render_start(gLBlock3);
                if (this.m_blks_zoom == null) {
                    gLBlock3.gl_draw(gl10, i, gLBlock3.GetX() + i14, gLBlock3.GetY() + i15, gLBlock3.GetRight() + i14, gLBlock3.GetBottom() + i15);
                }
                z = false;
            }
            i24++;
        }
        if (z) {
            gl_end_zoom(gl10, gLThread);
        }
    }

    public final void gl_draw_curl(GL10 gl10, GLThread gLThread, int i, int i2, int i3, int i4, int i5) {
        if (!this.m_blks[0].gl_make_text()) {
            gLThread.render_start(this.m_blks[0]);
        }
        this.m_blks[0].gl_draw_curl(gl10, i, i3, i4, i5, i2);
    }

    public final void gl_end(GL10 gl10, GLThread gLThread) {
        if (this.m_blks == null) {
            return;
        }
        int i = 0;
        while (true) {
            GLBlock[] gLBlockArr = this.m_blks;
            if (i >= gLBlockArr.length) {
                return;
            }
            GLBlock gLBlock = gLBlockArr[i];
            if (gLThread.render_end(gl10, gLBlock)) {
                this.m_blks[i] = new GLBlock(gLBlock, this.m_doc);
            }
            i++;
        }
    }

    public final void gl_end_zoom(GL10 gl10, GLThread gLThread) {
        if (this.m_blks_zoom == null) {
            return;
        }
        int i = 0;
        while (true) {
            GLBlock[] gLBlockArr = this.m_blks_zoom;
            if (i >= gLBlockArr.length) {
                this.m_blks_zoom = null;
                return;
            } else {
                gLThread.render_end(gl10, gLBlockArr[i]);
                i++;
            }
        }
    }

    public final void gl_layout(int i, int i2, float f) {
        this.m_left = i;
        this.m_top = i2;
        this.m_pw = (int) (this.m_doc.GetPageWidth(this.m_pageno) * f);
        int iGetPageHeight = (int) (this.m_doc.GetPageHeight(this.m_pageno) * f);
        this.m_ph = iGetPageHeight;
        this.m_right = this.m_left + this.m_pw;
        this.m_bottom = this.m_top + iGetPageHeight;
        this.m_scale = f;
        this.m_curl = false;
    }

    public final void gl_render(GL10 gl10, GLThread gLThread) {
        gLThread.render_start(this.m_blks[0]);
    }

    public void gl_set_dirty() {
        this.m_dirty = true;
    }

    public final void gl_zoom_start(GL10 gl10, GLThread gLThread) {
        if (this.m_blks_zoom == null) {
            this.m_blks_zoom = this.m_blks;
            this.m_blks = null;
        } else {
            if (this.m_blks == null) {
                return;
            }
            int i = 0;
            while (true) {
                GLBlock[] gLBlockArr = this.m_blks;
                if (i >= gLBlockArr.length) {
                    this.m_blks = null;
                    return;
                } else {
                    gLThread.render_end(gl10, gLBlockArr[i]);
                    i++;
                }
            }
        }
    }

    public Bitmap Reflow(int i, float f, boolean z) {
        if (size_limit <= 0) {
            int i2 = GLBlock.m_cell_size;
            size_limit = i2 * i2 * 4;
        }
        Page pageGetPage = this.m_doc.GetPage(this.m_pageno);
        int iReflowStart = (int) pageGetPage.ReflowStart(i, f, z);
        int i3 = i * iReflowStart;
        int i4 = size_limit;
        if (i3 > i4) {
            iReflowStart = i4 / i;
        }
        if (i * iReflowStart <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, iReflowStart, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(-1);
        pageGetPage.ReflowToBmp(bitmapCreateBitmap, 0.0f, 0.0f);
        pageGetPage.Close();
        return bitmapCreateBitmap;
    }

    public final void gl_layout(int i, int i2) {
        this.m_left = 0;
        this.m_top = 0;
        this.m_right = 0 + i;
        this.m_bottom = 0 + i2;
        float fGetPageWidth = this.m_doc.GetPageWidth(this.m_pageno);
        float fGetPageHeight = this.m_doc.GetPageHeight(this.m_pageno);
        float f = i / fGetPageWidth;
        float f2 = i2 / fGetPageHeight;
        this.m_scale = f2;
        if (f2 > f) {
            this.m_scale = f;
        }
        this.m_curl = true;
        float f3 = this.m_scale;
        this.m_pw = (int) (fGetPageWidth * f3);
        this.m_ph = (int) (fGetPageHeight * f3);
    }
}
