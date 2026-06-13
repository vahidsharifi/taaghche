package com.soundcloud.android.crop;

import android.app.ProgressDialog;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.soundcloud.android.crop.f;
import defpackage.gz2;
import defpackage.r91;
import defpackage.zb0;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements View.OnClickListener {
    public final /* synthetic */ CropImageActivity a;

    public b(CropImageActivity cropImageActivity) {
        this.a = cropImageActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        CropImageActivity cropImageActivity = this.a;
        r91 r91Var = cropImageActivity.n;
        if (r91Var == null || cropImageActivity.j) {
            return;
        }
        cropImageActivity.j = true;
        float f = cropImageActivity.k;
        RectF rectF = r91Var.a;
        Rect rect = new Rect((int) (rectF.left * f), (int) (rectF.top * f), (int) (rectF.right * f), (int) (rectF.bottom * f));
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i2 = cropImageActivity.e;
        if (i2 > 0 && (i = cropImageActivity.f) > 0 && (iWidth > i2 || iHeight > i)) {
            float f2 = iWidth / iHeight;
            float f3 = i2;
            float f4 = i;
            if (f3 / f4 > f2) {
                iWidth = (int) ((f4 * f2) + 0.5f);
                iHeight = i;
            } else {
                iHeight = (int) ((f3 / f2) + 0.5f);
                iWidth = i2;
            }
        }
        try {
            Bitmap bitmapB = cropImageActivity.b(rect, iWidth, iHeight);
            if (bitmapB != null) {
                cropImageActivity.m.e(new gz2(bitmapB, cropImageActivity.g), true);
                cropImageActivity.m.a();
                cropImageActivity.m.l.clear();
            }
            if (bitmapB == null) {
                cropImageActivity.finish();
            } else {
                new Thread(new f.a(cropImageActivity, new zb0(cropImageActivity, bitmapB), ProgressDialog.show(cropImageActivity, null, cropImageActivity.getResources().getString(R.string.crop__saving), true, false), cropImageActivity.b)).start();
            }
        } catch (IllegalArgumentException e) {
            cropImageActivity.c(e);
            cropImageActivity.finish();
        }
    }
}
