package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class y81 extends sa {
    public final ArrayList<ab3> a;
    public final boolean b = true;

    public y81(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y81)) {
            return false;
        }
        y81 y81Var = (y81) obj;
        return kb.a(this.a, y81Var.a) && this.b == y81Var.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        ArrayList<ab3> arrayList = this.a;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("HeaderShortcutItemsResponseColdEvent(items=");
        sbA.append(this.a);
        sbA.append(", success=");
        return p0.b(sbA, this.b, ')');
    }
}
