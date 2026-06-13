package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import defpackage.bg3;
import defpackage.d00;
import io.adtrace.sdk.Constants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0835xm {
    private final Context a;
    private final C0427hc b;
    private final C0526lc c;

    @VisibleForTesting
    public C0835xm(Context context, C0427hc c0427hc, C0526lc c0526lc) {
        this.a = context;
        this.b = c0427hc;
        this.c = c0526lc;
    }

    private final String b() {
        String string = UUID.randomUUID().toString();
        defpackage.kb.e(string, "UUID.randomUUID().toString()");
        String strW = bg3.w(string, "-", "");
        Locale locale = Locale.US;
        defpackage.kb.e(locale, "Locale.US");
        String lowerCase = strW.toLowerCase(locale);
        defpackage.kb.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    public final String a() {
        boolean z;
        byte[] bArrDigest;
        C0476jc c0476jcA = this.b.a(this.a, new C0675rc(5, 500));
        defpackage.kb.e(c0476jcA, "advertisingIdGetter.getI…sedRetryStrategy(5, 500))");
        C0352ec c0352ecC = c0476jcA.c();
        defpackage.kb.e(c0352ecC, "advertisingIdGetter.getI…yStrategy(5, 500)).yandex");
        boolean z2 = false;
        if (c0352ecC.a()) {
            C0327dc c0327dc = c0352ecC.a;
            defpackage.kb.c(c0327dc);
            String str = c0327dc.b;
            defpackage.kb.c(str);
            byte[] bytes = str.getBytes(d00.a);
            defpackage.kb.e(bytes, "(this as java.lang.String).getBytes(charset)");
            try {
                bArrDigest = MessageDigest.getInstance(Constants.MD5).digest(bytes);
            } catch (NoSuchAlgorithmException unused) {
                bArrDigest = new byte[0];
            }
            String strA = O2.a(bArrDigest);
            defpackage.kb.e(strA, "StringUtils.toHexString(…!.advId!!.toByteArray()))");
            return strA;
        }
        String strA2 = this.c.a().a();
        if (strA2 != null) {
            if (!(strA2.length() == 0)) {
                try {
                    UUID.fromString(strA2);
                    z = true;
                } catch (Throwable unused2) {
                    z = false;
                }
                if (z && (!defpackage.kb.a(strA2, "00000000-0000-0000-0000-000000000000"))) {
                    z2 = true;
                }
            }
            if (z2) {
                return bg3.w(strA2, "-", "");
            }
        }
        return b();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0835xm(Context context) {
        P0 p0I = P0.i();
        defpackage.kb.e(p0I, "GlobalServiceLocator.getInstance()");
        C0427hc c0427hcT = p0I.t();
        defpackage.kb.e(c0427hcT, "GlobalServiceLocator.get…ternalAdvertisingIdGetter");
        P0 p0I2 = P0.i();
        defpackage.kb.e(p0I2, "GlobalServiceLocator.getInstance()");
        C0526lc c0526lcB = p0I2.b();
        defpackage.kb.e(c0526lcB, "GlobalServiceLocator.getInstance().appSetIdGetter");
        this(context, c0427hcT, c0526lcB);
    }
}
