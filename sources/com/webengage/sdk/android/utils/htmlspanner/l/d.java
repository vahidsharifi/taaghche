package com.webengage.sdk.android.utils.htmlspanner.l;

import android.text.SpannableStringBuilder;
import defpackage.aj3;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.webengage.sdk.android.utils.htmlspanner.l.o.e {
    public d(i iVar) {
        super(iVar);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<jk>] */
    private int a(aj3 aj3Var) {
        if (aj3Var.a() == null) {
            return -1;
        }
        int i = 1;
        for (Object obj : aj3Var.a().d) {
            if (obj == aj3Var) {
                return i;
            }
            if ((obj instanceof aj3) && "li".equals(((aj3) obj).c())) {
                i++;
            }
        }
        return -1;
    }

    private String b(aj3 aj3Var) {
        if (aj3Var.a() == null) {
            return null;
        }
        return aj3Var.a().c();
    }

    @Override // com.webengage.sdk.android.utils.htmlspanner.l.o.e, com.webengage.sdk.android.utils.htmlspanner.l.i
    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, com.webengage.sdk.android.utils.htmlspanner.n.a aVar, com.webengage.sdk.android.utils.htmlspanner.e eVar) {
        com.webengage.sdk.android.utils.htmlspanner.m.h hVar;
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            spannableStringBuilder.append("\n");
        }
        if (!"ol".equals(b(aj3Var))) {
            if ("ul".equals(b(aj3Var))) {
                hVar = new com.webengage.sdk.android.utils.htmlspanner.m.h();
            }
            super.a(aj3Var, spannableStringBuilder, i, i2, aVar, eVar);
        }
        hVar = new com.webengage.sdk.android.utils.htmlspanner.m.h(a(aj3Var));
        eVar.a(hVar, i, i2);
        super.a(aj3Var, spannableStringBuilder, i, i2, aVar, eVar);
    }
}
