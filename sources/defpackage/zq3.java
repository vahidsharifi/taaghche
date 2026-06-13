package defpackage;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class zq3 {
    public static final Logger a = Logger.getLogger(zq3.class.getName());
    public static final Unsafe b;
    public static final Class<?> c;
    public static final e d;
    public static final boolean e;
    public static final boolean f;
    public static final long g;
    public static final long h;
    public static final boolean i;

    public static class a implements PrivilegedExceptionAction<Unsafe> {
        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unsafe run() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    public static final class b extends e {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // zq3.e
        public final void c(long j, byte[] bArr, long j2) {
            throw new UnsupportedOperationException();
        }

        @Override // zq3.e
        public final boolean d(Object obj, long j) {
            return zq3.i ? zq3.k(obj, j) != 0 : zq3.a(obj, j);
        }

        @Override // zq3.e
        public final byte e(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // zq3.e
        public final byte f(Object obj, long j) {
            return zq3.i ? zq3.k(obj, j) : (byte) ((zq3.n(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
        }

        @Override // zq3.e
        public final double g(Object obj, long j) {
            return Double.longBitsToDouble(j(obj, j));
        }

        @Override // zq3.e
        public final float h(Object obj, long j) {
            return Float.intBitsToFloat(i(obj, j));
        }

        @Override // zq3.e
        public final void m(Object obj, long j, boolean z) {
            if (zq3.i) {
                zq3.t(obj, j, z ? (byte) 1 : (byte) 0);
            } else {
                zq3.u(obj, j, z ? (byte) 1 : (byte) 0);
            }
        }

        @Override // zq3.e
        public final void n(Object obj, long j, byte b) {
            if (zq3.i) {
                zq3.t(obj, j, b);
            } else {
                zq3.u(obj, j, b);
            }
        }

        @Override // zq3.e
        public final void o(Object obj, long j, double d) {
            r(obj, j, Double.doubleToLongBits(d));
        }

        @Override // zq3.e
        public final void p(Object obj, long j, float f) {
            q(obj, j, Float.floatToIntBits(f));
        }
    }

    public static final class c extends e {
        public c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // zq3.e
        public final void c(long j, byte[] bArr, long j2) {
            throw new UnsupportedOperationException();
        }

        @Override // zq3.e
        public final boolean d(Object obj, long j) {
            return zq3.i ? zq3.k(obj, j) != 0 : zq3.a(obj, j);
        }

        @Override // zq3.e
        public final byte e(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // zq3.e
        public final byte f(Object obj, long j) {
            return zq3.i ? zq3.k(obj, j) : (byte) ((zq3.n(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
        }

        @Override // zq3.e
        public final double g(Object obj, long j) {
            return Double.longBitsToDouble(j(obj, j));
        }

        @Override // zq3.e
        public final float h(Object obj, long j) {
            return Float.intBitsToFloat(i(obj, j));
        }

        @Override // zq3.e
        public final void m(Object obj, long j, boolean z) {
            if (zq3.i) {
                zq3.t(obj, j, z ? (byte) 1 : (byte) 0);
            } else {
                zq3.u(obj, j, z ? (byte) 1 : (byte) 0);
            }
        }

        @Override // zq3.e
        public final void n(Object obj, long j, byte b) {
            if (zq3.i) {
                zq3.t(obj, j, b);
            } else {
                zq3.u(obj, j, b);
            }
        }

        @Override // zq3.e
        public final void o(Object obj, long j, double d) {
            r(obj, j, Double.doubleToLongBits(d));
        }

        @Override // zq3.e
        public final void p(Object obj, long j, float f) {
            q(obj, j, Float.floatToIntBits(f));
        }
    }

    public static final class d extends e {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // zq3.e
        public final void c(long j, byte[] bArr, long j2) {
            this.a.copyMemory((Object) null, j, bArr, zq3.g + 0, j2);
        }

        @Override // zq3.e
        public final boolean d(Object obj, long j) {
            return this.a.getBoolean(obj, j);
        }

        @Override // zq3.e
        public final byte e(long j) {
            return this.a.getByte(j);
        }

        @Override // zq3.e
        public final byte f(Object obj, long j) {
            return this.a.getByte(obj, j);
        }

        @Override // zq3.e
        public final double g(Object obj, long j) {
            return this.a.getDouble(obj, j);
        }

        @Override // zq3.e
        public final float h(Object obj, long j) {
            return this.a.getFloat(obj, j);
        }

        @Override // zq3.e
        public final void m(Object obj, long j, boolean z) {
            this.a.putBoolean(obj, j, z);
        }

        @Override // zq3.e
        public final void n(Object obj, long j, byte b) {
            this.a.putByte(obj, j, b);
        }

        @Override // zq3.e
        public final void o(Object obj, long j, double d) {
            this.a.putDouble(obj, j, d);
        }

        @Override // zq3.e
        public final void p(Object obj, long j, float f) {
            this.a.putFloat(obj, j, f);
        }
    }

    public static abstract class e {
        public Unsafe a;

        public e(Unsafe unsafe) {
            this.a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.a.arrayIndexScale(cls);
        }

        public abstract void c(long j, byte[] bArr, long j2);

        public abstract boolean d(Object obj, long j);

        public abstract byte e(long j);

        public abstract byte f(Object obj, long j);

        public abstract double g(Object obj, long j);

        public abstract float h(Object obj, long j);

        public final int i(Object obj, long j) {
            return this.a.getInt(obj, j);
        }

        public final long j(Object obj, long j) {
            return this.a.getLong(obj, j);
        }

        public final Object k(Object obj, long j) {
            return this.a.getObject(obj, j);
        }

        public final long l(Field field) {
            return this.a.objectFieldOffset(field);
        }

        public abstract void m(Object obj, long j, boolean z);

        public abstract void n(Object obj, long j, byte b);

        public abstract void o(Object obj, long j, double d);

        public abstract void p(Object obj, long j, float f);

        public final void q(Object obj, long j, int i) {
            this.a.putInt(obj, j, i);
        }

        public final void r(Object obj, long j, long j2) {
            this.a.putLong(obj, j, j2);
        }

        public final void s(Object obj, long j, Object obj2) {
            this.a.putObject(obj, j, obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zq3.<clinit>():void");
    }

    public static boolean a(Object obj, long j) {
        return ((byte) ((n(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public static long b(ByteBuffer byteBuffer) {
        return d.j(byteBuffer, h);
    }

    public static <T> T c(Class<T> cls) {
        try {
            return (T) b.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static int d(Class<?> cls) {
        if (f) {
            return d.a(cls);
        }
        return -1;
    }

    public static int e(Class<?> cls) {
        if (f) {
            return d.b(cls);
        }
        return -1;
    }

    public static Field f() {
        Field declaredField;
        Field declaredField2;
        if (m5.a()) {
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

    public static boolean g(Class<?> cls) {
        if (!m5.a()) {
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

    public static boolean h(Object obj, long j) {
        return d.d(obj, j);
    }

    public static byte i(long j) {
        return d.e(j);
    }

    public static byte j(byte[] bArr, long j) {
        return d.f(bArr, g + j);
    }

    public static byte k(Object obj, long j) {
        return (byte) ((n(obj, (-4) & j) >>> ((int) (((j ^ (-1)) & 3) << 3))) & 255);
    }

    public static double l(Object obj, long j) {
        return d.g(obj, j);
    }

    public static float m(Object obj, long j) {
        return d.h(obj, j);
    }

    public static int n(Object obj, long j) {
        return d.i(obj, j);
    }

    public static long o(Object obj, long j) {
        return d.j(obj, j);
    }

    public static Object p(Object obj, long j) {
        return d.k(obj, j);
    }

    public static Unsafe q() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void r(Object obj, long j, boolean z) {
        d.m(obj, j, z);
    }

    public static void s(byte[] bArr, long j, byte b2) {
        d.n(bArr, g + j, b2);
    }

    public static void t(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i2 = ((((int) j) ^ (-1)) & 3) << 3;
        x(obj, j2, ((255 & b2) << i2) | (n(obj, j2) & ((255 << i2) ^ (-1))));
    }

    public static void u(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i2 = (((int) j) & 3) << 3;
        x(obj, j2, ((255 & b2) << i2) | (n(obj, j2) & ((255 << i2) ^ (-1))));
    }

    public static void v(Object obj, long j, double d2) {
        d.o(obj, j, d2);
    }

    public static void w(Object obj, long j, float f2) {
        d.p(obj, j, f2);
    }

    public static void x(Object obj, long j, int i2) {
        d.q(obj, j, i2);
    }

    public static void y(Object obj, long j, long j2) {
        d.r(obj, j, j2);
    }

    public static void z(Object obj, long j, Object obj2) {
        d.s(obj, j, obj2);
    }
}
