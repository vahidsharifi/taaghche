package defpackage;

import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.features.search.main.SearchViewModel;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.main.SearchFragment$getBookInfo$1", f = "SearchFragment.kt", l = {386}, m = "invokeSuspend")
public final class u33 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ o33 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;

    public static final class a<T> implements vz0 {
        public final /* synthetic */ o33 a;

        /* JADX INFO: renamed from: u33$a$a, reason: collision with other inner class name */
        @ie0(c = "ir.taaghche.features.search.main.SearchFragment$getBookInfo$1$1", f = "SearchFragment.kt", l = {401}, m = "emit")
        public static final class C0191a extends z90 {
            public a a;
            public zx2 b;
            public /* synthetic */ Object c;
            public final /* synthetic */ a<T> d;
            public int e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0191a(a<? super T> aVar, x90<? super C0191a> x90Var) {
                super(x90Var);
                this.d = aVar;
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) {
                this.c = obj;
                this.e |= Integer.MIN_VALUE;
                return this.d.emit(null, this);
            }
        }

        public a(o33 o33Var) {
            this.a = o33Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.vz0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(defpackage.zx2<? extends defpackage.fo> r7, defpackage.x90<? super defpackage.jq3> r8) throws java.lang.Throwable {
            /*
                r6 = this;
                boolean r0 = r8 instanceof u33.a.C0191a
                if (r0 == 0) goto L13
                r0 = r8
                u33$a$a r0 = (u33.a.C0191a) r0
                int r1 = r0.e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.e = r1
                goto L18
            L13:
                u33$a$a r0 = new u33$a$a
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.c
                ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                int r2 = r0.e
                java.lang.String r3 = "result.data.book"
                r4 = 1
                if (r2 == 0) goto L35
                if (r2 != r4) goto L2d
                zx2 r7 = r0.b
                u33$a r0 = r0.a
                defpackage.jk2.r(r8)
                goto L8e
            L2d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L35:
                defpackage.jk2.r(r8)
                boolean r8 = r7 instanceof zx2.b
                r2 = 0
                if (r8 == 0) goto L57
                o33 r7 = r6.a
                b33 r8 = r7.s
                if (r8 == 0) goto La9
                ir.mservices.mybook.core.MainActivity r8 = (ir.mservices.mybook.core.MainActivity) r8
                r8.Y()
                android.content.res.Resources r7 = r7.getResources()
                r0 = 2131952977(0x7f130551, float:1.9542412E38)
                java.lang.String r7 = r7.getString(r0)
                r8.U(r2, r7, r2, r2)
                goto La9
            L57:
                boolean r8 = r7 instanceof zx2.c
                if (r8 == 0) goto La9
                r8 = r7
                zx2$c r8 = (zx2.c) r8
                T r2 = r8.a
                fo r2 = (defpackage.fo) r2
                jp r5 = r2.book
                if (r5 == 0) goto La9
                o33 r5 = r6.a
                b33 r5 = r5.s
                if (r5 == 0) goto L71
                ir.mservices.mybook.core.MainActivity r5 = (ir.mservices.mybook.core.MainActivity) r5
                r5.K0(r2)
            L71:
                o33 r2 = r6.a
                ir.taaghche.features.search.main.SearchViewModel r2 = r2.U2()
                T r8 = r8.a
                fo r8 = (defpackage.fo) r8
                jp r8 = r8.book
                defpackage.kb.e(r8, r3)
                r0.a = r6
                r0.b = r7
                r0.e = r4
                java.lang.Object r8 = r2.a(r8, r0)
                if (r8 != r1) goto L8d
                return r1
            L8d:
                r0 = r6
            L8e:
                o33 r8 = r0.a
                int r0 = defpackage.o33.B
                ir.taaghche.features.search.main.SearchViewModel r8 = r8.U2()
                zx2$c r7 = (zx2.c) r7
                T r7 = r7.a
                fo r7 = (defpackage.fo) r7
                jp r7 = r7.book
                defpackage.kb.e(r7, r3)
                r8.getClass()
                om r8 = r8.d
                r8.a(r7, r4)
            La9:
                jq3 r7 = defpackage.jq3.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: u33.a.emit(zx2, x90):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u33(o33 o33Var, int i, String str, x90<? super u33> x90Var) {
        super(2, x90Var);
        this.b = o33Var;
        this.c = i;
        this.d = str;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new u33(this.b, this.c, this.d, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((u33) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            b33 b33Var = this.b.s;
            if (b33Var != null) {
                ((MainActivity) b33Var).W();
            }
            SearchViewModel searchViewModelU2 = this.b.U2();
            int i2 = this.c;
            String str = this.d;
            searchViewModelU2.getClass();
            c13 c13Var = new c13(new l53(searchViewModelU2, i2, str, null));
            a aVar = new a(this.b);
            this.a = 1;
            if (c13Var.collect(aVar, this) == ya0Var) {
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
