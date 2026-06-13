package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class kl1 {
    private final boolean hasMore;
    private final String nextOffset;
    private final List<jl1> prizes;
    private final int totalPrizeCount;

    public kl1(List<jl1> list, boolean z, String str, int i) {
        kb.f(list, "prizes");
        kb.f(str, "nextOffset");
        this.prizes = list;
        this.hasMore = z;
        this.nextOffset = str;
        this.totalPrizeCount = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ kl1 copy$default(kl1 kl1Var, List list, boolean z, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = kl1Var.prizes;
        }
        if ((i2 & 2) != 0) {
            z = kl1Var.hasMore;
        }
        if ((i2 & 4) != 0) {
            str = kl1Var.nextOffset;
        }
        if ((i2 & 8) != 0) {
            i = kl1Var.totalPrizeCount;
        }
        return kl1Var.copy(list, z, str, i);
    }

    public final List<jl1> component1() {
        return this.prizes;
    }

    public final boolean component2() {
        return this.hasMore;
    }

    public final String component3() {
        return this.nextOffset;
    }

    public final int component4() {
        return this.totalPrizeCount;
    }

    public final kl1 copy(List<jl1> list, boolean z, String str, int i) {
        kb.f(list, "prizes");
        kb.f(str, "nextOffset");
        return new kl1(list, z, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl1)) {
            return false;
        }
        kl1 kl1Var = (kl1) obj;
        return kb.a(this.prizes, kl1Var.prizes) && this.hasMore == kl1Var.hasMore && kb.a(this.nextOffset, kl1Var.nextOffset) && this.totalPrizeCount == kl1Var.totalPrizeCount;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextOffset() {
        return this.nextOffset;
    }

    public final List<jl1> getPrizes() {
        return this.prizes;
    }

    public final int getTotalPrizeCount() {
        return this.totalPrizeCount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = this.prizes.hashCode() * 31;
        boolean z = this.hasMore;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return i0.a(this.nextOffset, (iHashCode + r1) * 31, 31) + this.totalPrizeCount;
    }

    public String toString() {
        StringBuilder sbA = p12.a("InvitationPrizesResponse(prizes=");
        sbA.append(this.prizes);
        sbA.append(", hasMore=");
        sbA.append(this.hasMore);
        sbA.append(", nextOffset=");
        sbA.append(this.nextOffset);
        sbA.append(", totalPrizeCount=");
        return ui1.a(sbA, this.totalPrizeCount, ')');
    }
}
