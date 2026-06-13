package com.soundcloud.android.crop;

import android.graphics.Bitmap;
import defpackage.gz2;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements Runnable {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ CropImageActivity b;

    public d(CropImageActivity cropImageActivity, Bitmap bitmap) {
        this.b = cropImageActivity;
        this.a = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CropImageView cropImageView = this.b.m;
        cropImageView.getClass();
        cropImageView.e(new gz2(null, 0), true);
        this.a.recycle();
    }
}
