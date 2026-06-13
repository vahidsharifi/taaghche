package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class a13 {
    public static final o41<vz0<Object>, Object, x90<? super jq3>, Object> a;

    public /* synthetic */ class a extends z41 implements o41<vz0<? super Object>, Object, x90<? super jq3>, Object> {
        public static final a i = new a();

        public a() {
            super(3, vz0.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
        }

        @Override // defpackage.o41
        public final Object invoke(vz0<? super Object> vz0Var, Object obj, x90<? super jq3> x90Var) {
            return vz0Var.emit(obj, x90Var);
        }
    }

    static {
        a aVar = a.i;
        qp3.b(aVar, 3);
        a = aVar;
    }
}
