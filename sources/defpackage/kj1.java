package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kj1 implements ed<int[]> {
    @Override // defpackage.ed
    public final String e() {
        return "IntegerArrayPool";
    }

    @Override // defpackage.ed
    public final int f() {
        return 4;
    }

    @Override // defpackage.ed
    public final int g(int[] iArr) {
        return iArr.length;
    }

    @Override // defpackage.ed
    public final int[] newArray(int i) {
        return new int[i];
    }
}
