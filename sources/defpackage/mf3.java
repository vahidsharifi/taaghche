package defpackage;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.c;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mf3 implements bx2<InputStream, f61> {
    public final List<ImageHeaderParser> a;
    public final bx2<ByteBuffer, f61> b;
    public final kd c;

    public mf3(List<ImageHeaderParser> list, bx2<ByteBuffer, f61> bx2Var, kd kdVar) {
        this.a = list;
        this.b = bx2Var;
        this.c = kdVar;
    }

    @Override // defpackage.bx2
    public final boolean a(@NonNull InputStream inputStream, @NonNull sc2 sc2Var) {
        return !((Boolean) sc2Var.c(p61.b)).booleanValue() && c.c(this.a, inputStream, this.c) == ImageHeaderParser.ImageType.GIF;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bx2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.xw2<defpackage.f61> b(@androidx.annotation.NonNull java.io.InputStream r6, int r7, int r8, @androidx.annotation.NonNull defpackage.sc2 r9) {
        /*
            r5 = this;
            java.io.InputStream r6 = (java.io.InputStream) r6
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r1 = 16384(0x4000, float:2.2959E-41)
            r0.<init>(r1)
            r2 = 0
            byte[] r1 = new byte[r1]     // Catch: java.io.IOException -> L20
        Lc:
            int r3 = r6.read(r1)     // Catch: java.io.IOException -> L20
            r4 = -1
            if (r3 == r4) goto L18
            r4 = 0
            r0.write(r1, r4, r3)     // Catch: java.io.IOException -> L20
            goto Lc
        L18:
            r0.flush()     // Catch: java.io.IOException -> L20
            byte[] r6 = r0.toByteArray()
            goto L21
        L20:
            r6 = r2
        L21:
            if (r6 != 0) goto L24
            goto L2e
        L24:
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.wrap(r6)
            bx2<java.nio.ByteBuffer, f61> r0 = r5.b
            xw2 r2 = r0.b(r6, r7, r8, r9)
        L2e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mf3.b(java.lang.Object, int, int, sc2):xw2");
    }
}
