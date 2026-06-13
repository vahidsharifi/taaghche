package defpackage;

import defpackage.k52;
import defpackage.ls;
import defpackage.z81;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class we2<T> {

    public static final class a<T> extends we2<T> {
        public final Method a;
        public final int b;
        public final da0<T, dw2> c;

        public a(Method method, int i, da0<T, dw2> da0Var) {
            this.a = method;
            this.b = i;
            this.c = da0Var;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, T t) {
            if (t == null) {
                throw xs3.k(this.a, this.b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                fw2Var.k = this.c.convert(t);
            } catch (IOException e) {
                throw xs3.l(this.a, e, this.b, "Unable to convert " + t + " to RequestBody", new Object[0]);
            }
        }
    }

    public static final class b<T> extends we2<T> {
        public final String a;
        public final boolean b;

        public b(String str, boolean z) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            this.a = str;
            this.b = z;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, T t) {
            String string;
            if (t == null || (string = t.toString()) == null) {
                return;
            }
            fw2Var.a(this.a, string, this.b);
        }
    }

    public static final class c<T> extends we2<Map<String, T>> {
        public final Method a;
        public final int b;
        public final boolean c;

        public c(Method method, int i, boolean z) {
            this.a = method;
            this.b = i;
            this.c = z;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, Object obj) {
            Map map = (Map) obj;
            if (map == null) {
                throw xs3.k(this.a, this.b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw xs3.k(this.a, this.b, "Field map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw xs3.k(this.a, this.b, ze.d("Field map contained null value for key '", str, "'."), new Object[0]);
                }
                String string = value.toString();
                if (string == null) {
                    throw xs3.k(this.a, this.b, "Field map value '" + value + "' converted to null by " + ls.d.class.getName() + " for key '" + str + "'.", new Object[0]);
                }
                fw2Var.a(str, string, this.c);
            }
        }
    }

    public static final class d<T> extends we2<T> {
        public final String a;

        public d(String str) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            this.a = str;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, T t) {
            String string;
            if (t == null || (string = t.toString()) == null) {
                return;
            }
            fw2Var.b(this.a, string);
        }
    }

    public static final class e<T> extends we2<Map<String, T>> {
        public final Method a;
        public final int b;

        public e(Method method, int i) {
            this.a = method;
            this.b = i;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, Object obj) {
            Map map = (Map) obj;
            if (map == null) {
                throw xs3.k(this.a, this.b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw xs3.k(this.a, this.b, "Header map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw xs3.k(this.a, this.b, ze.d("Header map contained null value for key '", str, "'."), new Object[0]);
                }
                fw2Var.b(str, value.toString());
            }
        }
    }

    public static final class f extends we2<z81> {
        public final Method a;
        public final int b;

        public f(Method method, int i) {
            this.a = method;
            this.b = i;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, z81 z81Var) {
            z81 z81Var2 = z81Var;
            if (z81Var2 == null) {
                throw xs3.k(this.a, this.b, "Headers parameter must not be null.", new Object[0]);
            }
            z81.a aVar = fw2Var.f;
            aVar.getClass();
            int length = z81Var2.a.length / 2;
            for (int i = 0; i < length; i++) {
                aVar.b(z81Var2.d(i), z81Var2.g(i));
            }
        }
    }

    public static final class g<T> extends we2<T> {
        public final Method a;
        public final int b;
        public final z81 c;
        public final da0<T, dw2> d;

        public g(Method method, int i, z81 z81Var, da0<T, dw2> da0Var) {
            this.a = method;
            this.b = i;
            this.c = z81Var;
            this.d = da0Var;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, T t) {
            if (t == null) {
                return;
            }
            try {
                dw2 dw2VarConvert = this.d.convert(t);
                z81 z81Var = this.c;
                k52.a aVar = fw2Var.i;
                aVar.getClass();
                aVar.a(k52.b.a(z81Var, dw2VarConvert));
            } catch (IOException e) {
                throw xs3.k(this.a, this.b, "Unable to convert " + t + " to RequestBody", e);
            }
        }
    }

    public static final class h<T> extends we2<Map<String, T>> {
        public final Method a;
        public final int b;
        public final da0<T, dw2> c;
        public final String d;

        public h(Method method, int i, da0<T, dw2> da0Var, String str) {
            this.a = method;
            this.b = i;
            this.c = da0Var;
            this.d = str;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, Object obj) {
            Map map = (Map) obj;
            if (map == null) {
                throw xs3.k(this.a, this.b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw xs3.k(this.a, this.b, "Part map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw xs3.k(this.a, this.b, ze.d("Part map contained null value for key '", str, "'."), new Object[0]);
                }
                z81 z81VarF = z81.f("Content-Disposition", ze.d("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", this.d);
                dw2 dw2VarConvert = this.c.convert((T) value);
                k52.a aVar = fw2Var.i;
                aVar.getClass();
                aVar.a(k52.b.a(z81VarF, dw2VarConvert));
            }
        }
    }

    public static final class i<T> extends we2<T> {
        public final Method a;
        public final int b;
        public final String c;
        public final boolean d;

        public i(Method method, int i, String str, boolean z) {
            this.a = method;
            this.b = i;
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            this.c = str;
            this.d = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x00e0  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
        @Override // defpackage.we2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a(defpackage.fw2 r18, T r19) {
            /*
                Method dump skipped, instruction units count: 272
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: we2.i.a(fw2, java.lang.Object):void");
        }
    }

    public static final class j<T> extends we2<T> {
        public final String a;
        public final boolean b;

        public j(String str, boolean z) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            this.a = str;
            this.b = z;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, T t) {
            String string;
            if (t == null || (string = t.toString()) == null) {
                return;
            }
            fw2Var.c(this.a, string, this.b);
        }
    }

    public static final class k<T> extends we2<Map<String, T>> {
        public final Method a;
        public final int b;
        public final boolean c;

        public k(Method method, int i, boolean z) {
            this.a = method;
            this.b = i;
            this.c = z;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, Object obj) {
            Map map = (Map) obj;
            if (map == null) {
                throw xs3.k(this.a, this.b, "Query map was null", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw xs3.k(this.a, this.b, "Query map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw xs3.k(this.a, this.b, ze.d("Query map contained null value for key '", str, "'."), new Object[0]);
                }
                String string = value.toString();
                if (string == null) {
                    throw xs3.k(this.a, this.b, "Query map value '" + value + "' converted to null by " + ls.d.class.getName() + " for key '" + str + "'.", new Object[0]);
                }
                fw2Var.c(str, string, this.c);
            }
        }
    }

    public static final class l<T> extends we2<T> {
        public final boolean a;

        public l(boolean z) {
            this.a = z;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, T t) {
            if (t == null) {
                return;
            }
            fw2Var.c(t.toString(), null, this.a);
        }
    }

    public static final class m extends we2<k52.b> {
        public static final m a = new m();

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, k52.b bVar) {
            k52.b bVar2 = bVar;
            if (bVar2 != null) {
                fw2Var.i.a(bVar2);
            }
        }
    }

    public static final class n extends we2<Object> {
        public final Method a;
        public final int b;

        public n(Method method, int i) {
            this.a = method;
            this.b = i;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, Object obj) {
            if (obj == null) {
                throw xs3.k(this.a, this.b, "@Url parameter is null.", new Object[0]);
            }
            fw2Var.c = obj.toString();
        }
    }

    public static final class o<T> extends we2<T> {
        public final Class<T> a;

        public o(Class<T> cls) {
            this.a = cls;
        }

        @Override // defpackage.we2
        public final void a(fw2 fw2Var, T t) {
            fw2Var.e.f(this.a, t);
        }
    }

    public abstract void a(fw2 fw2Var, T t);
}
