package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.repository.datasource.book.DefaultBookRemoteDataSource$getBookInfo$2", f = "DefaultBookRemoteDataSource.kt", l = {31}, m = "invokeSuspend")
public final class qg0 extends xh3 implements m41<xa0, x90<? super zx2<? extends fo>>, Object> {
    public int a;
    public final /* synthetic */ sg0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    @ie0(c = "ir.taaghche.repository.datasource.book.DefaultBookRemoteDataSource$getBookInfo$2$1", f = "DefaultBookRemoteDataSource.kt", l = {32}, m = "invokeSuspend")
    public static final class a extends xh3 implements y31<x90<? super ox2<fo>>, Object> {
        public int a;
        public final /* synthetic */ sg0 b;
        public final /* synthetic */ int c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(sg0 sg0Var, int i, String str, String str2, x90<? super a> x90Var) {
            super(1, x90Var);
            this.b = sg0Var;
            this.c = i;
            this.d = str;
            this.e = str2;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return new a(this.b, this.c, this.d, this.e, x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super ox2<fo>> x90Var) {
            return ((a) create(x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                r82 r82Var = this.b.a;
                int i2 = this.c;
                String str = this.d;
                String str2 = this.e;
                this.a = 1;
                obj = r82Var.b(i2, str, str2, this);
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
    public qg0(sg0 sg0Var, int i, String str, String str2, x90<? super qg0> x90Var) {
        super(2, x90Var);
        this.b = sg0Var;
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new qg0(this.b, this.c, this.d, this.e, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super zx2<? extends fo>> x90Var) {
        return ((qg0) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            a aVar = new a(this.b, this.c, this.d, this.e, null);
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
