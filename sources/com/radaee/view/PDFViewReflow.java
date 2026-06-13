package com.radaee.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import androidx.core.view.ViewCompat;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.view.PDFView;

/* JADX INFO: loaded from: classes2.dex */
public class PDFViewReflow extends PDFView {
    private static int BUTTON_SIZE = 60;
    public boolean m_dark;
    private int m_pageno;
    private Paint m_paint;

    public PDFViewReflow(Context context) {
        super(context);
        this.m_pageno = 0;
        Paint paint = new Paint();
        this.m_paint = paint;
        this.m_dark = false;
        paint.setARGB(96, 128, 128, 128);
    }

    @Override // com.radaee.view.PDFView
    public void vClose() {
        super.vClose();
        this.m_pageno = 0;
    }

    @Override // com.radaee.view.PDFView
    public void vDraw(Canvas canvas) {
        if (this.m_dark) {
            canvas.drawColor(this.m_back ^ ViewCompat.MEASURED_SIZE_MASK);
        } else {
            canvas.drawColor(this.m_back);
        }
        Bitmap bitmap = this.m_bmp;
        if (bitmap != null) {
            boolean z = this.m_dark;
            boolean z2 = Global.dark_mode;
            if (z != z2) {
                this.m_dark = z2;
                this.m_draw_bmp.Create(bitmap);
                this.m_draw_bmp.Invert();
                this.m_draw_bmp.Free(this.m_bmp);
            }
            canvas.drawBitmap(this.m_bmp, (this.m_page_gap / 2) - this.m_scroller.getCurrX(), (this.m_page_gap / 2) - this.m_scroller.getCurrY(), (Paint) null);
        }
        Path path = new Path();
        path.moveTo(4.0f, this.m_h / 2);
        int i = BUTTON_SIZE;
        path.lineTo(i + 4, (this.m_h / 2) - i);
        int i2 = BUTTON_SIZE;
        path.lineTo(i2 + 4, (this.m_h / 2) + i2);
        path.close();
        canvas.drawPath(path, this.m_paint);
        path.reset();
        path.moveTo(this.m_w - 4, this.m_h / 2);
        int i3 = this.m_w;
        int i4 = BUTTON_SIZE;
        path.lineTo((i3 - i4) - 4, (this.m_h / 2) - i4);
        int i5 = this.m_w;
        int i6 = BUTTON_SIZE;
        path.lineTo((i5 - i6) - 4, (this.m_h / 2) + i6);
        path.close();
        canvas.drawPath(path, this.m_paint);
    }

    @Override // com.radaee.view.PDFView
    public void vFindGoto() {
        if (this.m_pages == null) {
            return;
        }
        vGotoPage(this.m_finder.find_get_page());
    }

    @Override // com.radaee.view.PDFView
    public int vGetPage(int i, int i2) {
        return this.m_pageno;
    }

    @Override // com.radaee.view.PDFView
    public PDFView.PDFPos vGetPos(int i, int i2) {
        if (this.m_doc == null || this.m_w <= 0 || this.m_h <= 0) {
            return null;
        }
        PDFView.PDFPos pDFPos = new PDFView.PDFPos();
        int i3 = this.m_pageno;
        pDFPos.pageno = i3;
        pDFPos.x = 0.0f;
        pDFPos.y = this.m_doc.GetPageHeight(i3);
        return pDFPos;
    }

    @Override // com.radaee.view.PDFView
    public void vGotoPage(int i) {
        Document document = this.m_doc;
        if (document == null || i < 0 || i >= document.GetPageCount() || this.m_pageno == i) {
            return;
        }
        this.m_pageno = i;
        vLayout();
        PDFView.PDFViewListener pDFViewListener = this.m_listener;
        if (pDFViewListener != null) {
            pDFViewListener.OnPDFInvalidate(false);
            this.m_listener.OnPDFPageChanged(this.m_pageno);
        }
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
            float f = this.m_scale;
            float f2 = this.m_scale_min;
            if (f < f2) {
                this.m_scale = f2;
            }
            float f3 = this.m_scale;
            float f4 = this.m_scale_max;
            if (f3 > f4) {
                this.m_scale = f4;
            }
            if (this.m_pages == null) {
                int iGetPageCount = document.GetPageCount();
                this.m_pages = new PDFVPage[iGetPageCount];
                for (int i3 = 0; i3 < iGetPageCount; i3++) {
                    this.m_pages[i3] = new PDFVPage(this.m_doc, i3);
                }
            }
            Bitmap bitmap = this.m_bmp;
            if (bitmap != null) {
                bitmap.recycle();
            }
            Bitmap bitmapReflow = this.m_pages[this.m_pageno].Reflow(this.m_w - this.m_page_gap, this.m_scale, true);
            this.m_bmp = bitmapReflow;
            if (bitmapReflow != null) {
                this.m_docw = bitmapReflow.getWidth();
                this.m_doch = this.m_bmp.getHeight();
                if (this.m_dark) {
                    this.m_draw_bmp.Create(this.m_bmp);
                    this.m_draw_bmp.Invert();
                    this.m_draw_bmp.Free(this.m_bmp);
                }
            } else {
                this.m_docw = 0;
                this.m_doch = 0;
            }
            this.m_scroller.forceFinished(true);
            this.m_scroller.setFinalX(0);
            this.m_scroller.setFinalY(0);
            this.m_scroller.computeScrollOffset();
        }
    }

    @Override // com.radaee.view.PDFView
    public boolean vOnFling(float f, float f2, float f3, float f4) {
        float f5 = f < 0.0f ? -f : f;
        if (f2 < 0.0f) {
            f2 = -f2;
        }
        if (f5 < f2) {
            return false;
        }
        if (f < 0.0f) {
            vGotoPage(this.m_pageno + 1);
        } else {
            vGotoPage(this.m_pageno - 1);
        }
        return true;
    }

    @Override // com.radaee.view.PDFView
    public void vOpen(Document document, int i, int i2, PDFView.PDFViewListener pDFViewListener) {
        super.vOpen(document, i, i2, pDFViewListener);
        this.m_pageno = 0;
        this.m_scale = 2.0f;
        this.m_scale_min = 2.0f;
        this.m_scale_max = 4.0f;
    }

    @Override // com.radaee.view.PDFView
    public void vSetPos(PDFView.PDFPos pDFPos, int i, int i2) {
        if (pDFPos == null) {
            return;
        }
        vGotoPage(pDFPos.pageno);
    }

    @Override // com.radaee.view.PDFView
    public void vSingleTap(float f, float f2) {
        if (f > 4.0f) {
            int i = BUTTON_SIZE;
            if (f < i + 4) {
                int i2 = this.m_h;
                if (f2 > (i2 / 2) - i && f2 < (i2 / 2) + i) {
                    this.m_status = 0;
                    vGotoPage(this.m_pageno - 1);
                }
            }
        }
        int i3 = this.m_w;
        if (f < i3 - 4) {
            int i4 = BUTTON_SIZE;
            if (f > (i3 - i4) - 4) {
                int i5 = this.m_h;
                if (f2 <= (i5 / 2) - i4 || f2 >= (i5 / 2) + i4) {
                    return;
                }
                this.m_status = 0;
                vGotoPage(this.m_pageno + 1);
            }
        }
    }
}
