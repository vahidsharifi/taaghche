package defpackage;

import defpackage.qa0;

/* JADX INFO: loaded from: classes3.dex */
public final class tk3 {
    public static final di3 a = new di3("NO_THREAD_ELEMENTS");
    public static final m41<Object, qa0.a, Object> b = a.a;
    public static final m41<sk3<?>, qa0.a, sk3<?>> c = b.a;
    public static final m41<xk3, qa0.a, xk3> d = c.a;

    public static final class a extends fp1 implements m41<Object, qa0.a, Object> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, qa0.a aVar) {
            qa0.a aVar2 = aVar;
            if (!(aVar2 instanceof sk3)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? aVar2 : Integer.valueOf(iIntValue + 1);
        }
    }

    public static final class b extends fp1 implements m41<sk3<?>, qa0.a, sk3<?>> {
        public static final b a = new b();

        public b() {
            super(2);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final sk3<?> mo4invoke(sk3<?> sk3Var, qa0.a aVar) {
            sk3<?> sk3Var2 = sk3Var;
            qa0.a aVar2 = aVar;
            if (sk3Var2 != null) {
                return sk3Var2;
            }
            if (aVar2 instanceof sk3) {
                return (sk3) aVar2;
            }
            return null;
        }
    }

    public static final class c extends fp1 implements m41<xk3, qa0.a, xk3> {
        public static final c a = new c();

        public c() {
            super(2);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final xk3 mo4invoke(xk3 xk3Var, qa0.a aVar) {
            xk3 xk3Var2 = xk3Var;
            qa0.a aVar2 = aVar;
            if (aVar2 instanceof sk3) {
                sk3<Object> sk3Var = (sk3) aVar2;
                Object objO0 = sk3Var.o0(xk3Var2.a);
                Object[] objArr = xk3Var2.b;
                int i = xk3Var2.d;
                objArr[i] = objO0;
                sk3<Object>[] sk3VarArr = xk3Var2.c;
                xk3Var2.d = i + 1;
                sk3VarArr[i] = sk3Var;
            }
            return xk3Var2;
        }
    }

    public static final void a(qa0 qa0Var, Object obj) {
        if (obj == a) {
            return;
        }
        if (!(obj instanceof xk3)) {
            Object objFold = qa0Var.fold(null, c);
            if (objFold == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            }
            ((sk3) objFold).R(obj);
            return;
        }
        xk3 xk3Var = (xk3) obj;
        int length = xk3Var.c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            sk3<Object> sk3Var = xk3Var.c[length];
            kb.c(sk3Var);
            sk3Var.R(xk3Var.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    public static final Object b(qa0 qa0Var) {
        Object objFold = qa0Var.fold(0, b);
        kb.c(objFold);
        return objFold;
    }

    public static final Object c(qa0 qa0Var, Object obj) {
        if (obj == null) {
            obj = b(qa0Var);
        }
        return obj == 0 ? a : obj instanceof Integer ? qa0Var.fold(new xk3(qa0Var, ((Number) obj).intValue()), d) : ((sk3) obj).o0(qa0Var);
    }
}
