package com.radaee.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.pdf.Page;

/* JADX INFO: loaded from: classes2.dex */
public class VFinder {
    private String m_str = null;
    private boolean m_case = false;
    private boolean m_whole = false;
    private boolean mSkipBlank = false;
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
    private Paint m_paint = new Paint();
    private Paint m_paint_gray = new Paint();

    public VFinder() {
        Paint paint = this.m_paint;
        int i = Global.findPrimaryColor;
        paint.setARGB((i >> 24) & 255, (i >> 16) & 255, (i >> 8) & 255, i & 255);
        this.m_paint.setStyle(Paint.Style.FILL);
        Paint paint2 = this.m_paint_gray;
        int i2 = Global.findSecondaryColor;
        paint2.setARGB((i2 >> 24) & 255, (i2 >> 16) & 255, (i2 >> 8) & 255, i2 & 255);
        this.m_paint_gray.setStyle(Paint.Style.FILL);
    }

    private boolean doesArabicSpecialCharsExist(String str) {
        return str.contains("ﻷ") || str.contains("ﻸ") || str.contains("ﻼ") || str.contains("ﻻ") || str.contains("ﻹ") || str.contains("ﻺ") || str.contains("ﻵ") || str.contains("ﻶ") || str.contains("َ") || str.contains("ِ") || str.contains("ُ") || str.contains("ً") || str.contains("ٍ") || str.contains("ٌ") || str.contains("ْ") || str.contains("ّ");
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

    private void find_draw(Canvas canvas, VPage vPage, int i, Paint paint, int i2, int i3) {
        int iGetFirstChar = this.m_finder.GetFirstChar(i);
        int iGetEndChar = this.m_finder.GetEndChar(i);
        if (doesArabicSpecialCharsExist(this.m_page.ObjsGetString(iGetFirstChar, iGetEndChar))) {
            iGetEndChar--;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        this.m_page.ObjsGetCharRect(iGetFirstChar, fArr);
        float[] fArr3 = {fArr[0], fArr[1], fArr[2], fArr[3]};
        for (int i4 = iGetFirstChar + 1; i4 < iGetEndChar; i4++) {
            this.m_page.ObjsGetCharRect(i4, fArr);
            float f = (fArr[3] - fArr[1]) / 2.0f;
            if (fArr3[1] != fArr[1] || fArr3[3] != fArr[3] || fArr3[2] + f <= fArr[0] || fArr3[0] - f >= fArr[2]) {
                fArr2[0] = vPage.GetVX(fArr3[0]) - i2;
                fArr2[1] = vPage.GetVY(fArr3[3]) - i3;
                fArr2[2] = vPage.GetVX(fArr3[2]) - i2;
                fArr2[3] = vPage.GetVY(fArr3[1]) - i3;
                canvas.drawRect(fArr2[0], fArr2[1], fArr2[2], fArr2[3], paint);
                fArr3[0] = fArr[0];
                fArr3[1] = fArr[1];
                fArr3[2] = fArr[2];
                fArr3[3] = fArr[3];
            } else {
                if (fArr3[0] > fArr[0]) {
                    fArr3[0] = fArr[0];
                }
                if (fArr3[2] < fArr[2]) {
                    fArr3[2] = fArr[2];
                }
            }
        }
        fArr2[0] = vPage.GetVX(fArr3[0]) - i2;
        fArr2[1] = vPage.GetVY(fArr3[3]) - i3;
        fArr2[2] = vPage.GetVX(fArr3[2]) - i2;
        fArr2[3] = vPage.GetVY(fArr3[1]) - i3;
        canvas.drawRect(fArr2[0], fArr2[1], fArr2[2], fArr2[3], paint);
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
                    boolean z = this.mSkipBlank;
                    if (z) {
                        this.m_finder = this.m_page.FindOpen(this.m_str, this.m_case, this.m_whole, z);
                    } else {
                        this.m_finder = this.m_page.FindOpen(this.m_str, this.m_case, this.m_whole);
                    }
                    Page.Finder finder = this.m_finder;
                    if (finder == null) {
                        this.m_page_find_cnt = 0;
                    } else {
                        this.m_page_find_cnt = finder.GetCount();
                    }
                    this.m_page_find_index = this.m_page_find_cnt - 1;
                }
                if (this.m_page_find_index < 0) {
                    Page.Finder finder2 = this.m_finder;
                    if (finder2 != null) {
                        finder2.Close();
                        this.m_finder = null;
                    }
                    this.m_page.Close();
                    this.m_page = null;
                    this.m_page_find_cnt = 0;
                    this.m_page_no--;
                }
            }
            if (this.is_cancel || this.m_page_no < 0) {
                Page.Finder finder3 = this.m_finder;
                if (finder3 != null) {
                    finder3.Close();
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
                    boolean z2 = this.mSkipBlank;
                    if (z2) {
                        this.m_finder = this.m_page.FindOpen(this.m_str, this.m_case, this.m_whole, z2);
                    } else {
                        this.m_finder = this.m_page.FindOpen(this.m_str, this.m_case, this.m_whole);
                    }
                    Page.Finder finder4 = this.m_finder;
                    if (finder4 == null) {
                        this.m_page_find_cnt = 0;
                    } else {
                        this.m_page_find_cnt = finder4.GetCount();
                    }
                    this.m_page_find_index = 0;
                }
                if (this.m_page_find_index >= this.m_page_find_cnt) {
                    Page.Finder finder5 = this.m_finder;
                    if (finder5 != null) {
                        finder5.Close();
                        this.m_finder = null;
                    }
                    this.m_page.Close();
                    this.m_page = null;
                    this.m_page_find_cnt = 0;
                    this.m_page_no++;
                }
            }
            if (this.is_cancel || this.m_page_no >= iGetPageCount) {
                Page.Finder finder6 = this.m_finder;
                if (finder6 != null) {
                    finder6.Close();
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

    public final int find_get_page() {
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
        find_start(document, i, str, z, z2, false);
    }

    public void find_start(Document document, int i, String str, boolean z, boolean z2, boolean z3) {
        this.m_str = str;
        this.m_case = z;
        this.m_whole = z2;
        this.mSkipBlank = z3;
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

    public void find_draw(Canvas canvas, VPage vPage, int i, int i2) {
        int i3;
        if (!this.is_cancel) {
            eve_wait();
            this.is_cancel = true;
        }
        if (this.m_str != null && this.m_finder != null && (i3 = this.m_page_find_index) >= 0 && i3 < this.m_page_find_cnt) {
            for (int i4 = 0; i4 < this.m_page_find_cnt; i4++) {
                if (i4 == this.m_page_find_index) {
                    find_draw(canvas, vPage, i4, this.m_paint, i, i2);
                } else {
                    find_draw(canvas, vPage, i4, this.m_paint_gray, i, i2);
                }
            }
        }
    }

    private void find_draw(Canvas canvas, GLPage gLPage, int i, Paint paint, int i2, int i3) {
        int iGetFirstChar = this.m_finder.GetFirstChar(i);
        int length = this.m_str.length() + iGetFirstChar;
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        this.m_page.ObjsGetCharRect(iGetFirstChar, fArr);
        float[] fArr3 = {fArr[0], fArr[1], fArr[2], fArr[3]};
        for (int i4 = iGetFirstChar + 1; i4 < length; i4++) {
            this.m_page.ObjsGetCharRect(i4, fArr);
            float f = (fArr[3] - fArr[1]) / 2.0f;
            if (fArr3[1] != fArr[1] || fArr3[3] != fArr[3] || fArr3[2] + f <= fArr[0] || fArr3[0] - f >= fArr[2]) {
                fArr2[0] = gLPage.GetVX(fArr3[0]) - i2;
                fArr2[1] = gLPage.GetVY(fArr3[3]) - i3;
                fArr2[2] = gLPage.GetVX(fArr3[2]) - i2;
                fArr2[3] = gLPage.GetVY(fArr3[1]) - i3;
                canvas.drawRect(fArr2[0], fArr2[1], fArr2[2], fArr2[3], paint);
                fArr3[0] = fArr[0];
                fArr3[1] = fArr[1];
                fArr3[2] = fArr[2];
                fArr3[3] = fArr[3];
            } else {
                if (fArr3[0] > fArr[0]) {
                    fArr3[0] = fArr[0];
                }
                if (fArr3[2] < fArr[2]) {
                    fArr3[2] = fArr[2];
                }
            }
        }
        fArr2[0] = gLPage.GetVX(fArr3[0]) - i2;
        fArr2[1] = gLPage.GetVY(fArr3[3]) - i3;
        fArr2[2] = gLPage.GetVX(fArr3[2]) - i2;
        fArr2[3] = gLPage.GetVY(fArr3[1]) - i3;
        canvas.drawRect(fArr2[0], fArr2[1], fArr2[2], fArr2[3], paint);
    }

    public void find_draw(Canvas canvas, GLPage gLPage, int i, int i2) {
        int i3;
        if (!this.is_cancel) {
            eve_wait();
            this.is_cancel = true;
        }
        if (this.m_str != null && this.m_finder != null && (i3 = this.m_page_find_index) >= 0 && i3 < this.m_page_find_cnt) {
            for (int i4 = 0; i4 < this.m_page_find_cnt; i4++) {
                if (i4 == this.m_page_find_index) {
                    find_draw(canvas, gLPage, i4, this.m_paint, i, i2);
                } else {
                    find_draw(canvas, gLPage, i4, this.m_paint_gray, i, i2);
                }
            }
        }
    }
}
