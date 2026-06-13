package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class e01 implements tz0<Object> {
    public final /* synthetic */ tz0 a;
    public final /* synthetic */ o41 b;

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", l = {113, 114}, m = "collect")
    public static final class a extends z90 {
        public /* synthetic */ Object a;
        public int b;
        public e01 d;
        public vz0 e;

        public a(x90 x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return e01.this.collect(null, this);
        }
    }

    public e01(tz0 tz0Var, o41 o41Var) {
        this.a = tz0Var;
        this.b = o41Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.tz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(defpackage.vz0<? super java.lang.Object> r6, defpackage.x90<? super defpackage.jq3> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof e01.a
            if (r0 == 0) goto L13
            r0 = r7
            e01$a r0 = (e01.a) r0
            int r1 = r0.b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b = r1
            goto L18
        L13:
            e01$a r0 = new e01$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.jk2.r(r7)
            goto L61
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            vz0 r6 = r0.e
            e01 r2 = r0.d
            defpackage.jk2.r(r7)
            goto L4d
        L3a:
            defpackage.jk2.r(r7)
            tz0 r7 = r5.a
            r0.d = r5
            r0.e = r6
            r0.b = r4
            java.lang.Object r7 = defpackage.jk2.c(r7, r6, r0)
            if (r7 != r1) goto L4c
            return r1
        L4c:
            r2 = r5
        L4d:
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            if (r7 == 0) goto L61
            o41 r2 = r2.b
            r4 = 0
            r0.d = r4
            r0.e = r4
            r0.b = r3
            java.lang.Object r6 = r2.invoke(r6, r7, r0)
            if (r6 != r1) goto L61
            return r1
        L61:
            jq3 r6 = defpackage.jq3.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e01.collect(vz0, x90):java.lang.Object");
    }
}
