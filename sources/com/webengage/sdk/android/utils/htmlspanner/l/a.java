package com.webengage.sdk.android.utils.htmlspanner.l;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.webengage.sdk.android.utils.htmlspanner.i.a;
import defpackage.aj3;
import defpackage.zn;

/* JADX INFO: loaded from: classes2.dex */
public class a extends i {
    public a() {
        super(new com.webengage.sdk.android.utils.htmlspanner.n.a());
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.l.i
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.n.a aVar, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        a.y yVarA;
        a.y yVarA2;
        if (a().d()) {
            String strG = aj3Var.g("face");
            String strG2 = aj3Var.g(zn.COL_SIZE);
            String strG3 = aj3Var.g(TtmlNode.ATTR_TTS_COLOR);
            aVar = aVar.a(a().b(strG));
            if (strG2 != null && (yVarA2 = com.webengage.sdk.android.utils.htmlspanner.i.a.a("font-size", strG2)) != null) {
                aVar = yVarA2.a(aVar, a());
            }
            if (strG3 != null && a().f() && (yVarA = com.webengage.sdk.android.utils.htmlspanner.i.a.a(TtmlNode.ATTR_TTS_COLOR, strG3)) != null) {
                aVar = yVarA.a(aVar, a());
            }
        }
        super.a(aj3Var, spannableStringBuilder, i, i2, aVar, eVar);
    }
}
