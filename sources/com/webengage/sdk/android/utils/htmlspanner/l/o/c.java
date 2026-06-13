package com.webengage.sdk.android.utils.htmlspanner.l.o;

import android.text.SpannableStringBuilder;
import com.webengage.sdk.android.utils.htmlspanner.l.i;
import com.webengage.sdk.android.utils.htmlspanner.m.f;
import defpackage.aj3;

/* JADX INFO: loaded from: classes2.dex */
public class c extends e {
    public c(i iVar) {
        super(iVar);
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.l.o.e, com.webengage.sdk.android.utils.htmlspanner.l.i
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.n.a aVar, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        int i3 = i2 + 1;
        eVar.a(new f(aVar, i, i3), i, i3);
        a(spannableStringBuilder);
        super.a(aj3Var, spannableStringBuilder, i, i3, aVar, eVar);
    }
}
