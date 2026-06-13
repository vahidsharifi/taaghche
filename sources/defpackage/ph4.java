package defpackage;

import com.google.android.gms.internal.auth.zzeb;
import com.google.android.gms.internal.auth.zzee;
import com.google.android.gms.internal.auth.zzeq;
import com.google.android.gms.internal.auth.zzet;
import com.google.android.gms.internal.auth.zzeu;
import com.google.android.gms.internal.auth.zzev;
import com.google.android.gms.internal.auth.zzew;
import com.google.android.gms.internal.auth.zzfk;
import com.google.android.gms.internal.auth.zzfq;
import com.google.android.gms.internal.auth.zzgq;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class ph4<T> implements ni4<T> {
    public static final int[] l = new int[0];
    public static final Unsafe m = wj4.g();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final zzfq e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final vg4 j;
    public final ij4<?, ?> k;

    public ph4(int[] iArr, Object[] objArr, int i, int i2, zzfq zzfqVar, boolean z, int[] iArr2, int i3, int i4, vg4 vg4Var, ij4 ij4Var, ch4 ch4Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = vg4Var;
        this.k = ij4Var;
        this.e = zzfqVar;
    }

    public static Field f(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(string).length());
            i0.d(sb, "Field ", str, " for ", name);
            throw new RuntimeException(h0.a(sb, " not found. Known fields are ", string));
        }
    }

    public static zzgq o(Object obj) {
        zzeq zzeqVar = (zzeq) obj;
        zzgq zzgqVar = zzeqVar.zzc;
        if (zzgqVar != zzgq.zza()) {
            return zzgqVar;
        }
        zzgq zzgqVarA = zzgq.a();
        zzeqVar.zzc = zzgqVarA;
        return zzgqVarA;
    }

    public static ph4 p(hh4 hh4Var, th4 th4Var, vg4 vg4Var, ij4 ij4Var, af4 af4Var, ch4 ch4Var) {
        if (hh4Var instanceof mi4) {
            return q((mi4) hh4Var, th4Var, vg4Var, ij4Var, af4Var, ch4Var);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x037b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> defpackage.ph4<T> q(defpackage.mi4 r32, defpackage.th4 r33, defpackage.vg4 r34, defpackage.ij4<?, ?> r35, defpackage.af4<?> r36, defpackage.ch4 r37) {
        /*
            Method dump skipped, instruction units count: 1002
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph4.q(mi4, th4, vg4, ij4, af4, ch4):ph4");
    }

    public static <T> int r(T t, long j) {
        return ((Integer) wj4.f(t, j)).intValue();
    }

    public static <T> long z(T t, long j) {
        return ((Long) wj4.f(t, j)).longValue();
    }

    public final zzet A(int i) {
        int i2 = i / 3;
        return (zzet) this.b[i2 + i2 + 1];
    }

    public final ni4 B(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        ni4 ni4Var = (ni4) objArr[i3];
        if (ni4Var != null) {
            return ni4Var;
        }
        ni4<T> ni4VarA = ai4.c.a((Class) objArr[i3 + 1]);
        this.b[i3] = ni4VarA;
        return ni4VarA;
    }

    public final Object C(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    @Override // defpackage.ni4
    public final void a(T t) {
        int i;
        int i2 = this.h;
        while (true) {
            i = this.i;
            if (i2 >= i) {
                break;
            }
            long jY = y(this.g[i2]) & 1048575;
            Object objF = wj4.f(t, jY);
            if (objF != null) {
                ((zzfk) objF).zzc();
                wj4.p(t, jY, objF);
            }
            i2++;
        }
        int length = this.g.length;
        while (i < length) {
            this.j.a(t, this.g[i]);
            i++;
        }
        this.k.e(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009b  */
    @Override // defpackage.ni4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(T r14) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph4.b(java.lang.Object):boolean");
    }

    @Override // defpackage.ni4
    public final void c(T t, byte[] bArr, int i, int i2, hd4 hd4Var) throws zzew {
        if (this.f) {
            u(t, bArr, i, i2, hd4Var);
        } else {
            n(t, bArr, i, i2, 0, hd4Var);
        }
    }

    @Override // defpackage.ni4
    public final void d(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            int iY = y(i);
            long j = 1048575 & iY;
            int i2 = this.a[i];
            switch ((iY >>> 20) & 255) {
                case 0:
                    if (l(t2, i)) {
                        wj4.l(t, j, wj4.a(t2, j));
                        i(t, i);
                    }
                    break;
                case 1:
                    if (l(t2, i)) {
                        wj4.m(t, j, wj4.b(t2, j));
                        i(t, i);
                    }
                    break;
                case 2:
                    if (l(t2, i)) {
                        wj4.o(t, j, wj4.d(t2, j));
                        i(t, i);
                    }
                    break;
                case 3:
                    if (l(t2, i)) {
                        wj4.o(t, j, wj4.d(t2, j));
                        i(t, i);
                    }
                    break;
                case 4:
                    if (l(t2, i)) {
                        wj4.n(t, j, wj4.c(t2, j));
                        i(t, i);
                    }
                    break;
                case 5:
                    if (l(t2, i)) {
                        wj4.o(t, j, wj4.d(t2, j));
                        i(t, i);
                    }
                    break;
                case 6:
                    if (l(t2, i)) {
                        wj4.n(t, j, wj4.c(t2, j));
                        i(t, i);
                    }
                    break;
                case 7:
                    if (l(t2, i)) {
                        wj4.k(t, j, wj4.t(t2, j));
                        i(t, i);
                    }
                    break;
                case 8:
                    if (l(t2, i)) {
                        wj4.p(t, j, wj4.f(t2, j));
                        i(t, i);
                    }
                    break;
                case 9:
                    g(t, t2, i);
                    break;
                case 10:
                    if (l(t2, i)) {
                        wj4.p(t, j, wj4.f(t2, j));
                        i(t, i);
                    }
                    break;
                case 11:
                    if (l(t2, i)) {
                        wj4.n(t, j, wj4.c(t2, j));
                        i(t, i);
                    }
                    break;
                case 12:
                    if (l(t2, i)) {
                        wj4.n(t, j, wj4.c(t2, j));
                        i(t, i);
                    }
                    break;
                case 13:
                    if (l(t2, i)) {
                        wj4.n(t, j, wj4.c(t2, j));
                        i(t, i);
                    }
                    break;
                case 14:
                    if (l(t2, i)) {
                        wj4.o(t, j, wj4.d(t2, j));
                        i(t, i);
                    }
                    break;
                case 15:
                    if (l(t2, i)) {
                        wj4.n(t, j, wj4.c(t2, j));
                        i(t, i);
                    }
                    break;
                case 16:
                    if (l(t2, i)) {
                        wj4.o(t, j, wj4.d(t2, j));
                        i(t, i);
                    }
                    break;
                case 17:
                    g(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.j.b(t, t2, j);
                    break;
                case 50:
                    Class<?> cls = qi4.a;
                    wj4.p(t, j, ch4.a(wj4.f(t, j), wj4.f(t2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (m(t2, i2, i)) {
                        wj4.p(t, j, wj4.f(t2, j));
                        j(t, i2, i);
                    }
                    break;
                case 60:
                    h(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m(t2, i2, i)) {
                        wj4.p(t, j, wj4.f(t2, j));
                        j(t, i2, i);
                    }
                    break;
                case 68:
                    h(t, t2, i);
                    break;
            }
        }
        ij4<?, ?> ij4Var = this.k;
        Class<?> cls2 = qi4.a;
        ij4Var.f(t, ij4Var.b(ij4Var.a(t), ij4Var.a(t2)));
    }

    @Override // defpackage.ni4
    public final boolean e(T t, T t2) {
        boolean zA;
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int iY = y(i);
            long j = iY & 1048575;
            switch ((iY >>> 20) & 255) {
                case 0:
                    if (!k(t, t2, i) || Double.doubleToLongBits(wj4.a(t, j)) != Double.doubleToLongBits(wj4.a(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!k(t, t2, i) || Float.floatToIntBits(wj4.b(t, j)) != Float.floatToIntBits(wj4.b(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!k(t, t2, i) || wj4.d(t, j) != wj4.d(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!k(t, t2, i) || wj4.d(t, j) != wj4.d(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!k(t, t2, i) || wj4.c(t, j) != wj4.c(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!k(t, t2, i) || wj4.d(t, j) != wj4.d(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!k(t, t2, i) || wj4.c(t, j) != wj4.c(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!k(t, t2, i) || wj4.t(t, j) != wj4.t(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!k(t, t2, i) || !qi4.a(wj4.f(t, j), wj4.f(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!k(t, t2, i) || !qi4.a(wj4.f(t, j), wj4.f(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!k(t, t2, i) || !qi4.a(wj4.f(t, j), wj4.f(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!k(t, t2, i) || wj4.c(t, j) != wj4.c(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!k(t, t2, i) || wj4.c(t, j) != wj4.c(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!k(t, t2, i) || wj4.c(t, j) != wj4.c(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!k(t, t2, i) || wj4.d(t, j) != wj4.d(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!k(t, t2, i) || wj4.c(t, j) != wj4.c(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!k(t, t2, i) || wj4.d(t, j) != wj4.d(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!k(t, t2, i) || !qi4.a(wj4.f(t, j), wj4.f(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zA = qi4.a(wj4.f(t, j), wj4.f(t2, j));
                    break;
                case 50:
                    zA = qi4.a(wj4.f(t, j), wj4.f(t2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jW = w(i) & 1048575;
                    if (wj4.c(t, jW) != wj4.c(t2, jW) || !qi4.a(wj4.f(t, j), wj4.f(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    break;
            }
            if (!zA) {
                return false;
            }
        }
        return this.k.a(t).equals(this.k.a(t2));
    }

    public final void g(T t, T t2, int i) {
        long jY = y(i) & 1048575;
        if (l(t2, i)) {
            Object objF = wj4.f(t, jY);
            Object objF2 = wj4.f(t2, jY);
            if (objF != null && objF2 != null) {
                wj4.p(t, jY, zzev.a(objF, objF2));
                i(t, i);
            } else if (objF2 != null) {
                wj4.p(t, jY, objF2);
                i(t, i);
            }
        }
    }

    public final void h(T t, T t2, int i) {
        int iY = y(i);
        int i2 = this.a[i];
        long j = iY & 1048575;
        if (m(t2, i2, i)) {
            Object objF = m(t, i2, i) ? wj4.f(t, j) : null;
            Object objF2 = wj4.f(t2, j);
            if (objF != null && objF2 != null) {
                wj4.p(t, j, zzev.a(objF, objF2));
                j(t, i2, i);
            } else if (objF2 != null) {
                wj4.p(t, j, objF2);
                j(t, i2, i);
            }
        }
    }

    public final void i(T t, int i) {
        int iW = w(i);
        long j = 1048575 & iW;
        if (j == 1048575) {
            return;
        }
        wj4.n(t, j, (1 << (iW >>> 20)) | wj4.c(t, j));
    }

    public final void j(T t, int i, int i2) {
        wj4.n(t, w(i2) & 1048575, i);
    }

    public final boolean k(T t, T t2, int i) {
        return l(t, i) == l(t2, i);
    }

    public final boolean l(T t, int i) {
        int iW = w(i);
        long j = iW & 1048575;
        if (j != 1048575) {
            return (wj4.c(t, j) & (1 << (iW >>> 20))) != 0;
        }
        int iY = y(i);
        long j2 = iY & 1048575;
        switch ((iY >>> 20) & 255) {
            case 0:
                return wj4.a(t, j2) != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            case 1:
                return wj4.b(t, j2) != 0.0f;
            case 2:
                return wj4.d(t, j2) != 0;
            case 3:
                return wj4.d(t, j2) != 0;
            case 4:
                return wj4.c(t, j2) != 0;
            case 5:
                return wj4.d(t, j2) != 0;
            case 6:
                return wj4.c(t, j2) != 0;
            case 7:
                return wj4.t(t, j2);
            case 8:
                Object objF = wj4.f(t, j2);
                if (objF instanceof String) {
                    return !((String) objF).isEmpty();
                }
                if (objF instanceof zzeb) {
                    return !zzeb.zzb.equals(objF);
                }
                throw new IllegalArgumentException();
            case 9:
                return wj4.f(t, j2) != null;
            case 10:
                return !zzeb.zzb.equals(wj4.f(t, j2));
            case 11:
                return wj4.c(t, j2) != 0;
            case 12:
                return wj4.c(t, j2) != 0;
            case 13:
                return wj4.c(t, j2) != 0;
            case 14:
                return wj4.d(t, j2) != 0;
            case 15:
                return wj4.c(t, j2) != 0;
            case 16:
                return wj4.d(t, j2) != 0;
            case 17:
                return wj4.f(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean m(T t, int i, int i2) {
        return wj4.c(t, (long) (w(i2) & 1048575)) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x0424, code lost:
    
        if (r0 != r15) goto L139;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int n(T r32, byte[] r33, int r34, int r35, int r36, defpackage.hd4 r37) {
        /*
            Method dump skipped, instruction units count: 1260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph4.n(java.lang.Object, byte[], int, int, int, hd4):int");
    }

    public final int s(Object obj, int i, long j) {
        Unsafe unsafe = m;
        Object objC = C(i);
        Object object = unsafe.getObject(obj, j);
        if (!((zzfk) object).zze()) {
            zzfk<K, V> zzfkVarZzb = zzfk.zza().zzb();
            ch4.a(zzfkVarZzb, object);
            unsafe.putObject(obj, j, zzfkVarZzb);
        }
        throw null;
    }

    public final int t(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, hd4 hd4Var) throws zzew {
        Unsafe unsafe = m;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(je0.r0(bArr, i))));
                unsafe.putInt(t, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(je0.Z(bArr, i))));
                unsafe.putInt(t, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iQ0 = je0.q0(bArr, i, hd4Var);
                unsafe.putObject(t, j, Long.valueOf(hd4Var.b));
                unsafe.putInt(t, j2, i4);
                return iQ0;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iN0 = je0.n0(bArr, i, hd4Var);
                unsafe.putObject(t, j, Integer.valueOf(hd4Var.a));
                unsafe.putInt(t, j2, i4);
                return iN0;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(je0.r0(bArr, i)));
                unsafe.putInt(t, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(je0.Z(bArr, i)));
                unsafe.putInt(t, j2, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iQ02 = je0.q0(bArr, i, hd4Var);
                unsafe.putObject(t, j, Boolean.valueOf(hd4Var.b != 0));
                unsafe.putInt(t, j2, i4);
                return iQ02;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iN02 = je0.n0(bArr, i, hd4Var);
                int i9 = hd4Var.a;
                if (i9 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !kk4.b(bArr, iN02, iN02 + i9)) {
                        throw zzew.a();
                    }
                    unsafe.putObject(t, j, new String(bArr, iN02, i9, zzev.a));
                    iN02 += i9;
                }
                unsafe.putInt(t, j2, i4);
                return iN02;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iE0 = je0.e0(B(i8), bArr, i, i2, hd4Var);
                Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, hd4Var.c);
                } else {
                    unsafe.putObject(t, j, zzev.a(object, hd4Var.c));
                }
                unsafe.putInt(t, j2, i4);
                return iE0;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iY = je0.Y(bArr, i, hd4Var);
                unsafe.putObject(t, j, hd4Var.c);
                unsafe.putInt(t, j2, i4);
                return iY;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iN03 = je0.n0(bArr, i, hd4Var);
                int i10 = hd4Var.a;
                zzet zzetVarA = A(i8);
                if (zzetVarA == null || zzetVarA.zza()) {
                    unsafe.putObject(t, j, Integer.valueOf(i10));
                    unsafe.putInt(t, j2, i4);
                } else {
                    o(t).b(i3, Long.valueOf(i10));
                }
                return iN03;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iN04 = je0.n0(bArr, i, hd4Var);
                unsafe.putObject(t, j, Integer.valueOf(zzee.zzb(hd4Var.a)));
                unsafe.putInt(t, j2, i4);
                return iN04;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iQ03 = je0.q0(bArr, i, hd4Var);
                unsafe.putObject(t, j, Long.valueOf(zzee.zzc(hd4Var.b)));
                unsafe.putInt(t, j2, i4);
                return iQ03;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                int iB0 = je0.b0(B(i8), bArr, i, i2, (i3 & (-8)) | 4, hd4Var);
                Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object2 == null) {
                    unsafe.putObject(t, j, hd4Var.c);
                } else {
                    unsafe.putObject(t, j, zzev.a(object2, hd4Var.c));
                }
                unsafe.putInt(t, j2, i4);
                return iB0;
            default:
                return i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0327, code lost:
    
        if (r0 != r1) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x032b, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x037b, code lost:
    
        if (r0 != r15) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x037d, code lost:
    
        r3 = r0;
        r2 = r17;
        r10 = r27;
        r8 = r28;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x0099. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int u(T r31, byte[] r32, int r33, int r34, defpackage.hd4 r35) throws com.google.android.gms.internal.auth.zzew {
        /*
            Method dump skipped, instruction units count: 1014
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph4.u(java.lang.Object, byte[], int, int, hd4):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int v(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, hd4 hd4Var) throws zzew {
        int i8;
        int i9;
        int i10;
        int i11;
        int iP0;
        int iN0 = i;
        Unsafe unsafe = m;
        zzeu zzeuVarZzd = (zzeu) unsafe.getObject(t, j2);
        if (!zzeuVarZzd.zzc()) {
            int size = zzeuVarZzd.size();
            zzeuVarZzd = zzeuVarZzd.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(t, j2, zzeuVarZzd);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    ve4 ve4Var = (ve4) zzeuVarZzd;
                    int iN02 = je0.n0(bArr, iN0, hd4Var);
                    int i12 = hd4Var.a + iN02;
                    while (iN02 < i12) {
                        ve4Var.b(Double.longBitsToDouble(je0.r0(bArr, iN02)));
                        iN02 += 8;
                    }
                    if (iN02 == i12) {
                        return iN02;
                    }
                    throw zzew.d();
                }
                if (i5 == 1) {
                    ve4 ve4Var2 = (ve4) zzeuVarZzd;
                    ve4Var2.b(Double.longBitsToDouble(je0.r0(bArr, i)));
                    while (true) {
                        i8 = iN0 + 8;
                        if (i8 < i2) {
                            int iN03 = je0.n0(bArr, i8, hd4Var);
                            if (i3 == hd4Var.a) {
                                ve4Var2.b(Double.longBitsToDouble(je0.r0(bArr, iN03)));
                                iN0 = iN03;
                            }
                        }
                    }
                    return i8;
                }
                break;
            case 19:
            case 36:
                if (i5 == 2) {
                    of4 of4Var = (of4) zzeuVarZzd;
                    int iN04 = je0.n0(bArr, iN0, hd4Var);
                    int i13 = hd4Var.a + iN04;
                    while (iN04 < i13) {
                        of4Var.b(Float.intBitsToFloat(je0.Z(bArr, iN04)));
                        iN04 += 4;
                    }
                    if (iN04 == i13) {
                        return iN04;
                    }
                    throw zzew.d();
                }
                if (i5 == 5) {
                    of4 of4Var2 = (of4) zzeuVarZzd;
                    of4Var2.b(Float.intBitsToFloat(je0.Z(bArr, i)));
                    while (true) {
                        i9 = iN0 + 4;
                        if (i9 < i2) {
                            int iN05 = je0.n0(bArr, i9, hd4Var);
                            if (i3 == hd4Var.a) {
                                of4Var2.b(Float.intBitsToFloat(je0.Z(bArr, iN05)));
                                iN0 = iN05;
                            }
                        }
                    }
                    return i9;
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    wg4 wg4Var = (wg4) zzeuVarZzd;
                    int iN06 = je0.n0(bArr, iN0, hd4Var);
                    int i14 = hd4Var.a + iN06;
                    while (iN06 < i14) {
                        iN06 = je0.q0(bArr, iN06, hd4Var);
                        wg4Var.b(hd4Var.b);
                    }
                    if (iN06 == i14) {
                        return iN06;
                    }
                    throw zzew.d();
                }
                if (i5 == 0) {
                    wg4 wg4Var2 = (wg4) zzeuVarZzd;
                    int iQ0 = je0.q0(bArr, iN0, hd4Var);
                    wg4Var2.b(hd4Var.b);
                    while (iQ0 < i2) {
                        int iN07 = je0.n0(bArr, iQ0, hd4Var);
                        if (i3 != hd4Var.a) {
                            return iQ0;
                        }
                        iQ0 = je0.q0(bArr, iN07, hd4Var);
                        wg4Var2.b(hd4Var.b);
                    }
                    return iQ0;
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return je0.j0(bArr, iN0, zzeuVarZzd, hd4Var);
                }
                if (i5 == 0) {
                    return je0.p0(i3, bArr, i, i2, zzeuVarZzd, hd4Var);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    wg4 wg4Var3 = (wg4) zzeuVarZzd;
                    int iN08 = je0.n0(bArr, iN0, hd4Var);
                    int i15 = hd4Var.a + iN08;
                    while (iN08 < i15) {
                        wg4Var3.b(je0.r0(bArr, iN08));
                        iN08 += 8;
                    }
                    if (iN08 == i15) {
                        return iN08;
                    }
                    throw zzew.d();
                }
                if (i5 == 1) {
                    wg4 wg4Var4 = (wg4) zzeuVarZzd;
                    wg4Var4.b(je0.r0(bArr, i));
                    while (true) {
                        i10 = iN0 + 8;
                        if (i10 < i2) {
                            int iN09 = je0.n0(bArr, i10, hd4Var);
                            if (i3 == hd4Var.a) {
                                wg4Var4.b(je0.r0(bArr, iN09));
                                iN0 = iN09;
                            }
                        }
                    }
                    return i10;
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zf4 zf4Var = (zf4) zzeuVarZzd;
                    int iN010 = je0.n0(bArr, iN0, hd4Var);
                    int i16 = hd4Var.a + iN010;
                    while (iN010 < i16) {
                        zf4Var.b(je0.Z(bArr, iN010));
                        iN010 += 4;
                    }
                    if (iN010 == i16) {
                        return iN010;
                    }
                    throw zzew.d();
                }
                if (i5 == 5) {
                    zf4 zf4Var2 = (zf4) zzeuVarZzd;
                    zf4Var2.b(je0.Z(bArr, i));
                    while (true) {
                        i11 = iN0 + 4;
                        if (i11 < i2) {
                            int iN011 = je0.n0(bArr, i11, hd4Var);
                            if (i3 == hd4Var.a) {
                                zf4Var2.b(je0.Z(bArr, iN011));
                                iN0 = iN011;
                            }
                        }
                    }
                    return i11;
                }
                break;
            case 25:
            case 42:
                if (i5 == 2) {
                    jd4 jd4Var = (jd4) zzeuVarZzd;
                    int iN012 = je0.n0(bArr, iN0, hd4Var);
                    int i17 = hd4Var.a + iN012;
                    while (iN012 < i17) {
                        iN012 = je0.q0(bArr, iN012, hd4Var);
                        jd4Var.b(hd4Var.b != 0);
                    }
                    if (iN012 == i17) {
                        return iN012;
                    }
                    throw zzew.d();
                }
                if (i5 == 0) {
                    jd4 jd4Var2 = (jd4) zzeuVarZzd;
                    int iQ02 = je0.q0(bArr, iN0, hd4Var);
                    jd4Var2.b(hd4Var.b != 0);
                    while (iQ02 < i2) {
                        int iN013 = je0.n0(bArr, iQ02, hd4Var);
                        if (i3 != hd4Var.a) {
                            return iQ02;
                        }
                        iQ02 = je0.q0(bArr, iN013, hd4Var);
                        jd4Var2.b(hd4Var.b != 0);
                    }
                    return iQ02;
                }
                break;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) != 0) {
                        iN0 = je0.n0(bArr, iN0, hd4Var);
                        int i18 = hd4Var.a;
                        if (i18 < 0) {
                            throw zzew.b();
                        }
                        if (i18 == 0) {
                            zzeuVarZzd.add("");
                        } else {
                            int i19 = iN0 + i18;
                            if (!kk4.b(bArr, iN0, i19)) {
                                throw zzew.a();
                            }
                            zzeuVarZzd.add(new String(bArr, iN0, i18, zzev.a));
                            iN0 = i19;
                        }
                        while (iN0 < i2) {
                            int iN014 = je0.n0(bArr, iN0, hd4Var);
                            if (i3 != hd4Var.a) {
                                break;
                            } else {
                                iN0 = je0.n0(bArr, iN014, hd4Var);
                                int i20 = hd4Var.a;
                                if (i20 < 0) {
                                    throw zzew.b();
                                }
                                if (i20 == 0) {
                                    zzeuVarZzd.add("");
                                } else {
                                    int i21 = iN0 + i20;
                                    if (!kk4.b(bArr, iN0, i21)) {
                                        throw zzew.a();
                                    }
                                    zzeuVarZzd.add(new String(bArr, iN0, i20, zzev.a));
                                    iN0 = i21;
                                }
                            }
                        }
                    } else {
                        iN0 = je0.n0(bArr, iN0, hd4Var);
                        int i22 = hd4Var.a;
                        if (i22 < 0) {
                            throw zzew.b();
                        }
                        if (i22 == 0) {
                            zzeuVarZzd.add("");
                        } else {
                            zzeuVarZzd.add(new String(bArr, iN0, i22, zzev.a));
                            iN0 += i22;
                        }
                        while (iN0 < i2) {
                            int iN015 = je0.n0(bArr, iN0, hd4Var);
                            if (i3 != hd4Var.a) {
                                break;
                            } else {
                                iN0 = je0.n0(bArr, iN015, hd4Var);
                                int i23 = hd4Var.a;
                                if (i23 < 0) {
                                    throw zzew.b();
                                }
                                if (i23 == 0) {
                                    zzeuVarZzd.add("");
                                } else {
                                    zzeuVarZzd.add(new String(bArr, iN0, i23, zzev.a));
                                    iN0 += i23;
                                }
                            }
                        }
                    }
                }
                break;
            case 27:
                if (i5 == 2) {
                    return je0.h0(B(i6), i3, bArr, i, i2, zzeuVarZzd, hd4Var);
                }
                break;
            case 28:
                if (i5 == 2) {
                    int iN016 = je0.n0(bArr, iN0, hd4Var);
                    int i24 = hd4Var.a;
                    if (i24 < 0) {
                        throw zzew.b();
                    }
                    if (i24 > bArr.length - iN016) {
                        throw zzew.d();
                    }
                    if (i24 == 0) {
                        zzeuVarZzd.add(zzeb.zzb);
                    } else {
                        zzeuVarZzd.add(zzeb.zzk(bArr, iN016, i24));
                        iN016 += i24;
                    }
                    while (iN016 < i2) {
                        int iN017 = je0.n0(bArr, iN016, hd4Var);
                        if (i3 != hd4Var.a) {
                            return iN016;
                        }
                        iN016 = je0.n0(bArr, iN017, hd4Var);
                        int i25 = hd4Var.a;
                        if (i25 < 0) {
                            throw zzew.b();
                        }
                        if (i25 > bArr.length - iN016) {
                            throw zzew.d();
                        }
                        if (i25 == 0) {
                            zzeuVarZzd.add(zzeb.zzb);
                        } else {
                            zzeuVarZzd.add(zzeb.zzk(bArr, iN016, i25));
                            iN016 += i25;
                        }
                    }
                    return iN016;
                }
                break;
            case 30:
            case 44:
                if (i5 == 2) {
                    iP0 = je0.j0(bArr, iN0, zzeuVarZzd, hd4Var);
                } else if (i5 == 0) {
                    iP0 = je0.p0(i3, bArr, i, i2, zzeuVarZzd, hd4Var);
                }
                zzeq zzeqVar = (zzeq) t;
                Object objC = zzeqVar.zzc;
                if (objC == zzgq.zza()) {
                    objC = null;
                }
                zzet zzetVarA = A(i6);
                ij4<?, ?> ij4Var = this.k;
                Class<?> cls = qi4.a;
                if (zzetVarA != null) {
                    if (zzeuVarZzd instanceof RandomAccess) {
                        int size2 = zzeuVarZzd.size();
                        int i26 = 0;
                        for (int i27 = 0; i27 < size2; i27++) {
                            int iIntValue = ((Integer) zzeuVarZzd.get(i27)).intValue();
                            if (zzetVarA.zza()) {
                                if (i27 != i26) {
                                    zzeuVarZzd.set(i26, Integer.valueOf(iIntValue));
                                }
                                i26++;
                            } else {
                                if (objC == null) {
                                    objC = ij4Var.c();
                                }
                                ij4Var.d(objC, i4, iIntValue);
                            }
                        }
                        if (i26 != size2) {
                            zzeuVarZzd.subList(i26, size2).clear();
                        }
                    } else {
                        Iterator<E> it = zzeuVarZzd.iterator();
                        while (it.hasNext()) {
                            int iIntValue2 = ((Integer) it.next()).intValue();
                            if (!zzetVarA.zza()) {
                                if (objC == null) {
                                    objC = ij4Var.c();
                                }
                                ij4Var.d(objC, i4, iIntValue2);
                                it.remove();
                            }
                        }
                    }
                }
                if (objC == null) {
                    return iP0;
                }
                zzeqVar.zzc = (zzgq) objC;
                return iP0;
            case 33:
            case 47:
                if (i5 == 2) {
                    zf4 zf4Var3 = (zf4) zzeuVarZzd;
                    int iN018 = je0.n0(bArr, iN0, hd4Var);
                    int i28 = hd4Var.a + iN018;
                    while (iN018 < i28) {
                        iN018 = je0.n0(bArr, iN018, hd4Var);
                        zf4Var3.b(zzee.zzb(hd4Var.a));
                    }
                    if (iN018 == i28) {
                        return iN018;
                    }
                    throw zzew.d();
                }
                if (i5 == 0) {
                    zf4 zf4Var4 = (zf4) zzeuVarZzd;
                    int iN019 = je0.n0(bArr, iN0, hd4Var);
                    zf4Var4.b(zzee.zzb(hd4Var.a));
                    while (iN019 < i2) {
                        int iN020 = je0.n0(bArr, iN019, hd4Var);
                        if (i3 != hd4Var.a) {
                            return iN019;
                        }
                        iN019 = je0.n0(bArr, iN020, hd4Var);
                        zf4Var4.b(zzee.zzb(hd4Var.a));
                    }
                    return iN019;
                }
                break;
            case 34:
            case 48:
                if (i5 == 2) {
                    wg4 wg4Var5 = (wg4) zzeuVarZzd;
                    int iN021 = je0.n0(bArr, iN0, hd4Var);
                    int i29 = hd4Var.a + iN021;
                    while (iN021 < i29) {
                        iN021 = je0.q0(bArr, iN021, hd4Var);
                        wg4Var5.b(zzee.zzc(hd4Var.b));
                    }
                    if (iN021 == i29) {
                        return iN021;
                    }
                    throw zzew.d();
                }
                if (i5 == 0) {
                    wg4 wg4Var6 = (wg4) zzeuVarZzd;
                    int iQ03 = je0.q0(bArr, iN0, hd4Var);
                    wg4Var6.b(zzee.zzc(hd4Var.b));
                    while (iQ03 < i2) {
                        int iN022 = je0.n0(bArr, iQ03, hd4Var);
                        if (i3 != hd4Var.a) {
                            return iQ03;
                        }
                        iQ03 = je0.q0(bArr, iN022, hd4Var);
                        wg4Var6.b(zzee.zzc(hd4Var.b));
                    }
                    return iQ03;
                }
                break;
            default:
                if (i5 == 3) {
                    ni4 ni4VarB = B(i6);
                    int i30 = (i3 & (-8)) | 4;
                    int iB0 = je0.b0(ni4VarB, bArr, i, i2, i30, hd4Var);
                    zzeuVarZzd.add(hd4Var.c);
                    while (iB0 < i2) {
                        int iN023 = je0.n0(bArr, iB0, hd4Var);
                        if (i3 != hd4Var.a) {
                            return iB0;
                        }
                        iB0 = je0.b0(ni4VarB, bArr, iN023, i2, i30, hd4Var);
                        zzeuVarZzd.add(hd4Var.c);
                    }
                    return iB0;
                }
                break;
        }
        return iN0;
    }

    public final int w(int i) {
        return this.a[i + 2];
    }

    public final int x(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final int y(int i) {
        return this.a[i + 1];
    }

    @Override // defpackage.ni4
    public final int zza(T t) {
        int i;
        int iZzc;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iY = y(i3);
            int i4 = this.a[i3];
            long j = 1048575 & iY;
            int iHashCode = 37;
            switch ((iY >>> 20) & 255) {
                case 0:
                    i = i2 * 53;
                    iZzc = zzev.zzc(Double.doubleToLongBits(wj4.a(t, j)));
                    i2 = iZzc + i;
                    break;
                case 1:
                    i = i2 * 53;
                    iZzc = Float.floatToIntBits(wj4.b(t, j));
                    i2 = iZzc + i;
                    break;
                case 2:
                    i = i2 * 53;
                    iZzc = zzev.zzc(wj4.d(t, j));
                    i2 = iZzc + i;
                    break;
                case 3:
                    i = i2 * 53;
                    iZzc = zzev.zzc(wj4.d(t, j));
                    i2 = iZzc + i;
                    break;
                case 4:
                    i = i2 * 53;
                    iZzc = wj4.c(t, j);
                    i2 = iZzc + i;
                    break;
                case 5:
                    i = i2 * 53;
                    iZzc = zzev.zzc(wj4.d(t, j));
                    i2 = iZzc + i;
                    break;
                case 6:
                    i = i2 * 53;
                    iZzc = wj4.c(t, j);
                    i2 = iZzc + i;
                    break;
                case 7:
                    i = i2 * 53;
                    iZzc = zzev.zza(wj4.t(t, j));
                    i2 = iZzc + i;
                    break;
                case 8:
                    i = i2 * 53;
                    iZzc = ((String) wj4.f(t, j)).hashCode();
                    i2 = iZzc + i;
                    break;
                case 9:
                    Object objF = wj4.f(t, j);
                    if (objF != null) {
                        iHashCode = objF.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZzc = wj4.f(t, j).hashCode();
                    i2 = iZzc + i;
                    break;
                case 11:
                    i = i2 * 53;
                    iZzc = wj4.c(t, j);
                    i2 = iZzc + i;
                    break;
                case 12:
                    i = i2 * 53;
                    iZzc = wj4.c(t, j);
                    i2 = iZzc + i;
                    break;
                case 13:
                    i = i2 * 53;
                    iZzc = wj4.c(t, j);
                    i2 = iZzc + i;
                    break;
                case 14:
                    i = i2 * 53;
                    iZzc = zzev.zzc(wj4.d(t, j));
                    i2 = iZzc + i;
                    break;
                case 15:
                    i = i2 * 53;
                    iZzc = wj4.c(t, j);
                    i2 = iZzc + i;
                    break;
                case 16:
                    i = i2 * 53;
                    iZzc = zzev.zzc(wj4.d(t, j));
                    i2 = iZzc + i;
                    break;
                case 17:
                    Object objF2 = wj4.f(t, j);
                    if (objF2 != null) {
                        iHashCode = objF2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iZzc = wj4.f(t, j).hashCode();
                    i2 = iZzc + i;
                    break;
                case 50:
                    i = i2 * 53;
                    iZzc = wj4.f(t, j).hashCode();
                    i2 = iZzc + i;
                    break;
                case 51:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zzc(Double.doubleToLongBits(((Double) wj4.f(t, j)).doubleValue()));
                        i2 = iZzc + i;
                    }
                    break;
                case 52:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = Float.floatToIntBits(((Float) wj4.f(t, j)).floatValue());
                        i2 = iZzc + i;
                    }
                    break;
                case 53:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zzc(z(t, j));
                        i2 = iZzc + i;
                    }
                    break;
                case 54:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zzc(z(t, j));
                        i2 = iZzc + i;
                    }
                    break;
                case 55:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = r(t, j);
                        i2 = iZzc + i;
                    }
                    break;
                case 56:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zzc(z(t, j));
                        i2 = iZzc + i;
                    }
                    break;
                case 57:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = r(t, j);
                        i2 = iZzc + i;
                    }
                    break;
                case 58:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zza(((Boolean) wj4.f(t, j)).booleanValue());
                        i2 = iZzc + i;
                    }
                    break;
                case 59:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = ((String) wj4.f(t, j)).hashCode();
                        i2 = iZzc + i;
                    }
                    break;
                case 60:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = wj4.f(t, j).hashCode();
                        i2 = iZzc + i;
                    }
                    break;
                case 61:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = wj4.f(t, j).hashCode();
                        i2 = iZzc + i;
                    }
                    break;
                case 62:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = r(t, j);
                        i2 = iZzc + i;
                    }
                    break;
                case 63:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = r(t, j);
                        i2 = iZzc + i;
                    }
                    break;
                case 64:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = r(t, j);
                        i2 = iZzc + i;
                    }
                    break;
                case 65:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zzc(z(t, j));
                        i2 = iZzc + i;
                    }
                    break;
                case 66:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = r(t, j);
                        i2 = iZzc + i;
                    }
                    break;
                case 67:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = zzev.zzc(z(t, j));
                        i2 = iZzc + i;
                    }
                    break;
                case 68:
                    if (m(t, i4, i3)) {
                        i = i2 * 53;
                        iZzc = wj4.f(t, j).hashCode();
                        i2 = iZzc + i;
                    }
                    break;
            }
        }
        return this.k.a(t).hashCode() + (i2 * 53);
    }

    @Override // defpackage.ni4
    public final T zzd() {
        return (T) ((zzeq) this.e).d(4);
    }
}
