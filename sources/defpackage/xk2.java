package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xk2 {

    @ie0(c = "kotlinx.coroutines.channels.ProduceKt", f = "Produce.kt", l = {153}, m = "awaitClose")
    public static final class a extends z90 {
        public zk2 a;
        public w31 b;
        public /* synthetic */ Object c;
        public int d;

        public a(x90<? super a> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return xk2.a(null, null, this);
        }
    }

    public static final class b extends fp1 implements y31<Throwable, jq3> {
        public final /* synthetic */ tu<jq3> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(tu<? super jq3> tuVar) {
            super(1);
            this.a = tuVar;
        }

        @Override // defpackage.y31
        public final jq3 invoke(Throwable th) {
            tu<jq3> tuVar = this.a;
            jq3 jq3Var = jq3.a;
            tuVar.resumeWith(jq3Var);
            return jq3Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.zk2<?> r4, defpackage.w31<defpackage.jq3> r5, defpackage.x90<? super defpackage.jq3> r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof xk2.a
            if (r0 == 0) goto L13
            r0 = r6
            xk2$a r0 = (xk2.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            xk2$a r0 = new xk2$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.c
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            w31 r5 = r0.b
            defpackage.jk2.r(r6)     // Catch: java.lang.Throwable -> L6c
            goto L66
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.jk2.r(r6)
            qa0 r6 = r0.getContext()
            um1$b r2 = um1.b.a
            qa0$a r6 = r6.get(r2)
            if (r6 != r4) goto L42
            r6 = 1
            goto L43
        L42:
            r6 = 0
        L43:
            if (r6 == 0) goto L71
            r0.a = r4     // Catch: java.lang.Throwable -> L6c
            r0.b = r5     // Catch: java.lang.Throwable -> L6c
            r0.d = r3     // Catch: java.lang.Throwable -> L6c
            uu r6 = new uu     // Catch: java.lang.Throwable -> L6c
            x90 r0 = defpackage.je0.t(r0)     // Catch: java.lang.Throwable -> L6c
            r6.<init>(r0, r3)     // Catch: java.lang.Throwable -> L6c
            r6.u()     // Catch: java.lang.Throwable -> L6c
            xk2$b r0 = new xk2$b     // Catch: java.lang.Throwable -> L6c
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L6c
            r4.invokeOnClose(r0)     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r4 = r6.t()     // Catch: java.lang.Throwable -> L6c
            if (r4 != r1) goto L66
            return r1
        L66:
            r5.invoke()
            jq3 r4 = defpackage.jq3.a
            return r4
        L6c:
            r4 = move-exception
            r5.invoke()
            throw r4
        L71:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk2.a(zk2, w31, x90):java.lang.Object");
    }
}
