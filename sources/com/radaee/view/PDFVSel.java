package com.radaee.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.radaee.pdf.BMP;
import com.radaee.pdf.DIB;
import com.radaee.pdf.Global;
import com.radaee.pdf.Page;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class PDFVSel {
    public int m_index1;
    public int m_index2;
    public Page m_page;
    public Paint m_paint;
    public boolean m_ok = false;
    public boolean m_swiped = false;

    public PDFVSel(Page page) {
        Paint paint = new Paint();
        this.m_paint = paint;
        this.m_page = page;
        this.m_index1 = -1;
        this.m_index2 = -1;
        paint.setStyle(Paint.Style.FILL);
    }

    public void Clear() {
        Page page = this.m_page;
        if (page != null) {
            page.Close();
            this.m_page = null;
        }
    }

    public void DrawSel(Canvas canvas, float f, float f2, int i, int i2) {
        if (this.m_index1 < 0 || this.m_index2 < 0 || !this.m_ok) {
            return;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        Paint paint = this.m_paint;
        int i3 = Global.selColor;
        paint.setARGB((i3 >> 24) & 255, (i3 >> 16) & 255, (i3 >> 8) & 255, i3 & 255);
        this.m_page.ObjsGetCharRect(this.m_index1, fArr);
        float[] fArr3 = {fArr[0], fArr[1], fArr[2], fArr[3]};
        for (int i4 = this.m_index1 + 1; i4 <= this.m_index2; i4++) {
            this.m_page.ObjsGetCharRect(i4, fArr);
            float f3 = (fArr[3] - fArr[1]) / 2.0f;
            if (fArr3[1] != fArr[1] || fArr3[3] != fArr[3] || fArr3[2] + f3 <= fArr[0] || fArr3[0] - f3 >= fArr[2]) {
                fArr2[0] = fArr3[0] * f;
                fArr2[1] = (f2 - fArr3[3]) * f;
                fArr2[2] = fArr3[2] * f;
                fArr2[3] = (f2 - fArr3[1]) * f;
                float f4 = i;
                canvas.drawRect(f4 + fArr2[0], i2 + fArr2[1], f4 + fArr2[2], (int) (r12 + fArr2[3]), this.m_paint);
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
        fArr2[0] = fArr3[0] * f;
        fArr2[1] = (f2 - fArr3[3]) * f;
        fArr2[2] = fArr3[2] * f;
        fArr2[3] = (f2 - fArr3[1]) * f;
        float f5 = i;
        canvas.drawRect(f5 + fArr2[0], i2 + fArr2[1], f5 + fArr2[2], (int) (r2 + fArr2[3]), this.m_paint);
    }

    public void DrawSelToDIB(DIB dib, float f, float f2, int i, int i2) {
        int i3 = this.m_index1;
        if (i3 < 0 || this.m_index2 < 0 || !this.m_ok) {
            return;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        this.m_page.ObjsGetCharRect(i3, fArr);
        float[] fArr3 = {fArr[0], fArr[1], fArr[2], fArr[3]};
        for (int i4 = this.m_index1 + 1; i4 <= this.m_index2; i4++) {
            this.m_page.ObjsGetCharRect(i4, fArr);
            float f3 = (fArr[3] - fArr[1]) / 2.0f;
            if (fArr3[1] != fArr[1] || fArr3[3] != fArr[3] || fArr3[2] + f3 <= fArr[0] || fArr3[0] - f3 >= fArr[2]) {
                fArr2[0] = fArr3[0] * f;
                fArr2[1] = (f2 - fArr3[3]) * f;
                fArr2[2] = fArr3[2] * f;
                fArr2[3] = (f2 - fArr3[1]) * f;
                dib.DrawRect(Global.selColor, (int) (i + fArr2[0]), (int) (i2 + fArr2[1]), (int) (fArr2[2] - fArr2[0]), (int) (fArr2[3] - fArr2[1]), 0);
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
        fArr2[0] = fArr3[0] * f;
        fArr2[1] = (f2 - fArr3[3]) * f;
        fArr2[2] = fArr3[2] * f;
        fArr2[3] = (f2 - fArr3[1]) * f;
        dib.DrawRect(Global.selColor, (int) (i + fArr2[0]), (int) (i2 + fArr2[1]), (int) (fArr2[2] - fArr2[0]), (int) (fArr2[3] - fArr2[1]), 0);
    }

    public int[] GetRect1(float f, float f2, int i, int i2) {
        int i3;
        int i4 = this.m_index1;
        if (i4 < 0 || (i3 = this.m_index2) < 0 || !this.m_ok) {
            return null;
        }
        float[] fArr = new float[4];
        if (this.m_swiped) {
            this.m_page.ObjsGetCharRect(i3, fArr);
        } else {
            this.m_page.ObjsGetCharRect(i4, fArr);
        }
        return new int[]{((int) (fArr[0] * f)) + i, ((int) ((f2 - fArr[3]) * f)) + i2, ((int) (fArr[2] * f)) + i, ((int) ((f2 - fArr[1]) * f)) + i2};
    }

    public int[] GetRect2(float f, float f2, int i, int i2) {
        int i3;
        int i4 = this.m_index1;
        if (i4 < 0 || (i3 = this.m_index2) < 0 || !this.m_ok) {
            return null;
        }
        float[] fArr = new float[4];
        if (this.m_swiped) {
            this.m_page.ObjsGetCharRect(i4, fArr);
        } else {
            this.m_page.ObjsGetCharRect(i3, fArr);
        }
        return new int[]{((int) (fArr[0] * f)) + i, ((int) ((f2 - fArr[3]) * f)) + i2, ((int) (fArr[2] * f)) + i, ((int) ((f2 - fArr[1]) * f)) + i2};
    }

    public String GetSelString() {
        int i;
        int i2 = this.m_index1;
        if (i2 < 0 || (i = this.m_index2) < 0 || !this.m_ok) {
            return null;
        }
        return this.m_page.ObjsGetString(i2, i + 1);
    }

    public void SetSel(float f, float f2, float f3, float f4) {
        if (!this.m_ok) {
            this.m_page.ObjsStart();
            this.m_ok = true;
        }
        float[] fArr = {f, f2};
        this.m_index1 = this.m_page.ObjsGetCharIndex(fArr);
        fArr[0] = f3;
        fArr[1] = f4;
        int iObjsGetCharIndex = this.m_page.ObjsGetCharIndex(fArr);
        this.m_index2 = iObjsGetCharIndex;
        int i = this.m_index1;
        if (i > iObjsGetCharIndex) {
            this.m_index1 = iObjsGetCharIndex;
            this.m_index2 = i;
            this.m_swiped = true;
        } else {
            this.m_swiped = false;
        }
        this.m_index1 = this.m_page.ObjsAlignWord(this.m_index1, -1);
        this.m_index2 = this.m_page.ObjsAlignWord(this.m_index2, 1);
    }

    public boolean SetSelMarkup(int i) {
        int i2;
        int i3 = this.m_index1;
        if (i3 < 0 || (i2 = this.m_index2) < 0 || !this.m_ok) {
            return false;
        }
        return this.m_page.AddAnnotMarkup(i3, i2, i);
    }

    public void DrawSel(BMP bmp, float f, float f2, int i, int i2) {
        int i3 = this.m_index1;
        if (i3 < 0 || this.m_index2 < 0 || !this.m_ok) {
            return;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        this.m_page.ObjsGetCharRect(i3, fArr);
        float[] fArr3 = {fArr[0], fArr[1], fArr[2], fArr[3]};
        for (int i4 = this.m_index1 + 1; i4 <= this.m_index2; i4++) {
            this.m_page.ObjsGetCharRect(i4, fArr);
            float f3 = (fArr[3] - fArr[1]) / 2.0f;
            if (fArr3[1] != fArr[1] || fArr3[3] != fArr[3] || fArr3[2] + f3 <= fArr[0] || fArr3[0] - f3 >= fArr[2]) {
                fArr2[0] = fArr3[0] * f;
                fArr2[1] = (f2 - fArr3[3]) * f;
                fArr2[2] = fArr3[2] * f;
                fArr2[3] = (f2 - fArr3[1]) * f;
                bmp.DrawRect(Global.selColor, (int) (i + fArr2[0]), (int) (i2 + fArr2[1]), (int) (fArr2[2] - fArr2[0]), (int) (fArr2[3] - fArr2[1]), 0);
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
        fArr2[0] = fArr3[0] * f;
        fArr2[1] = (f2 - fArr3[3]) * f;
        fArr2[2] = fArr3[2] * f;
        fArr2[3] = (f2 - fArr3[1]) * f;
        bmp.DrawRect(Global.selColor, (int) (i + fArr2[0]), (int) (i2 + fArr2[1]), (int) (fArr2[2] - fArr2[0]), (int) (fArr2[3] - fArr2[1]), 0);
    }
}
