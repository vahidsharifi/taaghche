package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class x83 {
    private final String session;
    private final long timestamp;

    public x83(long j, String str) {
        this.timestamp = j;
        this.session = str;
    }

    public static /* synthetic */ x83 copy$default(x83 x83Var, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = x83Var.timestamp;
        }
        if ((i & 2) != 0) {
            str = x83Var.session;
        }
        return x83Var.copy(j, str);
    }

    public final long component1() {
        return this.timestamp;
    }

    public final String component2() {
        return this.session;
    }

    public final x83 copy(long j, String str) {
        return new x83(j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x83)) {
            return false;
        }
        x83 x83Var = (x83) obj;
        return this.timestamp == x83Var.timestamp && kb.a(this.session, x83Var.session);
    }

    public final String getSession() {
        return this.session;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        long j = this.timestamp;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.session;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sbA = p12.a("SessionInfo(timestamp=");
        sbA.append(this.timestamp);
        sbA.append(", session=");
        return b7.a(sbA, this.session, ')');
    }
}
