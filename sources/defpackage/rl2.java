package defpackage;

import com.google.firebase.messaging.Constants;
import com.google.protobuf.d0;
import com.google.protobuf.e0;
import com.google.protobuf.f0;
import com.google.protobuf.i0;
import com.google.protobuf.j0;
import com.google.protobuf.l;
import com.google.protobuf.m0;
import com.google.protobuf.p;
import com.google.protobuf.r;
import com.google.protobuf.v;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class rl2 {
    public static final rl2 c = new rl2();
    public final ConcurrentMap<Class<?>, i0<?>> b = new ConcurrentHashMap();
    public final rz1 a = new rz1();

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <T> i0<T> a(Class<T> cls) {
        i0<T> i0VarA;
        e0 e0Var;
        Class<?> cls2;
        Charset charset = r.a;
        if (cls == null) {
            throw new NullPointerException(Constants.FirelogAnalytics.PARAM_MESSAGE_TYPE);
        }
        i0<T> i0Var = (i0) this.b.get(cls);
        if (i0Var != null) {
            return i0Var;
        }
        rz1 rz1Var = this.a;
        rz1Var.getClass();
        Class<?> cls3 = j0.a;
        if (!p.class.isAssignableFrom(cls) && (cls2 = j0.a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        t22 t22VarA = rz1Var.a.a(cls);
        if (t22VarA.a()) {
            if (p.class.isAssignableFrom(cls)) {
                m0<?, ?> m0Var = j0.d;
                l<?> lVar = mw0.a;
                e0Var = new e0(m0Var, mw0.a, t22VarA.b());
            } else {
                m0<?, ?> m0Var2 = j0.b;
                l<?> lVar2 = mw0.b;
                if (lVar2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                e0Var = new e0(m0Var2, lVar2, t22VarA.b());
            }
            i0VarA = e0Var;
        } else {
            if (p.class.isAssignableFrom(cls)) {
                if (t22VarA.c() == 1) {
                    f0 f0Var = w82.b;
                    v.b bVar = v.b;
                    m0<?, ?> m0Var3 = j0.d;
                    l<?> lVar3 = mw0.a;
                    i0VarA = d0.A(t22VarA, f0Var, bVar, m0Var3, mw0.a, uz1.b);
                } else {
                    i0VarA = d0.A(t22VarA, w82.b, v.b, j0.d, null, uz1.b);
                }
            } else {
                if (t22VarA.c() == 1) {
                    v82 v82Var = w82.a;
                    v.a aVar = v.a;
                    m0<?, ?> m0Var4 = j0.b;
                    l<?> lVar4 = mw0.b;
                    if (lVar4 == null) {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                    i0VarA = d0.A(t22VarA, v82Var, aVar, m0Var4, lVar4, uz1.a);
                } else {
                    i0VarA = d0.A(t22VarA, w82.a, v.a, j0.c, null, uz1.a);
                }
            }
        }
        i0<T> i0Var2 = (i0) this.b.putIfAbsent((Class<?>) cls, (i0<?>) i0VarA);
        return i0Var2 != null ? i0Var2 : i0VarA;
    }

    public final <T> i0<T> b(T t) {
        return a(t.getClass());
    }
}
