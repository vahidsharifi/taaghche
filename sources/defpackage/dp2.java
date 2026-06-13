package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class dp2 extends s51 {
    private final boolean hasMore;
    private final List<tl1> items;
    private final String nextOffset;
    private final long subscriptionExpirationTime;
    private final int totalItems;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp2(List<tl1> list, long j, String str, boolean z, int i) {
        super(0, 0, null, 7, null);
        kb.f(list, FirebaseAnalytics.Param.ITEMS);
        kb.f(str, "nextOffset");
        this.items = list;
        this.subscriptionExpirationTime = j;
        this.nextOffset = str;
        this.hasMore = z;
        this.totalItems = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ dp2 copy$default(dp2 dp2Var, List list, long j, String str, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = dp2Var.items;
        }
        if ((i2 & 2) != 0) {
            j = dp2Var.subscriptionExpirationTime;
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            str = dp2Var.nextOffset;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            z = dp2Var.hasMore;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            i = dp2Var.totalItems;
        }
        return dp2Var.copy(list, j2, str2, z2, i);
    }

    public final List<tl1> component1() {
        return this.items;
    }

    public final long component2() {
        return this.subscriptionExpirationTime;
    }

    public final String component3() {
        return this.nextOffset;
    }

    public final boolean component4() {
        return this.hasMore;
    }

    public final int component5() {
        return this.totalItems;
    }

    public final dp2 copy(List<tl1> list, long j, String str, boolean z, int i) {
        kb.f(list, FirebaseAnalytics.Param.ITEMS);
        kb.f(str, "nextOffset");
        return new dp2(list, j, str, z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp2)) {
            return false;
        }
        dp2 dp2Var = (dp2) obj;
        return kb.a(this.items, dp2Var.items) && this.subscriptionExpirationTime == dp2Var.subscriptionExpirationTime && kb.a(this.nextOffset, dp2Var.nextOffset) && this.hasMore == dp2Var.hasMore && this.totalItems == dp2Var.totalItems;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<tl1> getItems() {
        return this.items;
    }

    public final String getNextOffset() {
        return this.nextOffset;
    }

    public final long getSubscriptionExpirationTime() {
        return this.subscriptionExpirationTime;
    }

    public final int getTotalItems() {
        return this.totalItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        long j = this.subscriptionExpirationTime;
        int iA = i0.a(this.nextOffset, (iHashCode + ((int) (j ^ (j >>> 32)))) * 31, 31);
        boolean z = this.hasMore;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iA + r1) * 31) + this.totalItems;
    }

    public String toString() {
        StringBuilder sbA = p12.a("ReadingDeskBooksResponse(items=");
        sbA.append(this.items);
        sbA.append(", subscriptionExpirationTime=");
        sbA.append(this.subscriptionExpirationTime);
        sbA.append(", nextOffset=");
        sbA.append(this.nextOffset);
        sbA.append(", hasMore=");
        sbA.append(this.hasMore);
        sbA.append(", totalItems=");
        return ui1.a(sbA, this.totalItems, ')');
    }
}
