package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class c83 extends da {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements y73<T> {
        public final /* synthetic */ Iterator a;

        public a(Iterator it) {
            this.a = it;
        }

        @Override // defpackage.y73
        public final Iterator<T> iterator() {
            return this.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class b<T> extends fp1 implements w31<T> {
        public final /* synthetic */ T a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(T t) {
            super(0);
            this.a = t;
        }

        @Override // defpackage.w31
        public final T invoke() {
            return this.a;
        }
    }

    public static final <T> y73<T> u(Iterator<? extends T> it) {
        kb.f(it, "<this>");
        a aVar = new a(it);
        return aVar instanceof i80 ? aVar : new i80(aVar);
    }

    public static final <T> y73<T> v(T t, y31<? super T, ? extends T> y31Var) {
        kb.f(y31Var, "nextFunction");
        return t == null ? dq0.a : new k51(new b(t), y31Var);
    }
}
