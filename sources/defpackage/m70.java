package defpackage;

import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class m70 implements sl0, tl0 {
    public mc2<sl0> a;
    public volatile boolean b;

    @Override // defpackage.tl0
    public final boolean a(sl0 sl0Var) {
        if (sl0Var == null) {
            throw new NullPointerException("disposable is null");
        }
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    mc2<sl0> mc2Var = this.a;
                    if (mc2Var == null) {
                        mc2Var = new mc2<>();
                        this.a = mc2Var;
                    }
                    mc2Var.a(sl0Var);
                    return true;
                }
            }
        }
        sl0Var.dispose();
        return false;
    }

    @Override // defpackage.tl0
    public final boolean b(sl0 sl0Var) {
        if (!c(sl0Var)) {
            return false;
        }
        ((u13) sl0Var).dispose();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0047 A[Catch: all -> 0x004b, DONT_GENERATE, TryCatch #0 {, blocks: (B:8:0x000b, B:10:0x000f, B:12:0x0011, B:14:0x0015, B:29:0x0047, B:17:0x0028, B:19:0x002e, B:20:0x0032, B:23:0x003a, B:25:0x0040, B:31:0x0049), top: B:39:0x000b }] */
    @Override // defpackage.tl0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(defpackage.sl0 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "disposables is null"
            if (r8 == 0) goto L4e
            boolean r0 = r7.b
            r1 = 0
            if (r0 == 0) goto La
            return r1
        La:
            monitor-enter(r7)
            boolean r0 = r7.b     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L11
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4b
            return r1
        L11:
            mc2<sl0> r0 = r7.a     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L49
            T[] r2 = r0.d     // Catch: java.lang.Throwable -> L4b
            int r3 = r0.a     // Catch: java.lang.Throwable -> L4b
            int r4 = r8.hashCode()     // Catch: java.lang.Throwable -> L4b
            int r4 = defpackage.mc2.b(r4)     // Catch: java.lang.Throwable -> L4b
            r4 = r4 & r3
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L4b
            r6 = 1
            if (r5 != 0) goto L28
            goto L38
        L28:
            boolean r5 = r5.equals(r8)     // Catch: java.lang.Throwable -> L4b
            if (r5 == 0) goto L32
            r0.c(r4, r2, r3)     // Catch: java.lang.Throwable -> L4b
            goto L43
        L32:
            int r4 = r4 + r6
            r4 = r4 & r3
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L4b
            if (r5 != 0) goto L3a
        L38:
            r8 = 0
            goto L44
        L3a:
            boolean r5 = r5.equals(r8)     // Catch: java.lang.Throwable -> L4b
            if (r5 == 0) goto L32
            r0.c(r4, r2, r3)     // Catch: java.lang.Throwable -> L4b
        L43:
            r8 = 1
        L44:
            if (r8 != 0) goto L47
            goto L49
        L47:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4b
            return r6
        L49:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4b
            return r1
        L4b:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4b
            throw r8
        L4e:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            r8.<init>(r0)
            goto L55
        L54:
            throw r8
        L55:
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m70.c(sl0):boolean");
    }

    public final void d() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            if (this.b) {
                return;
            }
            mc2<sl0> mc2Var = this.a;
            this.a = null;
            e(mc2Var);
        }
    }

    @Override // defpackage.sl0
    public final void dispose() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            mc2<sl0> mc2Var = this.a;
            this.a = null;
            e(mc2Var);
        }
    }

    public final void e(mc2<sl0> mc2Var) {
        if (mc2Var == null) {
            return;
        }
        ArrayList arrayList = null;
        for (sl0 sl0Var : mc2Var.d) {
            if (sl0Var instanceof sl0) {
                try {
                    sl0Var.dispose();
                } catch (Throwable th) {
                    ic.m(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ku0.a((Throwable) arrayList.get(0));
        }
    }
}
