package com.radaee.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.radaee.pdf.BMP;
import com.radaee.pdf.DIB;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.pdf.Page;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PDFVFinder {
    private Paint m_paint;
    private String m_str = null;
    private boolean m_case = false;
    private boolean m_whole = false;
    private int m_page_no = -1;
    private int m_page_find_index = -1;
    private int m_page_find_cnt = 0;
    private Page m_page = null;
    private Document m_doc = null;
    private Page.Finder m_finder = null;
    private int m_dir = 0;
    private boolean is_cancel = true;
    private boolean is_notified = false;
    private boolean is_waitting = false;

    public PDFVFinder() {
        Paint paint = new Paint();
        this.m_paint = paint;
        int i = Global.findPrimaryColor;
        paint.setARGB((i >> 24) & 255, (i >> 16) & 255, (i >> 8) & 255, i & 255);
        this.m_paint.setStyle(Paint.Style.FILL);
    }

    private synchronized void eve_notify() {
        if (this.is_waitting) {
            notify();
        } else {
            this.is_notified = true;
        }
    }

    private synchronized void eve_reset() {
        this.is_notified = false;
        this.is_waitting = false;
    }

    private synchronized void eve_wait() {
        try {
            if (this.is_notified) {
                this.is_notified = false;
            } else {
                this.is_waitting = true;
                wait();
                this.is_waitting = false;
            }
        } catch (Exception unused) {
        }
    }

    public int find() {
        int i;
        int i2;
        int iGetPageCount = this.m_doc.GetPageCount();
        int i3 = 1;
        if (this.m_dir < 0) {
            while (true) {
                Page page = this.m_page;
                if ((page != null && this.m_page_find_index >= 0) || (i2 = this.m_page_no) < 0 || this.is_cancel) {
                    break;
                }
                if (page == null) {
                    if (i2 >= iGetPageCount) {
                        this.m_page_no = iGetPageCount - 1;
                    }
                    Page pageGetPage = this.m_doc.GetPage(this.m_page_no);
                    this.m_page = pageGetPage;
                    pageGetPage.ObjsStart();
                    Page.Finder finderFindOpen = this.m_page.FindOpen(this.m_str, this.m_case, this.m_whole);
                    this.m_finder = finderFindOpen;
                    if (finderFindOpen == null) {
                        this.m_page_find_cnt = 0;
                    } else {
                        this.m_page_find_cnt = finderFindOpen.GetCount();
                    }
                    this.m_page_find_index = this.m_page_find_cnt - 1;
                }
                if (this.m_page_find_index < 0) {
                    Page.Finder finder = this.m_finder;
                    if (finder != null) {
                        finder.Close();
                        this.m_finder = null;
                    }
                    this.m_page.Close();
                    this.m_page = null;
                    this.m_page_find_cnt = 0;
                    this.m_page_no--;
                }
            }
            if (this.is_cancel || this.m_page_no < 0) {
                Page.Finder finder2 = this.m_finder;
                if (finder2 != null) {
                    finder2.Close();
                    this.m_finder = null;
                }
                Page page2 = this.m_page;
                if (page2 != null) {
                    page2.Close();
                    this.m_page = null;
                }
                i3 = 0;
            }
        } else {
            while (true) {
                Page page3 = this.m_page;
                if ((page3 != null && this.m_page_find_index < this.m_page_find_cnt) || (i = this.m_page_no) >= iGetPageCount || this.is_cancel) {
                    break;
                }
                if (page3 == null) {
                    if (i < 0) {
                        this.m_page_no = 0;
                    }
                    Page pageGetPage2 = this.m_doc.GetPage(this.m_page_no);
                    this.m_page = pageGetPage2;
                    pageGetPage2.ObjsStart();
                    Page.Finder finderFindOpen2 = this.m_page.FindOpen(this.m_str, this.m_case, this.m_whole);
                    this.m_finder = finderFindOpen2;
                    if (finderFindOpen2 == null) {
                        this.m_page_find_cnt = 0;
                    } else {
                        this.m_page_find_cnt = finderFindOpen2.GetCount();
                    }
                    this.m_page_find_index = 0;
                }
                if (this.m_page_find_index >= this.m_page_find_cnt) {
                    Page.Finder finder3 = this.m_finder;
                    if (finder3 != null) {
                        finder3.Close();
                        this.m_finder = null;
                    }
                    this.m_page.Close();
                    this.m_page = null;
                    this.m_page_find_cnt = 0;
                    this.m_page_no++;
                }
            }
            if (this.is_cancel || this.m_page_no >= iGetPageCount) {
                Page.Finder finder4 = this.m_finder;
                if (finder4 != null) {
                    finder4.Close();
                    this.m_finder = null;
                }
                Page page4 = this.m_page;
                if (page4 != null) {
                    page4.Close();
                    this.m_page = null;
                }
                i3 = 0;
            }
        }
        eve_notify();
        return i3;
    }

    public void find_draw(BMP bmp, PDFVPage pDFVPage, int i, int i2) {
        Page.Finder finder;
        int i3;
        if (!this.is_cancel) {
            eve_wait();
            this.is_cancel = true;
        }
        if (this.m_str != null && (finder = this.m_finder) != null && (i3 = this.m_page_find_index) >= 0 && i3 < this.m_page_find_cnt) {
            int iGetFirstChar = finder.GetFirstChar(i3);
            int length = this.m_str.length() + iGetFirstChar;
            float[] fArr = new float[4];
            float[] fArr2 = new float[4];
            this.m_page.ObjsGetCharRect(iGetFirstChar, fArr);
            char c = 0;
            float[] fArr3 = {fArr[0], fArr[1], fArr[2], fArr[3]};
            for (int i4 = iGetFirstChar + 1; i4 < length; i4++) {
                this.m_page.ObjsGetCharRect(i4, fArr);
                float f = (fArr[3] - fArr[1]) / 2.0f;
                if (fArr3[1] != fArr[1] || fArr3[3] != fArr[3] || fArr3[2] + f <= fArr[c] || fArr3[c] - f >= fArr[2]) {
                    float f2 = i;
                    fArr2[c] = (pDFVPage.ToDIBX(fArr3[c]) + pDFVPage.GetX()) - f2;
                    float f3 = i2;
                    fArr2[1] = (pDFVPage.ToDIBY(fArr3[3]) + pDFVPage.GetY()) - f3;
                    fArr2[2] = (pDFVPage.ToDIBX(fArr3[2]) + pDFVPage.GetX()) - f2;
                    fArr2[3] = (pDFVPage.ToDIBY(fArr3[1]) + pDFVPage.GetY()) - f3;
                    bmp.DrawRect(1073742079, (int) fArr2[0], (int) fArr2[1], (int) (fArr2[2] - fArr2[0]), (int) (fArr2[3] - fArr2[1]), 0);
                    c = 0;
                    fArr3[0] = fArr[0];
                    fArr3[1] = fArr[1];
                    fArr3[2] = fArr[2];
                    fArr3[3] = fArr[3];
                } else {
                    if (fArr3[c] > fArr[c]) {
                        fArr3[c] = fArr[c];
                    }
                    if (fArr3[2] < fArr[2]) {
                        fArr3[2] = fArr[2];
                    }
                }
            }
            float f4 = i;
            fArr2[c] = (pDFVPage.ToDIBX(fArr3[c]) + pDFVPage.GetX()) - f4;
            float f5 = i2;
            fArr2[1] = (pDFVPage.ToDIBY(fArr3[3]) + pDFVPage.GetY()) - f5;
            fArr2[2] = (pDFVPage.ToDIBX(fArr3[2]) + pDFVPage.GetX()) - f4;
            fArr2[3] = (pDFVPage.ToDIBY(fArr3[1]) + pDFVPage.GetY()) - f5;
            bmp.DrawRect(1073742079, (int) fArr2[0], (int) fArr2[1], (int) (fArr2[2] - fArr2[0]), (int) (fArr2[3] - fArr2[1]), 0);
        }
    }

    public void find_draw_to_dib(DIB dib, PDFVPage pDFVPage, int i, int i2) {
        Page.Finder finder;
        int i3;
        if (!this.is_cancel) {
            eve_wait();
            this.is_cancel = true;
        }
        if (this.m_str != null && (finder = this.m_finder) != null && (i3 = this.m_page_find_index) >= 0 && i3 < this.m_page_find_cnt) {
            int iGetFirstChar = finder.GetFirstChar(i3);
            int length = this.m_str.length() + iGetFirstChar;
            float[] fArr = new float[4];
            float[] fArr2 = new float[4];
            this.m_page.ObjsGetCharRect(iGetFirstChar, fArr);
            char c = 0;
            float[] fArr3 = {fArr[0], fArr[1], fArr[2], fArr[3]};
            for (int i4 = iGetFirstChar + 1; i4 < length; i4++) {
                this.m_page.ObjsGetCharRect(i4, fArr);
                float f = (fArr[3] - fArr[1]) / 2.0f;
                if (fArr3[1] != fArr[1] || fArr3[3] != fArr[3] || fArr3[2] + f <= fArr[c] || fArr3[c] - f >= fArr[2]) {
                    float f2 = i;
                    fArr2[c] = (pDFVPage.ToDIBX(fArr3[c]) + pDFVPage.GetX()) - f2;
                    float f3 = i2;
                    fArr2[1] = (pDFVPage.ToDIBY(fArr3[3]) + pDFVPage.GetY()) - f3;
                    fArr2[2] = (pDFVPage.ToDIBX(fArr3[2]) + pDFVPage.GetX()) - f2;
                    fArr2[3] = (pDFVPage.ToDIBY(fArr3[1]) + pDFVPage.GetY()) - f3;
                    dib.DrawRect(1073742079, (int) fArr2[0], (int) fArr2[1], (int) (fArr2[2] - fArr2[0]), (int) (fArr2[3] - fArr2[1]), 0);
                    c = 0;
                    fArr3[0] = fArr[0];
                    fArr3[1] = fArr[1];
                    fArr3[2] = fArr[2];
                    fArr3[3] = fArr[3];
                } else {
                    if (fArr3[c] > fArr[c]) {
                        fArr3[c] = fArr[c];
                    }
                    if (fArr3[2] < fArr[2]) {
                        fArr3[2] = fArr[2];
                    }
                }
            }
            float f4 = i;
            fArr2[c] = (pDFVPage.ToDIBX(fArr3[c]) + pDFVPage.GetX()) - f4;
            float f5 = i2;
            fArr2[1] = (pDFVPage.ToDIBY(fArr3[3]) + pDFVPage.GetY()) - f5;
            fArr2[2] = (pDFVPage.ToDIBX(fArr3[2]) + pDFVPage.GetX()) - f4;
            fArr2[3] = (pDFVPage.ToDIBY(fArr3[1]) + pDFVPage.GetY()) - f5;
            dib.DrawRect(1073742079, (int) fArr2[0], (int) fArr2[1], (int) (fArr2[2] - fArr2[0]), (int) (fArr2[3] - fArr2[1]), 0);
        }
    }

    public void find_end() {
        if (!this.is_cancel) {
            this.is_cancel = true;
            eve_wait();
        }
        this.m_str = null;
        if (this.m_page != null) {
            Page.Finder finder = this.m_finder;
            if (finder != null) {
                finder.Close();
                this.m_finder = null;
            }
            this.m_page.Close();
            this.m_page = null;
        }
    }

    public int find_get_page() {
        return this.m_page_no;
    }

    public float[] find_get_pos() {
        int iGetFirstChar;
        Page.Finder finder = this.m_finder;
        if (finder == null || (iGetFirstChar = finder.GetFirstChar(this.m_page_find_index)) < 0) {
            return null;
        }
        float[] fArr = new float[4];
        this.m_page.ObjsGetCharRect(iGetFirstChar, fArr);
        return fArr;
    }

    public int find_prepare(int i) {
        if (this.m_str == null) {
            return 0;
        }
        if (!this.is_cancel) {
            eve_wait();
        }
        this.m_dir = i;
        eve_reset();
        if (this.m_page == null) {
            this.is_cancel = false;
            return -1;
        }
        this.is_cancel = true;
        if (i < 0) {
            int i2 = this.m_page_find_index;
            if (i2 >= 0) {
                this.m_page_find_index = i2 - 1;
            }
            if (this.m_page_find_index >= 0) {
                return 1;
            }
            if (this.m_page_no <= 0) {
                return 0;
            }
            this.is_cancel = false;
            return -1;
        }
        int i3 = this.m_page_find_index;
        int i4 = this.m_page_find_cnt;
        if (i3 < i4) {
            this.m_page_find_index = i3 + 1;
        }
        if (this.m_page_find_index < i4) {
            return 1;
        }
        if (this.m_page_no >= this.m_doc.GetPageCount() - 1) {
            return 0;
        }
        this.is_cancel = false;
        return -1;
    }

    public void find_start(Document document, int i, String str, boolean z, boolean z2) {
        this.m_str = str;
        this.m_case = z;
        this.m_whole = z2;
        this.m_doc = document;
        this.m_page_no = i;
        if (this.m_page != null) {
            Page.Finder finder = this.m_finder;
            if (finder != null) {
                finder.Close();
                this.m_finder = null;
            }
            this.m_page.Close();
            this.m_page = null;
        }
        this.m_page_find_index = -1;
        this.m_page_find_cnt = 0;
    }

    public void find_draw(Canvas canvas, PDFVPage pDFVPage, int i, int i2) {
        Page.Finder finder;
        int i3;
        if (!this.is_cancel) {
            eve_wait();
            this.is_cancel = true;
        }
        if (this.m_str != null && (finder = this.m_finder) != null && (i3 = this.m_page_find_index) >= 0 && i3 < this.m_page_find_cnt) {
            int iGetFirstChar = finder.GetFirstChar(i3);
            int length = this.m_str.length() + iGetFirstChar;
            float[] fArr = new float[4];
            float[] fArr2 = new float[4];
            this.m_page.ObjsGetCharRect(iGetFirstChar, fArr);
            char c = 0;
            float[] fArr3 = {fArr[0], fArr[1], fArr[2], fArr[3]};
            for (int i4 = iGetFirstChar + 1; i4 < length; i4++) {
                this.m_page.ObjsGetCharRect(i4, fArr);
                float f = (fArr[3] - fArr[1]) / 2.0f;
                if (fArr3[1] != fArr[1] || fArr3[3] != fArr[3] || fArr3[2] + f <= fArr[c] || fArr3[c] - f >= fArr[2]) {
                    float f2 = i;
                    fArr2[c] = (pDFVPage.ToDIBX(fArr3[c]) + pDFVPage.GetX()) - f2;
                    float f3 = i2;
                    fArr2[1] = (pDFVPage.ToDIBY(fArr3[3]) + pDFVPage.GetY()) - f3;
                    fArr2[2] = (pDFVPage.ToDIBX(fArr3[2]) + pDFVPage.GetX()) - f2;
                    fArr2[3] = (pDFVPage.ToDIBY(fArr3[1]) + pDFVPage.GetY()) - f3;
                    canvas.drawRect(fArr2[0], fArr2[1], fArr2[2], fArr2[3], this.m_paint);
                    c = 0;
                    fArr3[0] = fArr[0];
                    fArr3[1] = fArr[1];
                    fArr3[2] = fArr[2];
                    fArr3[3] = fArr[3];
                } else {
                    if (fArr3[c] > fArr[c]) {
                        fArr3[c] = fArr[c];
                    }
                    if (fArr3[2] < fArr[2]) {
                        fArr3[2] = fArr[2];
                    }
                }
            }
            float f4 = i;
            fArr2[c] = (pDFVPage.ToDIBX(fArr3[c]) + pDFVPage.GetX()) - f4;
            float f5 = i2;
            fArr2[1] = (pDFVPage.ToDIBY(fArr3[3]) + pDFVPage.GetY()) - f5;
            fArr2[2] = (pDFVPage.ToDIBX(fArr3[2]) + pDFVPage.GetX()) - f4;
            fArr2[3] = (pDFVPage.ToDIBY(fArr3[1]) + pDFVPage.GetY()) - f5;
            canvas.drawRect(fArr2[0], fArr2[1], fArr2[2], fArr2[3], this.m_paint);
        }
    }
}
