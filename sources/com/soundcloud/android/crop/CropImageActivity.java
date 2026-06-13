package com.soundcloud.android.crop;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.opengl.GLES10;
import android.os.Handler;
import com.google.firebase.messaging.Constants;
import defpackage.gz2;
import defpackage.r91;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class CropImageActivity extends i {
    public final Handler b = new Handler();
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public Uri h;
    public Uri i;
    public boolean j;
    public int k;
    public gz2 l;
    public CropImageView m;
    public r91 n;

    public class a {
        public a() {
        }
    }

    public final int a(Uri uri) throws Throwable {
        InputStream inputStreamOpenInputStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        InputStream inputStream = null;
        try {
            inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
        } catch (Throwable th) {
            th = th;
        }
        try {
            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            f.a(inputStreamOpenInputStream);
            int[] iArr = new int[1];
            GLES10.glGetIntegerv(3379, iArr, 0);
            int i2 = iArr[0];
            int iMin = i2 == 0 ? 2048 : Math.min(i2, 4096);
            while (true) {
                if (options.outHeight / i <= iMin && options.outWidth / i <= iMin) {
                    return i;
                }
                i <<= 1;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = inputStreamOpenInputStream;
            f.a(inputStream);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [gz2] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final Bitmap b(Rect rect, int i, int i2) {
        Rect rect2;
        Bitmap bitmap;
        CropImageView cropImageView = this.m;
        cropImageView.getClass();
        ?? r6 = 0;
        Bitmap bitmapDecodeRegion = null;
        cropImageView.e(new gz2(null, 0), true);
        ?? OpenInputStream = this.l;
        if (OpenInputStream != 0 && (bitmap = OpenInputStream.a) != null) {
            bitmap.recycle();
            OpenInputStream.a = null;
        }
        System.gc();
        try {
            try {
                OpenInputStream = getContentResolver().openInputStream(this.h);
            } catch (Throwable th) {
                th = th;
                r6 = OpenInputStream;
                OpenInputStream = r6;
                f.a(OpenInputStream);
                throw th;
            }
        } catch (IOException e) {
            e = e;
            OpenInputStream = 0;
        } catch (OutOfMemoryError e2) {
            e = e2;
            OpenInputStream = 0;
        } catch (Throwable th2) {
            th = th2;
            OpenInputStream = r6;
            f.a(OpenInputStream);
            throw th;
        }
        try {
            BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance((InputStream) OpenInputStream, false);
            int width = bitmapRegionDecoderNewInstance.getWidth();
            int height = bitmapRegionDecoderNewInstance.getHeight();
            if (this.g != 0) {
                Matrix matrix = new Matrix();
                matrix.setRotate(-this.g);
                RectF rectF = new RectF();
                matrix.mapRect(rectF, new RectF(rect));
                rectF.offset(rectF.left < 0.0f ? width : 0.0f, rectF.top < 0.0f ? height : 0.0f);
                rect2 = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            } else {
                rect2 = rect;
            }
            try {
                bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(rect2, new BitmapFactory.Options());
                if (rect2.width() > i || rect2.height() > i2) {
                    Matrix matrix2 = new Matrix();
                    matrix2.postScale(i / rect2.width(), i2 / rect2.height());
                    bitmapDecodeRegion = Bitmap.createBitmap(bitmapDecodeRegion, 0, 0, bitmapDecodeRegion.getWidth(), bitmapDecodeRegion.getHeight(), matrix2, true);
                }
            } catch (IllegalArgumentException e3) {
                throw new IllegalArgumentException("Rectangle " + rect2 + " is outside of the image (" + width + "," + height + "," + this.g + ")", e3);
            }
        } catch (IOException e4) {
            e = e4;
            e.getMessage();
            c(e);
            OpenInputStream = OpenInputStream;
        } catch (OutOfMemoryError e5) {
            e = e5;
            e.getMessage();
            c(e);
            OpenInputStream = OpenInputStream;
        } catch (Throwable th3) {
            th = th3;
            f.a(OpenInputStream);
            throw th;
        }
        f.a(OpenInputStream);
        return bitmapDecodeRegion;
    }

    public final void c(Throwable th) {
        setResult(404, new Intent().putExtra(Constants.IPC_BUNDLE_KEY_SEND_ERROR, th));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bd  */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // com.soundcloud.android.crop.i, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soundcloud.android.crop.CropImageActivity.onCreate(android.os.Bundle):void");
    }

    @Override // com.soundcloud.android.crop.i, android.app.Activity
    public final void onDestroy() {
        Bitmap bitmap;
        super.onDestroy();
        gz2 gz2Var = this.l;
        if (gz2Var == null || (bitmap = gz2Var.a) == null) {
            return;
        }
        bitmap.recycle();
        gz2Var.a = null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onSearchRequested() {
        return false;
    }
}
