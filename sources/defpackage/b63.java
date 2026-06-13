package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class b63 {
    public ArrayList<a> a = new ArrayList<>();

    public static class a {
        public w53 a;
        public v53 b;
        public int c = 10;
        public int d = 0;

        public a(w53 w53Var) {
            this.a = w53Var;
        }

        public final void a(int i) {
            if (i == 400) {
                this.d++;
            }
            this.c = i;
        }

        public final String toString() {
            StringBuilder sbA = p12.a("SegmentBundle [info=");
            sbA.append(this.a);
            sbA.append(", downloaderState=");
            sbA.append(this.c);
            sbA.append(", downloaderFailCount=");
            return o12.a(sbA, this.d, "]");
        }
    }

    public final boolean a(int i) {
        Iterator<a> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().c == i) {
                return true;
            }
        }
        return false;
    }

    public final boolean b() {
        Iterator<a> it = this.a.iterator();
        while (it.hasNext()) {
            if (v53.n(it.next().c)) {
                return true;
            }
        }
        return false;
    }

    public final a c(v53 v53Var) {
        return this.a.get(v53Var.i - 1);
    }
}
