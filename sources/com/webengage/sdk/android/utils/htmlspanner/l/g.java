package com.webengage.sdk.android.utils.htmlspanner.l;

import android.text.SpannableStringBuilder;
import defpackage.aj3;
import defpackage.t90;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class g extends com.webengage.sdk.android.utils.htmlspanner.g {
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList, java.util.List<jk>] */
    private void a(StringBuffer stringBuffer, Object obj) {
        if (obj instanceof t90) {
            stringBuffer.append(com.webengage.sdk.android.utils.htmlspanner.h.a(((t90) obj).b().toString(), true));
        } else if (obj instanceof aj3) {
            Iterator it = ((aj3) obj).d.iterator();
            while (it.hasNext()) {
                a(stringBuffer, it.next());
            }
        }
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.g
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        StringBuffer stringBuffer = new StringBuffer();
        a(stringBuffer, aj3Var);
        spannableStringBuilder.append((CharSequence) stringBuffer.toString());
        eVar.a(new com.webengage.sdk.android.utils.htmlspanner.m.e(a().b().a()), i, spannableStringBuilder.length());
        a(spannableStringBuilder);
        a(spannableStringBuilder);
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.g
    public boolean b() {
        return true;
    }
}
