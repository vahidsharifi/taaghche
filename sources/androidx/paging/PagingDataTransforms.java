package androidx.paging;

import androidx.annotation.CheckResult;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import defpackage.ie0;
import defpackage.jk2;
import defpackage.jq3;
import defpackage.kb;
import defpackage.l80;
import defpackage.m41;
import defpackage.m80;
import defpackage.o41;
import defpackage.ta0;
import defpackage.tz0;
import defpackage.vz0;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.y31;
import defpackage.ya0;
import defpackage.z90;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class PagingDataTransforms {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @ie0(c = "androidx.paging.PagingDataTransforms$filter$2$1", f = "PagingDataTransforms.kt", l = {108}, m = "invokeSuspend")
    public static final class a<T> extends xh3 implements m41<xa0, x90<? super PageEvent<T>>, Object> {
        public int a;
        public final /* synthetic */ PageEvent<T> b;
        public final /* synthetic */ y31<T, Boolean> c;

        /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$a$a, reason: collision with other inner class name */
        @ie0(c = "androidx.paging.PagingDataTransforms$filter$2$1$1", f = "PagingDataTransforms.kt", l = {}, m = "invokeSuspend")
        public static final class C0036a extends xh3 implements m41<T, x90<? super Boolean>, Object> {
            public /* synthetic */ Object a;
            public final /* synthetic */ y31<T, Boolean> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0036a(y31<? super T, Boolean> y31Var, x90<? super C0036a> x90Var) {
                super(2, x90Var);
                this.b = y31Var;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                C0036a c0036a = new C0036a(this.b, x90Var);
                c0036a.a = obj;
                return c0036a;
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(Object obj, x90<? super Boolean> x90Var) {
                return ((C0036a) create(obj, x90Var)).invokeSuspend(jq3.a);
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                jk2.r(obj);
                return this.b.invoke((T) this.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(PageEvent<T> pageEvent, y31<? super T, Boolean> y31Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.b = pageEvent;
            this.c = y31Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new a(this.b, this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, Object obj) {
            return ((a) create(xa0Var, (x90) obj)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                PageEvent<T> pageEvent = this.b;
                C0036a c0036a = new C0036a(this.c, null);
                this.a = 1;
                obj = pageEvent.filter(c0036a, this);
                if (obj == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @ie0(c = "androidx.paging.PagingDataTransforms$flatMap$2$1", f = "PagingDataTransforms.kt", l = {83}, m = "invokeSuspend")
    public static final class b<R> extends xh3 implements m41<xa0, x90<? super PageEvent<R>>, Object> {
        public int a;
        public final /* synthetic */ PageEvent<T> b;
        public final /* synthetic */ y31<T, Iterable<R>> c;

        /* JADX INFO: Add missing generic type declarations: [T] */
        @ie0(c = "androidx.paging.PagingDataTransforms$flatMap$2$1$1", f = "PagingDataTransforms.kt", l = {}, m = "invokeSuspend")
        public static final class a<T> extends xh3 implements m41<T, x90<? super Iterable<? extends R>>, Object> {
            public /* synthetic */ Object a;
            public final /* synthetic */ y31<T, Iterable<R>> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(y31<? super T, ? extends Iterable<? extends R>> y31Var, x90<? super a> x90Var) {
                super(2, x90Var);
                this.b = y31Var;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                a aVar = new a(this.b, x90Var);
                aVar.a = obj;
                return aVar;
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(Object obj, Object obj2) {
                return ((a) create(obj, (x90) obj2)).invokeSuspend(jq3.a);
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                jk2.r(obj);
                return this.b.invoke((T) this.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(PageEvent<T> pageEvent, y31<? super T, ? extends Iterable<? extends R>> y31Var, x90<? super b> x90Var) {
            super(2, x90Var);
            this.b = pageEvent;
            this.c = y31Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new b(this.b, this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, Object obj) {
            return ((b) create(xa0Var, (x90) obj)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type x90 to androidx.paging.PagingDataTransforms$b<R> for r5v1 'this'  x90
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
                int r1 = r5.a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                defpackage.jk2.r(r6)
                goto L2b
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L15:
                defpackage.jk2.r(r6)
                androidx.paging.PageEvent<T> r6 = r5.b
                androidx.paging.PagingDataTransforms$b$a r1 = new androidx.paging.PagingDataTransforms$b$a
                y31<T, java.lang.Iterable<R>> r3 = r5.c
                r4 = 0
                r1.<init>(r3, r4)
                r5.a = r2
                java.lang.Object r6 = r6.flatMap(r1, r5)
                if (r6 != r0) goto L2b
                return r0
            L2b:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagingDataTransforms.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @ie0(c = "androidx.paging.PagingDataTransforms$insertFooterItem$1", f = "PagingDataTransforms.kt", l = {}, m = "invokeSuspend")
    public static final class c<T> extends xh3 implements o41<T, T, x90<? super T>, Object> {
        public /* synthetic */ Object a;
        public final /* synthetic */ T b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(T t, x90<? super c> x90Var) {
            super(3, x90Var);
            this.b = t;
        }

        @Override // defpackage.o41
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            c cVar = new c(this.b, (x90) obj3);
            cVar.a = obj2;
            return cVar.invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            if (this.a == null) {
                return this.b;
            }
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @ie0(c = "androidx.paging.PagingDataTransforms$insertHeaderItem$1", f = "PagingDataTransforms.kt", l = {}, m = "invokeSuspend")
    public static final class d<T> extends xh3 implements o41<T, T, x90<? super T>, Object> {
        public /* synthetic */ Object a;
        public final /* synthetic */ T b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(T t, x90<? super d> x90Var) {
            super(3, x90Var);
            this.b = t;
        }

        @Override // defpackage.o41
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            d dVar = new d(this.b, (x90) obj3);
            dVar.a = obj;
            return dVar.invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            if (this.a == null) {
                return this.b;
            }
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    @ie0(c = "androidx.paging.PagingDataTransforms$insertSeparators$1", f = "PagingDataTransforms.kt", l = {261}, m = "invokeSuspend")
    public static final class e<R, T> extends xh3 implements o41<T, T, x90<? super R>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ Executor d;
        public final /* synthetic */ m41<T, T, R> e;

        @ie0(c = "androidx.paging.PagingDataTransforms$insertSeparators$1$1", f = "PagingDataTransforms.kt", l = {}, m = "invokeSuspend")
        public static final class a extends xh3 implements m41<xa0, x90<? super R>, Object> {
            public final /* synthetic */ m41<T, T, R> a;
            public final /* synthetic */ T b;
            public final /* synthetic */ T c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(m41<? super T, ? super T, ? extends R> m41Var, T t, T t2, x90<? super a> x90Var) {
                super(2, x90Var);
                this.a = m41Var;
                this.b = t;
                this.c = t2;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new a(this.a, this.b, this.c, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, Object obj) {
                return ((a) create(xa0Var, (x90) obj)).invokeSuspend(jq3.a);
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                jk2.r(obj);
                return this.a.mo4invoke(this.b, this.c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Executor executor, m41<? super T, ? super T, ? extends R> m41Var, x90<? super e> x90Var) {
            super(3, x90Var);
            this.d = executor;
            this.e = m41Var;
        }

        @Override // defpackage.o41
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            e eVar = new e(this.d, this.e, (x90) obj3);
            eVar.b = obj;
            eVar.c = obj2;
            return eVar.invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                Object obj2 = this.b;
                Object obj3 = this.c;
                ta0 ta0VarL = l80.l(this.d);
                a aVar = new a(this.e, obj2, obj3, null);
                this.b = null;
                this.a = 1;
                obj = m80.k(ta0VarL, aVar, this);
                if (obj == ya0Var) {
                    return ya0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @ie0(c = "androidx.paging.PagingDataTransforms$map$2$1", f = "PagingDataTransforms.kt", l = {57}, m = "invokeSuspend")
    public static final class f<R> extends xh3 implements m41<xa0, x90<? super PageEvent<R>>, Object> {
        public int a;
        public final /* synthetic */ PageEvent<T> b;
        public final /* synthetic */ y31<T, R> c;

        /* JADX INFO: Add missing generic type declarations: [T] */
        @ie0(c = "androidx.paging.PagingDataTransforms$map$2$1$1", f = "PagingDataTransforms.kt", l = {}, m = "invokeSuspend")
        public static final class a<T> extends xh3 implements m41<T, x90<? super R>, Object> {
            public /* synthetic */ Object a;
            public final /* synthetic */ y31<T, R> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(y31<? super T, ? extends R> y31Var, x90<? super a> x90Var) {
                super(2, x90Var);
                this.b = y31Var;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                a aVar = new a(this.b, x90Var);
                aVar.a = obj;
                return aVar;
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(Object obj, Object obj2) {
                return ((a) create(obj, (x90) obj2)).invokeSuspend(jq3.a);
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                jk2.r(obj);
                return this.b.invoke((T) this.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(PageEvent<T> pageEvent, y31<? super T, ? extends R> y31Var, x90<? super f> x90Var) {
            super(2, x90Var);
            this.b = pageEvent;
            this.c = y31Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new f(this.b, this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, Object obj) {
            return ((f) create(xa0Var, (x90) obj)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type x90 to androidx.paging.PagingDataTransforms$f<R> for r5v1 'this'  x90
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
                int r1 = r5.a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                defpackage.jk2.r(r6)
                goto L2b
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L15:
                defpackage.jk2.r(r6)
                androidx.paging.PageEvent<T> r6 = r5.b
                androidx.paging.PagingDataTransforms$f$a r1 = new androidx.paging.PagingDataTransforms$f$a
                y31<T, R> r3 = r5.c
                r4 = 0
                r1.<init>(r3, r4)
                r5.a = r2
                java.lang.Object r6 = r6.map(r1, r5)
                if (r6 != r0) goto L2b
                return r0
            L2b:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagingDataTransforms.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @CheckResult
    public static final /* synthetic */ PagingData filter(PagingData pagingData, final m41 m41Var) {
        kb.f(pagingData, "<this>");
        kb.f(m41Var, "predicate");
        final tz0 flow$paging_common = pagingData.getFlow$paging_common();
        return new PagingData(new tz0() { // from class: androidx.paging.PagingDataTransforms$filter$$inlined$transform$1

            /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$filter$$inlined$transform$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements vz0 {
                public final /* synthetic */ m41 $predicate$inlined;
                public final /* synthetic */ vz0 $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$filter$$inlined$transform$1$2$1, reason: invalid class name */
                @ie0(c = "androidx.paging.PagingDataTransforms$filter$$inlined$transform$1$2", f = "PagingDataTransforms.kt", l = {TsExtractor.TS_STREAM_TYPE_DTS, TsExtractor.TS_STREAM_TYPE_DTS}, m = "emit")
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

                public AnonymousClass2(vz0 vz0Var, m41 m41Var) {
                    this.$this_unsafeFlow$inlined = vz0Var;
                    this.$predicate$inlined = m41Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.vz0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object emit(java.lang.Object r7, defpackage.x90 r8) throws java.lang.Throwable {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof androidx.paging.PagingDataTransforms$filter$$inlined$transform$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        androidx.paging.PagingDataTransforms$filter$$inlined$transform$1$2$1 r0 = (androidx.paging.PagingDataTransforms$filter$$inlined$transform$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        androidx.paging.PagingDataTransforms$filter$$inlined$transform$1$2$1 r0 = new androidx.paging.PagingDataTransforms$filter$$inlined$transform$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L3a
                        if (r2 == r4) goto L32
                        if (r2 != r3) goto L2a
                        defpackage.jk2.r(r8)
                        goto L5d
                    L2a:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L32:
                        java.lang.Object r7 = r0.L$0
                        vz0 r7 = (defpackage.vz0) r7
                        defpackage.jk2.r(r8)
                        goto L51
                    L3a:
                        defpackage.jk2.r(r8)
                        vz0 r8 = r6.$this_unsafeFlow$inlined
                        androidx.paging.PageEvent r7 = (androidx.paging.PageEvent) r7
                        m41 r2 = r6.$predicate$inlined
                        r0.L$0 = r8
                        r0.label = r4
                        java.lang.Object r7 = r7.filter(r2, r0)
                        if (r7 != r1) goto L4e
                        return r1
                    L4e:
                        r5 = r8
                        r8 = r7
                        r7 = r5
                    L51:
                        r2 = 0
                        r0.L$0 = r2
                        r0.label = r3
                        java.lang.Object r7 = r7.emit(r8, r0)
                        if (r7 != r1) goto L5d
                        return r1
                    L5d:
                        jq3 r7 = defpackage.jq3.a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagingDataTransforms$filter$$inlined$transform$1.AnonymousClass2.emit(java.lang.Object, x90):java.lang.Object");
                }
            }

            @Override // defpackage.tz0
            public Object collect(vz0 vz0Var, x90 x90Var) {
                Object objCollect = flow$paging_common.collect(new AnonymousClass2(vz0Var, m41Var), x90Var);
                return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
            }
        }, pagingData.getReceiver$paging_common());
    }

    @CheckResult
    public static final /* synthetic */ PagingData flatMap(PagingData pagingData, final m41 m41Var) {
        kb.f(pagingData, "<this>");
        kb.f(m41Var, "transform");
        final tz0 flow$paging_common = pagingData.getFlow$paging_common();
        return new PagingData(new tz0() { // from class: androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$1

            /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements vz0 {
                public final /* synthetic */ vz0 $this_unsafeFlow$inlined;
                public final /* synthetic */ m41 $transform$inlined$1;

                /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$1$2$1, reason: invalid class name */
                @ie0(c = "androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$1$2", f = "PagingDataTransforms.kt", l = {TsExtractor.TS_STREAM_TYPE_DTS, TsExtractor.TS_STREAM_TYPE_DTS}, m = "emit")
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

                public AnonymousClass2(vz0 vz0Var, m41 m41Var) {
                    this.$this_unsafeFlow$inlined = vz0Var;
                    this.$transform$inlined$1 = m41Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.vz0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object emit(java.lang.Object r7, defpackage.x90 r8) throws java.lang.Throwable {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$1$2$1 r0 = (androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$1$2$1 r0 = new androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L3a
                        if (r2 == r4) goto L32
                        if (r2 != r3) goto L2a
                        defpackage.jk2.r(r8)
                        goto L5d
                    L2a:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L32:
                        java.lang.Object r7 = r0.L$0
                        vz0 r7 = (defpackage.vz0) r7
                        defpackage.jk2.r(r8)
                        goto L51
                    L3a:
                        defpackage.jk2.r(r8)
                        vz0 r8 = r6.$this_unsafeFlow$inlined
                        androidx.paging.PageEvent r7 = (androidx.paging.PageEvent) r7
                        m41 r2 = r6.$transform$inlined$1
                        r0.L$0 = r8
                        r0.label = r4
                        java.lang.Object r7 = r7.flatMap(r2, r0)
                        if (r7 != r1) goto L4e
                        return r1
                    L4e:
                        r5 = r8
                        r8 = r7
                        r7 = r5
                    L51:
                        r2 = 0
                        r0.L$0 = r2
                        r0.label = r3
                        java.lang.Object r7 = r7.emit(r8, r0)
                        if (r7 != r1) goto L5d
                        return r1
                    L5d:
                        jq3 r7 = defpackage.jq3.a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$1.AnonymousClass2.emit(java.lang.Object, x90):java.lang.Object");
                }
            }

            @Override // defpackage.tz0
            public Object collect(vz0 vz0Var, x90 x90Var) {
                Object objCollect = flow$paging_common.collect(new AnonymousClass2(vz0Var, m41Var), x90Var);
                return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
            }
        }, pagingData.getReceiver$paging_common());
    }

    @CheckResult
    public static final <T> PagingData<T> insertFooterItem(PagingData<T> pagingData, TerminalSeparatorType terminalSeparatorType, T t) {
        kb.f(pagingData, "<this>");
        kb.f(terminalSeparatorType, "terminalSeparatorType");
        kb.f(t, "item");
        return insertSeparators(pagingData, terminalSeparatorType, new c(t, null));
    }

    @CheckResult
    public static final <T> PagingData<T> insertFooterItem(PagingData<T> pagingData, T t) {
        kb.f(pagingData, "<this>");
        kb.f(t, "item");
        return insertFooterItem$default(pagingData, null, t, 1, null);
    }

    public static /* synthetic */ PagingData insertFooterItem$default(PagingData pagingData, TerminalSeparatorType terminalSeparatorType, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            terminalSeparatorType = TerminalSeparatorType.FULLY_COMPLETE;
        }
        return insertFooterItem(pagingData, terminalSeparatorType, obj);
    }

    @CheckResult
    public static final <T> PagingData<T> insertHeaderItem(PagingData<T> pagingData, TerminalSeparatorType terminalSeparatorType, T t) {
        kb.f(pagingData, "<this>");
        kb.f(terminalSeparatorType, "terminalSeparatorType");
        kb.f(t, "item");
        return insertSeparators(pagingData, terminalSeparatorType, new d(t, null));
    }

    @CheckResult
    public static final <T> PagingData<T> insertHeaderItem(PagingData<T> pagingData, T t) {
        kb.f(pagingData, "<this>");
        kb.f(t, "item");
        return insertHeaderItem$default(pagingData, null, t, 1, null);
    }

    public static /* synthetic */ PagingData insertHeaderItem$default(PagingData pagingData, TerminalSeparatorType terminalSeparatorType, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            terminalSeparatorType = TerminalSeparatorType.FULLY_COMPLETE;
        }
        return insertHeaderItem(pagingData, terminalSeparatorType, obj);
    }

    @CheckResult
    public static final /* synthetic */ PagingData insertSeparators(PagingData pagingData, TerminalSeparatorType terminalSeparatorType, o41 o41Var) {
        kb.f(pagingData, "<this>");
        kb.f(terminalSeparatorType, "terminalSeparatorType");
        kb.f(o41Var, "generator");
        return new PagingData(SeparatorsKt.insertEventSeparators(pagingData.getFlow$paging_common(), terminalSeparatorType, o41Var), pagingData.getReceiver$paging_common());
    }

    @CheckResult
    public static final <R, T extends R> PagingData<R> insertSeparators(PagingData<T> pagingData, Executor executor, m41<? super T, ? super T, ? extends R> m41Var) {
        kb.f(pagingData, "<this>");
        kb.f(executor, "executor");
        kb.f(m41Var, "generator");
        return insertSeparators$default(pagingData, null, executor, m41Var, 1, null);
    }

    public static /* synthetic */ PagingData insertSeparators$default(PagingData pagingData, TerminalSeparatorType terminalSeparatorType, o41 o41Var, int i, Object obj) {
        if ((i & 1) != 0) {
            terminalSeparatorType = TerminalSeparatorType.FULLY_COMPLETE;
        }
        return insertSeparators(pagingData, terminalSeparatorType, o41Var);
    }

    @CheckResult
    public static final /* synthetic */ PagingData map(PagingData pagingData, final m41 m41Var) {
        kb.f(pagingData, "<this>");
        kb.f(m41Var, "transform");
        final tz0 flow$paging_common = pagingData.getFlow$paging_common();
        return new PagingData(new tz0() { // from class: androidx.paging.PagingDataTransforms$map$$inlined$transform$1

            /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$map$$inlined$transform$1$2, reason: invalid class name */
            public static final class AnonymousClass2 implements vz0 {
                public final /* synthetic */ vz0 $this_unsafeFlow$inlined;
                public final /* synthetic */ m41 $transform$inlined$1;

                /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$map$$inlined$transform$1$2$1, reason: invalid class name */
                @ie0(c = "androidx.paging.PagingDataTransforms$map$$inlined$transform$1$2", f = "PagingDataTransforms.kt", l = {TsExtractor.TS_STREAM_TYPE_DTS, TsExtractor.TS_STREAM_TYPE_DTS}, m = "emit")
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

                public AnonymousClass2(vz0 vz0Var, m41 m41Var) {
                    this.$this_unsafeFlow$inlined = vz0Var;
                    this.$transform$inlined$1 = m41Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.vz0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object emit(java.lang.Object r7, defpackage.x90 r8) throws java.lang.Throwable {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof androidx.paging.PagingDataTransforms$map$$inlined$transform$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        androidx.paging.PagingDataTransforms$map$$inlined$transform$1$2$1 r0 = (androidx.paging.PagingDataTransforms$map$$inlined$transform$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        androidx.paging.PagingDataTransforms$map$$inlined$transform$1$2$1 r0 = new androidx.paging.PagingDataTransforms$map$$inlined$transform$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L3a
                        if (r2 == r4) goto L32
                        if (r2 != r3) goto L2a
                        defpackage.jk2.r(r8)
                        goto L5d
                    L2a:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L32:
                        java.lang.Object r7 = r0.L$0
                        vz0 r7 = (defpackage.vz0) r7
                        defpackage.jk2.r(r8)
                        goto L51
                    L3a:
                        defpackage.jk2.r(r8)
                        vz0 r8 = r6.$this_unsafeFlow$inlined
                        androidx.paging.PageEvent r7 = (androidx.paging.PageEvent) r7
                        m41 r2 = r6.$transform$inlined$1
                        r0.L$0 = r8
                        r0.label = r4
                        java.lang.Object r7 = r7.map(r2, r0)
                        if (r7 != r1) goto L4e
                        return r1
                    L4e:
                        r5 = r8
                        r8 = r7
                        r7 = r5
                    L51:
                        r2 = 0
                        r0.L$0 = r2
                        r0.label = r3
                        java.lang.Object r7 = r7.emit(r8, r0)
                        if (r7 != r1) goto L5d
                        return r1
                    L5d:
                        jq3 r7 = defpackage.jq3.a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagingDataTransforms$map$$inlined$transform$1.AnonymousClass2.emit(java.lang.Object, x90):java.lang.Object");
                }
            }

            @Override // defpackage.tz0
            public Object collect(vz0 vz0Var, x90 x90Var) {
                Object objCollect = flow$paging_common.collect(new AnonymousClass2(vz0Var, m41Var), x90Var);
                return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
            }
        }, pagingData.getReceiver$paging_common());
    }

    private static final <T, R> PagingData<R> transform(PagingData<T> pagingData, m41<? super PageEvent<T>, ? super x90<? super PageEvent<R>>, ? extends Object> m41Var) {
        return new PagingData<>(new PagingDataTransforms$transform$$inlined$map$1(pagingData.getFlow$paging_common(), m41Var), pagingData.getReceiver$paging_common());
    }

    public static /* synthetic */ PagingData insertSeparators$default(PagingData pagingData, TerminalSeparatorType terminalSeparatorType, Executor executor, m41 m41Var, int i, Object obj) {
        if ((i & 1) != 0) {
            terminalSeparatorType = TerminalSeparatorType.FULLY_COMPLETE;
        }
        return insertSeparators(pagingData, terminalSeparatorType, executor, m41Var);
    }

    @CheckResult
    public static final <R, T extends R> PagingData<R> insertSeparators(PagingData<T> pagingData, TerminalSeparatorType terminalSeparatorType, Executor executor, m41<? super T, ? super T, ? extends R> m41Var) {
        kb.f(pagingData, "<this>");
        kb.f(terminalSeparatorType, "terminalSeparatorType");
        kb.f(executor, "executor");
        kb.f(m41Var, "generator");
        return insertSeparators(pagingData, terminalSeparatorType, new e(executor, m41Var, null));
    }

    @CheckResult
    public static final <T> PagingData<T> filter(PagingData<T> pagingData, final Executor executor, final y31<? super T, Boolean> y31Var) {
        kb.f(pagingData, "<this>");
        kb.f(executor, "executor");
        kb.f(y31Var, "predicate");
        final tz0<PageEvent<T>> flow$paging_common = pagingData.getFlow$paging_common();
        return new PagingData<>(new tz0<PageEvent<T>>() { // from class: androidx.paging.PagingDataTransforms$filter$$inlined$transform$2

            /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$filter$$inlined$transform$2$2, reason: invalid class name */
            public static final class AnonymousClass2 implements vz0<PageEvent<T>> {
                public final /* synthetic */ Executor $executor$inlined;
                public final /* synthetic */ y31 $predicate$inlined;
                public final /* synthetic */ vz0 $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$filter$$inlined$transform$2$2$1, reason: invalid class name */
                @ie0(c = "androidx.paging.PagingDataTransforms$filter$$inlined$transform$2$2", f = "PagingDataTransforms.kt", l = {TsExtractor.TS_STREAM_TYPE_DTS, TsExtractor.TS_STREAM_TYPE_DTS}, m = "emit")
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

                public AnonymousClass2(vz0 vz0Var, Executor executor, y31 y31Var) {
                    this.$this_unsafeFlow$inlined = vz0Var;
                    this.$executor$inlined = executor;
                    this.$predicate$inlined = y31Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.vz0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object emit(java.lang.Object r10, defpackage.x90 r11) throws java.lang.Throwable {
                    /*
                        r9 = this;
                        boolean r0 = r11 instanceof androidx.paging.PagingDataTransforms$filter$$inlined$transform$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r11
                        androidx.paging.PagingDataTransforms$filter$$inlined$transform$2$2$1 r0 = (androidx.paging.PagingDataTransforms$filter$$inlined$transform$2.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        androidx.paging.PagingDataTransforms$filter$$inlined$transform$2$2$1 r0 = new androidx.paging.PagingDataTransforms$filter$$inlined$transform$2$2$1
                        r0.<init>(r11)
                    L18:
                        java.lang.Object r11 = r0.result
                        ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                        int r2 = r0.label
                        r3 = 0
                        r4 = 2
                        r5 = 1
                        if (r2 == 0) goto L3b
                        if (r2 == r5) goto L33
                        if (r2 != r4) goto L2b
                        defpackage.jk2.r(r11)
                        goto L68
                    L2b:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L33:
                        java.lang.Object r10 = r0.L$0
                        vz0 r10 = (defpackage.vz0) r10
                        defpackage.jk2.r(r11)
                        goto L5d
                    L3b:
                        defpackage.jk2.r(r11)
                        vz0 r11 = r9.$this_unsafeFlow$inlined
                        androidx.paging.PageEvent r10 = (androidx.paging.PageEvent) r10
                        java.util.concurrent.Executor r2 = r9.$executor$inlined
                        ta0 r2 = defpackage.l80.l(r2)
                        androidx.paging.PagingDataTransforms$a r6 = new androidx.paging.PagingDataTransforms$a
                        y31 r7 = r9.$predicate$inlined
                        r6.<init>(r10, r7, r3)
                        r0.L$0 = r11
                        r0.label = r5
                        java.lang.Object r10 = defpackage.m80.k(r2, r6, r0)
                        if (r10 != r1) goto L5a
                        return r1
                    L5a:
                        r8 = r11
                        r11 = r10
                        r10 = r8
                    L5d:
                        r0.L$0 = r3
                        r0.label = r4
                        java.lang.Object r10 = r10.emit(r11, r0)
                        if (r10 != r1) goto L68
                        return r1
                    L68:
                        jq3 r10 = defpackage.jq3.a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagingDataTransforms$filter$$inlined$transform$2.AnonymousClass2.emit(java.lang.Object, x90):java.lang.Object");
                }
            }

            @Override // defpackage.tz0
            public Object collect(vz0 vz0Var, x90 x90Var) {
                Object objCollect = flow$paging_common.collect(new AnonymousClass2(vz0Var, executor, y31Var), x90Var);
                return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
            }
        }, pagingData.getReceiver$paging_common());
    }

    @CheckResult
    public static final <T, R> PagingData<R> flatMap(PagingData<T> pagingData, final Executor executor, final y31<? super T, ? extends Iterable<? extends R>> y31Var) {
        kb.f(pagingData, "<this>");
        kb.f(executor, "executor");
        kb.f(y31Var, "transform");
        final tz0<PageEvent<T>> flow$paging_common = pagingData.getFlow$paging_common();
        return new PagingData<>(new tz0<PageEvent<R>>() { // from class: androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2

            /* JADX INFO: Add missing generic type declarations: [T] */
            /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements vz0<PageEvent<T>> {
                public final /* synthetic */ Executor $executor$inlined;
                public final /* synthetic */ vz0 $this_unsafeFlow$inlined;
                public final /* synthetic */ y31 $transform$inlined$1;

                /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2$1, reason: invalid class name */
                @ie0(c = "androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2", f = "PagingDataTransforms.kt", l = {TsExtractor.TS_STREAM_TYPE_DTS, TsExtractor.TS_STREAM_TYPE_DTS}, m = "emit")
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

                public AnonymousClass2(vz0 vz0Var, Executor executor, y31 y31Var) {
                    this.$this_unsafeFlow$inlined = vz0Var;
                    this.$executor$inlined = executor;
                    this.$transform$inlined$1 = y31Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.vz0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object emit(java.lang.Object r10, defpackage.x90 r11) throws java.lang.Throwable {
                    /*
                        r9 = this;
                        boolean r0 = r11 instanceof androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r11
                        androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2$1 r0 = (androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2$1 r0 = new androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2$2$1
                        r0.<init>(r11)
                    L18:
                        java.lang.Object r11 = r0.result
                        ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                        int r2 = r0.label
                        r3 = 0
                        r4 = 2
                        r5 = 1
                        if (r2 == 0) goto L3b
                        if (r2 == r5) goto L33
                        if (r2 != r4) goto L2b
                        defpackage.jk2.r(r11)
                        goto L68
                    L2b:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L33:
                        java.lang.Object r10 = r0.L$0
                        vz0 r10 = (defpackage.vz0) r10
                        defpackage.jk2.r(r11)
                        goto L5d
                    L3b:
                        defpackage.jk2.r(r11)
                        vz0 r11 = r9.$this_unsafeFlow$inlined
                        androidx.paging.PageEvent r10 = (androidx.paging.PageEvent) r10
                        java.util.concurrent.Executor r2 = r9.$executor$inlined
                        ta0 r2 = defpackage.l80.l(r2)
                        androidx.paging.PagingDataTransforms$b r6 = new androidx.paging.PagingDataTransforms$b
                        y31 r7 = r9.$transform$inlined$1
                        r6.<init>(r10, r7, r3)
                        r0.L$0 = r11
                        r0.label = r5
                        java.lang.Object r10 = defpackage.m80.k(r2, r6, r0)
                        if (r10 != r1) goto L5a
                        return r1
                    L5a:
                        r8 = r11
                        r11 = r10
                        r10 = r8
                    L5d:
                        r0.L$0 = r3
                        r0.label = r4
                        java.lang.Object r10 = r10.emit(r11, r0)
                        if (r10 != r1) goto L68
                        return r1
                    L68:
                        jq3 r10 = defpackage.jq3.a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagingDataTransforms$flatMap$$inlined$transform$2.AnonymousClass2.emit(java.lang.Object, x90):java.lang.Object");
                }
            }

            @Override // defpackage.tz0
            public Object collect(vz0 vz0Var, x90 x90Var) {
                Object objCollect = flow$paging_common.collect(new AnonymousClass2(vz0Var, executor, y31Var), x90Var);
                return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
            }
        }, pagingData.getReceiver$paging_common());
    }

    @CheckResult
    public static final <T, R> PagingData<R> map(PagingData<T> pagingData, final Executor executor, final y31<? super T, ? extends R> y31Var) {
        kb.f(pagingData, "<this>");
        kb.f(executor, "executor");
        kb.f(y31Var, "transform");
        final tz0<PageEvent<T>> flow$paging_common = pagingData.getFlow$paging_common();
        return new PagingData<>(new tz0<PageEvent<R>>() { // from class: androidx.paging.PagingDataTransforms$map$$inlined$transform$2

            /* JADX INFO: Add missing generic type declarations: [T] */
            /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$map$$inlined$transform$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements vz0<PageEvent<T>> {
                public final /* synthetic */ Executor $executor$inlined;
                public final /* synthetic */ vz0 $this_unsafeFlow$inlined;
                public final /* synthetic */ y31 $transform$inlined$1;

                /* JADX INFO: renamed from: androidx.paging.PagingDataTransforms$map$$inlined$transform$2$2$1, reason: invalid class name */
                @ie0(c = "androidx.paging.PagingDataTransforms$map$$inlined$transform$2$2", f = "PagingDataTransforms.kt", l = {TsExtractor.TS_STREAM_TYPE_DTS, TsExtractor.TS_STREAM_TYPE_DTS}, m = "emit")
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

                public AnonymousClass2(vz0 vz0Var, Executor executor, y31 y31Var) {
                    this.$this_unsafeFlow$inlined = vz0Var;
                    this.$executor$inlined = executor;
                    this.$transform$inlined$1 = y31Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // defpackage.vz0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object emit(java.lang.Object r10, defpackage.x90 r11) throws java.lang.Throwable {
                    /*
                        r9 = this;
                        boolean r0 = r11 instanceof androidx.paging.PagingDataTransforms$map$$inlined$transform$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r11
                        androidx.paging.PagingDataTransforms$map$$inlined$transform$2$2$1 r0 = (androidx.paging.PagingDataTransforms$map$$inlined$transform$2.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        androidx.paging.PagingDataTransforms$map$$inlined$transform$2$2$1 r0 = new androidx.paging.PagingDataTransforms$map$$inlined$transform$2$2$1
                        r0.<init>(r11)
                    L18:
                        java.lang.Object r11 = r0.result
                        ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                        int r2 = r0.label
                        r3 = 0
                        r4 = 2
                        r5 = 1
                        if (r2 == 0) goto L3b
                        if (r2 == r5) goto L33
                        if (r2 != r4) goto L2b
                        defpackage.jk2.r(r11)
                        goto L68
                    L2b:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L33:
                        java.lang.Object r10 = r0.L$0
                        vz0 r10 = (defpackage.vz0) r10
                        defpackage.jk2.r(r11)
                        goto L5d
                    L3b:
                        defpackage.jk2.r(r11)
                        vz0 r11 = r9.$this_unsafeFlow$inlined
                        androidx.paging.PageEvent r10 = (androidx.paging.PageEvent) r10
                        java.util.concurrent.Executor r2 = r9.$executor$inlined
                        ta0 r2 = defpackage.l80.l(r2)
                        androidx.paging.PagingDataTransforms$f r6 = new androidx.paging.PagingDataTransforms$f
                        y31 r7 = r9.$transform$inlined$1
                        r6.<init>(r10, r7, r3)
                        r0.L$0 = r11
                        r0.label = r5
                        java.lang.Object r10 = defpackage.m80.k(r2, r6, r0)
                        if (r10 != r1) goto L5a
                        return r1
                    L5a:
                        r8 = r11
                        r11 = r10
                        r10 = r8
                    L5d:
                        r0.L$0 = r3
                        r0.label = r4
                        java.lang.Object r10 = r10.emit(r11, r0)
                        if (r10 != r1) goto L68
                        return r1
                    L68:
                        jq3 r10 = defpackage.jq3.a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PagingDataTransforms$map$$inlined$transform$2.AnonymousClass2.emit(java.lang.Object, x90):java.lang.Object");
                }
            }

            @Override // defpackage.tz0
            public Object collect(vz0 vz0Var, x90 x90Var) {
                Object objCollect = flow$paging_common.collect(new AnonymousClass2(vz0Var, executor, y31Var), x90Var);
                return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
            }
        }, pagingData.getReceiver$paging_common());
    }
}
