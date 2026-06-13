package defpackage;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;

/* JADX INFO: loaded from: classes3.dex */
public final class l50 implements ej3 {
    public int a;

    @Override // defpackage.ej3
    public final void a(SpannableStringBuilder spannableStringBuilder, ea0 ea0Var, String str, int i, int i2) {
        if (str != null) {
            this.a = Color.parseColor(str);
        } else {
            this.a = ea0Var.n;
        }
        try {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.a), i, i2, 33);
        } catch (IllegalArgumentException unused) {
        }
    }
}
