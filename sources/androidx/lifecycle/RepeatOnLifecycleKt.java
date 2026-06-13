package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import defpackage.fi0;
import defpackage.ic;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.jz1;
import defpackage.kb;
import defpackage.lz1;
import defpackage.m41;
import defpackage.m80;
import defpackage.ql0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.ya0;
import defpackage.zs2;

/* JADX INFO: loaded from: classes.dex */
public final class RepeatOnLifecycleKt {

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3, reason: invalid class name */
    @ie0(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {84}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ Lifecycle c;
        public final /* synthetic */ Lifecycle.State d;
        public final /* synthetic */ m41<xa0, x90<? super jq3>, Object> e;

        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
        @ie0(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {166}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public zs2 a;
            public zs2 b;
            public Lifecycle.State c;
            public Lifecycle d;
            public xa0 e;
            public m41 f;
            public int g;
            public final /* synthetic */ Lifecycle h;
            public final /* synthetic */ Lifecycle.State i;
            public final /* synthetic */ xa0 j;
            public final /* synthetic */ m41<xa0, x90<? super jq3>, Object> k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, xa0 xa0Var, m41<? super xa0, ? super x90<? super jq3>, ? extends Object> m41Var, x90<? super AnonymousClass1> x90Var) {
                super(2, x90Var);
                this.h = lifecycle;
                this.i = state;
                this.j = xa0Var;
                this.k = m41Var;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new AnonymousClass1(this.h, this.i, this.j, this.k, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
                return ((AnonymousClass1) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
            /* JADX WARN: Type inference failed for: r15v0, types: [T, androidx.lifecycle.LifecycleObserver, androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // defpackage.zi
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
                /*
                    r16 = this;
                    r1 = r16
                    ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                    int r2 = r1.g
                    r3 = 0
                    r4 = 1
                    if (r2 == 0) goto L1f
                    if (r2 != r4) goto L17
                    zs2 r2 = r1.b
                    zs2 r4 = r1.a
                    defpackage.jk2.r(r17)     // Catch: java.lang.Throwable -> L14
                    goto L7e
                L14:
                    r0 = move-exception
                    goto L98
                L17:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r2)
                    throw r0
                L1f:
                    defpackage.jk2.r(r17)
                    androidx.lifecycle.Lifecycle r2 = r1.h
                    androidx.lifecycle.Lifecycle$State r2 = r2.getCurrentState()
                    androidx.lifecycle.Lifecycle$State r5 = androidx.lifecycle.Lifecycle.State.DESTROYED
                    if (r2 != r5) goto L2f
                    jq3 r0 = defpackage.jq3.a
                    return r0
                L2f:
                    zs2 r2 = new zs2
                    r2.<init>()
                    zs2 r12 = new zs2
                    r12.<init>()
                    androidx.lifecycle.Lifecycle$State r5 = r1.i     // Catch: java.lang.Throwable -> L95
                    androidx.lifecycle.Lifecycle r13 = r1.h     // Catch: java.lang.Throwable -> L95
                    xa0 r7 = r1.j     // Catch: java.lang.Throwable -> L95
                    m41<xa0, x90<? super jq3>, java.lang.Object> r11 = r1.k     // Catch: java.lang.Throwable -> L95
                    r1.a = r2     // Catch: java.lang.Throwable -> L95
                    r1.b = r12     // Catch: java.lang.Throwable -> L95
                    r1.c = r5     // Catch: java.lang.Throwable -> L95
                    r1.d = r13     // Catch: java.lang.Throwable -> L95
                    r1.e = r7     // Catch: java.lang.Throwable -> L95
                    r1.f = r11     // Catch: java.lang.Throwable -> L95
                    r1.g = r4     // Catch: java.lang.Throwable -> L95
                    uu r14 = new uu     // Catch: java.lang.Throwable -> L95
                    x90 r6 = defpackage.je0.t(r16)     // Catch: java.lang.Throwable -> L95
                    r14.<init>(r6, r4)     // Catch: java.lang.Throwable -> L95
                    r14.u()     // Catch: java.lang.Throwable -> L95
                    androidx.lifecycle.Lifecycle$Event r6 = androidx.lifecycle.Lifecycle.Event.upTo(r5)     // Catch: java.lang.Throwable -> L95
                    androidx.lifecycle.Lifecycle$Event r8 = androidx.lifecycle.Lifecycle.Event.downFrom(r5)     // Catch: java.lang.Throwable -> L95
                    x52 r10 = defpackage.oa0.b()     // Catch: java.lang.Throwable -> L95
                    androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 r15 = new androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1     // Catch: java.lang.Throwable -> L95
                    r4 = r15
                    r5 = r6
                    r6 = r2
                    r9 = r14
                    r4.<init>()     // Catch: java.lang.Throwable -> L95
                    r12.a = r15     // Catch: java.lang.Throwable -> L95
                    r13.addObserver(r15)     // Catch: java.lang.Throwable -> L95
                    java.lang.Object r4 = r14.t()     // Catch: java.lang.Throwable -> L95
                    if (r4 != r0) goto L7c
                    return r0
                L7c:
                    r4 = r2
                    r2 = r12
                L7e:
                    T r0 = r4.a
                    um1 r0 = (defpackage.um1) r0
                    if (r0 == 0) goto L87
                    r0.a(r3)
                L87:
                    T r0 = r2.a
                    androidx.lifecycle.LifecycleEventObserver r0 = (androidx.lifecycle.LifecycleEventObserver) r0
                    if (r0 == 0) goto L92
                    androidx.lifecycle.Lifecycle r2 = r1.h
                    r2.removeObserver(r0)
                L92:
                    jq3 r0 = defpackage.jq3.a
                    return r0
                L95:
                    r0 = move-exception
                    r4 = r2
                    r2 = r12
                L98:
                    T r4 = r4.a
                    um1 r4 = (defpackage.um1) r4
                    if (r4 == 0) goto La1
                    r4.a(r3)
                La1:
                    T r2 = r2.a
                    androidx.lifecycle.LifecycleEventObserver r2 = (androidx.lifecycle.LifecycleEventObserver) r2
                    if (r2 == 0) goto Lac
                    androidx.lifecycle.Lifecycle r3 = r1.h
                    r3.removeObserver(r2)
                Lac:
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.RepeatOnLifecycleKt.AnonymousClass3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Lifecycle lifecycle, Lifecycle.State state, m41<? super xa0, ? super x90<? super jq3>, ? extends Object> m41Var, x90<? super AnonymousClass3> x90Var) {
            super(2, x90Var);
            this.c = lifecycle;
            this.d = state;
            this.e = m41Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.c, this.d, this.e, x90Var);
            anonymousClass3.b = obj;
            return anonymousClass3;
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
                xa0 xa0Var = (xa0) this.b;
                fi0 fi0Var = ql0.a;
                jz1 jz1VarN = lz1.a.N();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.c, this.d, xa0Var, this.e, null);
                this.a = 1;
                if (m80.k(jz1VarN, anonymousClass1, this) == ya0Var) {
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

    public static final Object repeatOnLifecycle(Lifecycle lifecycle, Lifecycle.State state, m41<? super xa0, ? super x90<? super jq3>, ? extends Object> m41Var, x90<? super jq3> x90Var) {
        if (!(state != Lifecycle.State.INITIALIZED)) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString());
        }
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return jq3.a;
        }
        Object objF = ic.f(new AnonymousClass3(lifecycle, state, m41Var, null), x90Var);
        return objF == ya0.COROUTINE_SUSPENDED ? objF : jq3.a;
    }

    public static final Object repeatOnLifecycle(LifecycleOwner lifecycleOwner, Lifecycle.State state, m41<? super xa0, ? super x90<? super jq3>, ? extends Object> m41Var, x90<? super jq3> x90Var) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        kb.e(lifecycle, "lifecycle");
        Object objRepeatOnLifecycle = repeatOnLifecycle(lifecycle, state, m41Var, x90Var);
        return objRepeatOnLifecycle == ya0.COROUTINE_SUSPENDED ? objRepeatOnLifecycle : jq3.a;
    }
}
