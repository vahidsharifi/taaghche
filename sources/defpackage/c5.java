package defpackage;

import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes3.dex */
public final class c5 implements ej3 {
    public String a = TtmlNode.RIGHT;

    @Override // defpackage.ej3
    public final void a(SpannableStringBuilder spannableStringBuilder, ea0 ea0Var, String str, int i, int i2) {
        if (!ea0Var.b) {
            this.a = TtmlNode.LEFT;
        }
        if (str != null) {
            this.a = str;
        }
        try {
            Object b5Var = null;
            int iB = t6.b(ad0.f(this.a.trim().toUpperCase()));
            if (iB == 0) {
                b5Var = ea0Var.b ? new b5() : new a5();
            } else if (iB == 1) {
                b5Var = new ny();
            } else if (iB == 2) {
                b5Var = ea0Var.b ? new a5() : new b5();
            }
            spannableStringBuilder.setSpan(b5Var, i, i2, 33);
        } catch (IllegalArgumentException e) {
            e.getMessage();
        }
    }
}
