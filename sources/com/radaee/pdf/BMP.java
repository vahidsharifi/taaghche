package com.radaee.pdf;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class BMP {
    public long hand = 0;
    private int m_w = 0;
    private int m_h = 0;

    private static native void drawRect(long j, int i, int i2, int i3, int i4, int i5, int i6);

    private static native void drawToDIB(long j, long j2, int i, int i2);

    private static native void free(Bitmap bitmap, long j);

    private static native long get(Bitmap bitmap);

    private static native void invert(long j);

    private static native void mulAlpha(long j);

    private static native boolean restoreRaw(long j, String str);

    private static native boolean saveRaw(long j, String str);

    public final void Create(Bitmap bitmap) {
        this.m_w = bitmap.getWidth();
        this.m_h = bitmap.getHeight();
        this.hand = get(bitmap);
    }

    public final void DrawRect(int i, int i2, int i3, int i4, int i5, int i6) {
        drawRect(this.hand, i, i2, i3, i4, i5, i6);
    }

    public final void DrawToDIB(DIB dib, int i, int i2) {
        if (dib == null) {
            return;
        }
        drawToDIB(this.hand, dib.hand, i, i2);
    }

    public final void Free(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        free(bitmap, this.hand);
        this.hand = 0L;
    }

    public final int GetHeight() {
        return this.m_h;
    }

    public final int GetWidth() {
        return this.m_w;
    }

    public final void Invert() {
        invert(this.hand);
    }

    @Deprecated
    public final void MulAlpha() {
        mulAlpha(this.hand);
    }

    public final boolean RestorePixs(String str) {
        return restoreRaw(this.hand, str);
    }

    public final boolean SavePixs(String str) {
        return saveRaw(this.hand, str);
    }
}
