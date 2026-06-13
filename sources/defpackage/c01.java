package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class c01 implements tz0<Object> {
    public final /* synthetic */ tz0 a;
    public final /* synthetic */ o41 b;

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {114, 121, 128}, m = "collect")
    public static final class a extends z90 {
        public /* synthetic */ Object a;
        public int b;
        public Object d;
        public vz0 e;

        public a(x90 x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return c01.this.collect(null, this);
        }
    }

    public c01(tz0 tz0Var, o41 o41Var) {
        this.a = tz0Var;
        this.b = o41Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.tz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(defpackage.vz0<? super java.lang.Object> r9, defpackage.x90<? super defpackage.jq3> r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof c01.a
            if (r0 == 0) goto L13
            r0 = r10
            c01$a r0 = (c01.a) r0
            int r1 = r0.b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b = r1
            goto L18
        L13:
            c01$a r0 = new c01$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.b
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L50
            if (r2 == r5) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r9 = r0.d
            z03 r9 = (defpackage.z03) r9
            defpackage.jk2.r(r10)     // Catch: java.lang.Throwable -> L32
            goto L7c
        L32:
            r10 = move-exception
            goto L86
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            java.lang.Object r9 = r0.d
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            defpackage.jk2.r(r10)
            goto La0
        L44:
            vz0 r9 = r0.e
            java.lang.Object r2 = r0.d
            c01 r2 = (defpackage.c01) r2
            defpackage.jk2.r(r10)     // Catch: java.lang.Throwable -> L4e
            goto L63
        L4e:
            r9 = move-exception
            goto L8c
        L50:
            defpackage.jk2.r(r10)
            tz0 r10 = r8.a     // Catch: java.lang.Throwable -> L8a
            r0.d = r8     // Catch: java.lang.Throwable -> L8a
            r0.e = r9     // Catch: java.lang.Throwable -> L8a
            r0.b = r5     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r10 = r10.collect(r9, r0)     // Catch: java.lang.Throwable -> L8a
            if (r10 != r1) goto L62
            return r1
        L62:
            r2 = r8
        L63:
            z03 r10 = new z03
            qa0 r4 = r0.getContext()
            r10.<init>(r9, r4)
            o41 r9 = r2.b     // Catch: java.lang.Throwable -> L82
            r0.d = r10     // Catch: java.lang.Throwable -> L82
            r0.e = r6     // Catch: java.lang.Throwable -> L82
            r0.b = r3     // Catch: java.lang.Throwable -> L82
            java.lang.Object r9 = r9.invoke(r10, r6, r0)     // Catch: java.lang.Throwable -> L82
            if (r9 != r1) goto L7b
            return r1
        L7b:
            r9 = r10
        L7c:
            r9.releaseIntercepted()
            jq3 r9 = defpackage.jq3.a
            return r9
        L82:
            r9 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
        L86:
            r9.releaseIntercepted()
            throw r10
        L8a:
            r9 = move-exception
            r2 = r8
        L8c:
            al3 r10 = new al3
            r10.<init>(r9)
            o41 r2 = r2.b
            r0.d = r9
            r0.e = r6
            r0.b = r4
            java.lang.Object r10 = defpackage.vs3.a(r10, r2, r9, r0)
            if (r10 != r1) goto La0
            return r1
        La0:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c01.collect(vz0, x90):java.lang.Object");
    }
}
