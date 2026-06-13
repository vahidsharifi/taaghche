package defpackage;

import defpackage.bu;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rf1<ResponseT, ReturnT> extends s83<ReturnT> {
    public final kw2 a;
    public final bu.a b;
    public final da0<qx2, ResponseT> c;

    public static final class a<ResponseT, ReturnT> extends rf1<ResponseT, ReturnT> {
        public final du<ResponseT, ReturnT> d;

        public a(kw2 kw2Var, bu.a aVar, da0<qx2, ResponseT> da0Var, du<ResponseT, ReturnT> duVar) {
            super(kw2Var, aVar, da0Var);
            this.d = duVar;
        }

        @Override // defpackage.rf1
        public final ReturnT c(cu<ResponseT> cuVar, Object[] objArr) {
            return this.d.b(cuVar);
        }
    }

    public static final class b<ResponseT> extends rf1<ResponseT, Object> {
        public final du<ResponseT, cu<ResponseT>> d;

        public b(kw2 kw2Var, bu.a aVar, da0 da0Var, du duVar) {
            super(kw2Var, aVar, da0Var);
            this.d = duVar;
        }

        @Override // defpackage.rf1
        public final Object c(cu<ResponseT> cuVar, Object[] objArr) {
            cu<ResponseT> cuVarB = this.d.b(cuVar);
            x90 x90Var = (x90) objArr[objArr.length - 1];
            try {
                uu uuVar = new uu(je0.t(x90Var), 1);
                uuVar.i(new so1(cuVarB));
                cuVarB.a(new to1(uuVar));
                return uuVar.t();
            } catch (Exception e) {
                return wo1.a(e, x90Var);
            }
        }
    }

    public static final class c<ResponseT> extends rf1<ResponseT, Object> {
        public final du<ResponseT, cu<ResponseT>> d;

        public c(kw2 kw2Var, bu.a aVar, da0<qx2, ResponseT> da0Var, du<ResponseT, cu<ResponseT>> duVar) {
            super(kw2Var, aVar, da0Var);
            this.d = duVar;
        }

        @Override // defpackage.rf1
        public final Object c(cu<ResponseT> cuVar, Object[] objArr) {
            cu<ResponseT> cuVarB = this.d.b(cuVar);
            x90 x90Var = (x90) objArr[objArr.length - 1];
            try {
                uu uuVar = new uu(je0.t(x90Var), 1);
                uuVar.i(new uo1(cuVarB));
                cuVarB.a(new vo1(uuVar));
                return uuVar.t();
            } catch (Exception e) {
                return wo1.a(e, x90Var);
            }
        }
    }

    public rf1(kw2 kw2Var, bu.a aVar, da0<qx2, ResponseT> da0Var) {
        this.a = kw2Var;
        this.b = aVar;
        this.c = da0Var;
    }

    @Override // defpackage.s83
    public final ReturnT a(Object[] objArr) {
        return c(new pb2(this.a, objArr, this.b, this.c), objArr);
    }

    public abstract ReturnT c(cu<ResponseT> cuVar, Object[] objArr);
}
