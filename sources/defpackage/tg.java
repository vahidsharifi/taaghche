package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class tg extends ub0 {
    public final Context a;
    public final m40 b;
    public final m40 c;
    public final String d;

    public tg(Context context, m40 m40Var, m40 m40Var2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.a = context;
        if (m40Var == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.b = m40Var;
        if (m40Var2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.c = m40Var2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = str;
    }

    @Override // defpackage.ub0
    public final Context a() {
        return this.a;
    }

    @Override // defpackage.ub0
    @NonNull
    public final String b() {
        return this.d;
    }

    @Override // defpackage.ub0
    public final m40 c() {
        return this.c;
    }

    @Override // defpackage.ub0
    public final m40 d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ub0)) {
            return false;
        }
        ub0 ub0Var = (ub0) obj;
        return this.a.equals(ub0Var.a()) && this.b.equals(ub0Var.d()) && this.c.equals(ub0Var.c()) && this.d.equals(ub0Var.b());
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("CreationContext{applicationContext=");
        sbA.append(this.a);
        sbA.append(", wallClock=");
        sbA.append(this.b);
        sbA.append(", monotonicClock=");
        sbA.append(this.c);
        sbA.append(", backendName=");
        return h0.a(sbA, this.d, "}");
    }
}
