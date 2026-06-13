package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: loaded from: classes3.dex */
public final class je1 {
    public e40 a;
    public f40 b;

    public je1() {
        e40 e40Var = new e40();
        this.a = e40Var;
        if (e40Var.a == null) {
            e40Var.a = ie1.b;
        }
    }

    public final void a(aj3 aj3Var, Map<String, String> map) {
        Map<String, String> mapH = aj3Var.h();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!mapH.containsKey(key)) {
                aj3Var.b(key, entry.getValue());
            }
        }
    }

    public final void b(zi3 zi3Var, aj3 aj3Var, d40 d40Var) {
        if (zi3Var != null) {
            int i = zi3Var.i;
            if (!(i == 2)) {
                if (!(i == 2 || i == 1) || !d40Var.a || d40Var.b) {
                    return;
                }
            }
            d40Var.c.add(aj3Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x034a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.ArrayList, java.util.List<jk>] */
    /* JADX WARN: Type inference failed for: r14v16, types: [java.util.HashSet, java.util.Set<aj3>] */
    /* JADX WARN: Type inference failed for: r14v21, types: [java.util.ArrayList, java.util.List<jk>] */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.util.HashSet, java.util.Set<aj3>] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.HashSet, java.util.Set<aj3>] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList, java.util.List<jk>] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.ArrayList, java.util.List, java.util.List<jk>] */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.util.ArrayList, java.util.List<jk>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.aj3 c(java.io.Reader r14, defpackage.d40 r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1195
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je1.c(java.io.Reader, d40):aj3");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<fj3>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<fj3>] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList, java.util.List<fj3>] */
    public final void d(List list, d40 d40Var) {
        nc2 nc2VarG = g(d40Var);
        fj3 fj3Var = nc2VarG.b.isEmpty() ? null : (fj3) nc2VarG.b.get(0);
        for (fj3 fj3Var2 : g(d40Var).b) {
            if (Thread.currentThread().isInterrupted()) {
                return;
            } else {
                this.a.b(true, (aj3) list.get(fj3Var2.a), gt0.UnclosedTag);
            }
        }
        if (fj3Var != null) {
            e(list, fj3Var, null, d40Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fb, code lost:
    
        if (r1 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0103, code lost:
    
        if (r15.m.isEmpty() != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0105, code lost:
    
        r15.m.pop();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010a, code lost:
    
        return r0;
     */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList, java.util.List<fj3>] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList, java.util.List<fj3>] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.ArrayList, java.util.List<fj3>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<defpackage.aj3> e(java.util.List r12, defpackage.fj3 r13, java.lang.Object r14, defpackage.d40 r15) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je1.e(java.util.List, fj3, java.lang.Object, d40):java.util.List");
    }

    public final jr4 f(d40 d40Var) {
        return d40Var.e.peek().b;
    }

    public final nc2 g(d40 d40Var) {
        return d40Var.e.peek().a;
    }

    public final zi3 h(String str, d40 d40Var) {
        Stack<String> stack;
        zi3 zi3VarA = this.a.a.a(str);
        if (zi3VarA != null && zi3VarA.m != null && (stack = d40Var.m) != null && stack.size() > 0 && d40Var.m.peek() == zi3VarA.m) {
            return zi3VarA;
        }
        if (i(str, d40Var)) {
            return null;
        }
        return this.a.a.a(str);
    }

    public final boolean i(String str, d40 d40Var) {
        String strPeek;
        if (!this.a.h || str == null) {
            return false;
        }
        if (str.contains(":")) {
            return true;
        }
        Stack<String> stack = d40Var.m;
        return (stack == null || stack.size() == 0 || (strPeek = d40Var.m.peek()) == null || strPeek.equals("http://www.w3.org/1999/xhtml")) ? false : true;
    }

    public final boolean j(jk jkVar, d40 d40Var) {
        zi3 zi3Var;
        fj3 fj3Var = g(d40Var).c;
        if (fj3Var == null || (zi3Var = fj3Var.c) == null) {
            return true;
        }
        return zi3Var.a(jkVar);
    }

    public final boolean k(Object obj) {
        return (obj instanceof aj3) && !((aj3) obj).g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:237:0x04ac, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:236:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x04e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:387:0x04af A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.ArrayList, java.util.List<fj3>] */
    /* JADX WARN: Type inference failed for: r6v27, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r7v34, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r7v36, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r7v39, types: [java.util.ArrayList, java.util.List<fj3>] */
    /* JADX WARN: Type inference failed for: r7v44, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r7v46, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r7v50, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r7v53, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r7v57, types: [java.util.ArrayList, java.util.List<fj3>] */
    /* JADX WARN: Type inference failed for: r7v67, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r8v36, types: [java.util.ArrayList, java.util.List<fj3>] */
    /* JADX WARN: Type inference failed for: r8v52, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r9v34, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(java.util.List r19, java.util.ListIterator<defpackage.jk> r20, defpackage.d40 r21) {
        /*
            Method dump skipped, instruction units count: 1773
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je1.l(java.util.List, java.util.ListIterator, d40):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.HashSet, java.util.Set<aj3>] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.HashSet, java.util.Set<aj3>] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.util.HashSet, java.util.Set<aj3>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.HashSet, java.util.Set<kg1>] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.HashSet, java.util.Set<kg1>] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.HashSet, java.util.Set<kg1>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m(java.util.List r8, defpackage.d40 r9) {
        /*
            r7 = this;
            java.util.Iterator r8 = r8.iterator()
            r0 = 0
            r1 = 1
            r2 = 0
        L7:
            boolean r3 = r8.hasNext()
            if (r3 == 0) goto L8f
            java.lang.Object r3 = r8.next()
            boolean r4 = r3 instanceof defpackage.aj3
            if (r4 == 0) goto L7
            java.util.Set<aj3> r4 = r9.k
            boolean r4 = r4.contains(r3)
            if (r4 != 0) goto L7
            aj3 r3 = (defpackage.aj3) r3
            java.util.Set<kg1> r4 = r9.j
            if (r4 == 0) goto L46
            java.util.Iterator r4 = r4.iterator()
        L27:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L46
            java.lang.Object r5 = r4.next()
            kg1 r5 = (defpackage.kg1) r5
            boolean r6 = r5.a(r3)
            if (r6 == 0) goto L27
            r3.l = r1
            java.util.Set<aj3> r4 = r9.k
            r4.add(r3)
            e40 r4 = r7.a
            r4.a(r5, r3)
            goto L79
        L46:
            java.util.Set<kg1> r4 = r9.l
            if (r4 == 0) goto L7b
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L7b
            java.util.Set<kg1> r4 = r9.l
            java.util.Iterator r4 = r4.iterator()
        L56:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L69
            java.lang.Object r5 = r4.next()
            kg1 r5 = (defpackage.kg1) r5
            boolean r5 = r5.a(r3)
            if (r5 == 0) goto L56
            goto L7b
        L69:
            boolean r4 = r3.h
            if (r4 != 0) goto L72
            e40 r4 = r7.a
            r4.c(r3)
        L72:
            r3.l = r1
            java.util.Set<aj3> r4 = r9.k
            r4.add(r3)
        L79:
            r4 = 1
            goto L7c
        L7b:
            r4 = 0
        L7c:
            if (r4 == 0) goto L80
            r2 = 1
            goto L7
        L80:
            boolean r4 = r3.k()
            if (r4 != 0) goto L7
            java.util.List<jk> r3 = r3.d
            boolean r3 = r7.m(r3, r9)
            r2 = r2 | r3
            goto L7
        L8f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je1.m(java.util.List, d40):boolean");
    }

    public final aj3 n(String str) {
        return new aj3(str, false);
    }

    public final i82 o(d40 d40Var) {
        return d40Var.e.push(new i82(new nc2(this), new jr4()));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<fj3>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<fj3>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(java.util.List r8, java.lang.Object r9, defpackage.d40 r10) {
        /*
            r7 = this;
            nc2 r0 = r7.g(r10)
            r0.getClass()
            nc2 r10 = r7.g(r10)
            java.util.List<fj3> r0 = r10.b
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto L56
            java.util.List<fj3> r0 = r10.b
            int r2 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r2)
            r2 = r1
        L1f:
            boolean r3 = r0.hasPrevious()
            if (r3 == 0) goto L55
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            boolean r3 = r3.isInterrupted()
            if (r3 == 0) goto L35
            je1 r10 = r10.a
            r10.getClass()
            goto L56
        L35:
            java.lang.Object r3 = r0.previous()
            fj3 r3 = (defpackage.fj3) r3
            zi3 r4 = r3.c
            if (r4 == 0) goto L50
            int r5 = r4.b
            r6 = 1
            if (r6 != r5) goto L4d
            java.util.Set<java.lang.String> r4 = r4.e
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L4d
            goto L4e
        L4d:
            r6 = 0
        L4e:
            if (r6 == 0) goto L53
        L50:
            if (r2 == 0) goto L53
            goto L55
        L53:
            r2 = r3
            goto L1f
        L55:
            r1 = r2
        L56:
            if (r1 == 0) goto L90
            int r10 = r1.a
            java.lang.Object r8 = r8.get(r10)
            aj3 r8 = (defpackage.aj3) r8
            if (r8 == 0) goto L90
            java.util.List<jk> r10 = r8.e
            if (r10 != 0) goto L6d
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r8.e = r10
        L6d:
            boolean r10 = r9 instanceof defpackage.jk
            if (r10 == 0) goto L79
            java.util.List<jk> r8 = r8.e
            jk r9 = (defpackage.jk) r9
            r8.add(r9)
            return
        L79:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            java.lang.String r10 = "Attempt to add invalid item for moving; class="
            java.lang.StringBuilder r10 = defpackage.p12.a(r10)
            java.lang.Class r9 = r9.getClass()
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r8.<init>(r9)
            throw r8
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.je1.p(java.util.List, java.lang.Object, d40):void");
    }
}
