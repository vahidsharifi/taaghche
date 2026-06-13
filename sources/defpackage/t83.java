package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class t83 extends sa {
    public final int a = 1116;
    public final String b;

    public t83(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t83)) {
            return false;
        }
        t83 t83Var = (t83) obj;
        return this.a == t83Var.a && kb.a(this.b, t83Var.b);
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbA = p12.a("ServiceProviderColdEvent(requestCode=");
        sbA.append(this.a);
        sbA.append(", serviceProvider=");
        return b7.a(sbA, this.b, ')');
    }
}
