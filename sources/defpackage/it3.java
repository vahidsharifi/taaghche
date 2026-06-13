package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;

/* JADX INFO: loaded from: classes3.dex */
public final class it3 implements ej3 {
    @Override // defpackage.ej3
    public final void a(SpannableStringBuilder spannableStringBuilder, ea0 ea0Var, String str, int i, int i2) {
        try {
            if ("super".equals(str)) {
                SuperscriptSpan[] superscriptSpanArr = (SuperscriptSpan[]) spannableStringBuilder.getSpans(i, i2, SuperscriptSpan.class);
                if (superscriptSpanArr == null || superscriptSpanArr.length <= 0) {
                    spannableStringBuilder.setSpan(new SuperscriptSpan(), i, i2, 33);
                    return;
                }
                return;
            }
            if ("sub".equals(str)) {
                SubscriptSpan[] subscriptSpanArr = (SubscriptSpan[]) spannableStringBuilder.getSpans(i, i2, SubscriptSpan.class);
                if (subscriptSpanArr == null || subscriptSpanArr.length <= 0) {
                    spannableStringBuilder.setSpan(new SubscriptSpan(), i, i2, 33);
                }
            }
        } catch (Exception unused) {
        }
    }
}
