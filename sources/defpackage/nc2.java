package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class nc2 {
    public final je1 a;
    public fj3 c;
    public List<fj3> b = new ArrayList();
    public Set<String> d = new HashSet();

    public nc2(je1 je1Var) {
        this.a = je1Var;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList, java.util.List<fj3>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    public final void a(String str, zi3 zi3Var, int i, d40 d40Var) {
        fj3 fj3Var = new fj3(i, str, zi3Var);
        this.c = fj3Var;
        this.b.add(fj3Var);
        this.d.add(str);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<fj3>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    public final fj3 b(String str, d40 d40Var) {
        boolean z;
        if (str != null) {
            ?? r1 = this.b;
            ListIterator listIterator = r1.listIterator(r1.size());
            zi3 zi3VarH = this.a.h(str, d40Var);
            while (listIterator.hasPrevious()) {
                if (Thread.currentThread().isInterrupted()) {
                    this.a.getClass();
                    return null;
                }
                fj3 fj3Var = (fj3) listIterator.previous();
                if (str.equals(fj3Var.b)) {
                    return fj3Var;
                }
                if (zi3VarH != null) {
                    String str2 = fj3Var.b;
                    Iterator it = zi3VarH.k.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (str2.equals((String) it.next())) {
                            z = true;
                            break;
                        }
                    }
                    if (z) {
                        break;
                    }
                }
            }
        }
        return null;
    }
}
