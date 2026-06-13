package nene.downloadmanager.exceptions.downloadfail;

import androidx.renderscript.ScriptIntrinsicBLAS;
import defpackage.f72;

/* JADX INFO: loaded from: classes3.dex */
public class NeneDownloadFailException extends Exception {
    public static final String a = f72.b("NeneDownloadFailException");
    public static final int[] b = {ScriptIntrinsicBLAS.NON_UNIT, 1333, 1311, 1335, 1334, 1332, ScriptIntrinsicBLAS.UNIT, 1331, 133};

    public NeneDownloadFailException(String str) {
        super(str);
        c();
    }

    public static NeneDownloadFailException a(Exception exc) {
        return exc instanceof NeneDownloadFailException ? (NeneDownloadFailException) exc : new NeneDownloadFailException("Exception type is not valid", exc);
    }

    public int b() {
        return ScriptIntrinsicBLAS.NON_UNIT;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r8 = this;
            int r0 = r8.b()
            r1 = 1311(0x51f, float:1.837E-42)
            r2 = 3
            r3 = 1
            r4 = 4
            r5 = 5
            if (r0 == r1) goto L37
            r1 = 1341(0x53d, float:1.879E-42)
            if (r0 == r1) goto L37
            r1 = 1351(0x547, float:1.893E-42)
            if (r0 == r1) goto L37
            switch(r0) {
                case 131: goto L37;
                case 132: goto L31;
                case 133: goto L35;
                case 134: goto L31;
                case 135: goto L31;
                case 136: goto L31;
                case 137: goto L33;
                default: goto L17;
            }
        L17:
            switch(r0) {
                case 1331: goto L35;
                case 1332: goto L33;
                case 1333: goto L37;
                case 1334: goto L31;
                case 1335: goto L31;
                default: goto L1a;
            }
        L1a:
            java.lang.String r0 = nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException.a
            java.lang.String r1 = "Detailed failed status is not valid: "
            java.lang.StringBuilder r1 = defpackage.p12.a(r1)
            int r6 = r8.b()
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            defpackage.f72.f(r0, r1)
            goto L37
        L31:
            r0 = 4
            goto L38
        L33:
            r0 = 3
            goto L38
        L35:
            r0 = 1
            goto L38
        L37:
            r0 = 5
        L38:
            java.lang.String r1 = nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException.a
            java.lang.String r6 = "Exception thrown, "
            java.lang.StringBuilder r6 = defpackage.p12.a(r6)
            int r7 = r8.b()
            java.lang.String r7 = defpackage.e72.a(r7)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            if (r0 == 0) goto L60
            if (r0 == r3) goto L60
            r3 = 2
            if (r0 == r3) goto L60
            if (r0 == r2) goto L60
            if (r0 == r4) goto L60
            if (r0 == r5) goto L5d
            goto L60
        L5d:
            defpackage.f72.g(r1, r6, r8)
        L60:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException.c():void");
    }

    public NeneDownloadFailException(String str, Throwable th) {
        super(str, th);
        c();
    }
}
