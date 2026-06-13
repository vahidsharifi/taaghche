package com.webengage.sdk.android.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import com.webengage.sdk.android.Logger;
import defpackage.p12;
import java.io.ByteArrayOutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static int a(int i, int i2, int i3) {
        int i4 = i2 * i3 * 4;
        int i5 = 1;
        int i6 = i4 / 1;
        Logger.d("WebEngage", "Bitmap calculated size " + i6);
        while (i < i6) {
            i5 *= 2;
            i6 /= 4;
        }
        Logger.d("WebEngage", "Bitmap Size set to " + i6);
        Logger.d("WebEngage", "Bitmap sampleSize set to " + i5);
        return i5;
    }

    public static int a(Bitmap bitmap) {
        return bitmap.getByteCount();
    }

    public static Bitmap a(Bitmap bitmap, int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            if (bitmap.getByteCount() >= i) {
                Logger.d("WebEngage", "Bitmap size exceeds RemoteView limit");
                Logger.d("WebEngage", "Bitmap size " + bitmap.getByteCount());
                Logger.d("WebEngage", "Bitmap maxSizePossible " + i);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                options.inSampleSize = a(i, options.outHeight, options.outWidth);
                options.inJustDecodeBounds = false;
                return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
            }
            Logger.d("WebEngage", "Returning image without modification");
        }
        return bitmap;
    }

    public static List<Bitmap> a(List<Bitmap> list, int i, int i2) {
        int iA;
        int iA2;
        int i3 = (int) (i * 0.4f);
        Bitmap bitmap = list.get(1);
        if (a(bitmap) <= i3) {
            iA = a(bitmap);
        } else {
            Bitmap bitmapA = a(bitmap, i3);
            list.set(1, bitmapA);
            iA = a(bitmapA);
        }
        int i4 = iA + 0;
        int i5 = (i - i4) / (i2 - 1);
        for (int i6 = 0; i6 < i2; i6++) {
            if (i6 != 1) {
                Logger.d("WebEngage", "ThresholdSize : " + i5);
                Logger.d("WebEngage", "sumOfSizeOfImages : " + i4);
                if (a(list.get(i6)) <= i5) {
                    iA2 = a(list.get(i6)) + i4;
                    StringBuilder sbA = p12.a("Image size ");
                    sbA.append(a(list.get(i6)));
                    sbA.append(" is below threshold of ");
                    sbA.append(i5);
                    Logger.d("WebEngage", sbA.toString());
                } else {
                    Bitmap bitmapA2 = a(list.get(i6), i5);
                    list.set(i6, bitmapA2);
                    int iA3 = i4 + a(bitmapA2);
                    StringBuilder sbA2 = p12.a("renderableImage Size ");
                    sbA2.append(a(bitmapA2));
                    Logger.d("WebEngage", sbA2.toString());
                    iA2 = iA3;
                }
                int i7 = (i2 - 2) - i6;
                if (i7 > 0) {
                    i5 = (i - iA2) / i7;
                }
                Logger.d("WebEngage", "remaining images :" + i7);
                i4 = iA2;
            }
        }
        Logger.d("WebEngage", "Final sumOfSizeOfImages : " + i4);
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fe A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<android.graphics.Bitmap> b(java.util.List<android.graphics.Bitmap> r9, int r10, int r11) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.utils.d.b(java.util.List, int, int):java.util.List");
    }
}
