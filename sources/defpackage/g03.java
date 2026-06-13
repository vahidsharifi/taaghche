package defpackage;

import defpackage.ya2;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "kotlinx.coroutines.rx2.RxConvertKt$asObservable$1$job$1", f = "RxConvert.kt", l = {114}, m = "invokeSuspend")
public final class g03 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ tz0 c;
    public final /* synthetic */ bb2 d;

    public static final class a<T> implements vz0 {
        public final /* synthetic */ bb2<T> a;

        public a(bb2<T> bb2Var) {
            this.a = bb2Var;
        }

        @Override // defpackage.vz0
        public final Object emit(T t, x90<? super jq3> x90Var) {
            ((ya2.a) this.a).b(t);
            return jq3.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g03(tz0 tz0Var, bb2 bb2Var, x90 x90Var) {
        super(2, x90Var);
        this.c = tz0Var;
        this.d = bb2Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        g03 g03Var = new g03(this.c, this.d, x90Var);
        g03Var.b = obj;
        return g03Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((g03) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    @Override // defpackage.zi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
            int r1 = r6.a
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r6.b
            xa0 r0 = (defpackage.xa0) r0
            defpackage.jk2.r(r7)     // Catch: java.lang.Throwable -> L11
            goto L37
        L11:
            r7 = move-exception
            goto L43
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            defpackage.jk2.r(r7)
            java.lang.Object r7 = r6.b
            xa0 r7 = (defpackage.xa0) r7
            tz0 r1 = r6.c     // Catch: java.lang.Throwable -> L3f
            g03$a r3 = new g03$a     // Catch: java.lang.Throwable -> L3f
            bb2 r4 = r6.d     // Catch: java.lang.Throwable -> L3f
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L3f
            r6.b = r7     // Catch: java.lang.Throwable -> L3f
            r6.a = r2     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r1 = r1.collect(r3, r6)     // Catch: java.lang.Throwable -> L3f
            if (r1 != r0) goto L36
            return r0
        L36:
            r0 = r7
        L37:
            bb2 r7 = r6.d     // Catch: java.lang.Throwable -> L11
            ya2$a r7 = (ya2.a) r7     // Catch: java.lang.Throwable -> L11
            r7.c()     // Catch: java.lang.Throwable -> L11
            goto L6b
        L3f:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L43:
            boolean r1 = r7 instanceof java.util.concurrent.CancellationException
            if (r1 != 0) goto L64
            bb2 r2 = r6.d
            ya2$a r2 = (ya2.a) r2
            boolean r2 = r2.d(r7)
            if (r2 != 0) goto L6b
            qa0 r0 = r0.getCoroutineContext()
            if (r1 == 0) goto L58
            goto L6b
        L58:
            defpackage.j03.b(r7)     // Catch: java.lang.Throwable -> L5c
            goto L6b
        L5c:
            r1 = move-exception
            defpackage.nu.a(r7, r1)
            defpackage.y53.g(r0, r7)
            goto L6b
        L64:
            bb2 r7 = r6.d
            ya2$a r7 = (ya2.a) r7
            r7.c()
        L6b:
            jq3 r7 = defpackage.jq3.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g03.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
