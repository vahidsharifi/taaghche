package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes3.dex */
public final class e40 implements ke1 {
    public jg1 a;
    public String f;
    public boolean i;
    public List<ke1> m;
    public f40 l = new f40();
    public Set<kg1> n = new HashSet();
    public Set<kg1> o = new HashSet();
    public List<String> b = Arrays.asList("script,style".toLowerCase().split(","));
    public boolean c = true;
    public int d = 3;
    public boolean e = true;
    public boolean g = true;
    public boolean h = true;
    public boolean j = true;
    public String k = "=";

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public e40() {
        this.n.clear();
        Set<kg1> set = this.n;
        cj3 cj3Var = cj3.a;
        set.add(cj3Var);
        this.o.clear();
        this.f = "self";
        this.l.a.clear();
        this.n.clear();
        this.n.add(cj3Var);
        this.a = ie1.b;
        this.m = new ArrayList();
        this.i = true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ke1>] */
    @Override // defpackage.ke1
    public final void a(kg1 kg1Var, aj3 aj3Var) {
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((ke1) it.next()).a(kg1Var, aj3Var);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ke1>] */
    @Override // defpackage.ke1
    public final void b(boolean z, aj3 aj3Var, gt0 gt0Var) {
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((ke1) it.next()).b(z, aj3Var, gt0Var);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ke1>] */
    @Override // defpackage.ke1
    public final void c(aj3 aj3Var) {
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((ke1) it.next()).c(aj3Var);
        }
    }

    public final void d(Set set) {
        StringTokenizer stringTokenizer = new StringTokenizer("script,title", ",");
        while (stringTokenizer.hasMoreTokens()) {
            set.add(new dj3(stringTokenizer.nextToken().trim().toLowerCase()));
        }
    }
}
