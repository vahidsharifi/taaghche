package defpackage;

import butterknife.internal.ButterKnifeProcessor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class wg3 {
    public static final Map<Class<?>, List<vg3>> a = new ConcurrentHashMap();
    public static final a[] b = new a[4];

    public static class a {
        public final List<vg3> a = new ArrayList();
        public final Map<Class, Object> b = new HashMap();
        public final Map<String, Class> c = new HashMap();
        public final StringBuilder d = new StringBuilder(128);
        public Class<?> e;
        public boolean f;
        public ug3 g;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to wg3$a for r2v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final boolean a(java.lang.reflect.Method r3, java.lang.Class<?> r4) {
            /*
                r2 = this;
                java.util.Map<java.lang.Class, java.lang.Object> r0 = r2.b
                java.lang.Object r0 = r0.put(r4, r3)
                if (r0 != 0) goto La
                r3 = 1
                return r3
            La:
                boolean r1 = r0 instanceof java.lang.reflect.Method
                if (r1 == 0) goto L22
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
                boolean r0 = r2.b(r0, r4)
                if (r0 == 0) goto L1c
                java.util.Map<java.lang.Class, java.lang.Object> r0 = r2.b
                r0.put(r4, r2)
                goto L22
            L1c:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                r3.<init>()
                throw r3
            L22:
                boolean r3 = r2.b(r3, r4)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: wg3.a.a(java.lang.reflect.Method, java.lang.Class):boolean");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final boolean b(Method method, Class<?> cls) {
            this.d.setLength(0);
            this.d.append(method.getName());
            StringBuilder sb = this.d;
            sb.append('>');
            sb.append(cls.getName());
            String string = this.d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class clsPut = this.c.put(string, declaringClass);
            if (clsPut == null || clsPut.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.c.put(string, clsPut);
            return false;
        }

        public final void c() {
            if (this.f) {
                this.e = null;
                return;
            }
            Class<? super Object> superclass = this.e.getSuperclass();
            this.e = superclass;
            String name = superclass.getName();
            if (name.startsWith(ButterKnifeProcessor.JAVA_PREFIX) || name.startsWith("javax.") || name.startsWith(ButterKnifeProcessor.ANDROID_PREFIX)) {
                this.e = null;
            }
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<vg3>] */
        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.Class, java.lang.Object>] */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.Class>] */
        public final void d() {
            this.a.clear();
            this.b.clear();
            this.c.clear();
            this.d.setLength(0);
            this.e = null;
            this.f = false;
            this.g = null;
        }
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.ArrayList, java.util.List<vg3>] */
    public final void a(a aVar) {
        Method[] methods;
        pg3 pg3Var;
        try {
            methods = aVar.e.getDeclaredMethods();
        } catch (Throwable unused) {
            methods = aVar.e.getMethods();
            aVar.f = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && (pg3Var = (pg3) method.getAnnotation(pg3.class)) != null) {
                    Class<?> cls = parameterTypes[0];
                    if (aVar.a(method, cls)) {
                        aVar.a.add(new vg3(method, cls, pg3Var.threadMode(), pg3Var.priority(), pg3Var.sticky()));
                    }
                }
            }
        }
    }

    public final List<vg3> b(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.a);
        aVar.d();
        synchronized (b) {
            int i = 0;
            while (true) {
                if (i >= 4) {
                    break;
                }
                a[] aVarArr = b;
                if (aVarArr[i] == null) {
                    aVarArr[i] = aVar;
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    public final a c() {
        synchronized (b) {
            for (int i = 0; i < 4; i++) {
                a[] aVarArr = b;
                a aVar = aVarArr[i];
                if (aVar != null) {
                    aVarArr[i] = null;
                    return aVar;
                }
            }
            return new a();
        }
    }
}
