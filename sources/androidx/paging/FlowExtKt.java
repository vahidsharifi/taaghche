package androidx.paging;

import defpackage.c13;
import defpackage.fp1;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.l;
import defpackage.m41;
import defpackage.m80;
import defpackage.o41;
import defpackage.p41;
import defpackage.q60;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.w31;
import defpackage.x90;
import defpackage.xh3;
import defpackage.ya0;
import defpackage.zs2;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class FlowExtKt {
    private static final Object NULL = new Object();

    /* JADX INFO: Add missing generic type declarations: [R] */
    @ie0(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1", f = "FlowExt.kt", l = {86}, m = "invokeSuspend")
    public static final class a<R> extends xh3 implements m41<SimpleProducerScope<R>, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ tz0<T> c;
        public final /* synthetic */ o41<vz0<? super R>, T, x90<? super jq3>, Object> d;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: androidx.paging.FlowExtKt$a$a, reason: collision with other inner class name */
        @ie0(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1$1", f = "FlowExt.kt", l = {87}, m = "invokeSuspend")
        public static final class C0031a<T> extends xh3 implements m41<T, x90<? super jq3>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ o41<vz0<? super R>, T, x90<? super jq3>, Object> c;
            public final /* synthetic */ ChannelFlowCollector<R> d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0031a(o41<? super vz0<? super R>, ? super T, ? super x90<? super jq3>, ? extends Object> o41Var, ChannelFlowCollector<R> channelFlowCollector, x90<? super C0031a> x90Var) {
                super(2, x90Var);
                this.c = o41Var;
                this.d = channelFlowCollector;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                C0031a c0031a = new C0031a(this.c, this.d, x90Var);
                c0031a.b = obj;
                return c0031a;
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
                return ((C0031a) create(obj, x90Var)).invokeSuspend(jq3.a);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.FlowExtKt$a$a<T> for r4v1 'this'  java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // defpackage.zi
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                    int r1 = r4.a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    defpackage.jk2.r(r5)
                    goto L27
                Ld:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L15:
                    defpackage.jk2.r(r5)
                    java.lang.Object r5 = r4.b
                    o41<vz0<? super R>, T, x90<? super jq3>, java.lang.Object> r1 = r4.c
                    androidx.paging.ChannelFlowCollector<R> r3 = r4.d
                    r4.a = r2
                    java.lang.Object r5 = r1.invoke(r3, r5, r4)
                    if (r5 != r0) goto L27
                    return r0
                L27:
                    jq3 r5 = defpackage.jq3.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlowExtKt.a.C0031a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(tz0<? extends T> tz0Var, o41<? super vz0<? super R>, ? super T, ? super x90<? super jq3>, ? extends Object> o41Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = tz0Var;
            this.d = o41Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.c, this.d, x90Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((a) create((SimpleProducerScope) obj, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                SimpleProducerScope simpleProducerScope = (SimpleProducerScope) this.b;
                tz0<T> tz0Var = this.c;
                C0031a c0031a = new C0031a(this.d, new ChannelFlowCollector(simpleProducerScope), null);
                this.a = 1;
                if (jk2.g(tz0Var, c0031a, this) == ya0Var) {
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

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: androidx.paging.FlowExtKt$combineWithoutBatching$2, reason: invalid class name */
    @ie0(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2", f = "FlowExt.kt", l = {159}, m = "invokeSuspend")
    public static final class AnonymousClass2<R> extends xh3 implements m41<SimpleProducerScope<R>, x90<? super jq3>, Object> {
        public final /* synthetic */ tz0<T2> $otherFlow;
        public final /* synthetic */ tz0<T1> $this_combineWithoutBatching;
        public final /* synthetic */ p41<T1, T2, CombineSource, x90<? super R>, Object> $transform;
        private /* synthetic */ Object L$0;
        public int label;

        /* JADX INFO: renamed from: androidx.paging.FlowExtKt$combineWithoutBatching$2$2, reason: invalid class name and collision with other inner class name */
        public static final class C00322 extends fp1 implements w31<jq3> {
            public final /* synthetic */ q60 $parentJob;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00322(q60 q60Var) {
                super(0);
                this.$parentJob = q60Var;
            }

            @Override // defpackage.w31
            public /* bridge */ /* synthetic */ jq3 invoke() {
                invoke2();
                return jq3.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$parentJob.a(null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(tz0<? extends T1> tz0Var, tz0<? extends T2> tz0Var2, p41<? super T1, ? super T2, ? super CombineSource, ? super x90<? super R>, ? extends Object> p41Var, x90<? super AnonymousClass2> x90Var) {
            super(2, x90Var);
            this.$this_combineWithoutBatching = tz0Var;
            this.$otherFlow = tz0Var2;
            this.$transform = p41Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_combineWithoutBatching, this.$otherFlow, this.$transform, x90Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo4invoke(SimpleProducerScope<R> simpleProducerScope, x90<? super jq3> x90Var) {
            return ((AnonymousClass2) create(simpleProducerScope, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                jk2.r(obj);
                SimpleProducerScope simpleProducerScope = (SimpleProducerScope) this.L$0;
                AtomicInteger atomicInteger = new AtomicInteger(2);
                UnbatchedFlowCombiner unbatchedFlowCombiner = new UnbatchedFlowCombiner(new FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1(simpleProducerScope, this.$transform, null));
                q60 q60VarB = l.b();
                tz0[] tz0VarArr = {this.$this_combineWithoutBatching, this.$otherFlow};
                int i2 = 0;
                int i3 = 0;
                while (i2 < 2) {
                    m80.f(simpleProducerScope, q60VarB, 0, new FlowExtKt$combineWithoutBatching$2$1$1(tz0VarArr[i2], atomicInteger, simpleProducerScope, unbatchedFlowCombiner, i3, null), 2);
                    i2++;
                    atomicInteger = atomicInteger;
                    i3++;
                }
                C00322 c00322 = new C00322(q60VarB);
                this.label = 1;
                if (simpleProducerScope.awaitClose(c00322, this) == ya0Var) {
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

        public final Object invokeSuspend$$forInline(Object obj) {
            SimpleProducerScope simpleProducerScope = (SimpleProducerScope) this.L$0;
            AtomicInteger atomicInteger = new AtomicInteger(2);
            UnbatchedFlowCombiner unbatchedFlowCombiner = new UnbatchedFlowCombiner(new FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1(simpleProducerScope, this.$transform, null));
            q60 q60VarB = l.b();
            tz0[] tz0VarArr = {this.$this_combineWithoutBatching, this.$otherFlow};
            int i = 0;
            int i2 = 0;
            while (i2 < 2) {
                m80.f(simpleProducerScope, q60VarB, 0, new FlowExtKt$combineWithoutBatching$2$1$1(tz0VarArr[i2], atomicInteger, simpleProducerScope, unbatchedFlowCombiner, i, null), 2);
                i2++;
                atomicInteger = atomicInteger;
                i++;
            }
            simpleProducerScope.awaitClose(new C00322(q60VarB), this);
            return jq3.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: androidx.paging.FlowExtKt$simpleFlatMapLatest$1, reason: invalid class name */
    @ie0(c = "androidx.paging.FlowExtKt$simpleFlatMapLatest$1", f = "FlowExt.kt", l = {96, 96}, m = "invokeSuspend")
    public static final class AnonymousClass1<R, T> extends xh3 implements o41<vz0<? super R>, T, x90<? super jq3>, Object> {
        public final /* synthetic */ m41<T, x90<? super tz0<? extends R>>, Object> $transform;
        private /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(m41<? super T, ? super x90<? super tz0<? extends R>>, ? extends Object> m41Var, x90<? super AnonymousClass1> x90Var) {
            super(3, x90Var);
            this.$transform = m41Var;
        }

        @Override // defpackage.o41
        public final Object invoke(vz0<? super R> vz0Var, T t, x90<? super jq3> x90Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, x90Var);
            anonymousClass1.L$0 = vz0Var;
            anonymousClass1.L$1 = t;
            return anonymousClass1.invokeSuspend(jq3.a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.FlowExtKt$simpleFlatMapLatest$1<R, T> for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.zi
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                defpackage.jk2.r(r6)
                goto L45
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L18:
                java.lang.Object r1 = r5.L$0
                vz0 r1 = (defpackage.vz0) r1
                defpackage.jk2.r(r6)
                goto L37
            L20:
                defpackage.jk2.r(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                vz0 r1 = (defpackage.vz0) r1
                java.lang.Object r6 = r5.L$1
                m41<T, x90<? super tz0<? extends R>>, java.lang.Object> r4 = r5.$transform
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r6 = r4.mo4invoke(r6, r5)
                if (r6 != r0) goto L37
                return r0
            L37:
                tz0 r6 = (defpackage.tz0) r6
                r3 = 0
                r5.L$0 = r3
                r5.label = r2
                java.lang.Object r6 = defpackage.jk2.l(r1, r6, r5)
                if (r6 != r0) goto L45
                return r0
            L45:
                jq3 r6 = defpackage.jq3.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlowExtKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.FlowExtKt$simpleFlatMapLatest$1<R, T> for r2v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r3) {
            /*
                r2 = this;
                java.lang.Object r3 = r2.L$0
                vz0 r3 = (defpackage.vz0) r3
                java.lang.Object r0 = r2.L$1
                m41<T, x90<? super tz0<? extends R>>, java.lang.Object> r1 = r2.$transform
                java.lang.Object r0 = r1.mo4invoke(r0, r2)
                tz0 r0 = (defpackage.tz0) r0
                defpackage.jk2.l(r3, r0, r2)
                jq3 r3 = defpackage.jq3.a
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlowExtKt.AnonymousClass1.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: androidx.paging.FlowExtKt$simpleMapLatest$1, reason: invalid class name and case insensitive filesystem */
    @ie0(c = "androidx.paging.FlowExtKt$simpleMapLatest$1", f = "FlowExt.kt", l = {103, 103}, m = "invokeSuspend")
    public static final class C02281<R, T> extends xh3 implements o41<vz0<? super R>, T, x90<? super jq3>, Object> {
        public final /* synthetic */ m41<T, x90<? super R>, Object> $transform;
        private /* synthetic */ Object L$0;
        public /* synthetic */ Object L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02281(m41<? super T, ? super x90<? super R>, ? extends Object> m41Var, x90<? super C02281> x90Var) {
            super(3, x90Var);
            this.$transform = m41Var;
        }

        @Override // defpackage.o41
        public final Object invoke(vz0<? super R> vz0Var, T t, x90<? super jq3> x90Var) {
            C02281 c02281 = new C02281(this.$transform, x90Var);
            c02281.L$0 = vz0Var;
            c02281.L$1 = t;
            return c02281.invokeSuspend(jq3.a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.FlowExtKt$simpleMapLatest$1<R, T> for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.zi
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                defpackage.jk2.r(r6)
                goto L43
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L18:
                java.lang.Object r1 = r5.L$0
                vz0 r1 = (defpackage.vz0) r1
                defpackage.jk2.r(r6)
                goto L37
            L20:
                defpackage.jk2.r(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                vz0 r1 = (defpackage.vz0) r1
                java.lang.Object r6 = r5.L$1
                m41<T, x90<? super R>, java.lang.Object> r4 = r5.$transform
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r6 = r4.mo4invoke(r6, r5)
                if (r6 != r0) goto L37
                return r0
            L37:
                r3 = 0
                r5.L$0 = r3
                r5.label = r2
                java.lang.Object r6 = r1.emit(r6, r5)
                if (r6 != r0) goto L43
                return r0
            L43:
                jq3 r6 = defpackage.jq3.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlowExtKt.C02281.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.paging.FlowExtKt$simpleMapLatest$1<R, T> for r2v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r3) {
            /*
                r2 = this;
                java.lang.Object r3 = r2.L$0
                vz0 r3 = (defpackage.vz0) r3
                java.lang.Object r0 = r2.L$1
                m41<T, x90<? super R>, java.lang.Object> r1 = r2.$transform
                java.lang.Object r0 = r1.mo4invoke(r0, r2)
                r3.emit(r0, r2)
                jq3 r3 = defpackage.jq3.a
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlowExtKt.C02281.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.paging.FlowExtKt$simpleRunningReduce$1, reason: invalid class name and case insensitive filesystem */
    @ie0(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1", f = "FlowExt.kt", l = {222}, m = "invokeSuspend")
    public static final class C02291<T> extends xh3 implements m41<vz0<? super T>, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ tz0<T> c;
        public final /* synthetic */ o41<T, T, x90<? super T>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02291(tz0<? extends T> tz0Var, o41<? super T, ? super T, ? super x90<? super T>, ? extends Object> o41Var, x90<? super C02291> x90Var) {
            super(2, x90Var);
            this.c = tz0Var;
            this.d = o41Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            C02291 c02291 = new C02291(this.c, this.d, x90Var);
            c02291.b = obj;
            return c02291;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((C02291) create((vz0) obj, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                vz0 vz0Var = (vz0) this.b;
                zs2 zs2Var = new zs2();
                zs2Var.a = (T) FlowExtKt.NULL;
                tz0<T> tz0Var = this.c;
                FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1 flowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1 = new FlowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1(zs2Var, this.d, vz0Var);
                this.a = 1;
                if (tz0Var.collect(flowExtKt$simpleRunningReduce$1$invokeSuspend$$inlined$collect$1, this) == ya0Var) {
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

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: androidx.paging.FlowExtKt$simpleScan$1, reason: invalid class name and case insensitive filesystem */
    @ie0(c = "androidx.paging.FlowExtKt$simpleScan$1", f = "FlowExt.kt", l = {52, 222}, m = "invokeSuspend")
    public static final class C02301<R> extends xh3 implements m41<vz0<? super R>, x90<? super jq3>, Object> {
        public zs2 a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ R d;
        public final /* synthetic */ tz0<T> e;
        public final /* synthetic */ o41<R, T, x90<? super R>, Object> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02301(R r, tz0<? extends T> tz0Var, o41<? super R, ? super T, ? super x90<? super R>, ? extends Object> o41Var, x90<? super C02301> x90Var) {
            super(2, x90Var);
            this.d = r;
            this.e = tz0Var;
            this.f = o41Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            C02301 c02301 = new C02301(this.d, this.e, this.f, x90Var);
            c02301.c = obj;
            return c02301;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((C02301) create((vz0) obj, x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type x90 to androidx.paging.FlowExtKt$simpleScan$1<R> for r6v1 'this'  x90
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
                int r1 = r6.b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                defpackage.jk2.r(r7)
                goto L57
            L10:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L18:
                zs2 r1 = r6.a
                java.lang.Object r3 = r6.c
                vz0 r3 = (defpackage.vz0) r3
                defpackage.jk2.r(r7)
                goto L40
            L22:
                defpackage.jk2.r(r7)
                java.lang.Object r7 = r6.c
                vz0 r7 = (defpackage.vz0) r7
                zs2 r1 = new zs2
                r1.<init>()
                R r4 = r6.d
                r1.a = r4
                r6.c = r7
                r6.a = r1
                r6.b = r3
                java.lang.Object r3 = r7.emit(r4, r6)
                if (r3 != r0) goto L3f
                return r0
            L3f:
                r3 = r7
            L40:
                tz0<T> r7 = r6.e
                o41<R, T, x90<? super R>, java.lang.Object> r4 = r6.f
                androidx.paging.FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1 r5 = new androidx.paging.FlowExtKt$simpleScan$1$invokeSuspend$$inlined$collect$1
                r5.<init>(r1, r4, r3)
                r1 = 0
                r6.c = r1
                r6.a = r1
                r6.b = r2
                java.lang.Object r7 = r7.collect(r5, r6)
                if (r7 != r0) goto L57
                return r0
            L57:
                jq3 r7 = defpackage.jq3.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlowExtKt.C02301.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final <T1, T2, R> Object combineWithoutBatching(tz0<? extends T1> tz0Var, tz0<? extends T2> tz0Var2, p41<? super T1, ? super T2, ? super CombineSource, ? super x90<? super R>, ? extends Object> p41Var, x90<? super tz0<? extends R>> x90Var) {
        return SimpleChannelFlowKt.simpleChannelFlow(new AnonymousClass2(tz0Var, tz0Var2, p41Var, null));
    }

    public static final <T, R> tz0<R> simpleFlatMapLatest(tz0<? extends T> tz0Var, m41<? super T, ? super x90<? super tz0<? extends R>>, ? extends Object> m41Var) {
        kb.f(tz0Var, "<this>");
        kb.f(m41Var, "transform");
        return simpleTransformLatest(tz0Var, new AnonymousClass1(m41Var, null));
    }

    public static final <T, R> tz0<R> simpleMapLatest(tz0<? extends T> tz0Var, m41<? super T, ? super x90<? super R>, ? extends Object> m41Var) {
        kb.f(tz0Var, "<this>");
        kb.f(m41Var, "transform");
        return simpleTransformLatest(tz0Var, new C02281(m41Var, null));
    }

    public static final <T> tz0<T> simpleRunningReduce(tz0<? extends T> tz0Var, o41<? super T, ? super T, ? super x90<? super T>, ? extends Object> o41Var) {
        kb.f(tz0Var, "<this>");
        kb.f(o41Var, "operation");
        return new c13(new C02291(tz0Var, o41Var, null));
    }

    public static final <T, R> tz0<R> simpleScan(tz0<? extends T> tz0Var, R r, o41<? super R, ? super T, ? super x90<? super R>, ? extends Object> o41Var) {
        kb.f(tz0Var, "<this>");
        kb.f(o41Var, "operation");
        return new c13(new C02301(r, tz0Var, o41Var, null));
    }

    public static final <T, R> tz0<R> simpleTransformLatest(tz0<? extends T> tz0Var, o41<? super vz0<? super R>, ? super T, ? super x90<? super jq3>, ? extends Object> o41Var) {
        kb.f(tz0Var, "<this>");
        kb.f(o41Var, "transform");
        return SimpleChannelFlowKt.simpleChannelFlow(new a(tz0Var, o41Var, null));
    }
}
