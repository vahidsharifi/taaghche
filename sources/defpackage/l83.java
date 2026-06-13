package defpackage;

import defpackage.da2;

/* JADX INFO: loaded from: classes2.dex */
public final class l83<T> extends l11<T> {
    public final l11<T> b;
    public boolean c;
    public nc<Object> d;
    public volatile boolean e;

    public l83(l11<T> l11Var) {
        this.b = l11Var;
    }

    @Override // defpackage.sg3
    public final void a(yg3 yg3Var) {
        boolean z = true;
        if (!this.e) {
            synchronized (this) {
                if (!this.e) {
                    if (this.c) {
                        nc<Object> ncVar = this.d;
                        if (ncVar == null) {
                            ncVar = new nc<>();
                            this.d = ncVar;
                        }
                        ncVar.a(new da2.c(yg3Var));
                        return;
                    }
                    this.c = true;
                    z = false;
                }
            }
        }
        if (z) {
            yg3Var.cancel();
        } else {
            this.b.a(yg3Var);
            f();
        }
    }

    @Override // defpackage.sg3
    public final void b(T t) {
        if (this.e) {
            return;
        }
        synchronized (this) {
            if (this.e) {
                return;
            }
            if (!this.c) {
                this.c = true;
                this.b.b(t);
                f();
            } else {
                nc<Object> ncVar = this.d;
                if (ncVar == null) {
                    ncVar = new nc<>();
                    this.d = ncVar;
                }
                ncVar.a(t);
            }
        }
    }

    @Override // defpackage.a11
    public final void e(sg3<? super T> sg3Var) {
        this.b.c(sg3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0048, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0045 A[LOOP:2: B:13:0x0016->B:31:0x0045, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f() {
        /*
            r7 = this;
        L0:
            monitor-enter(r7)
            nc<java.lang.Object> r0 = r7.d     // Catch: java.lang.Throwable -> L4d
            r1 = 0
            if (r0 != 0) goto La
            r7.c = r1     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4d
            return
        La:
            r2 = 0
            r7.d = r2     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4d
            l11<T> r2 = r7.b
            java.lang.Object[] r0 = r0.a
            r3 = 4
        L13:
            if (r0 == 0) goto L0
            r4 = 0
        L16:
            if (r4 >= r3) goto L48
            r5 = r0[r4]
            if (r5 != 0) goto L1d
            goto L48
        L1d:
            da2 r6 = defpackage.da2.a
            if (r5 != r6) goto L25
            r2.onComplete()
            goto L30
        L25:
            boolean r6 = r5 instanceof da2.b
            if (r6 == 0) goto L32
            da2$b r5 = (da2.b) r5
            java.lang.Throwable r5 = r5.a
            r2.onError(r5)
        L30:
            r5 = 1
            goto L42
        L32:
            boolean r6 = r5 instanceof da2.c
            if (r6 == 0) goto L3e
            da2$c r5 = (da2.c) r5
            yg3 r5 = r5.a
            r2.a(r5)
            goto L41
        L3e:
            r2.b(r5)
        L41:
            r5 = 0
        L42:
            if (r5 == 0) goto L45
            goto L0
        L45:
            int r4 = r4 + 1
            goto L16
        L48:
            r0 = r0[r3]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L13
        L4d:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4d
            goto L51
        L50:
            throw r0
        L51:
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l83.f():void");
    }

    @Override // defpackage.sg3
    public final void onComplete() {
        if (this.e) {
            return;
        }
        synchronized (this) {
            if (this.e) {
                return;
            }
            this.e = true;
            if (!this.c) {
                this.c = true;
                this.b.onComplete();
                return;
            }
            nc<Object> ncVar = this.d;
            if (ncVar == null) {
                ncVar = new nc<>();
                this.d = ncVar;
            }
            ncVar.a(da2.a);
        }
    }

    @Override // defpackage.sg3
    public final void onError(Throwable th) {
        if (this.e) {
            j03.b(th);
            return;
        }
        synchronized (this) {
            boolean z = false;
            if (this.e) {
                z = true;
            } else {
                this.e = true;
                if (this.c) {
                    nc<Object> ncVar = this.d;
                    if (ncVar == null) {
                        ncVar = new nc<>();
                        this.d = ncVar;
                    }
                    ncVar.a[0] = new da2.b(th);
                    return;
                }
                this.c = true;
            }
            if (z) {
                j03.b(th);
            } else {
                this.b.onError(th);
            }
        }
    }
}
