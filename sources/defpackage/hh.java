package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hh {
    private final int avatarId;

    public hh(int i) {
        this.avatarId = i;
    }

    public static /* synthetic */ hh copy$default(hh hhVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hhVar.avatarId;
        }
        return hhVar.copy(i);
    }

    public final int component1() {
        return this.avatarId;
    }

    public final hh copy(int i) {
        return new hh(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hh) && this.avatarId == ((hh) obj).avatarId;
    }

    public final int getAvatarId() {
        return this.avatarId;
    }

    public int hashCode() {
        return this.avatarId;
    }

    public String toString() {
        return ui1.a(p12.a("AvatarRequest(avatarId="), this.avatarId, ')');
    }
}
