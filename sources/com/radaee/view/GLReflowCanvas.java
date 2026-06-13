package com.radaee.view;

import com.radaee.pdf.Document;
import com.radaee.pdf.Page;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes2.dex */
public class GLReflowCanvas {
    private GLReflowBlock[] m_blks;
    private int m_cell_h;
    private int m_gap;
    private int m_h;
    private Page m_page;
    private int m_w;

    public GLReflowCanvas(Document document, int i, float f, int i2, int i3, int i4) {
        Page pageGetPage = document.GetPage(i);
        this.m_page = pageGetPage;
        int iReflowStart = (int) pageGetPage.ReflowStart(i2, f, true);
        this.m_gap = i4;
        this.m_w = i2 + i4;
        int i5 = iReflowStart + i4;
        this.m_h = i5;
        this.m_cell_h = i3;
        int i6 = ((i5 + i3) - 1) / i3;
        if (i6 > 1 && i5 % i3 > (i3 >> 1)) {
            i6--;
        }
        this.m_blks = new GLReflowBlock[i6];
        int i7 = 0;
        int i8 = 0;
        while (i7 < i6 - 1) {
            this.m_blks[i7] = new GLReflowBlock(this.m_page, i8, this.m_w, this.m_cell_h, this.m_gap);
            i8 += this.m_cell_h;
            i7++;
        }
        this.m_blks[i7] = new GLReflowBlock(this.m_page, i8, this.m_w, this.m_h - i8, this.m_gap);
    }

    public int getHeight() {
        return this.m_h;
    }

    public int getWidth() {
        return this.m_w;
    }

    public void gl_close(GL10 gl10, GLThread gLThread) {
        int i = 0;
        while (true) {
            GLReflowBlock[] gLReflowBlockArr = this.m_blks;
            if (i >= gLReflowBlockArr.length) {
                this.m_blks = null;
                Page page = this.m_page;
                this.m_page = null;
                gLThread.reflow_destroy_page(page);
                return;
            }
            GLReflowBlock gLReflowBlock = gLReflowBlockArr[i];
            gLReflowBlock.gl_close(gl10);
            gLThread.reflow_end(gLReflowBlock);
            this.m_blks[i] = null;
            i++;
        }
    }

    public void gl_destroy() {
        int i = 0;
        while (true) {
            GLReflowBlock[] gLReflowBlockArr = this.m_blks;
            if (i >= gLReflowBlockArr.length) {
                break;
            }
            gLReflowBlockArr[i].destroy();
            this.m_blks[i] = null;
            i++;
        }
        this.m_blks = null;
        Page page = this.m_page;
        if (page != null) {
            page.Close();
            this.m_page = null;
        }
    }

    public void gl_draw(GL10 gl10, GLThread gLThread, int i, int i2, int i3) {
        if (this.m_blks == null) {
            return;
        }
        int i4 = 0;
        while (true) {
            GLReflowBlock[] gLReflowBlockArr = this.m_blks;
            if (i4 >= gLReflowBlockArr.length) {
                return;
            }
            GLReflowBlock gLReflowBlock = gLReflowBlockArr[i4];
            if (gLReflowBlock.gl_in_range(i2, i3)) {
                gLThread.reflow_start(gLReflowBlock);
                gLReflowBlock.gl_draw(gl10, i, i2, i3);
            } else {
                gLThread.reflow_end(gLReflowBlock);
            }
            i4++;
        }
    }
}
