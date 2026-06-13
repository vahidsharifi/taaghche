package com.webengage.sdk.android.utils.htmlspanner.l.o;

import android.text.SpannableStringBuilder;
import com.webengage.sdk.android.utils.htmlspanner.l.i;
import defpackage.aj3;

/* JADX INFO: loaded from: classes2.dex */
public class b extends e {
    public b(i iVar) {
        super(iVar);
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.l.o.e, com.webengage.sdk.android.utils.htmlspanner.l.i
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.n.a aVar, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        if (aj3Var.g("border") != null) {
            eVar.a(new com.webengage.sdk.android.utils.htmlspanner.m.c(aVar, i, i2, a().f()), i, i2);
        }
        super.a(aj3Var, spannableStringBuilder, i, i2, aVar, eVar);
    }
}
