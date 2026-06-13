package androidx.paging;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.ah0;
import defpackage.ia3;
import defpackage.ie0;
import defpackage.jq3;
import defpackage.kb;
import defpackage.qe2;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.w52;
import defpackage.x90;
import defpackage.ya0;
import defpackage.z90;

/* JADX INFO: loaded from: classes.dex */
public final class ConflatedEventBus<T> {
    private final tz0<T> flow;
    private final w52<qe2<Integer, T>> state;

    /* JADX WARN: Illegal instructions before constructor call */
    public ConflatedEventBus() {
        ah0 ah0Var = null;
        this(ah0Var, 1, ah0Var);
    }

    public ConflatedEventBus(T t) {
        final w52<qe2<Integer, T>> w52VarC = ia3.c(new qe2(Integer.MIN_VALUE, t));
        this.state = w52VarC;
        this.flow = new tz0<T>() { // from class: androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements vz0<qe2<? extends Integer, ? extends T>> {
                public final /* synthetic */ vz0 $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @ie0(c = "androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1$2", f = "ConflatedEventBus.kt", l = {TsExtractor.TS_STREAM_TYPE_DTS}, m = "emit")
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
                @Override // defpackage.vz0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object emit(java.lang.Object r5, defpackage.x90 r6) throws java.lang.Throwable {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1$2$1 r0 = (androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1$2$1 r0 = new androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        defpackage.jk2.r(r6)
                        goto L44
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        defpackage.jk2.r(r6)
                        vz0 r6 = r4.$this_unsafeFlow$inlined
                        qe2 r5 = (defpackage.qe2) r5
                        B r5 = r5.b
                        if (r5 != 0) goto L3b
                        goto L44
                    L3b:
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L44
                        return r1
                    L44:
                        jq3 r5 = defpackage.jq3.a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, x90):java.lang.Object");
                }
            }

            @Override // defpackage.tz0
            public Object collect(vz0 vz0Var, x90 x90Var) {
                Object objCollect = w52VarC.collect(new AnonymousClass2(vz0Var), x90Var);
                return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
            }
        };
    }

    public final tz0<T> getFlow() {
        return this.flow;
    }

    public final void send(T t) {
        kb.f(t, "data");
        w52<qe2<Integer, T>> w52Var = this.state;
        w52Var.setValue(new qe2<>(Integer.valueOf(w52Var.getValue().a.intValue() + 1), t));
    }

    public /* synthetic */ ConflatedEventBus(Object obj, int i, ah0 ah0Var) {
        this((i & 1) != 0 ? null : obj);
    }
}
