package defpackage;

import android.text.SpannableString;

/* JADX INFO: loaded from: classes2.dex */
public final class on {
    public ry0 a;
    public String b;
    public String c;
    public SpannableString d;
    public int e;
    public boolean f;

    public on(ry0 ry0Var, String str, String str2, SpannableString spannableString, int i, boolean z) {
        kb.f(str, "title");
        kb.f(str2, "centerText");
        this.a = ry0Var;
        this.b = str;
        this.c = str2;
        this.d = spannableString;
        this.e = i;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof on)) {
            return false;
        }
        on onVar = (on) obj;
        return kb.a(this.a, onVar.a) && kb.a(this.b, onVar.b) && kb.a(this.c, onVar.c) && kb.a(this.d, onVar.d) && this.e == onVar.e && this.f == onVar.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int hashCode() {
        ry0 ry0Var = this.a;
        int iHashCode = (((this.d.hashCode() + i0.a(this.c, i0.a(this.b, (ry0Var == null ? 0 : ry0Var.hashCode()) * 31, 31), 31)) * 31) + this.e) * 31;
        boolean z = this.f;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return iHashCode + r0;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("BookDetailsMetadataModel(filters=");
        sbA.append(this.a);
        sbA.append(", title=");
        sbA.append(this.b);
        sbA.append(", centerText=");
        sbA.append(this.c);
        sbA.append(", bottomText=");
        sbA.append((Object) this.d);
        sbA.append(", iconId=");
        sbA.append(this.e);
        sbA.append(", isToc=");
        return p0.b(sbA, this.f, ')');
    }
}
