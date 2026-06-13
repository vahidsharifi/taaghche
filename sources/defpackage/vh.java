package defpackage;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;

/* JADX INFO: loaded from: classes3.dex */
public final class vh implements ej3 {
    public String a = "#fff";

    @Override // defpackage.ej3
    public final void a(SpannableStringBuilder spannableStringBuilder, ea0 ea0Var, String str, int i, int i2) {
        if (str != null) {
            this.a = str;
        }
        try {
            String string = this.a;
            if (string.length() == 4 && string.startsWith("#")) {
                StringBuilder sb = new StringBuilder("#");
                for (int i3 = 1; i3 < string.length(); i3++) {
                    sb.append(string.charAt(i3));
                    sb.append(string.charAt(i3));
                }
                string = sb.toString();
            }
            spannableStringBuilder.setSpan(new BackgroundColorSpan(Integer.valueOf(Color.parseColor(string)).intValue()), i, i2, 33);
        } catch (IllegalArgumentException unused) {
        }
    }
}
