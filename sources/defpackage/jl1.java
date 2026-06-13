package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes3.dex */
public final class jl1 {
    private final String activationTitle;
    private final String coupon;
    private final String description;
    private final int expirationStatus;
    private final int id;
    private boolean isUsed;
    private final String persianExpirationDate;
    private final int points;
    private final int type;

    public jl1(int i, String str, String str2, int i2, String str3, String str4, boolean z, int i3, int i4) {
        kb.f(str, "description");
        kb.f(str2, "persianExpirationDate");
        kb.f(str3, "activationTitle");
        kb.f(str4, FirebaseAnalytics.Param.COUPON);
        this.id = i;
        this.description = str;
        this.persianExpirationDate = str2;
        this.type = i2;
        this.activationTitle = str3;
        this.coupon = str4;
        this.isUsed = z;
        this.points = i3;
        this.expirationStatus = i4;
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.description;
    }

    public final String component3() {
        return this.persianExpirationDate;
    }

    public final int component4() {
        return this.type;
    }

    public final String component5() {
        return this.activationTitle;
    }

    public final String component6() {
        return this.coupon;
    }

    public final boolean component7() {
        return this.isUsed;
    }

    public final int component8() {
        return this.points;
    }

    public final int component9() {
        return this.expirationStatus;
    }

    public final jl1 copy(int i, String str, String str2, int i2, String str3, String str4, boolean z, int i3, int i4) {
        kb.f(str, "description");
        kb.f(str2, "persianExpirationDate");
        kb.f(str3, "activationTitle");
        kb.f(str4, FirebaseAnalytics.Param.COUPON);
        return new jl1(i, str, str2, i2, str3, str4, z, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl1)) {
            return false;
        }
        jl1 jl1Var = (jl1) obj;
        return this.id == jl1Var.id && kb.a(this.description, jl1Var.description) && kb.a(this.persianExpirationDate, jl1Var.persianExpirationDate) && this.type == jl1Var.type && kb.a(this.activationTitle, jl1Var.activationTitle) && kb.a(this.coupon, jl1Var.coupon) && this.isUsed == jl1Var.isUsed && this.points == jl1Var.points && this.expirationStatus == jl1Var.expirationStatus;
    }

    public final String getActivationTitle() {
        return this.activationTitle;
    }

    public final String getCoupon() {
        return this.coupon;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getExpirationStatus() {
        return this.expirationStatus;
    }

    public final int getId() {
        return this.id;
    }

    public final String getPersianExpirationDate() {
        return this.persianExpirationDate;
    }

    public final int getPoints() {
        return this.points;
    }

    public final int getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iA = i0.a(this.coupon, i0.a(this.activationTitle, (i0.a(this.persianExpirationDate, i0.a(this.description, this.id * 31, 31), 31) + this.type) * 31, 31), 31);
        boolean z = this.isUsed;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((((iA + r1) * 31) + this.points) * 31) + this.expirationStatus;
    }

    public final boolean isUsed() {
        return this.isUsed;
    }

    public final void setUsed(boolean z) {
        this.isUsed = z;
    }

    public String toString() {
        StringBuilder sbA = p12.a("InvitationPrize(id=");
        sbA.append(this.id);
        sbA.append(", description=");
        sbA.append(this.description);
        sbA.append(", persianExpirationDate=");
        sbA.append(this.persianExpirationDate);
        sbA.append(", type=");
        sbA.append(this.type);
        sbA.append(", activationTitle=");
        sbA.append(this.activationTitle);
        sbA.append(", coupon=");
        sbA.append(this.coupon);
        sbA.append(", isUsed=");
        sbA.append(this.isUsed);
        sbA.append(", points=");
        sbA.append(this.points);
        sbA.append(", expirationStatus=");
        return ui1.a(sbA, this.expirationStatus, ')');
    }
}
