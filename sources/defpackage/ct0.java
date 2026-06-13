package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class ct0 implements Comparator<bt0> {
    @Override // java.util.Comparator
    public final int compare(bt0 bt0Var, bt0 bt0Var2) {
        bt0 bt0Var3 = bt0Var2;
        Long l = bt0Var.c;
        if (l == null) {
            return -1;
        }
        Long l2 = bt0Var3.c;
        if (l2 == null) {
            return 1;
        }
        return l2.compareTo(l);
    }
}
