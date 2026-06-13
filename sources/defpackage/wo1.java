package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wo1 {

    public static final class a implements Runnable {
        public final /* synthetic */ x90 a;
        public final /* synthetic */ Exception b;

        public a(x90 x90Var, Exception exc) {
            this.a = x90Var;
            this.b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            je0.t(this.a).resumeWith(jk2.k(this.b));
        }
    }

    @ie0(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {113}, m = "suspendAndThrow")
    public static final class b extends z90 {
        public /* synthetic */ Object a;
        public int b;
        public Exception c;

        public b(x90 x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return wo1.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(java.lang.Exception r4, defpackage.x90<?> r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof wo1.b
            if (r0 == 0) goto L13
            r0 = r5
            wo1$b r0 = (wo1.b) r0
            int r1 = r0.b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b = r1
            goto L18
        L13:
            wo1$b r0 = new wo1$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.b
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            defpackage.jk2.r(r5)
            jq3 r4 = defpackage.jq3.a
            return r4
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.jk2.r(r5)
            r0.c = r4
            r0.b = r3
            fi0 r5 = defpackage.ql0.a
            qa0 r2 = r0.getContext()
            wo1$a r3 = new wo1$a
            r3.<init>(r0, r4)
            r5.dispatch(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo1.a(java.lang.Exception, x90):java.lang.Object");
    }
}
