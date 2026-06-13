package com.webengage.sdk.android.utils.htmlspanner.l.o;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.utils.htmlspanner.i.a;
import com.webengage.sdk.android.utils.htmlspanner.l.i;
import defpackage.aj3;

/* JADX INFO: loaded from: classes2.dex */
public class d extends e {
    public d(i iVar) {
        super(iVar);
    }

    private com.webengage.sdk.android.utils.htmlspanner.n.a a(com.webengage.sdk.android.utils.htmlspanner.n.a aVar, String str) {
        com.webengage.sdk.android.utils.htmlspanner.n.a aVarA = aVar;
        for (String str2 : str.split(";")) {
            String[] strArrSplit = str2.split(":");
            if (strArrSplit.length != 2) {
                Logger.e("WebEngage", "Could not parse pair: " + str2);
                Logger.e("WebEngage", "Could not parse attribute: " + str);
                return aVar;
            }
            a.y yVarA = com.webengage.sdk.android.utils.htmlspanner.i.a.a(strArrSplit[0].toLowerCase().trim(), strArrSplit[1].toLowerCase().trim());
            if (yVarA != null) {
                aVarA = yVarA.a(aVarA, a());
            }
        }
        return aVarA;
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.l.o.e, com.webengage.sdk.android.utils.htmlspanner.l.i
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.n.a aVar, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        String strG = aj3Var.g(TtmlNode.TAG_STYLE);
        if (!a().d() || strG == null) {
            super.a(aj3Var, spannableStringBuilder, i, i2, aVar, eVar);
        } else {
            super.a(aj3Var, spannableStringBuilder, i, i2, a(aVar, strG), eVar);
        }
    }
}
