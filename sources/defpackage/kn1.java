package defpackage;

import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class kn1 extends hn1 {
    public final Serializable a;

    public kn1(Boolean bool) {
        bool.getClass();
        this.a = bool;
    }

    public static boolean h(kn1 kn1Var) {
        Serializable serializable = kn1Var.a;
        if (serializable instanceof Number) {
            Number number = (Number) serializable;
            if ((number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.hn1
    public final long d() {
        return this.a instanceof Number ? g().longValue() : Long.parseLong(e());
    }

    @Override // defpackage.hn1
    public final String e() {
        Serializable serializable = this.a;
        return serializable instanceof Number ? g().toString() : serializable instanceof Boolean ? ((Boolean) serializable).toString() : (String) serializable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kn1.class != obj.getClass()) {
            return false;
        }
        kn1 kn1Var = (kn1) obj;
        if (this.a == null) {
            return kn1Var.a == null;
        }
        if (h(this) && h(kn1Var)) {
            return g().longValue() == kn1Var.g().longValue();
        }
        Serializable serializable = this.a;
        if (!(serializable instanceof Number) || !(kn1Var.a instanceof Number)) {
            return serializable.equals(kn1Var.a);
        }
        double dDoubleValue = g().doubleValue();
        double dDoubleValue2 = kn1Var.g().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public final boolean f() {
        Serializable serializable = this.a;
        return serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(e());
    }

    public final Number g() {
        Serializable serializable = this.a;
        return serializable instanceof String ? new aq1((String) serializable) : (Number) serializable;
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        if (this.a == null) {
            return 31;
        }
        if (h(this)) {
            jDoubleToLongBits = g().longValue();
        } else {
            Serializable serializable = this.a;
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(g().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public kn1(Number number) {
        number.getClass();
        this.a = number;
    }

    public kn1(String str) {
        str.getClass();
        this.a = str;
    }
}
