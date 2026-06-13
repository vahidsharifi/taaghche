package defpackage;

import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.greenrobot.eventbus.EventBusException;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes3.dex */
public final class lt0 {
    public static volatile lt0 o;
    public static final mt0 p = new mt0();
    public static final Map<Class<?>, List<Class<?>>> q = new HashMap();
    public final Map<Class<?>, CopyOnWriteArrayList<xg3>> a;
    public final Map<Object, List<Class<?>>> b;
    public final Map<Class<?>, Object> c;
    public final ThreadLocal<c> d;
    public final l81 e;
    public final yh f;
    public final cn4 g;
    public final wg3 h;
    public final ExecutorService i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;

    public class a extends ThreadLocal<c> {
        @Override // java.lang.ThreadLocal
        public final c initialValue() {
            return new c();
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ThreadMode.BACKGROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ThreadMode.ASYNC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class c {
        public final List<Object> a = new ArrayList();
        public boolean b;
        public boolean c;
        public Object d;
    }

    public lt0() {
        mt0 mt0Var = p;
        this.d = new a();
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new ConcurrentHashMap();
        this.e = new l81(this, Looper.getMainLooper());
        this.f = new yh(this);
        this.g = new cn4(this);
        mt0Var.getClass();
        this.h = new wg3();
        this.j = true;
        this.k = true;
        this.l = true;
        this.m = true;
        this.n = true;
        this.i = mt0Var.a;
    }

    public static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    public static lt0 b() {
        if (o == null) {
            synchronized (lt0.class) {
                if (o == null) {
                    o = new lt0();
                }
            }
        }
        return o;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList, java.util.List<yf2>] */
    public final void c(yf2 yf2Var) {
        Object obj = yf2Var.a;
        xg3 xg3Var = yf2Var.b;
        yf2Var.a = null;
        yf2Var.b = null;
        yf2Var.c = null;
        ?? r2 = yf2.d;
        synchronized (r2) {
            if (r2.size() < 10000) {
                r2.add(yf2Var);
            }
        }
        if (xg3Var.c) {
            d(xg3Var, obj);
        }
    }

    public final void d(xg3 xg3Var, Object obj) {
        try {
            xg3Var.b.a.invoke(xg3Var.a, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (obj instanceof tg3) {
                if (this.j) {
                    xg3Var.a.getClass().toString();
                    tg3 tg3Var = (tg3) obj;
                    l2.c(tg3Var.a);
                    l2.c(tg3Var.b);
                    return;
                }
                return;
            }
            if (this.j) {
                obj.getClass().toString();
                xg3Var.a.getClass().toString();
            }
            if (this.l) {
                e(new tg3(cause, obj, xg3Var.a));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List, java.util.List<java.lang.Object>] */
    public final void e(Object obj) {
        c cVar = this.d.get();
        ?? r1 = cVar.a;
        r1.add(obj);
        if (cVar.b) {
            return;
        }
        cVar.c = Looper.getMainLooper() == Looper.myLooper();
        cVar.b = true;
        while (!r1.isEmpty()) {
            try {
                f(r1.remove(0), cVar);
            } finally {
                cVar.b = false;
                cVar.c = false;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.HashMap, java.util.Map<java.lang.Class<?>, java.util.List<java.lang.Class<?>>>] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.HashMap, java.util.Map<java.lang.Class<?>, java.util.List<java.lang.Class<?>>>] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void f(Object obj, c cVar) {
        boolean zG;
        List list;
        Class<?> cls = obj.getClass();
        if (this.n) {
            ?? r1 = q;
            synchronized (r1) {
                List list2 = (List) r1.get(cls);
                list = list2;
                if (list2 == null) {
                    ArrayList arrayList = new ArrayList();
                    for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        a(arrayList, superclass.getInterfaces());
                    }
                    q.put(cls, arrayList);
                    list = arrayList;
                }
            }
            int size = list.size();
            zG = false;
            for (int i = 0; i < size; i++) {
                zG |= g(obj, cVar, (Class) list.get(i));
            }
        } else {
            zG = g(obj, cVar, cls);
        }
        if (zG) {
            return;
        }
        if (this.k) {
            cls.toString();
        }
        if (!this.m || cls == q92.class || cls == tg3.class) {
            return;
        }
        e(new q92(this, obj));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.Class<?>, java.util.concurrent.CopyOnWriteArrayList<xg3>>] */
    public final boolean g(Object obj, c cVar, Class<?> cls) {
        CopyOnWriteArrayList<xg3> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (xg3 xg3Var : copyOnWriteArrayList) {
            cVar.d = obj;
            h(xg3Var, obj, cVar.c);
        }
        return true;
    }

    public final void h(xg3 xg3Var, Object obj, boolean z) {
        int i = b.a[xg3Var.b.b.ordinal()];
        if (i == 1) {
            d(xg3Var, obj);
            return;
        }
        if (i == 2) {
            if (z) {
                d(xg3Var, obj);
                return;
            }
            l81 l81Var = this.e;
            l81Var.getClass();
            yf2 yf2VarA = yf2.a(xg3Var, obj);
            synchronized (l81Var) {
                l81Var.a.a(yf2VarA);
                if (!l81Var.d) {
                    l81Var.d = true;
                    if (!l81Var.sendMessage(l81Var.obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            }
            return;
        }
        if (i != 3) {
            if (i != 4) {
                StringBuilder sbA = p12.a("Unknown thread mode: ");
                sbA.append(xg3Var.b.b);
                throw new IllegalStateException(sbA.toString());
            }
            cn4 cn4Var = this.g;
            cn4Var.getClass();
            ((p03) cn4Var.b).a(yf2.a(xg3Var, obj));
            ((lt0) cn4Var.c).i.execute(cn4Var);
            return;
        }
        if (!z) {
            d(xg3Var, obj);
            return;
        }
        yh yhVar = this.f;
        yhVar.getClass();
        yf2 yf2VarA2 = yf2.a(xg3Var, obj);
        synchronized (yhVar) {
            yhVar.a.a(yf2VarA2);
            if (!yhVar.c) {
                yhVar.c = true;
                yhVar.b.i.execute(yhVar);
            }
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void i(Object obj, vg3 vg3Var) {
        Object value;
        Class<?> cls = vg3Var.c;
        xg3 xg3Var = new xg3(obj, vg3Var);
        CopyOnWriteArrayList<xg3> copyOnWriteArrayList = this.a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(xg3Var)) {
            StringBuilder sbA = p12.a("Subscriber ");
            sbA.append(obj.getClass());
            sbA.append(" already registered to event ");
            sbA.append(cls);
            throw new EventBusException(sbA.toString());
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || vg3Var.d > copyOnWriteArrayList.get(i).b.d) {
                copyOnWriteArrayList.add(i, xg3Var);
                break;
            }
        }
        List<Class<?>> arrayList = this.b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (vg3Var.e) {
            if (!this.n) {
                Object obj2 = this.c.get(cls);
                if (obj2 != null) {
                    h(xg3Var, obj2, Looper.getMainLooper() == Looper.myLooper());
                    return;
                }
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey()) && (value = entry.getValue()) != null) {
                    h(xg3Var, value, Looper.getMainLooper() == Looper.myLooper());
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sbE = wc0.e("EventBus[indexCount=", 0, ", eventInheritance=");
        sbE.append(this.n);
        sbE.append("]");
        return sbE.toString();
    }
}
