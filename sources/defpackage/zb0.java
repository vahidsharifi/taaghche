package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.media.ExifInterface;
import com.soundcloud.android.crop.CropImageActivity;
import com.soundcloud.android.crop.d;
import com.soundcloud.android.crop.f;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zb0 implements Runnable {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ CropImageActivity b;

    public zb0(CropImageActivity cropImageActivity, Bitmap bitmap) {
        this.b = cropImageActivity;
        this.a = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        CropImageActivity cropImageActivity = this.b;
        Bitmap bitmap = this.a;
        if (cropImageActivity.i != null) {
            OutputStream outputStreamOpenOutputStream = null;
            try {
                try {
                    outputStreamOpenOutputStream = cropImageActivity.getContentResolver().openOutputStream(cropImageActivity.i);
                    if (outputStreamOpenOutputStream != null) {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, outputStreamOpenOutputStream);
                    }
                } catch (IOException e) {
                    cropImageActivity.c(e);
                    l2.c(cropImageActivity.i);
                }
                f.a(outputStreamOpenOutputStream);
                File fileB = f.b(cropImageActivity, cropImageActivity.getContentResolver(), cropImageActivity.h);
                File fileB2 = f.b(cropImageActivity, cropImageActivity.getContentResolver(), cropImageActivity.i);
                if (fileB != null && fileB2 != null) {
                    try {
                        ExifInterface exifInterface = new ExifInterface(fileB.getAbsolutePath());
                        ExifInterface exifInterface2 = new ExifInterface(fileB2.getAbsolutePath());
                        exifInterface2.setAttribute(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, exifInterface.getAttribute(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION));
                        exifInterface2.saveAttributes();
                    } catch (IOException unused) {
                    }
                }
                cropImageActivity.setResult(-1, new Intent().putExtra("output", cropImageActivity.i));
            } catch (Throwable th) {
                f.a(outputStreamOpenOutputStream);
                throw th;
            }
        }
        cropImageActivity.b.post(new d(cropImageActivity, bitmap));
        cropImageActivity.finish();
    }
}
