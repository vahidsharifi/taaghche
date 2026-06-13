package com.radaee.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.radaee.pdf.BMP;
import com.radaee.pdf.DIB;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.pdf.Matrix;
import com.radaee.pdf.Page;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PDFVPage {
    private static Paint m_thumb_paint = null;
    private static int size_limit = 3145728;
    public PDFVCache m_cache;
    public Document m_doc;
    public int m_pageno;
    public float m_scale;
    public PDFVSel m_sel;
    public int m_x;
    public int m_y;
    public int m_w = 0;
    public int m_h = 0;
    public Bitmap m_bmp = null;

    public PDFVPage(Document document, int i) {
        this.m_pageno = i;
        this.m_doc = document;
        if (m_thumb_paint == null) {
            Paint paint = new Paint();
            m_thumb_paint = paint;
            paint.setStyle(Paint.Style.FILL);
            m_thumb_paint.setColor(-1);
        }
    }

    public PDFVCache CancelRender() {
        if (this.m_cache == null) {
            return null;
        }
        PDFVSel pDFVSel = this.m_sel;
        if (pDFVSel != null) {
            pDFVSel.Clear();
            this.m_sel = null;
        }
        PDFVCache pDFVCache = this.m_cache;
        this.m_cache = null;
        pDFVCache.UIRenderCancel();
        return pDFVCache;
    }

    public final void ClearSel() {
        PDFVSel pDFVSel = this.m_sel;
        if (pDFVSel != null) {
            pDFVSel.m_index1 = -1;
            pDFVSel.m_index2 = -1;
        }
    }

    public void CreateBmp(Bitmap.Config config) {
        int i;
        PDFVCache pDFVCache = this.m_cache;
        if (pDFVCache != null && pDFVCache.m_status == 1 && this.m_bmp == null) {
            int i2 = pDFVCache.m_dibw;
            if (i2 > 0 && (i = pDFVCache.m_dibh) > 0) {
                float fSqrtf = i2 * i > 1000000 ? Global.sqrtf(1000000.0f / (i2 * i)) : 1.0f;
                PDFVCache pDFVCache2 = this.m_cache;
                int i3 = (int) (pDFVCache2.m_dibw * fSqrtf);
                int i4 = (int) (pDFVCache2.m_dibh * fSqrtf);
                int i5 = i3 <= 0 ? 1 : i3;
                int i6 = i4 <= 0 ? 1 : i4;
                try {
                    this.m_bmp = Bitmap.createBitmap(i5, i6, config);
                    BMP bmp = new BMP();
                    bmp.Create(this.m_bmp);
                    this.m_cache.m_dib.DrawToBmp2(bmp, 0, 0, i5, i6);
                    bmp.Free(this.m_bmp);
                } catch (Exception unused) {
                }
            }
            this.m_cache.Clear();
            this.m_cache = null;
            PDFVSel pDFVSel = this.m_sel;
            if (pDFVSel != null) {
                pDFVSel.Clear();
                this.m_sel = null;
            }
        }
    }

    public final Matrix CreateInvertMatrix(float f, float f2) {
        float f3 = this.m_scale;
        return new Matrix(1.0f / f3, (-1.0f) / f3, (f - this.m_x) / f3, ((this.m_y + this.m_h) - f2) / f3);
    }

    public final Matrix CreateMatrix() {
        float f = this.m_scale;
        return new Matrix(f, -f, 0.0f, this.m_h);
    }

    public final void DeleteBmp() {
        Bitmap bitmap = this.m_bmp;
        if (bitmap != null) {
            bitmap.recycle();
            this.m_bmp = null;
        }
    }

    public void Draw(BMP bmp, int i, int i2) {
        PDFVCache pDFVCache = this.m_cache;
        if (pDFVCache == null || pDFVCache.m_dib == null) {
            bmp.DrawRect(-1, this.m_x - i, this.m_y - i2, this.m_w, this.m_h, 1);
        } else if (pDFVCache.UIIsSame(this.m_scale, this.m_w, this.m_h)) {
            pDFVCache.m_dib.DrawToBmp(bmp, this.m_x - i, this.m_y - i2);
        } else {
            pDFVCache.m_dib.DrawToBmp2(bmp, this.m_x - i, this.m_y - i2, this.m_w, this.m_h);
        }
        PDFVSel pDFVSel = this.m_sel;
        if (pDFVSel != null) {
            pDFVSel.DrawSel(bmp, this.m_scale, this.m_doc.GetPageHeight(this.m_pageno), this.m_x - i, this.m_y - i2);
        }
    }

    public void DrawDIB(DIB dib, int i, int i2) {
        DIB dib2;
        PDFVCache pDFVCache = this.m_cache;
        if (pDFVCache == null || (dib2 = pDFVCache.m_dib) == null) {
            dib.DrawRect(-1, this.m_x - i, this.m_y - i2, this.m_w, this.m_h, 1);
        } else {
            dib2.DrawToDIB(dib, this.m_x - i, this.m_y - i2);
        }
        PDFVSel pDFVSel = this.m_sel;
        if (pDFVSel != null) {
            pDFVSel.DrawSelToDIB(dib, this.m_scale, this.m_doc.GetPageHeight(this.m_pageno), this.m_x - i, this.m_y - i2);
        }
    }

    public final int GetHeight() {
        return this.m_h;
    }

    public final Page GetPage() {
        PDFVCache pDFVCache = this.m_cache;
        if (pDFVCache == null) {
            return null;
        }
        return pDFVCache.m_page;
    }

    public final int GetPageNo() {
        return this.m_pageno;
    }

    public final float GetScale() {
        return this.m_scale;
    }

    public final String GetSel() {
        PDFVSel pDFVSel = this.m_sel;
        if (pDFVSel == null) {
            return null;
        }
        return pDFVSel.GetSelString();
    }

    public final int[] GetSelRect1(int i, int i2) {
        PDFVSel pDFVSel = this.m_sel;
        if (pDFVSel == null) {
            return null;
        }
        return pDFVSel.GetRect1(this.m_scale, this.m_doc.GetPageHeight(this.m_pageno), this.m_x - i, this.m_y - i2);
    }

    public final int[] GetSelRect2(int i, int i2) {
        PDFVSel pDFVSel = this.m_sel;
        if (pDFVSel == null) {
            return null;
        }
        return pDFVSel.GetRect2(this.m_scale, this.m_doc.GetPageHeight(this.m_pageno), this.m_x - i, this.m_y - i2);
    }

    public final int GetVX(float f) {
        return this.m_x - ((int) f);
    }

    public final int GetVY(float f) {
        return this.m_y - ((int) f);
    }

    public final int GetWidth() {
        return this.m_w;
    }

    public final int GetX() {
        return this.m_x;
    }

    public final int GetY() {
        return this.m_y;
    }

    public final boolean IsFinished() {
        PDFVCache pDFVCache = this.m_cache;
        return pDFVCache == null || pDFVCache.m_status == 1;
    }

    public boolean NeedBmp() {
        if (this.m_bmp == null) {
            return false;
        }
        PDFVCache pDFVCache = this.m_cache;
        return (pDFVCache != null && pDFVCache.m_status == 1 && pDFVCache.UIIsSame(this.m_scale, this.m_w, this.m_h)) ? false : true;
    }

    public Bitmap Reflow(int i, float f, boolean z) {
        Page pageGetPage = this.m_doc.GetPage(this.m_pageno);
        int iReflowStart = (int) pageGetPage.ReflowStart(i, f, z);
        int i2 = i * iReflowStart;
        int i3 = size_limit;
        if (i2 > i3) {
            iReflowStart = i3 / i;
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

    public int RenderPrepare() {
        PDFVCache pDFVCache = this.m_cache;
        if (pDFVCache != null) {
            return pDFVCache.UIIsSame(this.m_scale, this.m_w, this.m_h) ? 1 : 2;
        }
        this.m_cache = new PDFVCache(this.m_doc, this.m_pageno, this.m_scale, this.m_w, this.m_h);
        return 0;
    }

    public boolean SetRect(int i, int i2, float f) {
        if (this.m_x == i && this.m_y == i2 && this.m_scale == f) {
            return false;
        }
        this.m_x = i;
        this.m_y = i2;
        this.m_scale = f;
        this.m_w = (int) (this.m_doc.GetPageWidth(this.m_pageno) * f);
        this.m_h = (int) (this.m_doc.GetPageHeight(this.m_pageno) * this.m_scale);
        return true;
    }

    public final void SetSel(float f, float f2, float f3, float f4, int i, int i2) {
        if (this.m_sel == null) {
            this.m_sel = new PDFVSel(this.m_doc.GetPage(this.m_pageno));
        }
        float f5 = i;
        float f6 = i2;
        this.m_sel.SetSel(ToPDFX(f, f5), ToPDFY(f2, f6), ToPDFX(f3, f5), ToPDFY(f4, f6));
    }

    public final boolean SetSelMarkup(int i) {
        PDFVSel pDFVSel = this.m_sel;
        if (pDFVSel != null) {
            return pDFVSel.SetSelMarkup(i);
        }
        return false;
    }

    public final float ToDIBX(float f) {
        return f * this.m_scale;
    }

    public final float ToDIBY(float f) {
        return (this.m_doc.GetPageHeight(this.m_pageno) - f) * this.m_scale;
    }

    public final float ToPDFSize(float f) {
        return f / this.m_scale;
    }

    public final float ToPDFX(float f, float f2) {
        return ((f2 + f) - this.m_x) / this.m_scale;
    }

    public final float ToPDFY(float f, float f2) {
        return (this.m_h - ((f2 + f) - this.m_y)) / this.m_scale;
    }

    public void Draw(Canvas canvas, int i, int i2) {
        Rect rect = new Rect();
        int i3 = this.m_x - i;
        rect.left = i3;
        int i4 = this.m_y - i2;
        rect.top = i4;
        rect.right = i3 + this.m_w;
        rect.bottom = i4 + this.m_h;
        Bitmap bitmap = this.m_bmp;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, rect, (Paint) null);
            return;
        }
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        canvas.drawRect(rect, paint);
        PDFVSel pDFVSel = this.m_sel;
        if (pDFVSel != null) {
            pDFVSel.DrawSel(canvas, this.m_scale, this.m_doc.GetPageHeight(this.m_pageno), this.m_x - i, this.m_y - i2);
        }
    }
}
