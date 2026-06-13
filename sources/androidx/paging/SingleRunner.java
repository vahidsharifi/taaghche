package androidx.paging;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.ah0;
import defpackage.ie0;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.oa0;
import defpackage.um1;
import defpackage.x52;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.y31;
import defpackage.y52;
import defpackage.z90;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class SingleRunner {
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_PRIORITY = 0;
    private final a holder;

    public static final class CancelIsolatedRunnerException extends CancellationException {
        public final SingleRunner a;

        public CancelIsolatedRunnerException(SingleRunner singleRunner) {
            kb.f(singleRunner, "runner");
            this.a = singleRunner;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ah0 ah0Var) {
            this();
        }
    }

    public static final class a {
        public final SingleRunner a;
        public final boolean b;
        public final y52 c;
        public um1 d;
        public int e;

        /* JADX INFO: renamed from: androidx.paging.SingleRunner$a$a, reason: collision with other inner class name */
        @ie0(c = "androidx.paging.SingleRunner$Holder", f = "SingleRunner.kt", l = {TsExtractor.TS_STREAM_TYPE_AC3}, m = "onFinish")
        public static final class C0040a extends z90 {
            public a a;
            public um1 b;
            public y52 c;
            public /* synthetic */ Object d;
            public int f;

            public C0040a(x90<? super C0040a> x90Var) {
                super(x90Var);
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) {
                this.d = obj;
                this.f |= Integer.MIN_VALUE;
                return a.this.a(null, this);
            }
        }

        @ie0(c = "androidx.paging.SingleRunner$Holder", f = "SingleRunner.kt", l = {TsExtractor.TS_STREAM_TYPE_AC3, 100}, m = "tryEnqueue")
        public static final class b extends z90 {
            public a a;
            public um1 b;
            public x52 c;
            public int d;
            public /* synthetic */ Object e;
            public int g;

            public b(x90<? super b> x90Var) {
                super(x90Var);
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) {
                this.e = obj;
                this.g |= Integer.MIN_VALUE;
                return a.this.b(0, null, this);
            }
        }

        public a(SingleRunner singleRunner, boolean z) {
            kb.f(singleRunner, "singleRunner");
            this.a = singleRunner;
            this.b = z;
            this.c = (y52) oa0.b();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object a(defpackage.um1 r6, defpackage.x90<? super defpackage.jq3> r7) throws java.lang.Throwable {
            /*
                r5 = this;
                boolean r0 = r7 instanceof androidx.paging.SingleRunner.a.C0040a
                if (r0 == 0) goto L13
                r0 = r7
                androidx.paging.SingleRunner$a$a r0 = (androidx.paging.SingleRunner.a.C0040a) r0
                int r1 = r0.f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f = r1
                goto L18
            L13:
                androidx.paging.SingleRunner$a$a r0 = new androidx.paging.SingleRunner$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.d
                ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                int r2 = r0.f
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L38
                if (r2 != r3) goto L30
                y52 r6 = r0.c
                um1 r1 = r0.b
                androidx.paging.SingleRunner$a r0 = r0.a
                defpackage.jk2.r(r7)
                r7 = r6
                r6 = r1
                goto L4d
            L30:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L38:
                defpackage.jk2.r(r7)
                y52 r7 = r5.c
                r0.a = r5
                r0.b = r6
                r0.c = r7
                r0.f = r3
                java.lang.Object r0 = r7.a(r0)
                if (r0 != r1) goto L4c
                return r1
            L4c:
                r0 = r5
            L4d:
                um1 r1 = r0.d     // Catch: java.lang.Throwable -> L59
                if (r6 != r1) goto L53
                r0.d = r4     // Catch: java.lang.Throwable -> L59
            L53:
                jq3 r6 = defpackage.jq3.a     // Catch: java.lang.Throwable -> L59
                r7.b(r4)
                return r6
            L59:
                r6 = move-exception
                r7.b(r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SingleRunner.a.a(um1, x90):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r11v0, types: [um1] */
        /* JADX WARN: Type inference failed for: r11v1, types: [x52] */
        /* JADX WARN: Type inference failed for: r11v14 */
        /* JADX WARN: Type inference failed for: r11v15 */
        /* JADX WARN: Type inference failed for: r11v4, types: [x52] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v3, types: [um1] */
        /* JADX WARN: Type inference failed for: r2v4, types: [um1] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v7 */
        /* JADX WARN: Type inference failed for: r2v8 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object b(int r10, defpackage.um1 r11, defpackage.x90<? super java.lang.Boolean> r12) throws java.lang.Throwable {
            /*
                r9 = this;
                boolean r0 = r12 instanceof androidx.paging.SingleRunner.a.b
                if (r0 == 0) goto L13
                r0 = r12
                androidx.paging.SingleRunner$a$b r0 = (androidx.paging.SingleRunner.a.b) r0
                int r1 = r0.g
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.g = r1
                goto L18
            L13:
                androidx.paging.SingleRunner$a$b r0 = new androidx.paging.SingleRunner$a$b
                r0.<init>(r12)
            L18:
                java.lang.Object r12 = r0.e
                ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                int r2 = r0.g
                r3 = 2
                r4 = 0
                r5 = 1
                if (r2 == 0) goto L48
                if (r2 == r5) goto L3c
                if (r2 != r3) goto L34
                int r10 = r0.d
                x52 r11 = r0.c
                um1 r1 = r0.b
                androidx.paging.SingleRunner$a r0 = r0.a
                defpackage.jk2.r(r12)     // Catch: java.lang.Throwable -> La9
                goto L9b
            L34:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L3c:
                int r10 = r0.d
                x52 r11 = r0.c
                um1 r2 = r0.b
                androidx.paging.SingleRunner$a r6 = r0.a
                defpackage.jk2.r(r12)
                goto L61
            L48:
                defpackage.jk2.r(r12)
                y52 r12 = r9.c
                r0.a = r9
                r0.b = r11
                r0.c = r12
                r0.d = r10
                r0.g = r5
                java.lang.Object r2 = r12.a(r0)
                if (r2 != r1) goto L5e
                return r1
            L5e:
                r6 = r9
                r2 = r11
                r11 = r12
            L61:
                um1 r12 = r6.d     // Catch: java.lang.Throwable -> La9
                if (r12 == 0) goto L78
                boolean r7 = r12.isActive()     // Catch: java.lang.Throwable -> La9
                if (r7 == 0) goto L78
                int r7 = r6.e     // Catch: java.lang.Throwable -> La9
                if (r7 < r10) goto L78
                if (r7 != r10) goto L76
                boolean r7 = r6.b     // Catch: java.lang.Throwable -> La9
                if (r7 == 0) goto L76
                goto L78
            L76:
                r5 = 0
                goto La1
            L78:
                if (r12 != 0) goto L7b
                goto L85
            L7b:
                androidx.paging.SingleRunner$CancelIsolatedRunnerException r7 = new androidx.paging.SingleRunner$CancelIsolatedRunnerException     // Catch: java.lang.Throwable -> La9
                androidx.paging.SingleRunner r8 = r6.a     // Catch: java.lang.Throwable -> La9
                r7.<init>(r8)     // Catch: java.lang.Throwable -> La9
                r12.a(r7)     // Catch: java.lang.Throwable -> La9
            L85:
                if (r12 != 0) goto L88
                goto L9d
            L88:
                r0.a = r6     // Catch: java.lang.Throwable -> La9
                r0.b = r2     // Catch: java.lang.Throwable -> La9
                r0.c = r11     // Catch: java.lang.Throwable -> La9
                r0.d = r10     // Catch: java.lang.Throwable -> La9
                r0.g = r3     // Catch: java.lang.Throwable -> La9
                java.lang.Object r12 = r12.q0(r0)     // Catch: java.lang.Throwable -> La9
                if (r12 != r1) goto L99
                return r1
            L99:
                r1 = r2
                r0 = r6
            L9b:
                r6 = r0
                r2 = r1
            L9d:
                r6.d = r2     // Catch: java.lang.Throwable -> La9
                r6.e = r10     // Catch: java.lang.Throwable -> La9
            La1:
                java.lang.Boolean r10 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> La9
                r11.b(r4)
                return r10
            La9:
                r10 = move-exception
                r11.b(r4)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SingleRunner.a.b(int, um1, x90):java.lang.Object");
        }
    }

    @ie0(c = "androidx.paging.SingleRunner", f = "SingleRunner.kt", l = {49}, m = "runInIsolation")
    public static final class b extends z90 {
        public SingleRunner a;
        public /* synthetic */ Object b;
        public int d;

        public b(x90<? super b> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return SingleRunner.this.runInIsolation(0, null, this);
        }
    }

    @ie0(c = "androidx.paging.SingleRunner$runInIsolation$2", f = "SingleRunner.kt", l = {53, 59, 61, 61}, m = "invokeSuspend")
    public static final class c extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ int d;
        public final /* synthetic */ y31<x90<? super jq3>, Object> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(int i, y31<? super x90<? super jq3>, ? extends Object> y31Var, x90<? super c> x90Var) {
            super(2, x90Var);
            this.d = i;
            this.e = y31Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            c cVar = SingleRunner.this.new c(this.d, this.e, x90Var);
            cVar.b = obj;
            return cVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((c) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008d A[RETURN] */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [um1] */
        /* JADX WARN: Type inference failed for: r1v10, types: [um1] */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r3v2, types: [androidx.paging.SingleRunner$a] */
        /* JADX WARN: Type inference failed for: r9v15, types: [androidx.paging.SingleRunner$a] */
        @Override // defpackage.zi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                r8 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r8.a
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L3a
                if (r1 == r5) goto L32
                if (r1 == r4) goto L28
                if (r1 == r3) goto L23
                if (r1 == r2) goto L1a
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1a:
                java.lang.Object r0 = r8.b
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                defpackage.jk2.r(r9)
                goto La0
            L23:
                defpackage.jk2.r(r9)
                goto La1
            L28:
                java.lang.Object r1 = r8.b
                um1 r1 = (defpackage.um1) r1
                defpackage.jk2.r(r9)     // Catch: java.lang.Throwable -> L30
                goto L7c
            L30:
                r9 = move-exception
                goto L8e
            L32:
                java.lang.Object r1 = r8.b
                um1 r1 = (defpackage.um1) r1
                defpackage.jk2.r(r9)
                goto L67
            L3a:
                defpackage.jk2.r(r9)
                java.lang.Object r9 = r8.b
                xa0 r9 = (defpackage.xa0) r9
                qa0 r9 = r9.getCoroutineContext()
                int r1 = defpackage.um1.w
                um1$b r1 = um1.b.a
                qa0$a r9 = r9.get(r1)
                if (r9 == 0) goto La4
                um1 r9 = (defpackage.um1) r9
                androidx.paging.SingleRunner r1 = androidx.paging.SingleRunner.this
                androidx.paging.SingleRunner$a r1 = androidx.paging.SingleRunner.access$getHolder$p(r1)
                int r6 = r8.d
                r8.b = r9
                r8.a = r5
                java.lang.Object r1 = r1.b(r6, r9, r8)
                if (r1 != r0) goto L64
                return r0
            L64:
                r7 = r1
                r1 = r9
                r9 = r7
            L67:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto La1
                y31<x90<? super jq3>, java.lang.Object> r9 = r8.e     // Catch: java.lang.Throwable -> L30
                r8.b = r1     // Catch: java.lang.Throwable -> L30
                r8.a = r4     // Catch: java.lang.Throwable -> L30
                java.lang.Object r9 = r9.invoke(r8)     // Catch: java.lang.Throwable -> L30
                if (r9 != r0) goto L7c
                return r0
            L7c:
                androidx.paging.SingleRunner r9 = androidx.paging.SingleRunner.this
                androidx.paging.SingleRunner$a r9 = androidx.paging.SingleRunner.access$getHolder$p(r9)
                r2 = 0
                r8.b = r2
                r8.a = r3
                java.lang.Object r9 = r9.a(r1, r8)
                if (r9 != r0) goto La1
                return r0
            L8e:
                androidx.paging.SingleRunner r3 = androidx.paging.SingleRunner.this
                androidx.paging.SingleRunner$a r3 = androidx.paging.SingleRunner.access$getHolder$p(r3)
                r8.b = r9
                r8.a = r2
                java.lang.Object r1 = r3.a(r1, r8)
                if (r1 != r0) goto L9f
                return r0
            L9f:
                r0 = r9
            La0:
                throw r0
            La1:
                jq3 r9 = defpackage.jq3.a
                return r9
            La4:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "Internal error. coroutineScope should've created a job."
                java.lang.String r0 = r0.toString()
                r9.<init>(r0)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SingleRunner.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public SingleRunner() {
        this(false, 1, null);
    }

    public SingleRunner(boolean z) {
        this.holder = new a(this, z);
    }

    public static /* synthetic */ Object runInIsolation$default(SingleRunner singleRunner, int i, y31 y31Var, x90 x90Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return singleRunner.runInIsolation(i, y31Var, x90Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object runInIsolation(int r5, defpackage.y31<? super defpackage.x90<? super defpackage.jq3>, ? extends java.lang.Object> r6, defpackage.x90<? super defpackage.jq3> r7) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.paging.SingleRunner.b
            if (r0 == 0) goto L13
            r0 = r7
            androidx.paging.SingleRunner$b r0 = (androidx.paging.SingleRunner.b) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            androidx.paging.SingleRunner$b r0 = new androidx.paging.SingleRunner$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            androidx.paging.SingleRunner r5 = r0.a
            defpackage.jk2.r(r7)     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L29
            goto L4e
        L29:
            r6 = move-exception
            goto L4a
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            defpackage.jk2.r(r7)
            androidx.paging.SingleRunner$c r7 = new androidx.paging.SingleRunner$c     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L47
            r2 = 0
            r7.<init>(r5, r6, r2)     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L47
            r0.a = r4     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L47
            r0.d = r3     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L47
            java.lang.Object r5 = defpackage.ic.f(r7, r0)     // Catch: androidx.paging.SingleRunner.CancelIsolatedRunnerException -> L47
            if (r5 != r1) goto L4e
            return r1
        L47:
            r5 = move-exception
            r6 = r5
            r5 = r4
        L4a:
            androidx.paging.SingleRunner r7 = r6.a
            if (r7 != r5) goto L51
        L4e:
            jq3 r5 = defpackage.jq3.a
            return r5
        L51:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SingleRunner.runInIsolation(int, y31, x90):java.lang.Object");
    }

    public /* synthetic */ SingleRunner(boolean z, int i, ah0 ah0Var) {
        this((i & 1) != 0 ? true : z);
    }
}
