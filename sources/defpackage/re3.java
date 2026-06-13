package defpackage;

import kotlin.KotlinNothingValueException;

/* JADX INFO: loaded from: classes3.dex */
public final class re3 implements ta3 {

    @ie0(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", l = {155}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<vz0<? super ra3>, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ ue3<Integer> c;

        /* JADX INFO: renamed from: re3$a$a, reason: collision with other inner class name */
        public static final class C0176a<T> implements vz0 {
            public final /* synthetic */ xs2 a;
            public final /* synthetic */ vz0<ra3> b;

            /* JADX INFO: renamed from: re3$a$a$a, reason: collision with other inner class name */
            @ie0(c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", f = "SharingStarted.kt", l = {158}, m = "emit")
            public static final class C0177a extends z90 {
                public /* synthetic */ Object a;
                public final /* synthetic */ C0176a<T> b;
                public int c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0177a(C0176a<? super T> c0176a, x90<? super C0177a> x90Var) {
                    super(x90Var);
                    this.b = c0176a;
                }

                @Override // defpackage.zi
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.c |= Integer.MIN_VALUE;
                    return this.b.b(0, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0176a(xs2 xs2Var, vz0<? super ra3> vz0Var) {
                this.a = xs2Var;
                this.b = vz0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object b(int r5, defpackage.x90<? super defpackage.jq3> r6) throws java.lang.Throwable {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof re3.a.C0176a.C0177a
                    if (r0 == 0) goto L13
                    r0 = r6
                    re3$a$a$a r0 = (re3.a.C0176a.C0177a) r0
                    int r1 = r0.c
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.c = r1
                    goto L18
                L13:
                    re3$a$a$a r0 = new re3$a$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.a
                    ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                    int r2 = r0.c
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    defpackage.jk2.r(r6)
                    goto L49
                L27:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L2f:
                    defpackage.jk2.r(r6)
                    if (r5 <= 0) goto L4c
                    xs2 r5 = r4.a
                    boolean r6 = r5.a
                    if (r6 != 0) goto L4c
                    r5.a = r3
                    vz0<ra3> r5 = r4.b
                    ra3 r6 = defpackage.ra3.START
                    r0.c = r3
                    java.lang.Object r5 = r5.emit(r6, r0)
                    if (r5 != r1) goto L49
                    return r1
                L49:
                    jq3 r5 = defpackage.jq3.a
                    return r5
                L4c:
                    jq3 r5 = defpackage.jq3.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: re3.a.C0176a.b(int, x90):java.lang.Object");
            }

            @Override // defpackage.vz0
            public final /* bridge */ /* synthetic */ Object emit(Object obj, x90 x90Var) {
                return b(((Number) obj).intValue(), x90Var);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ue3<Integer> ue3Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = ue3Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.c, x90Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(vz0<? super ra3> vz0Var, x90<? super jq3> x90Var) throws Throwable {
            ((a) create(vz0Var, x90Var)).invokeSuspend(jq3.a);
            return ya0.COROUTINE_SUSPENDED;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                vz0 vz0Var = (vz0) this.b;
                xs2 xs2Var = new xs2();
                ue3<Integer> ue3Var = this.c;
                C0176a c0176a = new C0176a(xs2Var, vz0Var);
                this.a = 1;
                if (ue3Var.collect(c0176a, this) == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // defpackage.ta3
    public final tz0<ra3> a(ue3<Integer> ue3Var) {
        return new c13(new a(ue3Var, null));
    }

    public final String toString() {
        return "SharingStarted.Lazily";
    }
}
