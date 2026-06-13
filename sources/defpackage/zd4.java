package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class zd4 {
    public static final Logger a = Logger.getLogger(zd4.class.getName());
    public static final Unsafe b;
    public static final Class<?> c;
    public static final c d;
    public static final boolean e;
    public static final boolean f;
    public static final long g;
    public static final boolean h;

    public static final class a extends c {
        public a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // zd4.c
        public final void a(Object obj, long j, double d) {
            d(obj, j, Double.doubleToLongBits(d));
        }

        @Override // zd4.c
        public final void b(Object obj, long j, float f) {
            c(obj, j, Float.floatToIntBits(f));
        }

        @Override // zd4.c
        public final void e(Object obj, long j, boolean z) {
            if (zd4.h) {
                zd4.b(obj, j, z ? (byte) 1 : (byte) 0);
            } else {
                zd4.j(obj, j, z ? (byte) 1 : (byte) 0);
            }
        }

        @Override // zd4.c
        public final void f(Object obj, long j, byte b) {
            if (zd4.h) {
                zd4.b(obj, j, b);
            } else {
                zd4.j(obj, j, b);
            }
        }

        @Override // zd4.c
        public final boolean i(Object obj, long j) {
            return zd4.h ? zd4.w(obj, j) : zd4.x(obj, j);
        }

        @Override // zd4.c
        public final float j(Object obj, long j) {
            return Float.intBitsToFloat(g(obj, j));
        }

        @Override // zd4.c
        public final double k(Object obj, long j) {
            return Double.longBitsToDouble(h(obj, j));
        }

        @Override // zd4.c
        public final byte l(Object obj, long j) {
            return zd4.h ? (byte) (zd4.p(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3))) : (byte) (zd4.p(obj, (-4) & j) >>> ((int) ((j & 3) << 3)));
        }
    }

    public static final class b extends c {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // zd4.c
        public final void a(Object obj, long j, double d) {
            d(obj, j, Double.doubleToLongBits(d));
        }

        @Override // zd4.c
        public final void b(Object obj, long j, float f) {
            c(obj, j, Float.floatToIntBits(f));
        }

        @Override // zd4.c
        public final void e(Object obj, long j, boolean z) {
            if (zd4.h) {
                zd4.b(obj, j, z ? (byte) 1 : (byte) 0);
            } else {
                zd4.j(obj, j, z ? (byte) 1 : (byte) 0);
            }
        }

        @Override // zd4.c
        public final void f(Object obj, long j, byte b) {
            if (zd4.h) {
                zd4.b(obj, j, b);
            } else {
                zd4.j(obj, j, b);
            }
        }

        @Override // zd4.c
        public final boolean i(Object obj, long j) {
            return zd4.h ? zd4.w(obj, j) : zd4.x(obj, j);
        }

        @Override // zd4.c
        public final float j(Object obj, long j) {
            return Float.intBitsToFloat(g(obj, j));
        }

        @Override // zd4.c
        public final double k(Object obj, long j) {
            return Double.longBitsToDouble(h(obj, j));
        }

        @Override // zd4.c
        public final byte l(Object obj, long j) {
            return zd4.h ? (byte) (zd4.p(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3))) : (byte) (zd4.p(obj, (-4) & j) >>> ((int) ((j & 3) << 3)));
        }
    }

    public static abstract class c {
        public Unsafe a;

        public c(Unsafe unsafe) {
            this.a = unsafe;
        }

        public abstract void a(Object obj, long j, double d);

        public abstract void b(Object obj, long j, float f);

        public final void c(Object obj, long j, int i) {
            this.a.putInt(obj, j, i);
        }

        public final void d(Object obj, long j, long j2) {
            this.a.putLong(obj, j, j2);
        }

        public abstract void e(Object obj, long j, boolean z);

        public abstract void f(Object obj, long j, byte b);

        public final int g(Object obj, long j) {
            return this.a.getInt(obj, j);
        }

        public final long h(Object obj, long j) {
            return this.a.getLong(obj, j);
        }

        public abstract boolean i(Object obj, long j);

        public abstract float j(Object obj, long j);

        public abstract double k(Object obj, long j);

        public abstract byte l(Object obj, long j);
    }

    public static final class d extends c {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // zd4.c
        public final void a(Object obj, long j, double d) {
            this.a.putDouble(obj, j, d);
        }

        @Override // zd4.c
        public final void b(Object obj, long j, float f) {
            this.a.putFloat(obj, j, f);
        }

        @Override // zd4.c
        public final void e(Object obj, long j, boolean z) {
            this.a.putBoolean(obj, j, z);
        }

        @Override // zd4.c
        public final void f(Object obj, long j, byte b) {
            this.a.putByte(obj, j, b);
        }

        @Override // zd4.c
        public final boolean i(Object obj, long j) {
            return this.a.getBoolean(obj, j);
        }

        @Override // zd4.c
        public final float j(Object obj, long j) {
            return this.a.getFloat(obj, j);
        }

        @Override // zd4.c
        public final double k(Object obj, long j) {
            return this.a.getDouble(obj, j);
        }

        @Override // zd4.c
        public final byte l(Object obj, long j) {
            return this.a.getByte(obj, j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
    static {
        /*
            Method dump skipped, instruction units count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd4.<clinit>():void");
    }

    public static byte a(byte[] bArr, long j) {
        return d.l(bArr, g + j);
    }

    public static void b(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i = ((((int) j) ^ (-1)) & 3) << 3;
        e(obj, j2, ((255 & b2) << i) | (p(obj, j2) & ((255 << i) ^ (-1))));
    }

    public static void c(Object obj, long j, double d2) {
        d.a(obj, j, d2);
    }

    public static void d(Object obj, long j, float f2) {
        d.b(obj, j, f2);
    }

    public static void e(Object obj, long j, int i) {
        d.c(obj, j, i);
    }

    public static void f(Object obj, long j, long j2) {
        d.d(obj, j, j2);
    }

    public static void g(Object obj, long j, Object obj2) {
        d.a.putObject(obj, j, obj2);
    }

    public static void h(Object obj, long j, boolean z) {
        d.e(obj, j, z);
    }

    public static void i(byte[] bArr, long j, byte b2) {
        d.f(bArr, g + j, b2);
    }

    public static void j(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        e(obj, j2, ((255 & b2) << i) | (p(obj, j2) & ((255 << i) ^ (-1))));
    }

    public static Unsafe k() {
        try {
            return (Unsafe) AccessController.doPrivileged(new yd4());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Field l() {
        Field declaredField;
        Field declaredField2;
        if (pr4.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static <T> T m(Class<T> cls) {
        try {
            return (T) b.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static int n(Class<?> cls) {
        if (f) {
            return d.a.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static int o(Class<?> cls) {
        if (f) {
            return d.a.arrayIndexScale(cls);
        }
        return -1;
    }

    public static int p(Object obj, long j) {
        return d.g(obj, j);
    }

    public static boolean q(Class<?> cls) {
        if (!pr4.a()) {
            return false;
        }
        try {
            Class<?> cls2 = c;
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

    public static long r(Object obj, long j) {
        return d.h(obj, j);
    }

    public static boolean s(Object obj, long j) {
        return d.i(obj, j);
    }

    public static float t(Object obj, long j) {
        return d.j(obj, j);
    }

    public static double u(Object obj, long j) {
        return d.k(obj, j);
    }

    public static Object v(Object obj, long j) {
        return d.a.getObject(obj, j);
    }

    public static boolean w(Object obj, long j) {
        return ((byte) (p(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3)))) != 0;
    }

    public static boolean x(Object obj, long j) {
        return ((byte) (p(obj, (-4) & j) >>> ((int) ((j & 3) << 3)))) != 0;
    }
}
