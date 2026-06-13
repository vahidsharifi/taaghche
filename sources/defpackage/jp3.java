package defpackage;

import defpackage.et2;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes2.dex */
public final class jp3<T> extends hp3<T> {
    public final y71 a;
    public final hp3<T> b;
    public final Type c;

    public jp3(y71 y71Var, hp3<T> hp3Var, Type type) {
        this.a = y71Var;
        this.b = hp3Var;
        this.c = type;
    }

    @Override // defpackage.hp3
    public final T a(ln1 ln1Var) {
        return this.b.a(ln1Var);
    }

    @Override // defpackage.hp3
    public final void b(rn1 rn1Var, T t) {
        hp3<T> hp3VarE = this.b;
        Type type = this.c;
        if (t != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t.getClass();
        }
        if (type != this.c) {
            hp3VarE = this.a.e(new rp3<>(type));
            if (hp3VarE instanceof et2.a) {
                hp3<T> hp3Var = this.b;
                if (!(hp3Var instanceof et2.a)) {
                    hp3VarE = hp3Var;
                }
            }
        }
        hp3VarE.b(rn1Var, t);
    }
}
