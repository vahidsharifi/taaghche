package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.repository.datasource.search.DefaultSearchRemoteDataSource$getSuggestions$2", f = "DefaultSearchRemoteDataSource.kt", l = {18}, m = "invokeSuspend")
public final class si0 extends xh3 implements m41<xa0, x90<? super zx2<? extends x43>>, Object> {
    public int a;
    public final /* synthetic */ ti0 b;
    public final /* synthetic */ String c;

    @ie0(c = "ir.taaghche.repository.datasource.search.DefaultSearchRemoteDataSource$getSuggestions$2$1", f = "DefaultSearchRemoteDataSource.kt", l = {19}, m = "invokeSuspend")
    public static final class a extends xh3 implements y31<x90<? super ox2<x43>>, Object> {
        public int a;
        public final /* synthetic */ ti0 b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ti0 ti0Var, String str, x90<? super a> x90Var) {
            super(1, x90Var);
            this.b = ti0Var;
            this.c = str;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return new a(this.b, this.c, x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super ox2<x43>> x90Var) {
            return ((a) create(x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                g53 g53Var = this.b.a;
                String str = this.c;
                this.a = 1;
                obj = g53Var.a(str, this);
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
    public si0(ti0 ti0Var, String str, x90<? super si0> x90Var) {
        super(2, x90Var);
        this.b = ti0Var;
        this.c = str;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new si0(this.b, this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super zx2<? extends x43>> x90Var) {
        return ((si0) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            a aVar = new a(this.b, this.c, null);
            this.a = 1;
            obj = y03.a(aVar, this);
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
