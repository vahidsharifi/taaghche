package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t<T> implements tz0<T>, wu<T> {

    @ie0(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {230}, m = "collect")
    public static final class a extends z90 {
        public z03 a;
        public /* synthetic */ Object b;
        public final /* synthetic */ t<T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t<T> tVar, x90<? super a> x90Var) {
            super(x90Var);
            this.c = tVar;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.collect(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.tz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(defpackage.vz0<? super T> r6, defpackage.x90<? super defpackage.jq3> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof t.a
            if (r0 == 0) goto L13
            r0 = r7
            t$a r0 = (t.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            t$a r0 = new t$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            z03 r6 = r0.a
            defpackage.jk2.r(r7)     // Catch: java.lang.Throwable -> L29
            goto L55
        L29:
            r7 = move-exception
            goto L5f
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            defpackage.jk2.r(r7)
            z03 r7 = new z03
            qa0 r2 = r0.getContext()
            r7.<init>(r6, r2)
            r0.a = r7     // Catch: java.lang.Throwable -> L5b
            r0.d = r3     // Catch: java.lang.Throwable -> L5b
            r6 = r5
            c13 r6 = (defpackage.c13) r6     // Catch: java.lang.Throwable -> L5b
            m41<vz0<? super T>, x90<? super jq3>, java.lang.Object> r6 = r6.a     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r6 = r6.mo4invoke(r7, r0)     // Catch: java.lang.Throwable -> L5b
            if (r6 != r1) goto L4f
            goto L51
        L4f:
            jq3 r6 = defpackage.jq3.a     // Catch: java.lang.Throwable -> L5b
        L51:
            if (r6 != r1) goto L54
            return r1
        L54:
            r6 = r7
        L55:
            r6.releaseIntercepted()
            jq3 r6 = defpackage.jq3.a
            return r6
        L5b:
            r6 = move-exception
            r4 = r7
            r7 = r6
            r6 = r4
        L5f:
            r6.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t.collect(vz0, x90):java.lang.Object");
    }
}
