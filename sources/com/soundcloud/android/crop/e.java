package com.soundcloud.android.crop;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.soundcloud.android.crop.CropImageActivity;
import defpackage.r91;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Runnable {
    public final /* synthetic */ CropImageActivity.a a;

    public e(CropImageActivity.a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        CropImageActivity.a aVar = this.a;
        CropImageActivity cropImageActivity = CropImageActivity.this;
        if (cropImageActivity.l != null) {
            r91 r91Var = new r91(cropImageActivity.m);
            int iB = CropImageActivity.this.l.b();
            int iA = CropImageActivity.this.l.a();
            Rect rect = new Rect(0, 0, iB, iA);
            int iMin = (Math.min(iB, iA) * 4) / 5;
            CropImageActivity cropImageActivity2 = CropImageActivity.this;
            int i3 = cropImageActivity2.c;
            if (i3 == 0 || (i2 = cropImageActivity2.d) == 0) {
                i = iMin;
            } else if (i3 > i2) {
                i = (i2 * iMin) / i3;
            } else {
                int i4 = (i3 * iMin) / i2;
                i = iMin;
                iMin = i4;
            }
            RectF rectF = new RectF((iB - iMin) / 2, (iA - i) / 2, r1 + iMin, r5 + i);
            Matrix unrotatedMatrix = CropImageActivity.this.m.getUnrotatedMatrix();
            CropImageActivity cropImageActivity3 = CropImageActivity.this;
            boolean z = (cropImageActivity3.c == 0 || cropImageActivity3.d == 0) ? false : true;
            r91Var.c = new Matrix(unrotatedMatrix);
            r91Var.a = rectF;
            r91Var.d = new RectF(rect);
            r91Var.n = z;
            r91Var.o = r91Var.a.width() / r91Var.a.height();
            r91Var.b = r91Var.a();
            r91Var.e.setARGB(125, 50, 50, 50);
            r91Var.f.setStyle(Paint.Style.STROKE);
            r91Var.f.setAntiAlias(true);
            r91Var.q = r91Var.h.getResources().getDisplayMetrics().density * 2.0f;
            r91Var.g.setColor(r91Var.k);
            r91Var.g.setStyle(Paint.Style.FILL);
            r91Var.g.setAntiAlias(true);
            r91Var.p = r91Var.h.getResources().getDisplayMetrics().density * 12.0f;
            r91Var.l = 1;
            CropImageView cropImageView = CropImageActivity.this.m;
            cropImageView.l.add(r91Var);
            cropImageView.invalidate();
        }
        CropImageActivity.this.m.invalidate();
        if (CropImageActivity.this.m.l.size() == 1) {
            CropImageActivity cropImageActivity4 = CropImageActivity.this;
            cropImageActivity4.n = cropImageActivity4.m.l.get(0);
            CropImageActivity.this.n.r = true;
        }
    }
}
