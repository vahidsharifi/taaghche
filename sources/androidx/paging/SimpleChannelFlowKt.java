package androidx.paging;

import defpackage.a00;
import defpackage.c13;
import defpackage.ic;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.pz;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;

/* JADX INFO: loaded from: classes.dex */
public final class SimpleChannelFlowKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @ie0(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1", f = "SimpleChannelFlow.kt", l = {46}, m = "invokeSuspend")
    public static final class a<T> extends xh3 implements m41<vz0<? super T>, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ m41<SimpleProducerScope<T>, x90<? super jq3>, Object> c;

        /* JADX INFO: renamed from: androidx.paging.SimpleChannelFlowKt$a$a, reason: collision with other inner class name */
        @ie0(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1", f = "SimpleChannelFlow.kt", l = {64, 65}, m = "invokeSuspend")
        public static final class C0037a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public a00 a;
            public int b;
            public /* synthetic */ Object c;
            public final /* synthetic */ vz0<T> d;
            public final /* synthetic */ m41<SimpleProducerScope<T>, x90<? super jq3>, Object> e;

            /* JADX INFO: renamed from: androidx.paging.SimpleChannelFlowKt$a$a$a, reason: collision with other inner class name */
            @ie0(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1", f = "SimpleChannelFlow.kt", l = {52}, m = "invokeSuspend")
            public static final class C0038a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
                public int a;
                public final /* synthetic */ pz<T> b;
                public final /* synthetic */ m41<SimpleProducerScope<T>, x90<? super jq3>, Object> c;

                /* JADX INFO: renamed from: androidx.paging.SimpleChannelFlowKt$a$a$a$a, reason: collision with other inner class name */
                @ie0(c = "androidx.paging.SimpleChannelFlowKt$simpleChannelFlow$1$1$producer$1$1", f = "SimpleChannelFlow.kt", l = {57}, m = "invokeSuspend")
                public static final class C0039a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
                    public int a;
                    public /* synthetic */ Object b;
                    public final /* synthetic */ pz<T> c;
                    public final /* synthetic */ m41<SimpleProducerScope<T>, x90<? super jq3>, Object> d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0039a(pz<T> pzVar, m41<? super SimpleProducerScope<T>, ? super x90<? super jq3>, ? extends Object> m41Var, x90<? super C0039a> x90Var) {
                        super(2, x90Var);
                        this.c = pzVar;
                        this.d = m41Var;
                    }

                    @Override // defpackage.zi
                    public final x90<jq3> create(Object obj, x90<?> x90Var) {
                        C0039a c0039a = new C0039a(this.c, this.d, x90Var);
                        c0039a.b = obj;
                        return c0039a;
                    }

                    @Override // defpackage.m41
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
                        return ((C0039a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
                    }

                    @Override // defpackage.zi
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
                        int i = this.a;
                        if (i == 0) {
                            jk2.r(obj);
                            SimpleProducerScopeImpl simpleProducerScopeImpl = new SimpleProducerScopeImpl((xa0) this.b, this.c);
                            m41<SimpleProducerScope<T>, x90<? super jq3>, Object> m41Var = this.d;
                            this.a = 1;
                            if (m41Var.mo4invoke(simpleProducerScopeImpl, this) == ya0Var) {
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
                /* JADX WARN: Multi-variable type inference failed */
                public C0038a(pz<T> pzVar, m41<? super SimpleProducerScope<T>, ? super x90<? super jq3>, ? extends Object> m41Var, x90<? super C0038a> x90Var) {
                    super(2, x90Var);
                    this.b = pzVar;
                    this.c = m41Var;
                }

                @Override // defpackage.zi
                public final x90<jq3> create(Object obj, x90<?> x90Var) {
                    return new C0038a(this.b, this.c, x90Var);
                }

                @Override // defpackage.m41
                /* JADX INFO: renamed from: invoke */
                public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
                    return ((C0038a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
                }

                @Override // defpackage.zi
                public final Object invokeSuspend(Object obj) throws Throwable {
                    ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
                    int i = this.a;
                    try {
                        if (i == 0) {
                            jk2.r(obj);
                            C0039a c0039a = new C0039a(this.b, this.c, null);
                            this.a = 1;
                            if (ic.f(c0039a, this) == ya0Var) {
                                return ya0Var;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            jk2.r(obj);
                        }
                        this.b.close(null);
                    } catch (Throwable th) {
                        this.b.close(th);
                    }
                    return jq3.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0037a(vz0<? super T> vz0Var, m41<? super SimpleProducerScope<T>, ? super x90<? super jq3>, ? extends Object> m41Var, x90<? super C0037a> x90Var) {
                super(2, x90Var);
                this.d = vz0Var;
                this.e = m41Var;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                C0037a c0037a = new C0037a(this.d, this.e, x90Var);
                c0037a.c = obj;
                return c0037a;
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
                return ((C0037a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x005b A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x007d -> B:12:0x004f). Please report as a decompilation issue!!! */
            @Override // defpackage.zi
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
                /*
                    r9 = this;
                    ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                    int r1 = r9.b
                    r2 = 1
                    r3 = 2
                    r4 = 0
                    if (r1 == 0) goto L2d
                    if (r1 == r2) goto L1f
                    if (r1 != r3) goto L17
                    a00 r1 = r9.a
                    java.lang.Object r5 = r9.c
                    um1 r5 = (defpackage.um1) r5
                    defpackage.jk2.r(r10)
                    goto L4e
                L17:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r0)
                    throw r10
                L1f:
                    a00 r1 = r9.a
                    java.lang.Object r5 = r9.c
                    um1 r5 = (defpackage.um1) r5
                    defpackage.jk2.r(r10)
                    r6 = r5
                    r5 = r1
                    r1 = r0
                    r0 = r9
                    goto L62
                L2d:
                    defpackage.jk2.r(r10)
                    java.lang.Object r10 = r9.c
                    xa0 r10 = (defpackage.xa0) r10
                    r1 = 6
                    r5 = 0
                    pz r1 = defpackage.ic.a(r5, r4, r1)
                    androidx.paging.SimpleChannelFlowKt$a$a$a r6 = new androidx.paging.SimpleChannelFlowKt$a$a$a
                    m41<androidx.paging.SimpleProducerScope<T>, x90<? super jq3>, java.lang.Object> r7 = r9.e
                    r6.<init>(r1, r7, r4)
                    r7 = 3
                    um1 r5 = defpackage.m80.f(r10, r4, r5, r6, r7)
                    k r1 = (defpackage.k) r1
                    k$a r10 = new k$a
                    r10.<init>(r1)
                    r1 = r10
                L4e:
                    r10 = r9
                L4f:
                    r10.c = r5
                    r10.a = r1
                    r10.b = r2
                    java.lang.Object r6 = r1.a(r10)
                    if (r6 != r0) goto L5c
                    return r0
                L5c:
                    r8 = r0
                    r0 = r10
                    r10 = r6
                    r6 = r5
                    r5 = r1
                    r1 = r8
                L62:
                    java.lang.Boolean r10 = (java.lang.Boolean) r10
                    boolean r10 = r10.booleanValue()
                    if (r10 == 0) goto L82
                    java.lang.Object r10 = r5.next()
                    vz0<T> r7 = r0.d
                    r0.c = r6
                    r0.a = r5
                    r0.b = r3
                    java.lang.Object r10 = r7.emit(r10, r0)
                    if (r10 != r1) goto L7d
                    return r1
                L7d:
                    r10 = r0
                    r0 = r1
                    r1 = r5
                    r5 = r6
                    goto L4f
                L82:
                    r6.a(r4)
                    jq3 r10 = defpackage.jq3.a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SimpleChannelFlowKt.a.C0037a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(m41<? super SimpleProducerScope<T>, ? super x90<? super jq3>, ? extends Object> m41Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = m41Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.c, x90Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((a) create((vz0) obj, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                C0037a c0037a = new C0037a((vz0) this.b, this.c, null);
                this.a = 1;
                if (ic.f(c0037a, this) == ya0Var) {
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

    public static final <T> tz0<T> simpleChannelFlow(m41<? super SimpleProducerScope<T>, ? super x90<? super jq3>, ? extends Object> m41Var) {
        kb.f(m41Var, "block");
        return jk2.b(new c13(new a(m41Var, null)), -2);
    }
}
