package com.webengage.sdk.android.utils.htmlspanner;

import android.text.SpannableStringBuilder;
import defpackage.aj3;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    private c a;

    public c a() {
        return this.a;
    }

    public abstract void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, int i, int i2, e eVar);

    public void a(aj3 aj3Var, SpannableStringBuilder spannableStringBuilder, e eVar) {
    }

    public void a(c cVar) {
        this.a = cVar;
    }

    public boolean a(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length();
        if (this.a.e() && length > 2 && spannableStringBuilder.charAt(length - 1) == '\n' && spannableStringBuilder.charAt(length - 2) == '\n') {
            return false;
        }
        spannableStringBuilder.append("\n");
        return true;
    }

    public boolean b() {
        return false;
    }
}
