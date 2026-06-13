package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class wn3 {
    public List<x20> a = new LinkedList();
    public int b = 0;
    public long c = 0;
    public long d = 0;

    static {
        f72.b("TransferRateCalculator");
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.LinkedList, java.util.List<x20>] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.LinkedList, java.util.List<x20>] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.LinkedList, java.util.List<x20>] */
    public final void a(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.d;
        int i = j2 == 0 ? 0 : (int) (jCurrentTimeMillis - j2);
        this.d = jCurrentTimeMillis;
        x20 x20Var = new x20(i, j);
        this.a.add(x20Var);
        int i2 = x20Var.a;
        long j3 = x20Var.b;
        int i3 = this.b + i2;
        this.b = i3;
        this.c += j3;
        if (i3 > 3000) {
            int i4 = i3 - 3000;
            ListIterator listIterator = this.a.listIterator(0);
            x20 x20Var2 = (x20) listIterator.next();
            while (i4 > 0 && x20Var2.a <= i4) {
                listIterator.remove();
                int i5 = x20Var2.a;
                long j4 = x20Var2.b;
                int i6 = this.b - i5;
                this.b = i6;
                this.c -= j4;
                i4 = i6 - 3000;
                listIterator.hasPrevious();
                x20Var2 = (x20) listIterator.next();
            }
            if (i4 > 0) {
                long j5 = i4;
                long jRound = Math.round((j5 * x20Var2.b) / x20Var2.a);
                x20Var2.b -= jRound;
                x20Var2.a = (int) (((long) x20Var2.a) - j5);
                this.b -= i4;
                this.c -= jRound;
            }
            this.a.size();
            Iterator<x20> it = this.a.iterator();
            while (it.hasNext()) {
                int i7 = it.next().a;
            }
        }
    }
}
