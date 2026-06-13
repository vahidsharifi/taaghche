package defpackage;

import defpackage.x13;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ch extends x13 {
    public final m40 a;
    public final Map<uk2, x13.a> b;

    public ch(m40 m40Var, Map<uk2, x13.a> map) {
        if (m40Var == null) {
            throw new NullPointerException("Null clock");
        }
        this.a = m40Var;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.b = map;
    }

    @Override // defpackage.x13
    public final m40 a() {
        return this.a;
    }

    @Override // defpackage.x13
    public final Map<uk2, x13.a> c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x13)) {
            return false;
        }
        x13 x13Var = (x13) obj;
        return this.a.equals(x13Var.a()) && this.b.equals(x13Var.c());
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("SchedulerConfig{clock=");
        sbA.append(this.a);
        sbA.append(", values=");
        sbA.append(this.b);
        sbA.append("}");
        return sbA.toString();
    }
}
