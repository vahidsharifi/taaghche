package defpackage;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes.dex */
public final class y71 {
    public static final rp3<?> n = new rp3<>(Object.class);
    public final ThreadLocal<Map<rp3<?>, a<?>>> a;
    public final Map<rp3<?>, hp3<?>> b;
    public final o80 c;
    public final en1 d;
    public final List<ip3> e;
    public final Map<Type, xi1<?>> f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final List<ip3> l;
    public final List<ip3> m;

    /* JADX INFO: loaded from: classes2.dex */
    public static class a<T> extends hp3<T> {
        public hp3<T> a;

        @Override // defpackage.hp3
        public final T a(ln1 ln1Var) {
            hp3<T> hp3Var = this.a;
            if (hp3Var != null) {
                return hp3Var.a(ln1Var);
            }
            throw new IllegalStateException();
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, T t) {
            hp3<T> hp3Var = this.a;
            if (hp3Var == null) {
                throw new IllegalStateException();
            }
            hp3Var.b(rn1Var, t);
        }
    }

    public y71() {
        this(lu0.c, ay0.a, Collections.emptyMap(), true, zw1.a, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    public static void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final <T> T b(Reader reader, Type type) {
        T tA;
        ln1 ln1Var = new ln1(reader);
        boolean z = this.k;
        boolean z2 = true;
        ln1Var.b = true;
        try {
            try {
                try {
                    ln1Var.i0();
                    z2 = false;
                    tA = e(new rp3<>(type)).a(ln1Var);
                } catch (AssertionError e) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e.getMessage());
                    assertionError.initCause(e);
                    throw assertionError;
                } catch (IllegalStateException e2) {
                    throw new JsonSyntaxException(e2);
                }
            } catch (EOFException e3) {
                if (!z2) {
                    throw new JsonSyntaxException(e3);
                }
                tA = null;
            } catch (IOException e4) {
                throw new JsonSyntaxException(e4);
            }
            if (tA != null) {
                try {
                    if (ln1Var.i0() != 10) {
                        throw new JsonIOException("JSON document was not fully consumed.");
                    }
                } catch (MalformedJsonException e5) {
                    throw new JsonSyntaxException(e5);
                } catch (IOException e6) {
                    throw new JsonIOException(e6);
                }
            }
            return tA;
        } finally {
            ln1Var.b = z;
        }
    }

    public final <T> T c(String str, Class<T> cls) {
        Object objD = d(str, cls);
        if (cls == Integer.TYPE) {
            cls = (Class<T>) Integer.class;
        } else if (cls == Float.TYPE) {
            cls = (Class<T>) Float.class;
        } else if (cls == Byte.TYPE) {
            cls = (Class<T>) Byte.class;
        } else if (cls == Double.TYPE) {
            cls = (Class<T>) Double.class;
        } else if (cls == Long.TYPE) {
            cls = (Class<T>) Long.class;
        } else if (cls == Character.TYPE) {
            cls = (Class<T>) Character.class;
        } else if (cls == Boolean.TYPE) {
            cls = (Class<T>) Boolean.class;
        } else if (cls == Short.TYPE) {
            cls = (Class<T>) Short.class;
        } else if (cls == Void.TYPE) {
            cls = (Class<T>) Void.class;
        }
        return cls.cast(objD);
    }

    public final <T> T d(String str, Type type) {
        if (str == null) {
            return null;
        }
        return (T) b(new StringReader(str), type);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map<rp3<?>, hp3<?>>, java.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.Map<rp3<?>, hp3<?>>, java.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <T> hp3<T> e(rp3<T> rp3Var) {
        hp3<T> hp3Var = (hp3) this.b.get(rp3Var);
        if (hp3Var != null) {
            return hp3Var;
        }
        Map<rp3<?>, a<?>> map = this.a.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.a.set(map);
            z = true;
        }
        a<?> aVar = map.get(rp3Var);
        if (aVar != null) {
            return aVar;
        }
        try {
            a<?> aVar2 = new a<>();
            map.put(rp3Var, aVar2);
            Iterator<ip3> it = this.e.iterator();
            while (it.hasNext()) {
                hp3<T> hp3VarB = it.next().b(this, rp3Var);
                if (hp3VarB != null) {
                    if (aVar2.a != null) {
                        throw new AssertionError();
                    }
                    aVar2.a = hp3VarB;
                    this.b.put((rp3<?>) rp3Var, (hp3<?>) hp3VarB);
                    return hp3VarB;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + rp3Var);
        } finally {
            map.remove(rp3Var);
            if (z) {
                this.a.remove();
            }
        }
    }

    public final <T> hp3<T> f(ip3 ip3Var, rp3<T> rp3Var) {
        if (!this.e.contains(ip3Var)) {
            ip3Var = this.d;
        }
        boolean z = false;
        for (ip3 ip3Var2 : this.e) {
            if (z) {
                hp3<T> hp3VarB = ip3Var2.b(this, rp3Var);
                if (hp3VarB != null) {
                    return hp3VarB;
                }
            } else if (ip3Var2 == ip3Var) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + rp3Var);
    }

    public final rn1 g(Writer writer) throws IOException {
        if (this.h) {
            writer.write(")]}'\n");
        }
        rn1 rn1Var = new rn1(writer);
        if (this.j) {
            rn1Var.d = "  ";
            rn1Var.e = ": ";
        }
        rn1Var.i = this.g;
        return rn1Var;
    }

    public final String h(Object obj) {
        if (obj != null) {
            return i(obj, obj.getClass());
        }
        StringWriter stringWriter = new StringWriter();
        try {
            j(g(stringWriter));
            return stringWriter.toString();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public final String i(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        try {
            k(obj, type, g(stringWriter));
            return stringWriter.toString();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public final void j(rn1 rn1Var) {
        in1 in1Var = in1.a;
        boolean z = rn1Var.f;
        rn1Var.f = true;
        boolean z2 = rn1Var.g;
        rn1Var.g = this.i;
        boolean z3 = rn1Var.i;
        rn1Var.i = this.g;
        try {
            try {
                ug1.l(in1Var, rn1Var);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } finally {
            rn1Var.f = z;
            rn1Var.g = z2;
            rn1Var.i = z3;
        }
    }

    public final void k(Object obj, Type type, rn1 rn1Var) {
        hp3 hp3VarE = e(new rp3(type));
        boolean z = rn1Var.f;
        rn1Var.f = true;
        boolean z2 = rn1Var.g;
        rn1Var.g = this.i;
        boolean z3 = rn1Var.i;
        rn1Var.i = this.g;
        try {
            try {
                hp3VarE.b(rn1Var, obj);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } finally {
            rn1Var.f = z;
            rn1Var.g = z2;
            rn1Var.i = z3;
        }
    }

    public final String toString() {
        return "{serializeNulls:" + this.g + ",factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }

    public y71(lu0 lu0Var, by0 by0Var, Map map, boolean z, zw1 zw1Var, List list, List list2, List list3) {
        hp3 v71Var;
        this.a = new ThreadLocal<>();
        this.b = new ConcurrentHashMap();
        this.f = map;
        o80 o80Var = new o80(map);
        this.c = o80Var;
        this.g = false;
        this.h = false;
        this.i = z;
        this.j = false;
        this.k = false;
        this.l = list;
        this.m = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(kp3.Y);
        arrayList.add(wa2.b);
        arrayList.add(lu0Var);
        arrayList.addAll(list3);
        arrayList.add(kp3.D);
        arrayList.add(kp3.m);
        arrayList.add(kp3.g);
        arrayList.add(kp3.i);
        arrayList.add(kp3.k);
        if (zw1Var == zw1.a) {
            v71Var = kp3.t;
        } else {
            v71Var = new v71();
        }
        arrayList.add(new np3(Long.TYPE, Long.class, v71Var));
        arrayList.add(new np3(Double.TYPE, Double.class, new t71()));
        arrayList.add(new np3(Float.TYPE, Float.class, new u71()));
        arrayList.add(kp3.x);
        arrayList.add(kp3.o);
        arrayList.add(kp3.q);
        arrayList.add(new mp3(AtomicLong.class, new gp3(new w71(v71Var))));
        arrayList.add(new mp3(AtomicLongArray.class, new gp3(new x71(v71Var))));
        arrayList.add(kp3.s);
        arrayList.add(kp3.z);
        arrayList.add(kp3.F);
        arrayList.add(kp3.H);
        arrayList.add(new mp3(BigDecimal.class, kp3.B));
        arrayList.add(new mp3(BigInteger.class, kp3.C));
        arrayList.add(kp3.J);
        arrayList.add(kp3.L);
        arrayList.add(kp3.P);
        arrayList.add(kp3.R);
        arrayList.add(kp3.W);
        arrayList.add(kp3.N);
        arrayList.add(kp3.d);
        arrayList.add(rd0.b);
        arrayList.add(kp3.U);
        arrayList.add(jl3.b);
        arrayList.add(de3.b);
        arrayList.add(kp3.S);
        arrayList.add(md.c);
        arrayList.add(kp3.b);
        arrayList.add(new e50(o80Var));
        arrayList.add(new xz1(o80Var));
        en1 en1Var = new en1(o80Var);
        this.d = en1Var;
        arrayList.add(en1Var);
        arrayList.add(kp3.Z);
        arrayList.add(new et2(o80Var, by0Var, lu0Var, en1Var));
        this.e = Collections.unmodifiableList(arrayList);
    }
}
