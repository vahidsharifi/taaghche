package defpackage;

import android.text.SpannableStringBuilder;

/* JADX INFO: loaded from: classes3.dex */
public final class je3 {
    public String a;
    public String b;
    public int c;
    public int d;

    public je3(String str, String str2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<java.lang.String, ej3>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.HashMap, java.util.Map<java.lang.String, ej3>] */
    public final void a(jg3 jg3Var, SpannableStringBuilder spannableStringBuilder) {
        String str = this.a;
        String str2 = this.b;
        int i = this.c;
        int i2 = this.d;
        try {
            if (jg3.c.containsKey(str.toLowerCase())) {
                ((ej3) jg3.c.get(str)).a(spannableStringBuilder, jg3Var.b, str2, i, i2);
            } else {
                jg3Var.a.b(new je3(str, str2, i, i2));
            }
        } catch (Exception unused) {
        }
    }

    public final boolean b() {
        return this.a.equals("font-weight") || this.a.equals("font-style");
    }
}
