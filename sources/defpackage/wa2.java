package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class wa2 extends hp3<Object> {
    public static final a b = new a();
    public final y71 a;

    public class a implements ip3 {
        @Override // defpackage.ip3
        public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
            if (rp3Var.a == Object.class) {
                return new wa2(y71Var);
            }
            return null;
        }
    }

    public wa2(y71 y71Var) {
        this.a = y71Var;
    }

    @Override // defpackage.hp3
    public final Object a(ln1 ln1Var) throws IOException {
        int iB = t6.b(ln1Var.i0());
        if (iB == 0) {
            ArrayList arrayList = new ArrayList();
            ln1Var.a();
            while (ln1Var.N()) {
                arrayList.add(a(ln1Var));
            }
            ln1Var.y();
            return arrayList;
        }
        if (iB == 2) {
            ot1 ot1Var = new ot1();
            ln1Var.b();
            while (ln1Var.N()) {
                ot1Var.put(ln1Var.c0(), a(ln1Var));
            }
            ln1Var.E();
            return ot1Var;
        }
        if (iB == 5) {
            return ln1Var.g0();
        }
        if (iB == 6) {
            return Double.valueOf(ln1Var.Z());
        }
        if (iB == 7) {
            return Boolean.valueOf(ln1Var.X());
        }
        if (iB != 8) {
            throw new IllegalStateException();
        }
        ln1Var.e0();
        return null;
    }

    @Override // defpackage.hp3
    public final void b(rn1 rn1Var, Object obj) throws IOException {
        if (obj == null) {
            rn1Var.R();
            return;
        }
        y71 y71Var = this.a;
        Class<?> cls = obj.getClass();
        y71Var.getClass();
        hp3 hp3VarE = y71Var.e(new rp3(cls));
        if (!(hp3VarE instanceof wa2)) {
            hp3VarE.b(rn1Var, obj);
        } else {
            rn1Var.g();
            rn1Var.E();
        }
    }
}
