package androidx.paging;

import androidx.annotation.CheckResult;
import androidx.paging.ActiveFlowTracker;
import defpackage.c01;
import defpackage.d01;
import defpackage.e52;
import defpackage.gs;
import defpackage.ia3;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.m80;
import defpackage.o41;
import defpackage.p01;
import defpackage.pz;
import defpackage.qq2;
import defpackage.re3;
import defpackage.sa3;
import defpackage.ta3;
import defpackage.tz0;
import defpackage.uz;
import defpackage.v52;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;
import defpackage.yp0;
import defpackage.z90;

/* JADX INFO: loaded from: classes.dex */
public final class CachedPagingDataKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @ie0(c = "androidx.paging.CachedPagingDataKt$cachedIn$2", f = "CachedPagingData.kt", l = {99}, m = "invokeSuspend")
    public static final class a<T> extends xh3 implements o41<e52<T>, e52<T>, x90<? super e52<T>>, Object> {
        public int a;
        public /* synthetic */ e52 b;
        public /* synthetic */ e52 c;

        public a(x90<? super a> x90Var) {
            super(3, x90Var);
        }

        @Override // defpackage.o41
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            a aVar = new a((x90) obj3);
            aVar.b = (e52) obj;
            aVar.c = (e52) obj2;
            return aVar.invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                e52 e52Var = this.b;
                jk2.r(obj);
                return e52Var;
            }
            jk2.r(obj);
            e52 e52Var2 = this.b;
            e52 e52Var3 = this.c;
            this.b = e52Var3;
            this.a = 1;
            e52Var2.d.close();
            return jq3.a == ya0Var ? ya0Var : e52Var3;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @ie0(c = "androidx.paging.CachedPagingDataKt$cachedIn$4", f = "CachedPagingData.kt", l = {104}, m = "invokeSuspend")
    public static final class b<T> extends xh3 implements m41<vz0<? super PagingData<T>>, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ ActiveFlowTracker b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ActiveFlowTracker activeFlowTracker, x90<? super b> x90Var) {
            super(2, x90Var);
            this.b = activeFlowTracker;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new b(this.b, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((b) create((vz0) obj, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                ActiveFlowTracker activeFlowTracker = this.b;
                if (activeFlowTracker != null) {
                    ActiveFlowTracker.FlowType flowType = ActiveFlowTracker.FlowType.PAGED_DATA_FLOW;
                    this.a = 1;
                    if (activeFlowTracker.onStart(flowType, this) == ya0Var) {
                        return ya0Var;
                    }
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    @ie0(c = "androidx.paging.CachedPagingDataKt$cachedIn$5", f = "CachedPagingData.kt", l = {106}, m = "invokeSuspend")
    public static final class c<T> extends xh3 implements o41<vz0<? super PagingData<T>>, Throwable, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ ActiveFlowTracker b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ActiveFlowTracker activeFlowTracker, x90<? super c> x90Var) {
            super(3, x90Var);
            this.b = activeFlowTracker;
        }

        @Override // defpackage.o41
        public final Object invoke(Object obj, Throwable th, x90<? super jq3> x90Var) {
            return new c(this.b, x90Var).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                ActiveFlowTracker activeFlowTracker = this.b;
                if (activeFlowTracker != null) {
                    ActiveFlowTracker.FlowType flowType = ActiveFlowTracker.FlowType.PAGED_DATA_FLOW;
                    this.a = 1;
                    if (activeFlowTracker.onComplete(flowType, this) == ya0Var) {
                        return ya0Var;
                    }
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

    @CheckResult
    public static final <T> tz0<PagingData<T>> cachedIn(tz0<PagingData<T>> tz0Var, xa0 xa0Var) {
        kb.f(tz0Var, "<this>");
        kb.f(xa0Var, "scope");
        return cachedIn(tz0Var, xa0Var, null);
    }

    public static /* synthetic */ tz0 cachedIn$default(tz0 tz0Var, xa0 xa0Var, ActiveFlowTracker activeFlowTracker, int i, Object obj) {
        if ((i & 2) != 0) {
            activeFlowTracker = null;
        }
        return cachedIn(tz0Var, xa0Var, activeFlowTracker);
    }

    public static final <T> tz0<PagingData<T>> cachedIn(tz0<PagingData<T>> tz0Var, xa0 xa0Var, ActiveFlowTracker activeFlowTracker) {
        sa3 sa3Var;
        uz uzVar;
        tz0<T> tz0VarH;
        kb.f(tz0Var, "<this>");
        kb.f(xa0Var, "scope");
        final tz0 tz0VarSimpleRunningReduce = FlowExtKt.simpleRunningReduce(FlowExtKt.simpleTransformLatest(tz0Var, new CachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1(null, xa0Var)), new a(null));
        tz0 c01Var = new c01(new d01(new b(activeFlowTracker, null), new tz0<PagingData<T>>() { // from class: androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1

            /* JADX INFO: renamed from: androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements vz0<e52<T>> {
                public final /* synthetic */ vz0 $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1$2$1, reason: invalid class name */
                @ie0(c = "androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1$2", f = "CachedPagingData.kt", l = {137}, m = "emit")
                public static final class AnonymousClass1 extends z90 {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(x90 x90Var) {
                        super(x90Var);
                    }

                    @Override // defpackage.zi
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(vz0 vz0Var) {
                    this.$this_unsafeFlow$inlined = vz0Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.vz0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object emit(java.lang.Object r6, defpackage.x90 r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1$2$1 r0 = (androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1$2$1 r0 = new androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        defpackage.jk2.r(r7)
                        goto L53
                    L27:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L2f:
                        defpackage.jk2.r(r7)
                        vz0 r7 = r5.$this_unsafeFlow$inlined
                        e52 r6 = (defpackage.e52) r6
                        r6.getClass()
                        androidx.paging.PagingData r2 = new androidx.paging.PagingData
                        androidx.paging.CachedPageEventFlow<T> r4 = r6.d
                        tz0 r4 = r4.getDownstreamFlow()
                        androidx.paging.PagingData<T> r6 = r6.b
                        androidx.paging.UiReceiver r6 = r6.getReceiver$paging_common()
                        r2.<init>(r4, r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r2, r0)
                        if (r6 != r1) goto L53
                        return r1
                    L53:
                        jq3 r6 = defpackage.jq3.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.CachedPagingDataKt$cachedIn$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, x90):java.lang.Object");
                }
            }

            @Override // defpackage.tz0
            public Object collect(vz0 vz0Var, x90 x90Var) {
                Object objCollect = tz0VarSimpleRunningReduce.collect(new AnonymousClass2(vz0Var), x90Var);
                return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
            }
        }), new c(activeFlowTracker, null));
        re3 re3Var = ta3.a.c;
        gs gsVar = gs.SUSPEND;
        pz.t.getClass();
        int i = pz.a.b;
        if (1 >= i) {
            i = 1;
        }
        int i2 = i - 1;
        if (!(c01Var instanceof uz) || (tz0VarH = (uzVar = (uz) c01Var).h()) == null) {
            sa3Var = new sa3(c01Var, i2, gsVar, yp0.a);
        } else {
            int i3 = uzVar.b;
            if (i3 != -3 && i3 != -2 && i3 != 0) {
                i2 = i3;
            } else if (uzVar.c != gsVar || i3 == 0) {
                i2 = 0;
            }
            sa3Var = new sa3(tz0VarH, i2, uzVar.c, uzVar.a);
        }
        v52 v52VarA = ia3.a(1, sa3Var.b, sa3Var.c);
        return new qq2(v52VarA, m80.d(xa0Var, sa3Var.d, kb.a(re3Var, ta3.a.b) ? 1 : 4, new p01(re3Var, sa3Var.a, v52VarA, ia3.a, null)));
    }
}
