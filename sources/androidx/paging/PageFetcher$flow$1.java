package androidx.paging;

import androidx.paging.PageFetcher;
import defpackage.d01;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.m41;
import defpackage.o41;
import defpackage.q01;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.w31;
import defpackage.x90;
import defpackage.xh3;
import defpackage.ya0;
import defpackage.z41;

/* JADX INFO: Add missing generic type declarations: [Value] */
/* JADX INFO: loaded from: classes.dex */
@ie0(c = "androidx.paging.PageFetcher$flow$1", f = "PageFetcher.kt", l = {233}, m = "invokeSuspend")
public final class PageFetcher$flow$1<Value> extends xh3 implements m41<SimpleProducerScope<PagingData<Value>>, x90<? super jq3>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ RemoteMediator<Key, Value> c;
    public final /* synthetic */ PageFetcher<Key, Value> d;

    @ie0(c = "androidx.paging.PageFetcher$flow$1$1", f = "PageFetcher.kt", l = {62, 62}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<vz0<? super Boolean>, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ RemoteMediatorAccessor<Key, Value> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(RemoteMediatorAccessor<Key, Value> remoteMediatorAccessor, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = remoteMediatorAccessor;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.c, x90Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(vz0<? super Boolean> vz0Var, x90<? super jq3> x90Var) {
            return ((a) create(vz0Var, x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type x90 to androidx.paging.PageFetcher$flow$1$a for r6v1 'this'  x90
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.zi
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r6.a
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L21
                if (r1 == r4) goto L19
                if (r1 != r3) goto L11
                defpackage.jk2.r(r7)
                goto L51
            L11:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L19:
                java.lang.Object r1 = r6.b
                vz0 r1 = (defpackage.vz0) r1
                defpackage.jk2.r(r7)
                goto L3a
            L21:
                defpackage.jk2.r(r7)
                java.lang.Object r7 = r6.b
                r1 = r7
                vz0 r1 = (defpackage.vz0) r1
                androidx.paging.RemoteMediatorAccessor<Key, Value> r7 = r6.c
                if (r7 != 0) goto L2f
                r7 = r2
                goto L3c
            L2f:
                r6.b = r1
                r6.a = r4
                java.lang.Object r7 = r7.initialize(r6)
                if (r7 != r0) goto L3a
                return r0
            L3a:
                androidx.paging.RemoteMediator$InitializeAction r7 = (androidx.paging.RemoteMediator.InitializeAction) r7
            L3c:
                androidx.paging.RemoteMediator$InitializeAction r5 = androidx.paging.RemoteMediator.InitializeAction.LAUNCH_INITIAL_REFRESH
                if (r7 != r5) goto L41
                goto L42
            L41:
                r4 = 0
            L42:
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r4)
                r6.b = r2
                r6.a = r3
                java.lang.Object r7 = r1.emit(r7, r6)
                if (r7 != r0) goto L51
                return r0
            L51:
                jq3 r7 = defpackage.jq3.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcher$flow$1.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [Key] */
    @ie0(c = "androidx.paging.PageFetcher$flow$1$2", f = "PageFetcher.kt", l = {66, 70}, m = "invokeSuspend")
    public static final class b<Key> extends xh3 implements o41<PageFetcher.a<Key, Value>, Boolean, x90<? super PageFetcher.a<Key, Value>>, Object> {
        public PagingSource a;
        public int b;
        public /* synthetic */ PageFetcher.a c;
        public /* synthetic */ boolean d;
        public final /* synthetic */ PageFetcher<Key, Value> e;
        public final /* synthetic */ RemoteMediatorAccessor<Key, Value> f;

        public /* synthetic */ class a extends z41 implements w31<jq3> {
            public a(Object obj) {
                super(0, obj, PageFetcher.class, "refresh", "refresh()V");
            }

            @Override // defpackage.w31
            public final jq3 invoke() {
                ((PageFetcher) this.b).refresh();
                return jq3.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PageFetcher<Key, Value> pageFetcher, RemoteMediatorAccessor<Key, Value> remoteMediatorAccessor, x90<? super b> x90Var) {
            super(3, x90Var);
            this.e = pageFetcher;
            this.f = remoteMediatorAccessor;
        }

        @Override // defpackage.o41
        public final Object invoke(Object obj, Boolean bool, Object obj2) {
            boolean zBooleanValue = bool.booleanValue();
            b bVar = new b(this.e, this.f, (x90) obj2);
            bVar.c = (PageFetcher.a) obj;
            bVar.d = zBooleanValue;
            return bVar.invokeSuspend(jq3.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00a3  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x00d5  */
        @Override // defpackage.zi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 261
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcher$flow$1.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFetcher$flow$1(RemoteMediator<Key, Value> remoteMediator, PageFetcher<Key, Value> pageFetcher, x90<? super PageFetcher$flow$1> x90Var) {
        super(2, x90Var);
        this.c = remoteMediator;
        this.d = pageFetcher;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        PageFetcher$flow$1 pageFetcher$flow$1 = new PageFetcher$flow$1(this.c, this.d, x90Var);
        pageFetcher$flow$1.b = obj;
        return pageFetcher$flow$1;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
        return ((PageFetcher$flow$1) create((SimpleProducerScope) obj, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            final SimpleProducerScope simpleProducerScope = (SimpleProducerScope) this.b;
            RemoteMediator<Key, Value> remoteMediator = this.c;
            RemoteMediatorAccessor RemoteMediatorAccessor = remoteMediator == 0 ? null : RemoteMediatorAccessorKt.RemoteMediatorAccessor(simpleProducerScope, remoteMediator);
            tz0 tz0VarSimpleTransformLatest = FlowExtKt.simpleTransformLatest(new q01(FlowExtKt.simpleScan(new d01(new a(RemoteMediatorAccessor, null), ((PageFetcher) this.d).refreshEvents.getFlow()), null, new b(this.d, RemoteMediatorAccessor, null))), new PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1(null, this.d, RemoteMediatorAccessor));
            vz0<PagingData<Value>> vz0Var = new vz0<PagingData<Value>>() { // from class: androidx.paging.PageFetcher$flow$1$invokeSuspend$$inlined$collect$1
                @Override // defpackage.vz0
                public Object emit(PagingData<Value> pagingData, x90<? super jq3> x90Var) {
                    Object objSend = simpleProducerScope.send(pagingData, x90Var);
                    return objSend == ya0.COROUTINE_SUSPENDED ? objSend : jq3.a;
                }
            };
            this.a = 1;
            if (tz0VarSimpleTransformLatest.collect(vz0Var, this) == ya0Var) {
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
