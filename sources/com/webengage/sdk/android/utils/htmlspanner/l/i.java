package com.webengage.sdk.android.utils.htmlspanner.l;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.C;
import com.webengage.sdk.android.utils.htmlspanner.n.a;
import com.webengage.sdk.android.utils.htmlspanner.n.c;
import defpackage.aj3;

/* JADX INFO: loaded from: classes2.dex */
public class i extends com.webengage.sdk.android.utils.htmlspanner.g {
    private com.webengage.sdk.android.utils.htmlspanner.n.a b;

    public i() {
        this.b = new com.webengage.sdk.android.utils.htmlspanner.n.a();
    }

    public i(com.webengage.sdk.android.utils.htmlspanner.n.a aVar) {
        this.b = aVar;
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.g
    public final void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        a(aj3Var, spannableStringBuilder, i, i2, eVar.a(aj3Var, c()), eVar);
    }

    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.n.a aVar, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        com.webengage.sdk.android.utils.htmlspanner.m.i iVar;
        if (aVar.f() == a.b.BLOCK) {
            a(spannableStringBuilder);
            if (aVar.l() != null) {
                com.webengage.sdk.android.utils.htmlspanner.n.c cVarL = aVar.l();
                if (cVarL.c() == c.a.PX) {
                    if (cVarL.b() > 0) {
                        a(spannableStringBuilder);
                        iVar = new com.webengage.sdk.android.utils.htmlspanner.m.i(Integer.valueOf(cVarL.b()));
                        eVar.a(iVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                    }
                } else if (cVarL.a() > 0.0f) {
                    a(spannableStringBuilder);
                    iVar = new com.webengage.sdk.android.utils.htmlspanner.m.i(Float.valueOf(cVarL.a()));
                    eVar.a(iVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length());
                }
            }
        }
        if (aVar.k() != null && aVar.a() == null) {
            eVar.a(new com.webengage.sdk.android.utils.htmlspanner.n.b(a().b().b(), aVar, i, spannableStringBuilder.length()));
        }
        if (spannableStringBuilder.length() > i) {
            eVar.a(new com.webengage.sdk.android.utils.htmlspanner.n.b(a().b().b(), aVar, i, spannableStringBuilder.length()));
        }
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.g
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        com.webengage.sdk.android.utils.htmlspanner.m.i iVar;
        com.webengage.sdk.android.utils.htmlspanner.n.a aVarA = eVar.a(aj3Var, c());
        if (spannableStringBuilder.length() > 0 && aVarA.f() == a.b.BLOCK && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append('\n');
        }
        if (aVarA.n() != null) {
            com.webengage.sdk.android.utils.htmlspanner.n.c cVarN = aVarA.n();
            if (cVarN.c() == c.a.PX) {
                if (cVarN.b() <= 0 || !a(spannableStringBuilder)) {
                    return;
                } else {
                    iVar = new com.webengage.sdk.android.utils.htmlspanner.m.i(Integer.valueOf(cVarN.b()));
                }
            } else if (cVarN.a() <= 0.0f || !a(spannableStringBuilder)) {
                return;
            } else {
                iVar = new com.webengage.sdk.android.utils.htmlspanner.m.i(Float.valueOf(cVarN.a()));
            }
            eVar.a(iVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
    }

    public com.webengage.sdk.android.utils.htmlspanner.n.a c() {
        this.b.a(a().b(C.SANS_SERIF_NAME));
        return this.b;
    }
}
