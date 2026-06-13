package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ab3 {
    private final pk0 destination;
    private final String title;

    public ab3(String str, pk0 pk0Var) {
        kb.f(str, "title");
        this.title = str;
        this.destination = pk0Var;
    }

    public static /* synthetic */ ab3 copy$default(ab3 ab3Var, String str, pk0 pk0Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ab3Var.title;
        }
        if ((i & 2) != 0) {
            pk0Var = ab3Var.destination;
        }
        return ab3Var.copy(str, pk0Var);
    }

    public final String component1() {
        return this.title;
    }

    public final pk0 component2() {
        return this.destination;
    }

    public final ab3 copy(String str, pk0 pk0Var) {
        kb.f(str, "title");
        return new ab3(str, pk0Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab3)) {
            return false;
        }
        ab3 ab3Var = (ab3) obj;
        return kb.a(this.title, ab3Var.title) && kb.a(this.destination, ab3Var.destination);
    }

    public final pk0 getDestination() {
        return this.destination;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        pk0 pk0Var = this.destination;
        return iHashCode + (pk0Var == null ? 0 : pk0Var.hashCode());
    }

    public String toString() {
        StringBuilder sbA = p12.a("ShortcutItem(title=");
        sbA.append(this.title);
        sbA.append(", destination=");
        sbA.append(this.destination);
        sbA.append(')');
        return sbA.toString();
    }
}
