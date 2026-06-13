package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class eu2 extends fc {
    public final int a;
    public final boolean b;

    public eu2(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu2)) {
            return false;
        }
        eu2 eu2Var = (eu2) obj;
        return this.a == eu2Var.a && this.b == eu2Var.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int i = this.a * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return i + r1;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("ReminderAlarmFiredHotEvent(alarmId=");
        sbA.append(this.a);
        sbA.append(", isRepeating=");
        return p0.b(sbA, this.b, ')');
    }
}
