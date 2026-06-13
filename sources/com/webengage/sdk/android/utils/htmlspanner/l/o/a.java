package com.webengage.sdk.android.utils.htmlspanner.l.o;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.webengage.sdk.android.utils.htmlspanner.l.i;
import com.webengage.sdk.android.utils.htmlspanner.n.a;
import defpackage.aj3;

/* JADX INFO: loaded from: classes2.dex */
public class a extends e {
    public a(i iVar) {
        super(iVar);
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.l.o.e, com.webengage.sdk.android.utils.htmlspanner.l.i
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.n.a aVar, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        a.e eVar2;
        String strG = aj3Var.g("align");
        if (TtmlNode.RIGHT.equalsIgnoreCase(strG)) {
            eVar2 = a.e.RIGHT;
        } else {
            if (!TtmlNode.CENTER.equalsIgnoreCase(strG)) {
                if (TtmlNode.LEFT.equalsIgnoreCase(strG)) {
                    eVar2 = a.e.LEFT;
                }
                super.a(aj3Var, spannableStringBuilder, i, i2, aVar, eVar);
            }
            eVar2 = a.e.CENTER;
        }
        aVar = aVar.a(eVar2);
        super.a(aj3Var, spannableStringBuilder, i, i2, aVar, eVar);
    }
}
