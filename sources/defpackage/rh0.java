package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.repository.datasource.libdiff.DefaultLibDiffRemoteDataSource$getLibDiff$2", f = "DefaultLibDiffRemoteDataSource.kt", l = {24}, m = "invokeSuspend")
public final class rh0 extends xh3 implements m41<xa0, x90<? super zx2<? extends vr1>>, Object> {
    public int a;
    public final /* synthetic */ sh0 b;
    public final /* synthetic */ nq1 c;

    @ie0(c = "ir.taaghche.repository.datasource.libdiff.DefaultLibDiffRemoteDataSource$getLibDiff$2$1", f = "DefaultLibDiffRemoteDataSource.kt", l = {25}, m = "invokeSuspend")
    public static final class a extends xh3 implements y31<x90<? super ox2<vr1>>, Object> {
        public int a;
        public final /* synthetic */ sh0 b;
        public final /* synthetic */ nq1 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(sh0 sh0Var, nq1 nq1Var, x90<? super a> x90Var) {
            super(1, x90Var);
            this.b = sh0Var;
            this.c = nq1Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return new a(this.b, this.c, x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super ox2<vr1>> x90Var) {
            return ((a) create(x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                ua3 ua3Var = this.b.c;
                nq1 nq1Var = this.c;
                this.a = 1;
                obj = ua3Var.a(nq1Var, this);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh0(sh0 sh0Var, nq1 nq1Var, x90<? super rh0> x90Var) {
        super(2, x90Var);
        this.b = sh0Var;
        this.c = nq1Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new rh0(this.b, this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super zx2<? extends vr1>> x90Var) {
        return ((rh0) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            sh0 sh0Var = this.b;
            Context context = sh0Var.a;
            rx2 rx2Var = sh0Var.b;
            nq1 nq1Var = this.c;
            a aVar = new a(sh0Var, nq1Var, null);
            this.a = 1;
            obj = f13.a(context, rx2Var, nq1Var, aVar, this);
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
