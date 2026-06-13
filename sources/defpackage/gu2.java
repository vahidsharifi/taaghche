package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gu2 {
    private final int dayOfWeek;
    private final int time;

    public gu2(int i, int i2) {
        this.time = i;
        this.dayOfWeek = i2;
    }

    public static /* synthetic */ gu2 copy$default(gu2 gu2Var, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = gu2Var.time;
        }
        if ((i3 & 2) != 0) {
            i2 = gu2Var.dayOfWeek;
        }
        return gu2Var.copy(i, i2);
    }

    public final int component1() {
        return this.time;
    }

    public final int component2() {
        return this.dayOfWeek;
    }

    public final gu2 copy(int i, int i2) {
        return new gu2(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gu2)) {
            return false;
        }
        gu2 gu2Var = (gu2) obj;
        return this.time == gu2Var.time && this.dayOfWeek == gu2Var.dayOfWeek;
    }

    public final int getDayOfWeek() {
        return this.dayOfWeek;
    }

    public final int getTime() {
        return this.time;
    }

    public int hashCode() {
        return (this.time * 31) + this.dayOfWeek;
    }

    public String toString() {
        StringBuilder sbA = p12.a("ReminderBody(time=");
        sbA.append(this.time);
        sbA.append(", dayOfWeek=");
        return ui1.a(sbA, this.dayOfWeek, ')');
    }
}
