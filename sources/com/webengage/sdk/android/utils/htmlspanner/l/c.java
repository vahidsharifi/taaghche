package com.webengage.sdk.android.utils.htmlspanner.l;

import android.text.SpannableStringBuilder;
import android.text.style.URLSpan;
import defpackage.aj3;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.webengage.sdk.android.utils.htmlspanner.g {
    @Override // com.webengage.sdk.android.utils.htmlspanner.g
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        eVar.a(new URLSpan(aj3Var.g("href")), i, i2);
    }
}
