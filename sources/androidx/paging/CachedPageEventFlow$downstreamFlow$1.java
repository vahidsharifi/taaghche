package androidx.paging;

import defpackage.ie0;
import defpackage.j01;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.m41;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xh1;
import defpackage.xh3;
import defpackage.ya0;
import defpackage.ys2;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1", f = "CachedPageEventFlow.kt", l = {257}, m = "invokeSuspend")
public final class CachedPageEventFlow$downstreamFlow$1<T> extends xh3 implements m41<vz0<? super PageEvent<T>>, x90<? super jq3>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ CachedPageEventFlow<T> c;

    @ie0(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$1", f = "CachedPageEventFlow.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xh1<? extends PageEvent<T>>, x90<? super Boolean>, Object> {
        public /* synthetic */ Object a;

        public a(x90<? super a> x90Var) {
            super(2, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(x90Var);
            aVar.a = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super Boolean> x90Var) {
            return ((a) create((xh1) obj, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            return Boolean.valueOf(((xh1) this.a) != null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CachedPageEventFlow$downstreamFlow$1(CachedPageEventFlow<T> cachedPageEventFlow, x90<? super CachedPageEventFlow$downstreamFlow$1> x90Var) {
        super(2, x90Var);
        this.c = cachedPageEventFlow;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        CachedPageEventFlow$downstreamFlow$1 cachedPageEventFlow$downstreamFlow$1 = new CachedPageEventFlow$downstreamFlow$1(this.c, x90Var);
        cachedPageEventFlow$downstreamFlow$1.b = obj;
        return cachedPageEventFlow$downstreamFlow$1;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
        return ((CachedPageEventFlow$downstreamFlow$1) create((vz0) obj, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            vz0 vz0Var = (vz0) this.b;
            ys2 ys2Var = new ys2();
            ys2Var.a = Integer.MIN_VALUE;
            j01 j01Var = new j01(((CachedPageEventFlow) this.c).sharedForDownstream, new a(null));
            CachedPageEventFlow$downstreamFlow$1$invokeSuspend$$inlined$collect$1 cachedPageEventFlow$downstreamFlow$1$invokeSuspend$$inlined$collect$1 = new CachedPageEventFlow$downstreamFlow$1$invokeSuspend$$inlined$collect$1(ys2Var, vz0Var);
            this.a = 1;
            if (j01Var.collect(cachedPageEventFlow$downstreamFlow$1$invokeSuspend$$inlined$collect$1, this) == ya0Var) {
                return ya0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jk2.r(obj);
        }
        return jq3.a;
    }
}
