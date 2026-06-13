package defpackage;

import androidx.annotation.Nullable;
import defpackage.l40;

/* JADX INFO: loaded from: classes.dex */
public final class sg extends l40 {
    public final l40.a a;
    public final o5 b;

    public sg(l40.a aVar, o5 o5Var) {
        this.a = aVar;
        this.b = o5Var;
    }

    @Override // defpackage.l40
    @Nullable
    public final o5 a() {
        return this.b;
    }

    @Override // defpackage.l40
    @Nullable
    public final l40.a b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l40)) {
            return false;
        }
        l40 l40Var = (l40) obj;
        l40.a aVar = this.a;
        if (aVar != null ? aVar.equals(l40Var.b()) : l40Var.b() == null) {
            o5 o5Var = this.b;
            if (o5Var == null) {
                if (l40Var.a() == null) {
                    return true;
                }
            } else if (o5Var.equals(l40Var.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        l40.a aVar = this.a;
        int iHashCode = ((aVar == null ? 0 : aVar.hashCode()) ^ 1000003) * 1000003;
        o5 o5Var = this.b;
        return iHashCode ^ (o5Var != null ? o5Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("ClientInfo{clientType=");
        sbA.append(this.a);
        sbA.append(", androidClientInfo=");
        sbA.append(this.b);
        sbA.append("}");
        return sbA.toString();
    }
}
