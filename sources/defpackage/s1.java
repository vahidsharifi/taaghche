package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 {
    private final int PrizeId;

    public s1(int i) {
        this.PrizeId = i;
    }

    public static /* synthetic */ s1 copy$default(s1 s1Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = s1Var.PrizeId;
        }
        return s1Var.copy(i);
    }

    public final int component1() {
        return this.PrizeId;
    }

    public final s1 copy(int i) {
        return new s1(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s1) && this.PrizeId == ((s1) obj).PrizeId;
    }

    public final int getPrizeId() {
        return this.PrizeId;
    }

    public int hashCode() {
        return this.PrizeId;
    }

    public String toString() {
        return ui1.a(p12.a("ActivePrizeRequest(PrizeId="), this.PrizeId, ')');
    }
}
