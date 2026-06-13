package defpackage;

import android.util.SparseArray;
import defpackage.zx2;
import ir.mservices.presentation.shimmer.ShimmerFrameLayout;
import ir.taaghche.features.search.databinding.FragmentSearchBinding;
import ir.taaghche.features.search.main.SearchViewModel;
import ir.taaghche.features.search.ui.SearchQuickLinksView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.main.SearchFragment$configQuickLinks$1", f = "SearchFragment.kt", l = {629}, m = "invokeSuspend")
public final class k33 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ o33 b;

    public static final class a<T> implements vz0 {
        public final /* synthetic */ o33 a;

        /* JADX INFO: renamed from: k33$a$a, reason: collision with other inner class name */
        @ie0(c = "ir.taaghche.features.search.main.SearchFragment$configQuickLinks$1$1$1", f = "SearchFragment.kt", l = {}, m = "invokeSuspend")
        public static final class C0155a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public final /* synthetic */ zx2<SparseArray<hy>> a;
            public final /* synthetic */ o33 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0155a(zx2<? extends SparseArray<hy>> zx2Var, o33 o33Var, x90<? super C0155a> x90Var) {
                super(2, x90Var);
                this.a = zx2Var;
                this.b = o33Var;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new C0155a(this.a, this.b, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
                C0155a c0155a = (C0155a) create(xa0Var, x90Var);
                jq3 jq3Var = jq3.a;
                c0155a.invokeSuspend(jq3Var);
                return jq3Var;
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                jk2.r(obj);
                if (((zx2.a) this.a).a) {
                    FragmentSearchBinding fragmentSearchBinding = this.b.r;
                    kb.c(fragmentSearchBinding);
                    fragmentSearchBinding.quickLinkShimmerContainer.d();
                    SearchQuickLinksView searchQuickLinksView = fragmentSearchBinding.rootCategoryView;
                    searchQuickLinksView.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < 20; i++) {
                        arrayList.add(new x42(new Object(), 1));
                    }
                    p43 p43Var = searchQuickLinksView.a;
                    if (p43Var != null) {
                        p43Var.submitList(arrayList);
                    }
                } else {
                    FragmentSearchBinding fragmentSearchBinding2 = this.b.r;
                    kb.c(fragmentSearchBinding2);
                    ShimmerFrameLayout shimmerFrameLayout = fragmentSearchBinding2.quickLinkShimmerContainer;
                    shimmerFrameLayout.e();
                    shimmerFrameLayout.a();
                }
                return jq3.a;
            }
        }

        @ie0(c = "ir.taaghche.features.search.main.SearchFragment$configQuickLinks$1$1", f = "SearchFragment.kt", l = {632, 639}, m = "emit")
        public static final class b extends z90 {
            public a a;
            public zx2 b;
            public /* synthetic */ Object c;
            public final /* synthetic */ a<T> d;
            public int e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(a<? super T> aVar, x90<? super b> x90Var) {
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
        public final java.lang.Object emit(defpackage.zx2<? extends android.util.SparseArray<defpackage.hy>> r7, defpackage.x90<? super defpackage.jq3> r8) throws java.lang.Throwable {
            /*
                r6 = this;
                boolean r0 = r8 instanceof k33.a.b
                if (r0 == 0) goto L13
                r0 = r8
                k33$a$b r0 = (k33.a.b) r0
                int r1 = r0.e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.e = r1
                goto L18
            L13:
                k33$a$b r0 = new k33$a$b
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.c
                ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                int r2 = r0.e
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L36
                if (r2 != r3) goto L2e
                zx2 r7 = r0.b
                k33$a r0 = r0.a
                defpackage.jk2.r(r8)
                goto L6d
            L2e:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L36:
                defpackage.jk2.r(r8)
                goto L56
            L3a:
                defpackage.jk2.r(r8)
                boolean r8 = r7 instanceof zx2.a
                if (r8 == 0) goto L59
                fi0 r8 = defpackage.ql0.a
                jz1 r8 = defpackage.lz1.a
                k33$a$a r2 = new k33$a$a
                o33 r3 = r6.a
                r5 = 0
                r2.<init>(r7, r3, r5)
                r0.e = r4
                java.lang.Object r7 = defpackage.m80.k(r8, r2, r0)
                if (r7 != r1) goto L56
                return r1
            L56:
                jq3 r7 = defpackage.jq3.a
                return r7
            L59:
                boolean r8 = r7 instanceof zx2.c
                if (r8 == 0) goto L95
                r4 = 200(0xc8, double:9.9E-322)
                r0.a = r6
                r0.b = r7
                r0.e = r3
                java.lang.Object r8 = defpackage.fp0.p(r4, r0)
                if (r8 != r1) goto L6c
                return r1
            L6c:
                r0 = r6
            L6d:
                o33 r8 = r0.a
                ir.taaghche.features.search.databinding.FragmentSearchBinding r8 = r8.r
                if (r8 == 0) goto L81
                ir.taaghche.features.search.ui.SearchQuickLinksView r8 = r8.rootCategoryView
                if (r8 == 0) goto L81
                r1 = r7
                zx2$c r1 = (zx2.c) r1
                T r1 = r1.a
                android.util.SparseArray r1 = (android.util.SparseArray) r1
                r8.d(r1)
            L81:
                o33 r8 = r0.a
                ir.taaghche.features.search.databinding.FragmentSearchBinding r8 = r8.r
                if (r8 == 0) goto La0
                ir.taaghche.features.search.ui.SearchQuickLinksView r8 = r8.subcategoryView
                if (r8 == 0) goto La0
                zx2$c r7 = (zx2.c) r7
                T r7 = r7.a
                android.util.SparseArray r7 = (android.util.SparseArray) r7
                r8.d(r7)
                goto La0
            L95:
                boolean r7 = r7 instanceof zx2.b
                if (r7 == 0) goto La0
                o33 r7 = r6.a
                int r8 = defpackage.o33.B
                r7.Z2(r4)
            La0:
                jq3 r7 = defpackage.jq3.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: k33.a.emit(zx2, x90):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k33(o33 o33Var, x90<? super k33> x90Var) {
        super(2, x90Var);
        this.b = o33Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new k33(this.b, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((k33) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            o33 o33Var = this.b;
            int i2 = o33.B;
            SearchViewModel searchViewModelU2 = o33Var.U2();
            searchViewModelU2.getClass();
            c13 c13Var = new c13(new m53(searchViewModelU2, null));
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
