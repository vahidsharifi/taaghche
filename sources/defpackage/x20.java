package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class x20 {
    public int a;
    public long b;

    public x20(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("timeInMillis = ");
        sbA.append(this.a);
        sbA.append(", bytes = ");
        sbA.append(this.b);
        return sbA.toString();
    }
}
