package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0668r5 extends AbstractC0693s5 {
    public C0668r5(C0369f4 c0369f4) {
        super(c0369f4);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0569n5
    public boolean a(@NonNull C0489k0 c0489k0) {
        String strP = c0489k0.p();
        if (TextUtils.isEmpty(strP)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(strP);
            if (!TtmlNode.TEXT_EMPHASIS_MARK_OPEN.equals(jSONObject.optString("type"))) {
                return false;
            }
            a().w().j();
            if (!a(jSONObject.optString(defpackage.zn.COL_LINK))) {
                return false;
            }
            c0489k0.a(Boolean.TRUE);
            a().w().i();
            a().C();
            a().j().a();
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(@androidx.annotation.Nullable java.lang.String r11) {
        /*
            r10 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            r1 = 0
            if (r0 != 0) goto L8e
            android.net.Uri r11 = android.net.Uri.parse(r11)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = "referrer"
            java.lang.String r11 = r11.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L8e
            boolean r0 = android.text.TextUtils.isEmpty(r11)     // Catch: java.lang.Throwable -> L8e
            if (r0 != 0) goto L8e
            com.yandex.metrica.impl.ob.f4 r0 = r10.a()     // Catch: java.lang.Throwable -> L8e
            com.yandex.metrica.impl.ob.Ti r0 = r0.v()     // Catch: java.lang.Throwable -> L8e
            com.yandex.metrica.impl.ob.ri r0 = r0.b()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r2 = "&"
            java.lang.String[] r11 = r11.split(r2)     // Catch: java.lang.Throwable -> L8e
            int r2 = r11.length     // Catch: java.lang.Throwable -> L8e
            r3 = 0
        L2b:
            if (r3 >= r2) goto L8e
            r4 = r11[r3]     // Catch: java.lang.Throwable -> L8e
            java.lang.String r5 = "="
            int r5 = r4.indexOf(r5)     // Catch: java.lang.Throwable -> L8e
            if (r5 < 0) goto L8b
            java.lang.String r6 = r4.substring(r1, r5)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r6 = android.net.Uri.decode(r6)     // Catch: java.lang.Throwable -> L8e
            int r5 = r5 + 1
            java.lang.String r4 = r4.substring(r5)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r4 = android.net.Uri.decode(r4)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r5 = "reattribution"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L8e
            r7 = 1
            if (r5 == 0) goto L5b
            java.lang.String r5 = "1"
            boolean r5 = r5.equals(r4)     // Catch: java.lang.Throwable -> L8e
            if (r5 == 0) goto L5b
            goto L85
        L5b:
            if (r0 == 0) goto L87
            java.util.List<android.util.Pair<java.lang.String, com.yandex.metrica.impl.ob.ri$a>> r5 = r0.a     // Catch: java.lang.Throwable -> L8e
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L8e
        L63:
            boolean r8 = r5.hasNext()     // Catch: java.lang.Throwable -> L8e
            if (r8 == 0) goto L87
            java.lang.Object r8 = r5.next()     // Catch: java.lang.Throwable -> L8e
            android.util.Pair r8 = (android.util.Pair) r8     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r9 = r8.first     // Catch: java.lang.Throwable -> L8e
            boolean r9 = com.yandex.metrica.impl.ob.U2.a(r9, r6)     // Catch: java.lang.Throwable -> L8e
            if (r9 == 0) goto L63
            java.lang.Object r8 = r8.second     // Catch: java.lang.Throwable -> L8e
            if (r8 == 0) goto L85
            com.yandex.metrica.impl.ob.ri$a r8 = (com.yandex.metrica.impl.ob.C0681ri.a) r8     // Catch: java.lang.Throwable -> L8e
            java.lang.String r8 = r8.a     // Catch: java.lang.Throwable -> L8e
            boolean r8 = r8.equals(r4)     // Catch: java.lang.Throwable -> L8e
            if (r8 == 0) goto L63
        L85:
            r4 = 1
            goto L88
        L87:
            r4 = 0
        L88:
            if (r4 == 0) goto L8b
            return r7
        L8b:
            int r3 = r3 + 1
            goto L2b
        L8e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0668r5.a(java.lang.String):boolean");
    }
}
