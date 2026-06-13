package defpackage;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hn1 {
    public final fn1 a() {
        if (this instanceof fn1) {
            return (fn1) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    public final jn1 b() {
        if (this instanceof jn1) {
            return (jn1) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public final kn1 c() {
        if (this instanceof kn1) {
            return (kn1) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public long d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            rn1 rn1Var = new rn1(stringWriter);
            rn1Var.f = true;
            ug1.l(this, rn1Var);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
