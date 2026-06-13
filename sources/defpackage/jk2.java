package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.ads_identifier.zzh;
import defpackage.ay2;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class jk2 implements ta2, zzh {
    public static final ga3 a(v52 v52Var) {
        return new qq2(v52Var, null);
    }

    public static tz0 b(tz0 tz0Var, int i) {
        gs gsVar = gs.SUSPEND;
        if (!(i >= 0 || i == -2 || i == -1)) {
            throw new IllegalArgumentException(ad0.d("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ", i).toString());
        }
        if (i == -1) {
            gsVar = gs.DROP_OLDEST;
            i = 0;
        }
        return tz0Var instanceof b51 ? ((b51) tz0Var).b(yp0.a, i, gsVar) : new yz(tz0Var, i, gsVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.tz0 r4, defpackage.vz0 r5, defpackage.x90 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof defpackage.f01
            if (r0 == 0) goto L13
            r0 = r6
            f01 r0 = (defpackage.f01) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            f01 r0 = new f01
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            zs2 r4 = r0.a
            r(r6)     // Catch: java.lang.Throwable -> L29
            goto L4c
        L29:
            r5 = move-exception
            r1 = r5
            goto L51
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            r(r6)
            zs2 r6 = new zs2
            r6.<init>()
            g01 r2 = new g01     // Catch: java.lang.Throwable -> L4e
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L4e
            r0.a = r6     // Catch: java.lang.Throwable -> L4e
            r0.c = r3     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: java.lang.Throwable -> L4e
            if (r4 != r1) goto L4c
            goto L8a
        L4c:
            r1 = 0
            goto L8a
        L4e:
            r4 = move-exception
            r1 = r4
            r4 = r6
        L51:
            T r4 = r4.a
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5 = 0
            if (r4 == 0) goto L60
            boolean r6 = defpackage.kb.a(r4, r1)
            if (r6 == 0) goto L60
            r6 = 1
            goto L61
        L60:
            r6 = 0
        L61:
            if (r6 != 0) goto L97
            qa0 r6 = r0.getContext()
            um1$b r0 = um1.b.a
            qa0$a r6 = r6.get(r0)
            um1 r6 = (defpackage.um1) r6
            if (r6 == 0) goto L85
            boolean r0 = r6.isCancelled()
            if (r0 != 0) goto L78
            goto L85
        L78:
            java.util.concurrent.CancellationException r6 = r6.x()
            if (r6 == 0) goto L85
            boolean r6 = defpackage.kb.a(r6, r1)
            if (r6 == 0) goto L85
            goto L86
        L85:
            r3 = 0
        L86:
            if (r3 != 0) goto L97
            if (r4 != 0) goto L8b
        L8a:
            return r1
        L8b:
            boolean r5 = r1 instanceof java.util.concurrent.CancellationException
            if (r5 == 0) goto L93
            defpackage.nu.a(r4, r1)
            throw r4
        L93:
            defpackage.nu.a(r1, r4)
            throw r1
        L97:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk2.c(tz0, vz0, x90):java.lang.Object");
    }

    public static void d(boolean z, @NonNull String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    @NonNull
    public static Object f(@Nullable Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("Argument must not be null");
    }

    public static final Object g(tz0 tz0Var, m41 m41Var, x90 x90Var) {
        int i = m01.a;
        Object objCollect = b(new zz(new l01(m41Var, null), tz0Var), 0).collect(v92.a, x90Var);
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        if (objCollect != ya0Var) {
            objCollect = jq3.a;
        }
        return objCollect == ya0Var ? objCollect : jq3.a;
    }

    public static final int h(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final tz0 i(tz0 tz0Var) {
        return b(tz0Var, -1);
    }

    public static final tz0 j(cs2 cs2Var) {
        return new qz(cs2Var, true);
    }

    public static final Object k(Throwable th) {
        kb.f(th, "exception");
        return new ay2.a(th);
    }

    public static final Object l(vz0 vz0Var, tz0 tz0Var, x90 x90Var) throws Throwable {
        if (vz0Var instanceof al3) {
            throw ((al3) vz0Var).a;
        }
        Object objCollect = tz0Var.collect(vz0Var, x90Var);
        return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (r5.collect(r2, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, di3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m(defpackage.tz0 r5, defpackage.m41 r6, defpackage.x90 r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof defpackage.o01
            if (r0 == 0) goto L13
            r0 = r7
            o01 r0 = (defpackage.o01) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            o01 r0 = new o01
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.d
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            n01 r5 = r0.c
            zs2 r6 = r0.b
            m41 r0 = r0.a
            r(r7)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2d
            goto L64
        L2d:
            r7 = move-exception
            r4 = r7
            r7 = r6
            r6 = r0
            r0 = r4
            goto L5e
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            r(r7)
            zs2 r7 = new zs2
            r7.<init>()
            di3 r2 = defpackage.oa0.g
            r7.a = r2
            n01 r2 = new n01
            r2.<init>(r6, r7)
            r0.a = r6     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.b = r7     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.c = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.e = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            if (r5 != r1) goto L62
            goto L6a
        L5b:
            r5 = move-exception
            r0 = r5
            r5 = r2
        L5e:
            vz0<?> r1 = r0.a
            if (r1 != r5) goto L82
        L62:
            r0 = r6
            r6 = r7
        L64:
            T r1 = r6.a
            di3 r5 = defpackage.oa0.g
            if (r1 == r5) goto L6b
        L6a:
            return r1
        L6b:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Expected at least one element matching the predicate "
            r6.append(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L82:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk2.m(tz0, m41, x90):java.lang.Object");
    }

    public static String n(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    public static Object o(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static int p(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    public static int q(Object obj) {
        return p(obj == null ? 0 : obj.hashCode());
    }

    public static final void r(Object obj) throws Throwable {
        if (obj instanceof ay2.a) {
            throw ((ay2.a) obj).a;
        }
    }

    public static int s(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i);
    }

    @Override // defpackage.ta2
    public Object e() {
        return new LinkedHashMap();
    }
}
