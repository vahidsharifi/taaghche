package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class jn1 extends hn1 {
    public final ot1<String, hn1> a = new ot1<>();

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof jn1) && ((jn1) obj).a.equals(this.a));
    }

    public final void f(String str, hn1 hn1Var) {
        ot1<String, hn1> ot1Var = this.a;
        if (hn1Var == null) {
            hn1Var = in1.a;
        }
        ot1Var.put(str, hn1Var);
    }

    public final void g(String str, Boolean bool) {
        f(str, bool == null ? in1.a : new kn1(bool));
    }

    public final void h(String str, Number number) {
        f(str, number == null ? in1.a : new kn1(number));
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void i(String str, String str2) {
        f(str, str2 == null ? in1.a : new kn1(str2));
    }

    public final Set<Map.Entry<String, hn1>> j() {
        return this.a.entrySet();
    }

    public final hn1 k(String str) {
        return this.a.get(str);
    }

    public final boolean l(String str) {
        return this.a.containsKey(str);
    }
}
