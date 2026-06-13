package defpackage;

import defpackage.aa0;
import defpackage.pz;

/* JADX INFO: loaded from: classes3.dex */
public final class zl2<T> extends uz<T> {
    public final yl2<T> d;

    @ie0(c = "kotlinx.coroutines.reactive.PublisherAsFlow", f = "ReactiveFlow.kt", l = {98, 100}, m = "collectImpl")
    public static final class a extends z90 {
        public zl2 a;
        public vz0 b;
        public zo2 c;
        public long d;
        public /* synthetic */ Object e;
        public final /* synthetic */ zl2<T> f;
        public int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(zl2<T> zl2Var, x90<? super a> x90Var) {
            super(x90Var);
            this.f = zl2Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.e = obj;
            this.g |= Integer.MIN_VALUE;
            return this.f.j(null, null, this);
        }
    }

    public zl2(yl2 yl2Var) {
        super(yp0.a, -2, gs.SUSPEND);
        this.d = yl2Var;
    }

    @Override // defpackage.uz, defpackage.tz0
    public final Object collect(vz0<? super T> vz0Var, x90<? super jq3> x90Var) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        qa0 context = x90Var.getContext();
        qa0 qa0Var = this.a;
        aa0.a aVar = aa0.a.a;
        aa0 aa0Var = (aa0) qa0Var.get(aVar);
        if (aa0Var == null || kb.a(aa0Var, context.get(aVar))) {
            Object objJ = j(context.plus(this.a), vz0Var, x90Var);
            return objJ == ya0Var ? objJ : jq3.a;
        }
        Object objF = ic.f(new am2(vz0Var, this, null), x90Var);
        if (objF != ya0Var) {
            objF = jq3.a;
        }
        return objF == ya0Var ? objF : jq3.a;
    }

    @Override // defpackage.uz
    public final Object e(zk2<? super T> zk2Var, x90<? super jq3> x90Var) throws Throwable {
        Object objJ = j(zk2Var.getCoroutineContext(), new v73(zk2Var.getChannel()), x90Var);
        return objJ == ya0.COROUTINE_SUSPENDED ? objJ : jq3.a;
    }

    @Override // defpackage.uz
    public final uz<T> f(qa0 qa0Var, int i, gs gsVar) {
        return new zl2(this.d, qa0Var, i, gsVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2 A[Catch: all -> 0x00d4, TRY_ENTER, TryCatch #0 {all -> 0x00d4, blocks: (B:13:0x0037, B:38:0x00ba, B:40:0x00c5, B:42:0x00c9, B:24:0x007a, B:35:0x00a2, B:43:0x00d0, B:44:0x00d3, B:18:0x004d), top: B:56:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5 A[Catch: all -> 0x00d4, TryCatch #0 {all -> 0x00d4, blocks: (B:13:0x0037, B:38:0x00ba, B:40:0x00c5, B:42:0x00c9, B:24:0x007a, B:35:0x00a2, B:43:0x00d0, B:44:0x00d3, B:18:0x004d), top: B:56:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v9, types: [vz0] */
    /* JADX WARN: Type inference failed for: r11v1, types: [v90[]] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v3, types: [vz0] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [zo2] */
    /* JADX WARN: Type inference failed for: r4v10, types: [zo2] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [v90] */
    /* JADX WARN: Type inference failed for: r4v8, types: [zo2] */
    /* JADX WARN: Type inference failed for: r4v9, types: [zo2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b7 -> B:14:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(defpackage.qa0 r20, defpackage.vz0<? super T> r21, defpackage.x90<? super defpackage.jq3> r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl2.j(qa0, vz0, x90):java.lang.Object");
    }

    public final long k() {
        if (this.c == gs.SUSPEND) {
            int i = this.b;
            if (i == -2) {
                pz.t.getClass();
                return pz.a.b;
            }
            if (i == 0) {
                return 1L;
            }
            if (i != Integer.MAX_VALUE) {
                long j = i;
                if (j >= 1) {
                    return j;
                }
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        return Long.MAX_VALUE;
    }

    public zl2(yl2<T> yl2Var, qa0 qa0Var, int i, gs gsVar) {
        super(qa0Var, i, gsVar);
        this.d = yl2Var;
    }
}
