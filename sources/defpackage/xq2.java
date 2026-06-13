package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xq2 extends qx2 {
    public final String b;
    public final long c;
    public final js d;

    public xq2(String str, long j, js jsVar) {
        this.b = str;
        this.c = j;
        this.d = jsVar;
    }

    @Override // defpackage.qx2
    public final long a() {
        return this.c;
    }

    @Override // defpackage.qx2
    public final g22 b() {
        String str = this.b;
        if (str != null) {
            return g22.c(str);
        }
        return null;
    }

    @Override // defpackage.qx2
    public final js g() {
        return this.d;
    }
}
