package defpackage;

import defpackage.da2;

/* JADX INFO: loaded from: classes2.dex */
public final class k83<T> implements lb2<T>, sl0 {
    public final lb2<? super T> a;
    public sl0 b;
    public boolean c;
    public nc<Object> d;
    public volatile boolean e;

    public k83(lb2<? super T> lb2Var) {
        this.a = lb2Var;
    }

    @Override // defpackage.lb2
    public final void a(sl0 sl0Var) {
        if (vl0.i(this.b, sl0Var)) {
            this.b = sl0Var;
            this.a.a(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0082, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007f A[LOOP:2: B:35:0x0051->B:53:0x007f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x007d A[SYNTHETIC] */
    @Override // defpackage.lb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(T r9) {
        /*
            r8 = this;
            boolean r0 = r8.e
            if (r0 == 0) goto L5
            return
        L5:
            if (r9 != 0) goto L17
            sl0 r9 = r8.b
            r9.dispose()
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            java.lang.String r0 = "onNext called with null. Null values are generally not allowed in 2.x operators and sources."
            r9.<init>(r0)
            r8.onError(r9)
            return
        L17:
            monitor-enter(r8)
            boolean r0 = r8.e     // Catch: java.lang.Throwable -> L8d
            if (r0 == 0) goto L1e
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L8d
            return
        L1e:
            boolean r0 = r8.c     // Catch: java.lang.Throwable -> L8d
            if (r0 == 0) goto L32
            nc<java.lang.Object> r0 = r8.d     // Catch: java.lang.Throwable -> L8d
            if (r0 != 0) goto L2d
            nc r0 = new nc     // Catch: java.lang.Throwable -> L8d
            r0.<init>()     // Catch: java.lang.Throwable -> L8d
            r8.d = r0     // Catch: java.lang.Throwable -> L8d
        L2d:
            r0.a(r9)     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L8d
            return
        L32:
            r0 = 1
            r8.c = r0     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L8d
            lb2<? super T> r1 = r8.a
            r1.b(r9)
        L3b:
            monitor-enter(r8)
            nc<java.lang.Object> r9 = r8.d     // Catch: java.lang.Throwable -> L8a
            r1 = 0
            if (r9 != 0) goto L45
            r8.c = r1     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L8a
            goto L89
        L45:
            r2 = 0
            r8.d = r2     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L8a
            lb2<? super T> r3 = r8.a
            java.lang.Object[] r9 = r9.a
            r4 = 4
        L4e:
            if (r9 == 0) goto L87
            r5 = 0
        L51:
            if (r5 >= r4) goto L82
            r6 = r9[r5]
            if (r6 != 0) goto L58
            goto L82
        L58:
            da2 r7 = defpackage.da2.a
            if (r6 != r7) goto L60
            r3.onComplete()
            goto L6b
        L60:
            boolean r7 = r6 instanceof da2.b
            if (r7 == 0) goto L6d
            da2$b r6 = (da2.b) r6
            java.lang.Throwable r6 = r6.a
            r3.onError(r6)
        L6b:
            r6 = 1
            goto L7b
        L6d:
            boolean r7 = r6 instanceof da2.a
            if (r7 == 0) goto L77
            da2$a r6 = (da2.a) r6
            r3.a(r2)
            goto L7a
        L77:
            r3.b(r6)
        L7a:
            r6 = 0
        L7b:
            if (r6 == 0) goto L7f
            r1 = 1
            goto L87
        L7f:
            int r5 = r5 + 1
            goto L51
        L82:
            r9 = r9[r4]
            java.lang.Object[] r9 = (java.lang.Object[]) r9
            goto L4e
        L87:
            if (r1 == 0) goto L3b
        L89:
            return
        L8a:
            r9 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L8a
            throw r9
        L8d:
            r9 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L8d
            goto L91
        L90:
            throw r9
        L91:
            goto L90
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k83.b(java.lang.Object):void");
    }

    @Override // defpackage.sl0
    public final void dispose() {
        this.b.dispose();
    }

    @Override // defpackage.lb2
    public final void onComplete() {
        if (this.e) {
            return;
        }
        synchronized (this) {
            if (this.e) {
                return;
            }
            if (!this.c) {
                this.e = true;
                this.c = true;
                this.a.onComplete();
            } else {
                nc<Object> ncVar = this.d;
                if (ncVar == null) {
                    ncVar = new nc<>();
                    this.d = ncVar;
                }
                ncVar.a(da2.a);
            }
        }
    }

    @Override // defpackage.lb2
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
                if (this.c) {
                    this.e = true;
                    nc<Object> ncVar = this.d;
                    if (ncVar == null) {
                        ncVar = new nc<>();
                        this.d = ncVar;
                    }
                    ncVar.a[0] = new da2.b(th);
                    return;
                }
                this.e = true;
                this.c = true;
            }
            if (z) {
                j03.b(th);
            } else {
                this.a.onError(th);
            }
        }
    }
}
