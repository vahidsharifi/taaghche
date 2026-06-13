package defpackage;

import defpackage.da0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public final class ls extends da0.a {
    public boolean a = true;

    public static final class a implements da0<qx2, qx2> {
        public static final a a = new a();

        @Override // defpackage.da0
        public final qx2 convert(qx2 qx2Var) {
            qx2 qx2Var2 = qx2Var;
            try {
                return xs3.a(qx2Var2);
            } finally {
                qx2Var2.close();
            }
        }
    }

    public static final class b implements da0<dw2, dw2> {
        public static final b a = new b();

        @Override // defpackage.da0
        public final dw2 convert(dw2 dw2Var) {
            return dw2Var;
        }
    }

    public static final class c implements da0<qx2, qx2> {
        public static final c a = new c();

        @Override // defpackage.da0
        public final qx2 convert(qx2 qx2Var) {
            return qx2Var;
        }
    }

    public static final class d implements da0<Object, String> {
    }

    public static final class e implements da0<qx2, jq3> {
        public static final e a = new e();

        @Override // defpackage.da0
        public final jq3 convert(qx2 qx2Var) {
            qx2Var.close();
            return jq3.a;
        }
    }

    public static final class f implements da0<qx2, Void> {
        public static final f a = new f();

        @Override // defpackage.da0
        public final Void convert(qx2 qx2Var) {
            qx2Var.close();
            return null;
        }
    }

    @Override // da0.a
    public final da0 a(Type type) {
        if (dw2.class.isAssignableFrom(xs3.f(type))) {
            return b.a;
        }
        return null;
    }

    @Override // da0.a
    public final da0<qx2, ?> b(Type type, Annotation[] annotationArr, hy2 hy2Var) {
        if (type == qx2.class) {
            return xs3.i(annotationArr, of3.class) ? c.a : a.a;
        }
        if (type == Void.class) {
            return f.a;
        }
        if (!this.a || type != jq3.class) {
            return null;
        }
        try {
            return e.a;
        } catch (NoClassDefFoundError unused) {
            this.a = false;
            return null;
        }
    }
}
