package com.webengage.sdk.android.utils.htmlspanner.l.o;

import android.text.SpannableStringBuilder;
import com.webengage.sdk.android.utils.htmlspanner.l.i;
import defpackage.aj3;

/* JADX INFO: loaded from: classes2.dex */
public class e extends i {
    private i c;

    public e(i iVar) {
        super(new com.webengage.sdk.android.utils.htmlspanner.n.a());
        this.c = iVar;
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.l.i
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.n.a aVar, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        i iVar = this.c;
        if (iVar != null) {
            iVar.a(aj3Var, spannableStringBuilder, i, i2, aVar, eVar);
        }
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.l.i, com.webengage.sdk.android.utils.htmlspanner.g
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        i iVar = this.c;
        if (iVar != null) {
            iVar.a(aj3Var, spannableStringBuilder, eVar);
        }
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.g
    public void a(com.webengage.sdk.android.utils.htmlspanner.c cVar) {
        super.a(cVar);
        if (d() != null) {
            d().a(cVar);
        }
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.l.i
    public com.webengage.sdk.android.utils.htmlspanner.n.a c() {
        return this.c.c();
    }

    public i d() {
        return this.c;
    }
}
