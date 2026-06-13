package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ih extends s51 {
    private final List<gh> avatars;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih(List<gh> list) {
        super(0, 0, null, 7, null);
        kb.f(list, "avatars");
        this.avatars = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ih copy$default(ih ihVar, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = ihVar.avatars;
        }
        return ihVar.copy(list);
    }

    public final List<gh> component1() {
        return this.avatars;
    }

    public final ih copy(List<gh> list) {
        kb.f(list, "avatars");
        return new ih(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ih) && kb.a(this.avatars, ((ih) obj).avatars);
    }

    public final List<gh> getAvatars() {
        return this.avatars;
    }

    public int hashCode() {
        return this.avatars.hashCode();
    }

    public String toString() {
        StringBuilder sbA = p12.a("AvatarResponse(avatars=");
        sbA.append(this.avatars);
        sbA.append(')');
        return sbA.toString();
    }
}
