package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class dw2 {
    public static dw2 c(g22 g22Var, byte[] bArr) {
        int length = bArr.length;
        ps3.e(bArr.length, 0, length);
        return new bw2(g22Var, length, bArr);
    }

    public long a() {
        return -1L;
    }

    public abstract g22 b();

    public abstract void d(is isVar);
}
