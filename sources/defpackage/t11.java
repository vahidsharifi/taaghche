package defpackage;

import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class t11 {
    public final List<p93> a;
    public final char b;
    public final double c;
    public final String d;
    public final String e;

    public t11(List list, char c, double d, String str, String str2) {
        this.a = list;
        this.b = c;
        this.c = d;
        this.d = str;
        this.e = str2;
    }

    public static int a(char c, String str, String str2) {
        return str2.hashCode() + i0.a(str, (c + 0) * 31, 31);
    }

    public final int hashCode() {
        return a(this.b, this.e, this.d);
    }
}
