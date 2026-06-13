package androidx.paging;

import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.m41;
import defpackage.pz;
import defpackage.qz;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.x52;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;

/* JADX INFO: Add missing generic type declarations: [Value] */
/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1", f = "PageFetcherSnapshot.kt", l = {608, 163, 619}, m = "invokeSuspend")
public final class PageFetcherSnapshot$pageEventFlow$1<Value> extends xh3 implements m41<SimpleProducerScope<PageEvent<Value>>, x90<? super jq3>, Object> {
    public Object a;
    public Object b;
    public x52 c;
    public int d;
    public /* synthetic */ Object e;
    public final /* synthetic */ PageFetcherSnapshot<Key, Value> f;

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2, reason: invalid class name */
    @ie0(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$2", f = "PageFetcherSnapshot.kt", l = {602}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ PageFetcherSnapshot<Key, Value> b;
        public final /* synthetic */ SimpleProducerScope<PageEvent<Value>> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, SimpleProducerScope<PageEvent<Value>> simpleProducerScope, x90<? super AnonymousClass2> x90Var) {
            super(2, x90Var);
            this.b = pageFetcherSnapshot;
            this.c = simpleProducerScope;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new AnonymousClass2(this.b, this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((AnonymousClass2) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                tz0 tz0VarJ = jk2.j(((PageFetcherSnapshot) this.b).pageEventCh);
                PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1 pageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1 = new PageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1(this.c);
                this.a = 1;
                if (((qz) tz0VarJ).collect(pageFetcherSnapshot$pageEventFlow$1$2$invokeSuspend$$inlined$collect$1, this) == ya0Var) {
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

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3, reason: invalid class name */
    @ie0(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3", f = "PageFetcherSnapshot.kt", l = {602}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ PageFetcherSnapshot<Key, Value> b;
        public final /* synthetic */ pz<jq3> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, pz<jq3> pzVar, x90<? super AnonymousClass3> x90Var) {
            super(2, x90Var);
            this.b = pageFetcherSnapshot;
            this.c = pzVar;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new AnonymousClass3(this.b, this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((AnonymousClass3) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                tz0 tz0Var = ((PageFetcherSnapshot) this.b).retryFlow;
                final pz<jq3> pzVar = this.c;
                vz0<jq3> vz0Var = new vz0<jq3>() { // from class: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$3$invokeSuspend$$inlined$collect$1
                    @Override // defpackage.vz0
                    public Object emit(jq3 jq3Var, x90<? super jq3> x90Var) {
                        Object objMo20trySendJP2dKIU = pzVar.mo20trySendJP2dKIU(jq3Var);
                        return objMo20trySendJP2dKIU == ya0.COROUTINE_SUSPENDED ? objMo20trySendJP2dKIU : jq3.a;
                    }
                };
                this.a = 1;
                if (tz0Var.collect(vz0Var, this) == ya0Var) {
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

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4, reason: invalid class name */
    @ie0(c = "androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4", f = "PageFetcherSnapshot.kt", l = {602}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ pz<jq3> c;
        public final /* synthetic */ PageFetcherSnapshot<Key, Value> d;

        /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$pageEventFlow$1$4$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LoadType.values().length];
                iArr[LoadType.REFRESH.ordinal()] = 1;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(pz<jq3> pzVar, PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, x90<? super AnonymousClass4> x90Var) {
            super(2, x90Var);
            this.c = pzVar;
            this.d = pageFetcherSnapshot;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.c, this.d, x90Var);
            anonymousClass4.b = obj;
            return anonymousClass4;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((AnonymousClass4) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                xa0 xa0Var = (xa0) this.b;
                tz0 tz0VarJ = jk2.j(this.c);
                PageFetcherSnapshot$pageEventFlow$1$4$invokeSuspend$$inlined$collect$1 pageFetcherSnapshot$pageEventFlow$1$4$invokeSuspend$$inlined$collect$1 = new PageFetcherSnapshot$pageEventFlow$1$4$invokeSuspend$$inlined$collect$1(this.d, xa0Var);
                this.a = 1;
                if (((qz) tz0VarJ).collect(pageFetcherSnapshot$pageEventFlow$1$4$invokeSuspend$$inlined$collect$1, this) == ya0Var) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFetcherSnapshot$pageEventFlow$1(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, x90<? super PageFetcherSnapshot$pageEventFlow$1> x90Var) {
        super(2, x90Var);
        this.f = pageFetcherSnapshot;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        PageFetcherSnapshot$pageEventFlow$1 pageFetcherSnapshot$pageEventFlow$1 = new PageFetcherSnapshot$pageEventFlow$1(this.f, x90Var);
        pageFetcherSnapshot$pageEventFlow$1.e = obj;
        return pageFetcherSnapshot$pageEventFlow$1;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
        return ((PageFetcherSnapshot$pageEventFlow$1) create((SimpleProducerScope) obj, x90Var)).invokeSuspend(jq3.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010b  */
    @Override // defpackage.zi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot$pageEventFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
