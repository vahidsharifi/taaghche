package defpackage;

import android.text.SpannableStringBuilder;

/* JADX INFO: loaded from: classes3.dex */
public final class lt1 implements ej3 {
    @Override // defpackage.ej3
    public final void a(SpannableStringBuilder spannableStringBuilder, ea0 ea0Var, String str, int i, int i2) {
        try {
            spannableStringBuilder.setSpan(new kt1(ea0Var, str, str), i, i2, 33);
        } catch (IllegalArgumentException unused) {
        }
    }
}
