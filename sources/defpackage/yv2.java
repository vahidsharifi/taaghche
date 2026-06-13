package defpackage;

import com.google.firebase.perf.FirebasePerformance;
import defpackage.z81;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class yv2 {
    public final tf1 a;
    public final String b;
    public final z81 c;
    public final dw2 d;
    public final Map<Class<?>, Object> e;
    public volatile qt f;

    public yv2(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = new z81(aVar.c);
        this.d = aVar.d;
        Map<Class<?>, Object> map = aVar.e;
        byte[] bArr = ps3.a;
        this.e = map.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    public final qt a() {
        qt qtVar = this.f;
        if (qtVar != null) {
            return qtVar;
        }
        qt qtVarA = qt.a(this.c);
        this.f = qtVarA;
        return qtVarA;
    }

    public final String b(String str) {
        return this.c.c(str);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Request{method=");
        sbA.append(this.b);
        sbA.append(", url=");
        sbA.append(this.a);
        sbA.append(", tags=");
        sbA.append(this.e);
        sbA.append('}');
        return sbA.toString();
    }

    public static class a {
        public tf1 a;
        public String b;
        public z81.a c;
        public dw2 d;
        public Map<Class<?>, Object> e;

        public a() {
            this.e = Collections.emptyMap();
            this.b = "GET";
            this.c = new z81.a();
        }

        public final a a(String str, String str2) {
            this.c.a(str, str2);
            return this;
        }

        public final yv2 b() {
            if (this.a != null) {
                return new yv2(this);
            }
            throw new IllegalStateException("url == null");
        }

        public final a c(String str, String str2) {
            z81.a aVar = this.c;
            aVar.getClass();
            z81.a(str);
            z81.b(str2, str);
            aVar.c(str);
            aVar.b(str, str2);
            return this;
        }

        public final a d(String str, dw2 dw2Var) {
            if (str == null) {
                throw new NullPointerException("method == null");
            }
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (dw2Var != null && !m80.g(str)) {
                throw new IllegalArgumentException(ze.d("method ", str, " must not have a request body."));
            }
            if (dw2Var == null) {
                if (str.equals("POST") || str.equals(FirebasePerformance.HttpMethod.PUT) || str.equals(FirebasePerformance.HttpMethod.PATCH) || str.equals("PROPPATCH") || str.equals("REPORT")) {
                    throw new IllegalArgumentException(ze.d("method ", str, " must have a request body."));
                }
            }
            this.b = str;
            this.d = dw2Var;
            return this;
        }

        public final a e(String str) {
            this.c.c(str);
            return this;
        }

        public final <T> a f(Class<? super T> cls, T t) {
            if (cls == null) {
                throw new NullPointerException("type == null");
            }
            if (t == null) {
                this.e.remove(cls);
            } else {
                if (this.e.isEmpty()) {
                    this.e = new LinkedHashMap();
                }
                this.e.put(cls, cls.cast(t));
            }
            return this;
        }

        public final a g(tf1 tf1Var) {
            if (tf1Var == null) {
                throw new NullPointerException("url == null");
            }
            this.a = tf1Var;
            return this;
        }

        public a(yv2 yv2Var) {
            Map<Class<?>, Object> linkedHashMap;
            this.e = Collections.emptyMap();
            this.a = yv2Var.a;
            this.b = yv2Var.b;
            this.d = yv2Var.d;
            if (yv2Var.e.isEmpty()) {
                linkedHashMap = Collections.emptyMap();
            } else {
                linkedHashMap = new LinkedHashMap<>(yv2Var.e);
            }
            this.e = linkedHashMap;
            this.c = yv2Var.c.e();
        }
    }
}
