package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ah3 extends ha3<Integer> implements ue3<Integer> {
    public ah3(int i) {
        super(1, Integer.MAX_VALUE, gs.DROP_OLDEST);
        c(Integer.valueOf(i));
    }

    public final boolean w(int i) {
        boolean zC;
        synchronized (this) {
            Object[] objArr = this.h;
            kb.c(objArr);
            zC = c(Integer.valueOf(((Number) objArr[(objArr.length - 1) & ((int) ((this.i + ((long) ((int) ((p() + ((long) this.k)) - this.i)))) - 1))]).intValue() + i));
        }
        return zC;
    }
}
