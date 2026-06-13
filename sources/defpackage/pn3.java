package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class pn3 extends s51 {

    @j83("hasMore")
    private final boolean hasMore;

    @j83("totalCount")
    private final Integer totalCount;

    @j83("transactions")
    private final List<cn3> transactions;

    public /* synthetic */ pn3(boolean z, Integer num, List list, int i, ah0 ah0Var) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : num, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ pn3 copy$default(pn3 pn3Var, boolean z, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = pn3Var.hasMore;
        }
        if ((i & 2) != 0) {
            num = pn3Var.totalCount;
        }
        if ((i & 4) != 0) {
            list = pn3Var.transactions;
        }
        return pn3Var.copy(z, num, list);
    }

    public final boolean component1() {
        return this.hasMore;
    }

    public final Integer component2() {
        return this.totalCount;
    }

    public final List<cn3> component3() {
        return this.transactions;
    }

    public final pn3 copy(boolean z, Integer num, List<cn3> list) {
        return new pn3(z, num, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pn3)) {
            return false;
        }
        pn3 pn3Var = (pn3) obj;
        return this.hasMore == pn3Var.hasMore && kb.a(this.totalCount, pn3Var.totalCount) && kb.a(this.transactions, pn3Var.transactions);
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final Integer getTotalCount() {
        return this.totalCount;
    }

    public final List<cn3> getTransactions() {
        return this.transactions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.hasMore;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        Integer num = this.totalCount;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        List<cn3> list = this.transactions;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA = p12.a("TransactionResponse(hasMore=");
        sbA.append(this.hasMore);
        sbA.append(", totalCount=");
        sbA.append(this.totalCount);
        sbA.append(", transactions=");
        sbA.append(this.transactions);
        sbA.append(')');
        return sbA.toString();
    }

    public pn3(boolean z, Integer num, List<cn3> list) {
        super(0, 0, null, 7, null);
        this.hasMore = z;
        this.totalCount = num;
        this.transactions = list;
    }
}
