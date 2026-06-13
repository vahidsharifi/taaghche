package com.webengage.sdk.android.utils.htmlspanner.l;

import android.text.SpannableStringBuilder;
import com.webengage.sdk.android.Logger;
import defpackage.aj3;
import defpackage.t90;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class h extends com.webengage.sdk.android.utils.htmlspanner.g {
    private void a(String str, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        try {
            Iterator<com.webengage.sdk.android.utils.htmlspanner.j.e> it = com.webengage.sdk.android.utils.htmlspanner.j.a.a(str).iterator();
            while (it.hasNext()) {
                eVar.a(com.webengage.sdk.android.utils.htmlspanner.i.a.a(it.next(), a()));
            }
        } catch (Exception e) {
            Logger.e("WebEngage", "Unparseable CSS definition", e);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<jk>] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList, java.util.List<jk>] */
    @Override // com.webengage.sdk.android.utils.htmlspanner.g
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        if (a().d() && aj3Var.d.size() == 1) {
            Object obj = aj3Var.d.get(0);
            if (obj instanceof t90) {
                a(((t90) obj).b(), eVar);
            }
        }
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.g
    public boolean b() {
        return true;
    }
}
