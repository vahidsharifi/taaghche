package defpackage;

import androidx.annotation.NonNull;
import defpackage.oz;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class jc2 extends m {
    public final oz a;
    public final xh0 b;
    public final UUID c;
    public final kc2 d;
    public final Map<String, a> e;

    public static class a {
        public final String a;
        public long b;

        public a(String str) {
            this.a = str;
        }
    }

    public jc2(@NonNull oz ozVar, @NonNull xh0 xh0Var, @NonNull cf1 cf1Var, @NonNull UUID uuid) {
        kc2 kc2Var = new kc2(cf1Var, xh0Var);
        this.e = new HashMap();
        this.a = ozVar;
        this.b = xh0Var;
        this.c = uuid;
        this.d = kc2Var;
    }

    public static String h(@NonNull String str) {
        return th3.a(str, "/one");
    }

    @Override // oz.b
    public final void a(@NonNull String str, oz.a aVar) {
        if (str.endsWith("/one")) {
            return;
        }
        String strH = h(str);
        ((xg0) this.a).a(strH, 50, 2, this.d, aVar);
    }

    @Override // oz.b
    public final void b(@NonNull String str) {
        if (str.endsWith("/one")) {
            return;
        }
        ((xg0) this.a).d(h(str));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.HashMap, java.util.Map<java.lang.String, jv1>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.HashMap, java.util.Map<java.lang.String, jc2$a>] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.HashMap, java.util.Map<java.lang.String, jc2$a>] */
    @Override // oz.b
    public final void d(@NonNull gv1 gv1Var, @NonNull String str, int i) {
        if (((gv1Var instanceof f60) || ((b0) gv1Var).c().isEmpty()) ? false : true) {
            try {
                Collection<f60> collectionB = ((jv1) this.b.a.get(gv1Var.getType())).b();
                for (f60 f60Var : collectionB) {
                    f60Var.k = Long.valueOf(i);
                    a aVar = (a) this.e.get(f60Var.j);
                    if (aVar == null) {
                        aVar = new a(UUID.randomUUID().toString());
                        this.e.put(f60Var.j, aVar);
                    }
                    s23 s23Var = f60Var.m.h;
                    s23Var.b = aVar.a;
                    long j = aVar.b + 1;
                    aVar.b = j;
                    s23Var.c = Long.valueOf(j);
                    s23Var.d = this.c;
                }
                String strH = h(str);
                Iterator it = collectionB.iterator();
                while (it.hasNext()) {
                    ((xg0) this.a).f((f60) it.next(), strH, i);
                }
            } catch (IllegalArgumentException e) {
                e.getMessage();
            }
        }
    }

    @Override // oz.b
    public final boolean e(@NonNull gv1 gv1Var) {
        return ((gv1Var instanceof f60) || ((b0) gv1Var).c().isEmpty()) ? false : true;
    }

    @Override // oz.b
    public final void f(@NonNull String str) {
        if (str.endsWith("/one")) {
            return;
        }
        ((xg0) this.a).g(h(str));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.HashMap, java.util.Map<java.lang.String, jc2$a>] */
    @Override // oz.b
    public final void g(boolean z) {
        if (z) {
            return;
        }
        this.e.clear();
    }
}
