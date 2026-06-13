package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.PointF;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.parser.moshi.a;

/* JADX INFO: loaded from: classes2.dex */
public final class vs3 implements ct3 {
    public static final di3 a = new di3("RESUME_TOKEN");
    public static final vs3 b = new vs3();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.vz0 r4, defpackage.o41 r5, java.lang.Throwable r6, defpackage.x90 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof defpackage.b01
            if (r0 == 0) goto L13
            r0 = r7
            b01 r0 = (defpackage.b01) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            b01 r0 = new b01
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.lang.Throwable r6 = r0.a
            defpackage.jk2.r(r7)     // Catch: java.lang.Throwable -> L42
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.jk2.r(r7)
            r0.a = r6     // Catch: java.lang.Throwable -> L42
            r0.c = r3     // Catch: java.lang.Throwable -> L42
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch: java.lang.Throwable -> L42
            if (r4 != r1) goto L3f
            goto L41
        L3f:
            jq3 r1 = defpackage.jq3.a
        L41:
            return r1
        L42:
            r4 = move-exception
            if (r6 == 0) goto L4a
            if (r6 == r4) goto L4a
            defpackage.nu.a(r4, r6)
        L4a:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vs3.a(vz0, o41, java.lang.Throwable, x90):java.lang.Object");
    }

    @Nullable
    public static Activity b(@Nullable Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return b(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean d(@NonNull Rect rect, @NonNull Rect rect2, int i) {
        return rect.contains(rect2.left + i, rect2.top + i, rect2.right - i, rect2.bottom - i);
    }

    public static final int e(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // defpackage.ct3
    public Object c(a aVar, float f) {
        int iX = aVar.X();
        if (iX == 1) {
            return qn1.b(aVar, f);
        }
        if (iX == 3) {
            return qn1.b(aVar, f);
        }
        if (iX != 7) {
            StringBuilder sbA = p12.a("Cannot convert json to point. Next token is ");
            sbA.append(z6.c(iX));
            throw new IllegalArgumentException(sbA.toString());
        }
        PointF pointF = new PointF(((float) aVar.I()) * f, ((float) aVar.I()) * f);
        while (aVar.y()) {
            aVar.c0();
        }
        return pointF;
    }
}
