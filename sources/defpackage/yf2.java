package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class yf2 {
    public static final List<yf2> d = new ArrayList();
    public Object a;
    public xg3 b;
    public yf2 c;

    public yf2(Object obj, xg3 xg3Var) {
        this.a = obj;
        this.b = xg3Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<yf2>] */
    public static yf2 a(xg3 xg3Var, Object obj) {
        ?? r0 = d;
        synchronized (r0) {
            int size = r0.size();
            if (size <= 0) {
                return new yf2(obj, xg3Var);
            }
            yf2 yf2Var = (yf2) r0.remove(size - 1);
            yf2Var.a = obj;
            yf2Var.b = xg3Var;
            yf2Var.c = null;
            return yf2Var;
        }
    }
}
