package com.webengage.sdk.android.utils.htmlspanner.l;

import android.text.SpannableStringBuilder;
import defpackage.aj3;

/* JADX INFO: loaded from: classes2.dex */
public class f extends n {
    private int c;

    public f(int i, com.webengage.sdk.android.utils.htmlspanner.g gVar) {
        super(gVar);
        this.c = i;
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.l.n, com.webengage.sdk.android.utils.htmlspanner.g
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        super.a(aj3Var, spannableStringBuilder, i, i2, eVar);
        for (int i3 = 0; i3 < this.c; i3++) {
            a(spannableStringBuilder);
        }
    }
}
