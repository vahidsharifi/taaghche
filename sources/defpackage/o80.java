package defpackage;

import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class o80 {
    public final Map<Type, xi1<?>> a;
    public final bt2 b = bt2.a;

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements ta2<T> {
        public final /* synthetic */ xi1 a;
        public final /* synthetic */ Type b;

        public a(xi1 xi1Var, Type type) {
            this.a = xi1Var;
            this.b = type;
        }

        @Override // defpackage.ta2
        public final T e() {
            return (T) this.a.a();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements ta2<T> {
        public final /* synthetic */ xi1 a;
        public final /* synthetic */ Type b;

        public b(xi1 xi1Var, Type type) {
            this.a = xi1Var;
            this.b = type;
        }

        @Override // defpackage.ta2
        public final T e() {
            return (T) this.a.a();
        }
    }

    public o80(Map<Type, xi1<?>> map) {
        this.a = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <T> defpackage.ta2<T> a(defpackage.rp3<T> r6) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o80.a(rp3):ta2");
    }

    public final String toString() {
        return this.a.toString();
    }
}
