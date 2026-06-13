package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ak2 {
    public int a;
    public long b;
    public int c;

    public ak2(int i, long j, int i2) {
        this.a = i;
        this.b = j;
        this.c = i2;
    }

    public final int a(int i, long j, int i2) {
        int i3 = this.a;
        if (i3 > i) {
            return 1;
        }
        if (i3 < i) {
            return -1;
        }
        long j2 = this.b;
        if (j2 > j) {
            return 1;
        }
        if (j2 < j) {
            return -1;
        }
        int i4 = this.c;
        if (i4 > i2) {
            return 1;
        }
        return i4 < i2 ? -1 : 0;
    }

    public final int b(ak2 ak2Var) {
        int i = this.a;
        int i2 = ak2Var.a;
        if (i > i2) {
            return 1;
        }
        if (i < i2) {
            return -1;
        }
        long j = this.b;
        long j2 = ak2Var.b;
        if (j > j2) {
            return 1;
        }
        if (j < j2) {
            return -1;
        }
        int i3 = this.c;
        int i4 = ak2Var.c;
        if (i3 > i4) {
            return 1;
        }
        return i3 < i4 ? -1 : 0;
    }
}
