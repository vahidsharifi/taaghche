package defpackage;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class fx1 implements Callable<qx1<cx1>> {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public fx1(Context context, String str, String str2) {
        this.a = context;
        this.b = str;
        this.c = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.qx1<defpackage.cx1> call() {
        /*
            r10 = this;
            android.content.Context r0 = r10.a
            java.lang.String r1 = r10.b
            java.lang.String r2 = r10.c
            m82 r3 = new m82
            r3.<init>(r0, r1, r2)
            hy0 r0 = defpackage.hy0.ZIP
            k82 r1 = r3.b
            r2 = 0
            if (r1 != 0) goto L14
            goto L8a
        L14:
            java.lang.String r4 = r3.a
            java.io.File r5 = new java.io.File     // Catch: java.io.FileNotFoundException -> L63
            java.io.File r6 = r1.b()     // Catch: java.io.FileNotFoundException -> L63
            hy0 r7 = defpackage.hy0.JSON     // Catch: java.io.FileNotFoundException -> L63
            r8 = 0
            java.lang.String r9 = defpackage.k82.a(r4, r7, r8)     // Catch: java.io.FileNotFoundException -> L63
            r5.<init>(r6, r9)     // Catch: java.io.FileNotFoundException -> L63
            boolean r6 = r5.exists()     // Catch: java.io.FileNotFoundException -> L63
            if (r6 == 0) goto L2d
            goto L42
        L2d:
            java.io.File r5 = new java.io.File     // Catch: java.io.FileNotFoundException -> L63
            java.io.File r1 = r1.b()     // Catch: java.io.FileNotFoundException -> L63
            java.lang.String r4 = defpackage.k82.a(r4, r0, r8)     // Catch: java.io.FileNotFoundException -> L63
            r5.<init>(r1, r4)     // Catch: java.io.FileNotFoundException -> L63
            boolean r1 = r5.exists()     // Catch: java.io.FileNotFoundException -> L63
            if (r1 == 0) goto L41
            goto L42
        L41:
            r5 = r2
        L42:
            if (r5 != 0) goto L45
            goto L63
        L45:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L63
            r1.<init>(r5)     // Catch: java.io.FileNotFoundException -> L63
            java.lang.String r4 = r5.getAbsolutePath()
            java.lang.String r6 = ".zip"
            boolean r4 = r4.endsWith(r6)
            if (r4 == 0) goto L57
            r7 = r0
        L57:
            r5.getAbsolutePath()
            defpackage.tv1.a()
            androidx.core.util.Pair r4 = new androidx.core.util.Pair
            r4.<init>(r7, r1)
            goto L64
        L63:
            r4 = r2
        L64:
            if (r4 != 0) goto L67
            goto L8a
        L67:
            F r1 = r4.first
            hy0 r1 = (defpackage.hy0) r1
            S r4 = r4.second
            java.io.InputStream r4 = (java.io.InputStream) r4
            if (r1 != r0) goto L7d
            java.util.zip.ZipInputStream r0 = new java.util.zip.ZipInputStream
            r0.<init>(r4)
            java.lang.String r1 = r3.a
            qx1 r0 = defpackage.ex1.d(r0, r1)
            goto L83
        L7d:
            java.lang.String r0 = r3.a
            qx1 r0 = defpackage.ex1.b(r4, r0)
        L83:
            V r0 = r0.a
            if (r0 == 0) goto L8a
            r2 = r0
            cx1 r2 = (defpackage.cx1) r2
        L8a:
            if (r2 == 0) goto L92
            qx1 r0 = new qx1
            r0.<init>(r2)
            goto La1
        L92:
            defpackage.tv1.a()
            qx1 r0 = r3.a()     // Catch: java.io.IOException -> L9a
            goto La1
        L9a:
            r0 = move-exception
            qx1 r1 = new qx1
            r1.<init>(r0)
            r0 = r1
        La1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fx1.call():java.lang.Object");
    }
}
