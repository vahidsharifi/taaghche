package defpackage;

import androidx.paging.PagingData;
import kotlin.KotlinNothingValueException;

/* JADX INFO: loaded from: classes2.dex */
@ie0(c = "ir.mservices.mybook.transaction.TransactionFragment$initView$2", f = "TransactionFragment.kt", l = {99}, m = "invokeSuspend")
public final class in3 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ ln3 b;

    public static final class a<T> implements vz0 {
        public final /* synthetic */ ln3 a;

        /* JADX INFO: renamed from: in3$a$a, reason: collision with other inner class name */
        @ie0(c = "ir.mservices.mybook.transaction.TransactionFragment$initView$2$1", f = "TransactionFragment.kt", l = {101}, m = "emit")
        public static final class C0140a extends z90 {
            public a a;
            public /* synthetic */ Object b;
            public final /* synthetic */ a<T> c;
            public int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0140a(a<? super T> aVar, x90<? super C0140a> x90Var) {
                super(x90Var);
                this.c = aVar;
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) {
                this.b = obj;
                this.d |= Integer.MIN_VALUE;
                return this.c.emit(null, this);
            }
        }

        public a(ln3 ln3Var) {
            this.a = ln3Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.vz0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(androidx.paging.PagingData<defpackage.cn3> r5, defpackage.x90<? super defpackage.jq3> r6) throws java.lang.Throwable {
            /*
                r4 = this;
                boolean r0 = r6 instanceof in3.a.C0140a
                if (r0 == 0) goto L13
                r0 = r6
                in3$a$a r0 = (in3.a.C0140a) r0
                int r1 = r0.d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.d = r1
                goto L18
            L13:
                in3$a$a r0 = new in3$a$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.b
                ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                int r2 = r0.d
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                in3$a r5 = r0.a
                defpackage.jk2.r(r6)
                goto L46
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                defpackage.jk2.r(r6)
                if (r5 == 0) goto L45
                ln3 r6 = r4.a
                dn3 r6 = r6.r
                r0.a = r4
                r0.d = r3
                java.lang.Object r5 = r6.submitData(r5, r0)
                if (r5 != r1) goto L45
                return r1
            L45:
                r5 = r4
            L46:
                ln3 r5 = r5.a
                ir.mservices.mybook.databinding.FragmentTransactionsBinding r5 = r5.q
                defpackage.kb.c(r5)
                androidx.swiperefreshlayout.widget.SwipeRefreshLayout r5 = r5.srlEmptyList
                r6 = 0
                r5.setRefreshing(r6)
                jq3 r5 = defpackage.jq3.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: in3.a.emit(androidx.paging.PagingData, x90):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in3(ln3 ln3Var, x90<? super in3> x90Var) {
        super(2, x90Var);
        this.b = ln3Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new in3(this.b, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
        ((in3) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        return ya0.COROUTINE_SUSPENDED;
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            w52<PagingData<cn3>> w52Var = this.b.P2().f;
            a aVar = new a(this.b);
            this.a = 1;
            if (w52Var.collect(aVar, this) == ya0Var) {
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
