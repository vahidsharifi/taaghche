package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;

/* JADX INFO: loaded from: classes3.dex */
public final class b43 implements ej3 {
    @Override // defpackage.ej3
    public final void a(SpannableStringBuilder spannableStringBuilder, ea0 ea0Var, String str, int i, int i2) {
        try {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(ea0Var.q), i, i2, 33);
        } catch (IllegalArgumentException unused) {
        }
    }
}
