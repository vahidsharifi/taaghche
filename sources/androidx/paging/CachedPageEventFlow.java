package androidx.paging;

import defpackage.an1;
import defpackage.c13;
import defpackage.ez0;
import defpackage.fp1;
import defpackage.ga3;
import defpackage.gs;
import defpackage.ia3;
import defpackage.ie0;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.m80;
import defpackage.rg3;
import defpackage.tz0;
import defpackage.um1;
import defpackage.v52;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh1;
import defpackage.xh3;
import defpackage.y31;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class CachedPageEventFlow<T> {
    private final tz0<PageEvent<T>> downstreamFlow;
    private final um1 job;
    private final v52<xh1<PageEvent<T>>> mutableSharedSrc;
    private final ez0<T> pageController;
    private final ga3<xh1<PageEvent<T>>> sharedForDownstream;

    public static final class a extends fp1 implements y31<Throwable, jq3> {
        public final /* synthetic */ CachedPageEventFlow<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CachedPageEventFlow<T> cachedPageEventFlow) {
            super(1);
            this.a = cachedPageEventFlow;
        }

        @Override // defpackage.y31
        public final jq3 invoke(Throwable th) {
            ((CachedPageEventFlow) this.a).mutableSharedSrc.c(null);
            return jq3.a;
        }
    }

    @ie0(c = "androidx.paging.CachedPageEventFlow$sharedForDownstream$1", f = "CachedPageEventFlow.kt", l = {63, 68}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<vz0<? super xh1<? extends PageEvent<T>>>, x90<? super jq3>, Object> {
        public Iterator a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ CachedPageEventFlow<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CachedPageEventFlow<T> cachedPageEventFlow, x90<? super b> x90Var) {
            super(2, x90Var);
            this.d = cachedPageEventFlow;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            b bVar = new b(this.d, x90Var);
            bVar.c = obj;
            return bVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((b) create((vz0) obj, x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
        @Override // defpackage.zi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
            /*
                r4 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r4.b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.util.Iterator r1 = r4.a
                java.lang.Object r3 = r4.c
                vz0 r3 = (defpackage.vz0) r3
                defpackage.jk2.r(r5)
                goto L50
            L16:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1e:
                java.lang.Object r1 = r4.c
                vz0 r1 = (defpackage.vz0) r1
                defpackage.jk2.r(r5)
                r3 = r1
                goto L41
            L27:
                defpackage.jk2.r(r5)
                java.lang.Object r5 = r4.c
                vz0 r5 = (defpackage.vz0) r5
                androidx.paging.CachedPageEventFlow<T> r1 = r4.d
                ez0 r1 = androidx.paging.CachedPageEventFlow.access$getPageController$p(r1)
                r4.c = r5
                r4.b = r3
                java.lang.Object r1 = r1.a(r4)
                if (r1 != r0) goto L3f
                return r0
            L3f:
                r3 = r5
                r5 = r1
            L41:
                java.util.List r5 = (java.util.List) r5
                androidx.paging.CachedPageEventFlow<T> r1 = r4.d
                um1 r1 = androidx.paging.CachedPageEventFlow.access$getJob$p(r1)
                r1.start()
                java.util.Iterator r1 = r5.iterator()
            L50:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L69
                java.lang.Object r5 = r1.next()
                xh1 r5 = (defpackage.xh1) r5
                r4.c = r3
                r4.a = r1
                r4.b = r2
                java.lang.Object r5 = r3.emit(r5, r4)
                if (r5 != r0) goto L50
                return r0
            L69:
                jq3 r5 = defpackage.jq3.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.CachedPageEventFlow.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public CachedPageEventFlow(tz0<? extends PageEvent<T>> tz0Var, xa0 xa0Var) {
        kb.f(tz0Var, "src");
        kb.f(xa0Var, "scope");
        this.pageController = new ez0<>();
        v52<xh1<PageEvent<T>>> v52VarA = ia3.a(1, Integer.MAX_VALUE, gs.SUSPEND);
        this.mutableSharedSrc = v52VarA;
        this.sharedForDownstream = new rg3(v52VarA, new b(this, null));
        um1 um1VarF = m80.f(xa0Var, null, 2, new CachedPageEventFlow$job$1(tz0Var, this, null), 1);
        ((an1) um1VarF).n0(new a(this));
        this.job = um1VarF;
        this.downstreamFlow = new c13(new CachedPageEventFlow$downstreamFlow$1(this, null));
    }

    public final void close() {
        this.job.a(null);
    }

    public final tz0<PageEvent<T>> getDownstreamFlow() {
        return this.downstreamFlow;
    }
}
