package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class wl implements ex2<Bitmap> {
    public static final oc2<Integer> b = oc2.a("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final oc2<Bitmap.CompressFormat> c = new oc2<>("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, oc2.e);

    @Nullable
    public final kd a;

    public wl(@NonNull kd kdVar) {
        this.a = kdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006b A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #0 {, blocks: (B:10:0x0026, B:29:0x0061, B:31:0x0065, B:33:0x006b, B:26:0x005b, B:27:0x005e), top: B:40:0x0026 }] */
    @Override // defpackage.lq0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(@androidx.annotation.NonNull java.lang.Object r9, @androidx.annotation.NonNull java.io.File r10, @androidx.annotation.NonNull defpackage.sc2 r11) {
        /*
            r8 = this;
            xw2 r9 = (defpackage.xw2) r9
            java.lang.String r0 = "BitmapEncoder"
            java.lang.Object r9 = r9.get()
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            oc2<android.graphics.Bitmap$CompressFormat> r1 = defpackage.wl.c
            java.lang.Object r1 = r11.c(r1)
            android.graphics.Bitmap$CompressFormat r1 = (android.graphics.Bitmap.CompressFormat) r1
            if (r1 == 0) goto L15
            goto L20
        L15:
            boolean r1 = r9.hasAlpha()
            if (r1 == 0) goto L1e
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG
            goto L20
        L1e:
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG
        L20:
            r9.getWidth()
            r9.getHeight()
            long r2 = defpackage.mv1.b()     // Catch: java.lang.Throwable -> L81
            oc2<java.lang.Integer> r4 = defpackage.wl.b     // Catch: java.lang.Throwable -> L81
            java.lang.Object r4 = r11.c(r4)     // Catch: java.lang.Throwable -> L81
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L81
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L81
            r5 = 0
            r6 = 0
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5f
            r7.<init>(r10)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5f
            kd r10 = r8.a     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            if (r10 == 0) goto L4a
            hs r10 = new hs     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            kd r6 = r8.a     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            r10.<init>(r7, r6)     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            r6 = r10
            goto L4b
        L4a:
            r6 = r7
        L4b:
            r9.compress(r1, r4, r6)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5f
            r6.close()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L5f
            r5 = 1
            goto L61
        L53:
            r9 = move-exception
            goto L59
        L55:
            r6 = r7
            goto L5f
        L57:
            r9 = move-exception
            r7 = r6
        L59:
            if (r7 == 0) goto L5e
            r7.close()     // Catch: java.io.IOException -> L5e java.lang.Throwable -> L81
        L5e:
            throw r9     // Catch: java.lang.Throwable -> L81
        L5f:
            if (r6 == 0) goto L64
        L61:
            r6.close()     // Catch: java.io.IOException -> L64 java.lang.Throwable -> L81
        L64:
            r10 = 2
            boolean r10 = android.util.Log.isLoggable(r0, r10)     // Catch: java.lang.Throwable -> L81
            if (r10 == 0) goto L80
            defpackage.l2.c(r1)     // Catch: java.lang.Throwable -> L81
            defpackage.ns3.d(r9)     // Catch: java.lang.Throwable -> L81
            defpackage.mv1.a(r2)     // Catch: java.lang.Throwable -> L81
            oc2<android.graphics.Bitmap$CompressFormat> r10 = defpackage.wl.c     // Catch: java.lang.Throwable -> L81
            java.lang.Object r10 = r11.c(r10)     // Catch: java.lang.Throwable -> L81
            defpackage.l2.c(r10)     // Catch: java.lang.Throwable -> L81
            r9.hasAlpha()     // Catch: java.lang.Throwable -> L81
        L80:
            return r5
        L81:
            r9 = move-exception
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl.b(java.lang.Object, java.io.File, sc2):boolean");
    }

    @Override // defpackage.ex2
    @NonNull
    public final iq0 d(@NonNull sc2 sc2Var) {
        return iq0.TRANSFORMED;
    }
}
