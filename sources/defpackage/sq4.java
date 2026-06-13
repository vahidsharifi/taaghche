package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class sq4 {
    public static final Unsafe a;
    public static final Class<?> b;
    public static final tj4 c;
    public static final boolean d;
    public static final boolean e;
    public static final long f;
    public static final boolean g;

    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0039  */
    static {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq4.<clinit>():void");
    }

    public static int a(Class<?> cls) {
        if (e) {
            return c.o(cls);
        }
        return -1;
    }

    public static Field b() {
        Field declaredField;
        Field declaredField2;
        int i = yl4.a;
        try {
            declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused) {
            declaredField = null;
        }
        if (declaredField != null) {
            return declaredField;
        }
        try {
            declaredField2 = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField2 = null;
        }
        if (declaredField2 == null || declaredField2.getType() != Long.TYPE) {
            return null;
        }
        return declaredField2;
    }

    public static void c(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        tj4 tj4Var = c;
        int i = ((((int) j) ^ (-1)) & 3) << 3;
        tj4Var.y(obj, j2, ((255 & b2) << i) | (tj4Var.q(obj, j2) & ((255 << i) ^ (-1))));
    }

    public static void d(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        tj4 tj4Var = c;
        int i = (((int) j) & 3) << 3;
        tj4Var.y(obj, j2, ((255 & b2) << i) | (tj4Var.q(obj, j2) & ((255 << i) ^ (-1))));
    }

    public static double e(Object obj, long j) {
        return c.a(obj, j);
    }

    public static float f(Object obj, long j) {
        return c.b(obj, j);
    }

    public static int g(Object obj, long j) {
        return c.q(obj, j);
    }

    public static long h(Object obj, long j) {
        return c.s(obj, j);
    }

    public static <T> T i(Class<T> cls) {
        try {
            return (T) a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Object j(Object obj, long j) {
        return c.w(obj, j);
    }

    public static Unsafe k() {
        try {
            return (Unsafe) AccessController.doPrivileged(new pq4());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ void l(Throwable th) {
        Logger logger = Logger.getLogger(sq4.class.getName());
        Level level = Level.WARNING;
        String strValueOf = String.valueOf(th);
        logger.logp(level, "zq3", "logMissingMethod", h0.a(new StringBuilder(strValueOf.length() + 71), "platform method missing - proto runtime falling back to safer methods: ", strValueOf));
    }

    public static void m(Object obj, long j, boolean z) {
        c.c(obj, j, z);
    }

    public static void n(Object obj, long j, double d2) {
        c.f(obj, j, d2);
    }

    public static void o(Object obj, long j, float f2) {
        c.h(obj, j, f2);
    }

    public static void p(Object obj, long j, int i) {
        c.y(obj, j, i);
    }

    public static void q(Object obj, long j, long j2) {
        c.A(obj, j, j2);
    }

    public static void r(Object obj, long j, Object obj2) {
        c.C(obj, j, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean s(Object obj, long j) {
        return ((byte) ((c.q(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3))) & 255)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean t(Object obj, long j) {
        return ((byte) ((c.q(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public static boolean u(Class<?> cls) {
        int i = yl4.a;
        try {
            Class<?> cls2 = b;
            Class<?> cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class<?> cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean v(Object obj, long j) {
        return c.k(obj, j);
    }

    public static int w(Class<?> cls) {
        if (e) {
            return c.l(cls);
        }
        return -1;
    }
}
