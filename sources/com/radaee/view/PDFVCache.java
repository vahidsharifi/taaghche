package com.radaee.view;

import com.radaee.pdf.DIB;
import com.radaee.pdf.Document;
import com.radaee.pdf.Matrix;
import com.radaee.pdf.Page;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PDFVCache {
    public int m_dibh;
    public int m_dibw;
    public Document m_doc;
    public int m_pageno;
    public float m_scale;
    public Page m_page = null;
    public DIB m_dib = null;
    public int m_status = 0;

    public PDFVCache(Document document, int i, float f, int i2, int i3) {
        this.m_doc = document;
        this.m_pageno = i;
        this.m_scale = f;
        this.m_dibw = i2;
        this.m_dibh = i3;
    }

    public void Clear() {
        DIB dib = this.m_dib;
        if (dib != null) {
            dib.Free();
        }
        Page page = this.m_page;
        if (page != null) {
            page.Close();
        }
        this.m_page = null;
        this.m_dib = null;
        this.m_status = 0;
    }

    public void Render() {
        if (this.m_status == 2) {
            return;
        }
        if (this.m_page == null) {
            this.m_page = this.m_doc.GetPage(this.m_pageno);
        }
        DIB dib = this.m_dib;
        if (dib == null) {
            DIB dib2 = new DIB();
            dib2.CreateOrResize(this.m_dibw, this.m_dibh);
            this.m_page.RenderPrepare(dib2);
            this.m_dib = dib2;
        } else {
            this.m_page.RenderPrepare(dib);
        }
        if (this.m_status == 2) {
            return;
        }
        float f = this.m_scale;
        Matrix matrix = new Matrix(f, -f, 0.0f, this.m_dibh);
        this.m_page.Render(this.m_dib, matrix);
        matrix.Destroy();
        if (this.m_status != 2) {
            this.m_status = 1;
        }
    }

    public void RenderThumb() {
        if (this.m_status == 2) {
            return;
        }
        if (this.m_page == null) {
            this.m_page = this.m_doc.GetPage(this.m_pageno);
        }
        DIB dib = this.m_dib;
        if (dib == null) {
            DIB dib2 = new DIB();
            dib2.CreateOrResize(this.m_dibw, this.m_dibh);
            this.m_page.RenderPrepare(dib2);
            this.m_dib = dib2;
        } else {
            this.m_page.RenderPrepare(dib);
        }
        if (this.m_status == 2) {
            return;
        }
        if (!this.m_page.RenderThumbToDIB(this.m_dib)) {
            float f = this.m_scale;
            Matrix matrix = new Matrix(f, -f, 0.0f, this.m_dibh);
            this.m_page.Render(this.m_dib, matrix);
            matrix.Destroy();
        }
        if (this.m_status != 2) {
            this.m_status = 1;
        }
    }

    public final boolean UIIsSame(float f, int i, int i2) {
        return this.m_scale == f && this.m_dibw == i && this.m_dibh == i2;
    }

    public final void UIRenderCancel() {
        if (this.m_status == 0) {
            this.m_status = 2;
            Page page = this.m_page;
            if (page != null) {
                page.RenderCancel();
            }
        }
    }

    public void finalize() throws Throwable {
        Clear();
        super.finalize();
    }
}
