package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ql3 extends p51 {
    private final fq2 readingTime;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql3(fq2 fq2Var) {
        super(null, null, 0L, null, null, null, null, null, null, null, null, null, 4095, null);
        kb.f(fq2Var, "readingTime");
        this.readingTime = fq2Var;
    }

    public static /* synthetic */ ql3 copy$default(ql3 ql3Var, fq2 fq2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            fq2Var = ql3Var.readingTime;
        }
        return ql3Var.copy(fq2Var);
    }

    public final fq2 component1() {
        return this.readingTime;
    }

    public final ql3 copy(fq2 fq2Var) {
        kb.f(fq2Var, "readingTime");
        return new ql3(fq2Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ql3) && kb.a(this.readingTime, ((ql3) obj).readingTime);
    }

    public final fq2 getReadingTime() {
        return this.readingTime;
    }

    public int hashCode() {
        return this.readingTime.hashCode();
    }

    public String toString() {
        StringBuilder sbA = p12.a("TodayReadingReportResponse(readingTime=");
        sbA.append(this.readingTime);
        sbA.append(')');
        return sbA.toString();
    }
}
