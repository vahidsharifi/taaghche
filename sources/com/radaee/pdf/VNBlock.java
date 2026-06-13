package com.radaee.pdf;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class VNBlock {
    public static void Render(long j) {
        render(j, Global.render_mode);
    }

    public static native Bitmap bmp(long j);

    public static native void destroy(long j);

    public static native int getPageNO(long j);

    public static native int getSta(long j);

    private static native void render(long j, int i);
}
