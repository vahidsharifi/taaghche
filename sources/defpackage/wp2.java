package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class wp2 {
    private final boolean enableReminder;
    private final List<gu2> readingReminders;

    public wp2(List<gu2> list, boolean z) {
        kb.f(list, "readingReminders");
        this.readingReminders = list;
        this.enableReminder = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ wp2 copy$default(wp2 wp2Var, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = wp2Var.readingReminders;
        }
        if ((i & 2) != 0) {
            z = wp2Var.enableReminder;
        }
        return wp2Var.copy(list, z);
    }

    public final List<gu2> component1() {
        return this.readingReminders;
    }

    public final boolean component2() {
        return this.enableReminder;
    }

    public final wp2 copy(List<gu2> list, boolean z) {
        kb.f(list, "readingReminders");
        return new wp2(list, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wp2)) {
            return false;
        }
        wp2 wp2Var = (wp2) obj;
        return kb.a(this.readingReminders, wp2Var.readingReminders) && this.enableReminder == wp2Var.enableReminder;
    }

    public final boolean getEnableReminder() {
        return this.enableReminder;
    }

    public final List<gu2> getReadingReminders() {
        return this.readingReminders;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.readingReminders.hashCode() * 31;
        boolean z = this.enableReminder;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        StringBuilder sbA = p12.a("ReadingReminderUpdateBody(readingReminders=");
        sbA.append(this.readingReminders);
        sbA.append(", enableReminder=");
        return p0.b(sbA, this.enableReminder, ')');
    }
}
