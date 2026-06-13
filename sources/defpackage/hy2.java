package defpackage;

import defpackage.bu;
import defpackage.da0;
import defpackage.du;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class hy2 {
    public final bu.a b;
    public final tf1 c;
    public final List<da0.a> d;
    public final List<du.a> e;
    public final Executor f;
    public final Map<Method, s83<?>> a = new ConcurrentHashMap();
    public final boolean g = false;

    public class a implements InvocationHandler {
        public final lg2 a = lg2.c;
        public final Object[] b = new Object[0];
        public final /* synthetic */ Class c;

        public a(Class cls) {
            this.c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.b;
            }
            return this.a.c(method) ? this.a.b(method, this.c, obj, objArr) : hy2.this.c(method).a(objArr);
        }
    }

    public static final class b {
        public final lg2 a;
        public bu.a b;
        public tf1 c;
        public final List<da0.a> d;
        public final List<du.a> e;

        public b() {
            lg2 lg2Var = lg2.c;
            this.d = new ArrayList();
            this.e = new ArrayList();
            this.a = lg2Var;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<du$a>] */
        public final b a(du.a aVar) {
            ?? r0 = this.e;
            if (aVar == null) {
                throw new NullPointerException("factory == null");
            }
            r0.add(aVar);
            return this;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<da0$a>] */
        public final b b(da0.a aVar) {
            ?? r0 = this.d;
            if (aVar == null) {
                throw new NullPointerException("factory == null");
            }
            r0.add(aVar);
            return this;
        }

        public final b c(String str) {
            if (str == null) {
                throw new NullPointerException("baseUrl == null");
            }
            tf1 tf1VarJ = tf1.j(str);
            if ("".equals(tf1VarJ.f.get(r0.size() - 1))) {
                this.c = tf1VarJ;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + tf1VarJ);
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList, java.util.List<da0$a>] */
        public final hy2 d() {
            if (this.c == null) {
                throw new IllegalStateException("Base URL required.");
            }
            bu.a qb2Var = this.b;
            if (qb2Var == null) {
                qb2Var = new qb2();
            }
            bu.a aVar = qb2Var;
            Executor executorA = this.a.a();
            ArrayList arrayList = new ArrayList(this.e);
            lg2 lg2Var = this.a;
            lg2Var.getClass();
            ug0 ug0Var = new ug0(executorA);
            arrayList.addAll(lg2Var.a ? Arrays.asList(p60.a, ug0Var) : Collections.singletonList(ug0Var));
            ArrayList arrayList2 = new ArrayList(this.d.size() + 1 + (this.a.a ? 1 : 0));
            arrayList2.add(new ls());
            arrayList2.addAll(this.d);
            arrayList2.addAll(this.a.a ? Collections.singletonList(pc2.a) : Collections.emptyList());
            return new hy2(aVar, this.c, Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), executorA);
        }

        public final b e(qb2 qb2Var) {
            if (qb2Var == null) {
                throw new NullPointerException("client == null");
            }
            this.b = qb2Var;
            return this;
        }
    }

    public hy2(bu.a aVar, tf1 tf1Var, List list, List list2, Executor executor) {
        this.b = aVar;
        this.c = tf1Var;
        this.d = list;
        this.e = list2;
        this.f = executor;
    }

    public final du<?, ?> a(Type type, Annotation[] annotationArr) {
        if (type == null) {
            throw new NullPointerException("returnType == null");
        }
        if (annotationArr == null) {
            throw new NullPointerException("annotations == null");
        }
        int iIndexOf = this.e.indexOf(null) + 1;
        int size = this.e.size();
        for (int i = iIndexOf; i < size; i++) {
            du<?, ?> duVarA = this.e.get(i).a(type, annotationArr);
            if (duVarA != null) {
                return duVarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        sb.append("  Tried:");
        int size2 = this.e.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.e.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> T b(Class<T> cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class<T> cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb = new StringBuilder("Type parameters are unsupported on ");
                sb.append(cls2.getName());
                if (cls2 != cls) {
                    sb.append(" which is an interface of ");
                    sb.append(cls.getName());
                }
                throw new IllegalArgumentException(sb.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        if (this.g) {
            lg2 lg2Var = lg2.c;
            for (Method method : cls.getDeclaredMethods()) {
                if (!lg2Var.c(method) && !Modifier.isStatic(method.getModifiers())) {
                    c(method);
                }
            }
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map<java.lang.reflect.Method, s83<?>>, java.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map<java.lang.reflect.Method, s83<?>>, java.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Map<java.lang.reflect.Method, s83<?>>, java.util.concurrent.ConcurrentHashMap] */
    public final s83<?> c(Method method) {
        s83<?> s83VarB;
        s83<?> s83Var = (s83) this.a.get(method);
        if (s83Var != null) {
            return s83Var;
        }
        synchronized (this.a) {
            s83VarB = (s83) this.a.get(method);
            if (s83VarB == null) {
                s83VarB = s83.b(this, method);
                this.a.put(method, s83VarB);
            }
        }
        return s83VarB;
    }

    public final <T> da0<T, dw2> d(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        if (type == null) {
            throw new NullPointerException("type == null");
        }
        if (annotationArr2 == null) {
            throw new NullPointerException("methodAnnotations == null");
        }
        int iIndexOf = this.d.indexOf(null) + 1;
        int size = this.d.size();
        for (int i = iIndexOf; i < size; i++) {
            da0<T, dw2> da0VarA = this.d.get(i).a(type);
            if (da0VarA != null) {
                return da0VarA;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        sb.append("  Tried:");
        int size2 = this.d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public final <T> da0<qx2, T> e(Type type, Annotation[] annotationArr) {
        if (type == null) {
            throw new NullPointerException("type == null");
        }
        if (annotationArr == null) {
            throw new NullPointerException("annotations == null");
        }
        int iIndexOf = this.d.indexOf(null) + 1;
        int size = this.d.size();
        for (int i = iIndexOf; i < size; i++) {
            da0<qx2, T> da0Var = (da0<qx2, T>) this.d.get(i).b(type, annotationArr, this);
            if (da0Var != null) {
                return da0Var;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        sb.append("  Tried:");
        int size2 = this.d.size();
        while (iIndexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Incorrect return type in method signature: <T:Ljava/lang/Object;>(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lda0<TT;Ljava/lang/String;>; */
    public final void f(Type type, Annotation[] annotationArr) {
        if (type == null) {
            throw new NullPointerException("type == null");
        }
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            this.d.get(i).getClass();
        }
    }
}
