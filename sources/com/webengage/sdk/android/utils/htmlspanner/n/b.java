package com.webengage.sdk.android.utils.htmlspanner.n;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import com.webengage.sdk.android.utils.htmlspanner.d;
import com.webengage.sdk.android.utils.htmlspanner.m.e;
import com.webengage.sdk.android.utils.htmlspanner.n.a;

/* JADX INFO: loaded from: classes2.dex */
public class b implements d {
    private static final float a = Resources.getSystem().getDisplayMetrics().densityDpi / 160;
    private int b;
    private int c;
    private com.webengage.sdk.android.utils.htmlspanner.a d;
    private com.webengage.sdk.android.utils.htmlspanner.n.a e;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[a.f.values().length];
            b = iArr;
            try {
                iArr[a.f.UNDERLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[a.f.LINETHROUGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[a.e.values().length];
            a = iArr2;
            try {
                iArr2[a.e.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[a.e.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[a.e.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public b(com.webengage.sdk.android.utils.htmlspanner.a aVar, com.webengage.sdk.android.utils.htmlspanner.n.a aVar2, int i, int i2) {
        this.d = aVar;
        this.e = aVar2;
        this.b = i;
        this.c = i2;
    }

    private e a(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        e[] eVarArr = (e[]) spannableStringBuilder.getSpans(i, i2, e.class);
        if (eVarArr == null || eVarArr.length <= 0) {
            return null;
        }
        return eVarArr[eVarArr.length - 1];
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    @Override // com.webengage.sdk.android.utils.htmlspanner.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.webengage.sdk.android.utils.htmlspanner.c r10, android.text.SpannableStringBuilder r11) {
        /*
            Method dump skipped, instruction units count: 719
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.webengage.sdk.android.utils.htmlspanner.n.b.a(com.webengage.sdk.android.utils.htmlspanner.c, android.text.SpannableStringBuilder):void");
    }
}
