package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wk0 {
    public final String a;
    public final float b;

    public wk0(String str, float f) {
        this.a = str;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk0)) {
            return false;
        }
        wk0 wk0Var = (wk0) obj;
        return kb.a(this.a, wk0Var.a) && kb.a(Float.valueOf(this.b), Float.valueOf(wk0Var.b));
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("DialogItem(name=");
        sbA.append(this.a);
        sbA.append(", value=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
