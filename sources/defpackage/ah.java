package defpackage;

import androidx.annotation.Nullable;
import defpackage.l82;

/* JADX INFO: loaded from: classes.dex */
public final class ah extends l82 {
    public final l82.b a;
    public final l82.a b;

    public ah(l82.b bVar, l82.a aVar) {
        this.a = bVar;
        this.b = aVar;
    }

    @Override // defpackage.l82
    @Nullable
    public final l82.a a() {
        return this.b;
    }

    @Override // defpackage.l82
    @Nullable
    public final l82.b b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l82)) {
            return false;
        }
        l82 l82Var = (l82) obj;
        l82.b bVar = this.a;
        if (bVar != null ? bVar.equals(l82Var.b()) : l82Var.b() == null) {
            l82.a aVar = this.b;
            if (aVar == null) {
                if (l82Var.a() == null) {
                    return true;
                }
            } else if (aVar.equals(l82Var.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        l82.b bVar = this.a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        l82.a aVar = this.b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("NetworkConnectionInfo{networkType=");
        sbA.append(this.a);
        sbA.append(", mobileSubtype=");
        sbA.append(this.b);
        sbA.append("}");
        return sbA.toString();
    }
}
