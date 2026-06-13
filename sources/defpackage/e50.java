package defpackage;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class e50 implements ip3 {
    public final o80 a;

    public static final class a<E> extends hp3<Collection<E>> {
        public final hp3<E> a;
        public final ta2<? extends Collection<E>> b;

        public a(y71 y71Var, Type type, hp3<E> hp3Var, ta2<? extends Collection<E>> ta2Var) {
            this.a = new jp3(y71Var, hp3Var, type);
            this.b = ta2Var;
        }

        @Override // defpackage.hp3
        public final Object a(ln1 ln1Var) throws IOException {
            if (ln1Var.i0() == 9) {
                ln1Var.e0();
                return null;
            }
            Collection<E> collectionE = this.b.e();
            ln1Var.a();
            while (ln1Var.N()) {
                collectionE.add(this.a.a(ln1Var));
            }
            ln1Var.y();
            return collectionE;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Object obj) throws IOException {
            Collection collection = (Collection) obj;
            if (collection == null) {
                rn1Var.R();
                return;
            }
            rn1Var.b();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.a.b(rn1Var, it.next());
            }
            rn1Var.y();
        }
    }

    public e50(o80 o80Var) {
        this.a = o80Var;
    }

    @Override // defpackage.ip3
    public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
        Type type = rp3Var.b;
        Class<? super T> cls = rp3Var.a;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        Type typeF = defpackage.a.f(type, cls, Collection.class);
        if (typeF instanceof WildcardType) {
            typeF = ((WildcardType) typeF).getUpperBounds()[0];
        }
        Class cls2 = typeF instanceof ParameterizedType ? ((ParameterizedType) typeF).getActualTypeArguments()[0] : Object.class;
        return new a(y71Var, cls2, y71Var.e(new rp3<>(cls2)), this.a.a(rp3Var));
    }
}
