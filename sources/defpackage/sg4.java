package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class sg4 {
    public static final Logger a = Logger.getLogger(sg4.class.getName());
    public static final Unsafe b;
    public static final Class<?> c;
    public static final d d;
    public static final boolean e;
    public static final boolean f;
    public static final long g;
    public static final long h;
    public static final boolean i;

    public static final class a extends d {
        public a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // sg4.d
        public final void b(long j, byte b) {
            Memory.pokeByte((int) (j & (-1)), b);
        }

        @Override // sg4.d
        public final void c(Object obj, long j, double d) {
            f(obj, j, Double.doubleToLongBits(d));
        }

        @Override // sg4.d
        public final void d(Object obj, long j, float f) {
            e(obj, j, Float.floatToIntBits(f));
        }

        @Override // sg4.d
        public final void g(Object obj, long j, boolean z) {
            if (sg4.i) {
                sg4.d(obj, j, z ? (byte) 1 : (byte) 0);
            } else {
                sg4.m(obj, j, z ? (byte) 1 : (byte) 0);
            }
        }

        @Override // sg4.d
        public final void h(byte[] bArr, long j, long j2, long j3) {
            Memory.pokeByteArray((int) (j2 & (-1)), bArr, (int) j, (int) j3);
        }

        @Override // sg4.d
        public final void i(Object obj, long j, byte b) {
            if (sg4.i) {
                sg4.d(obj, j, b);
            } else {
                sg4.m(obj, j, b);
            }
        }

        @Override // sg4.d
        public final boolean l(Object obj, long j) {
            return sg4.i ? sg4.y(obj, j) : sg4.z(obj, j);
        }

        @Override // sg4.d
        public final float m(Object obj, long j) {
            return Float.intBitsToFloat(j(obj, j));
        }

        @Override // sg4.d
        public final double n(Object obj, long j) {
            return Double.longBitsToDouble(k(obj, j));
        }

        @Override // sg4.d
        public final byte o(Object obj, long j) {
            return sg4.i ? (byte) (sg4.s(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3))) : (byte) (sg4.s(obj, (-4) & j) >>> ((int) ((j & 3) << 3)));
        }
    }

    public static final class b extends d {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // sg4.d
        public final void b(long j, byte b) {
            Memory.pokeByte(j, b);
        }

        @Override // sg4.d
        public final void c(Object obj, long j, double d) {
            f(obj, j, Double.doubleToLongBits(d));
        }

        @Override // sg4.d
        public final void d(Object obj, long j, float f) {
            e(obj, j, Float.floatToIntBits(f));
        }

        @Override // sg4.d
        public final void g(Object obj, long j, boolean z) {
            if (sg4.i) {
                sg4.d(obj, j, z ? (byte) 1 : (byte) 0);
            } else {
                sg4.m(obj, j, z ? (byte) 1 : (byte) 0);
            }
        }

        @Override // sg4.d
        public final void h(byte[] bArr, long j, long j2, long j3) {
            Memory.pokeByteArray(j2, bArr, (int) j, (int) j3);
        }

        @Override // sg4.d
        public final void i(Object obj, long j, byte b) {
            if (sg4.i) {
                sg4.d(obj, j, b);
            } else {
                sg4.m(obj, j, b);
            }
        }

        @Override // sg4.d
        public final boolean l(Object obj, long j) {
            return sg4.i ? sg4.y(obj, j) : sg4.z(obj, j);
        }

        @Override // sg4.d
        public final float m(Object obj, long j) {
            return Float.intBitsToFloat(j(obj, j));
        }

        @Override // sg4.d
        public final double n(Object obj, long j) {
            return Double.longBitsToDouble(k(obj, j));
        }

        @Override // sg4.d
        public final byte o(Object obj, long j) {
            return sg4.i ? (byte) (sg4.s(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3))) : (byte) (sg4.s(obj, (-4) & j) >>> ((int) ((j & 3) << 3)));
        }
    }

    public static final class c extends d {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // sg4.d
        public final void b(long j, byte b) {
            this.a.putByte(j, b);
        }

        @Override // sg4.d
        public final void c(Object obj, long j, double d) {
            this.a.putDouble(obj, j, d);
        }

        @Override // sg4.d
        public final void d(Object obj, long j, float f) {
            this.a.putFloat(obj, j, f);
        }

        @Override // sg4.d
        public final void g(Object obj, long j, boolean z) {
            this.a.putBoolean(obj, j, z);
        }

        @Override // sg4.d
        public final void h(byte[] bArr, long j, long j2, long j3) {
            this.a.copyMemory(bArr, sg4.g + j, (Object) null, j2, j3);
        }

        @Override // sg4.d
        public final void i(Object obj, long j, byte b) {
            this.a.putByte(obj, j, b);
        }

        @Override // sg4.d
        public final boolean l(Object obj, long j) {
            return this.a.getBoolean(obj, j);
        }

        @Override // sg4.d
        public final float m(Object obj, long j) {
            return this.a.getFloat(obj, j);
        }

        @Override // sg4.d
        public final double n(Object obj, long j) {
            return this.a.getDouble(obj, j);
        }

        @Override // sg4.d
        public final byte o(Object obj, long j) {
            return this.a.getByte(obj, j);
        }
    }

    public static abstract class d {
        public Unsafe a;

        public d(Unsafe unsafe) {
            this.a = unsafe;
        }

        public final long a(Field field) {
            return this.a.objectFieldOffset(field);
        }

        public abstract void b(long j, byte b);

        public abstract void c(Object obj, long j, double d);

        public abstract void d(Object obj, long j, float f);

        public final void e(Object obj, long j, int i) {
            this.a.putInt(obj, j, i);
        }

        public final void f(Object obj, long j, long j2) {
            this.a.putLong(obj, j, j2);
        }

        public abstract void g(Object obj, long j, boolean z);

        public abstract void h(byte[] bArr, long j, long j2, long j3);

        public abstract void i(Object obj, long j, byte b);

        public final int j(Object obj, long j) {
            return this.a.getInt(obj, j);
        }

        public final long k(Object obj, long j) {
            return this.a.getLong(obj, j);
        }

        public abstract boolean l(Object obj, long j);

        public abstract float m(Object obj, long j);

        public abstract double n(Object obj, long j);

        public abstract byte o(Object obj, long j);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
    static {
        /*
            Method dump skipped, instruction units count: 661
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg4.<clinit>():void");
    }

    public static byte a(byte[] bArr, long j) {
        return d.o(bArr, g + j);
    }

    public static long b(Field field) {
        return d.a(field);
    }

    public static void c(long j, byte b2) {
        d.b(j, b2);
    }

    public static void d(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i2 = ((((int) j) ^ (-1)) & 3) << 3;
        g(obj, j2, ((255 & b2) << i2) | (s(obj, j2) & ((255 << i2) ^ (-1))));
    }

    public static void e(Object obj, long j, double d2) {
        d.c(obj, j, d2);
    }

    public static void f(Object obj, long j, float f2) {
        d.d(obj, j, f2);
    }

    public static void g(Object obj, long j, int i2) {
        d.e(obj, j, i2);
    }

    public static void h(Object obj, long j, long j2) {
        d.f(obj, j, j2);
    }

    public static void i(Object obj, long j, Object obj2) {
        d.a.putObject(obj, j, obj2);
    }

    public static void j(Object obj, long j, boolean z) {
        d.g(obj, j, z);
    }

    public static void k(byte[] bArr, long j, byte b2) {
        d.i(bArr, g + j, b2);
    }

    public static Field l(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void m(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i2 = (((int) j) & 3) << 3;
        g(obj, j2, ((255 & b2) << i2) | (s(obj, j2) & ((255 << i2) ^ (-1))));
    }

    public static Unsafe n() {
        try {
            return (Unsafe) AccessController.doPrivileged(new ug4());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Field o() {
        Field fieldL;
        if (d74.a() && (fieldL = l(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldL;
        }
        Field fieldL2 = l(Buffer.class, "address");
        if (fieldL2 == null || fieldL2.getType() != Long.TYPE) {
            return null;
        }
        return fieldL2;
    }

    public static int p(Class<?> cls) {
        if (f) {
            return d.a.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static int q(Class<?> cls) {
        if (f) {
            return d.a.arrayIndexScale(cls);
        }
        return -1;
    }

    public static boolean r(Class<?> cls) {
        if (!d74.a()) {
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

    public static int s(Object obj, long j) {
        return d.j(obj, j);
    }

    public static long t(Object obj, long j) {
        return d.k(obj, j);
    }

    public static boolean u(Object obj, long j) {
        return d.l(obj, j);
    }

    public static float v(Object obj, long j) {
        return d.m(obj, j);
    }

    public static double w(Object obj, long j) {
        return d.n(obj, j);
    }

    public static Object x(Object obj, long j) {
        return d.a.getObject(obj, j);
    }

    public static boolean y(Object obj, long j) {
        return ((byte) (s(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3)))) != 0;
    }

    public static boolean z(Object obj, long j) {
        return ((byte) (s(obj, (-4) & j) >>> ((int) ((j & 3) << 3)))) != 0;
    }
}
