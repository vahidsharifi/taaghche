package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class c03 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements wb3<T> {
        public final /* synthetic */ tu<T> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(tu<? super T> tuVar) {
            this.a = tuVar;
        }

        @Override // defpackage.wb3
        public final void a(sl0 sl0Var) {
            c03.b(this.a, sl0Var);
        }

        @Override // defpackage.wb3
        public final void onError(Throwable th) {
            this.a.resumeWith(jk2.k(th));
        }

        @Override // defpackage.wb3
        public final void onSuccess(T t) {
            this.a.resumeWith(t);
        }
    }

    public static final class b extends fp1 implements y31<Throwable, jq3> {
        public final /* synthetic */ sl0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(sl0 sl0Var) {
            super(1);
            this.a = sl0Var;
        }

        @Override // defpackage.y31
        public final jq3 invoke(Throwable th) {
            this.a.dispose();
            return jq3.a;
        }
    }

    public static final <T> Object a(ac3<T> ac3Var, x90<? super T> x90Var) {
        uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        ac3Var.a(new a(uuVar));
        return uuVar.t();
    }

    public static final void b(tu<?> tuVar, sl0 sl0Var) {
        tuVar.i(new b(sl0Var));
    }
}
