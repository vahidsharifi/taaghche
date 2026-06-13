package defpackage;

import com.google.android.gms.internal.measurement.zziy;
import com.google.android.gms.internal.measurement.zzjg;
import com.google.android.gms.internal.measurement.zzkm;
import com.google.android.gms.internal.measurement.zzko;
import com.google.android.gms.internal.measurement.zzlg;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class tp4 {
    public static final Class<?> a;
    public static final lq4<?, ?> b;
    public static final lq4<?, ?> c;
    public static final lq4<?, ?> d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = t(false);
        c = t(true);
        d = new mq4();
    }

    public static int A(int i, List<zzlg> list, sp4 sp4Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iA += zzjg.a(i, list.get(i2), sp4Var);
        }
        return iA;
    }

    public static int B(List<Integer> list) {
        int iZzv;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof eo4) {
            eo4 eo4Var = (eo4) list;
            iZzv = 0;
            while (i < size) {
                iZzv += zzjg.zzv(eo4Var.b(i));
                i++;
            }
        } else {
            iZzv = 0;
            while (i < size) {
                iZzv += zzjg.zzv(list.get(i).intValue());
                i++;
            }
        }
        return iZzv;
    }

    public static int C(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzjg.zzz(i) * list.size()) + D(list);
    }

    public static int D(List<Long> list) {
        int iZzB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ro4) {
            ro4 ro4Var = (ro4) list;
            iZzB = 0;
            while (i < size) {
                iZzB += zzjg.zzB(ro4Var.zza(i));
                i++;
            }
        } else {
            iZzB = 0;
            while (i < size) {
                iZzB += zzjg.zzB(list.get(i).longValue());
                i++;
            }
        }
        return iZzB;
    }

    public static int E(int i, Object obj, sp4 sp4Var) {
        if (!(obj instanceof zzkm)) {
            return zzjg.b((zzlg) obj, sp4Var) + zzjg.zzA(i << 3);
        }
        int iZzA = zzjg.zzA(i << 3);
        int iZza = ((zzkm) obj).zza();
        return zzjg.zzA(iZza) + iZza + iZzA;
    }

    public static int F(int i, List<?> list, sp4 sp4Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzz = zzjg.zzz(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iZzz += obj instanceof zzkm ? zzjg.zzw((zzkm) obj) : zzjg.b((zzlg) obj, sp4Var);
        }
        return iZzz;
    }

    public static int G(List<Integer> list) {
        int iZzA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof eo4) {
            eo4 eo4Var = (eo4) list;
            iZzA = 0;
            while (i < size) {
                int iB = eo4Var.b(i);
                iZzA += zzjg.zzA((iB >> 31) ^ (iB + iB));
                i++;
            }
        } else {
            iZzA = 0;
            while (i < size) {
                int iIntValue = list.get(i).intValue();
                iZzA += zzjg.zzA((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
        }
        return iZzA;
    }

    public static int H(List<Long> list) {
        int iZzB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ro4) {
            ro4 ro4Var = (ro4) list;
            iZzB = 0;
            while (i < size) {
                long jZza = ro4Var.zza(i);
                iZzB += zzjg.zzB((jZza >> 63) ^ (jZza + jZza));
                i++;
            }
        } else {
            iZzB = 0;
            while (i < size) {
                long jLongValue = list.get(i).longValue();
                iZzB += zzjg.zzB((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
        }
        return iZzB;
    }

    public static int I(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzz = zzjg.zzz(i) * size;
        if (list instanceof zzko) {
            zzko zzkoVar = (zzko) list;
            while (i2 < size) {
                Object objZzf = zzkoVar.zzf(i2);
                iZzz = (objZzf instanceof zziy ? zzjg.zzt((zziy) objZzf) : zzjg.zzy((String) objZzf)) + iZzz;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iZzz = (obj instanceof zziy ? zzjg.zzt((zziy) obj) : zzjg.zzy((String) obj)) + iZzz;
                i2++;
            }
        }
        return iZzz;
    }

    public static int J(List<Integer> list) {
        int iZzA;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof eo4) {
            eo4 eo4Var = (eo4) list;
            iZzA = 0;
            while (i < size) {
                iZzA += zzjg.zzA(eo4Var.b(i));
                i++;
            }
        } else {
            iZzA = 0;
            while (i < size) {
                iZzA += zzjg.zzA(list.get(i).intValue());
                i++;
            }
        }
        return iZzA;
    }

    public static int K(List<Long> list) {
        int iZzB;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ro4) {
            ro4 ro4Var = (ro4) list;
            iZzB = 0;
            while (i < size) {
                iZzB += zzjg.zzB(ro4Var.zza(i));
                i++;
            }
        } else {
            iZzB = 0;
            while (i < size) {
                iZzB += zzjg.zzB(list.get(i).longValue());
                i++;
            }
        }
        return iZzB;
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void b(int i, List<Boolean> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gn4Var.a.zzd(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).booleanValue();
            i3++;
        }
        gn4Var.a.zzq(i3);
        while (i2 < list.size()) {
            gn4Var.a.zzb(list.get(i2).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void c(int i, List<zziy> list, gn4 gn4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            gn4Var.a.zze(i, list.get(i2));
        }
    }

    public static void d(int i, List<Double> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gn4Var.a.zzh(i, Double.doubleToRawLongBits(list.get(i2).doubleValue()));
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).doubleValue();
            i3 += 8;
        }
        gn4Var.a.zzq(i3);
        while (i2 < list.size()) {
            gn4Var.a.zzi(Double.doubleToRawLongBits(list.get(i2).doubleValue()));
            i2++;
        }
    }

    public static void e(int i, List<Integer> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gn4Var.a.zzj(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int iZzv = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzv += zzjg.zzv(list.get(i3).intValue());
        }
        gn4Var.a.zzq(iZzv);
        while (i2 < list.size()) {
            gn4Var.a.zzk(list.get(i2).intValue());
            i2++;
        }
    }

    public static void f(int i, List<Integer> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gn4Var.a.zzf(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            i3 += 4;
        }
        gn4Var.a.zzq(i3);
        while (i2 < list.size()) {
            gn4Var.a.zzg(list.get(i2).intValue());
            i2++;
        }
    }

    public static void g(int i, List<Long> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gn4Var.a.zzh(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            i3 += 8;
        }
        gn4Var.a.zzq(i3);
        while (i2 < list.size()) {
            gn4Var.a.zzi(list.get(i2).longValue());
            i2++;
        }
    }

    public static void h(int i, List<Float> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gn4Var.a.zzf(i, Float.floatToRawIntBits(list.get(i2).floatValue()));
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).floatValue();
            i3 += 4;
        }
        gn4Var.a.zzq(i3);
        while (i2 < list.size()) {
            gn4Var.a.zzg(Float.floatToRawIntBits(list.get(i2).floatValue()));
            i2++;
        }
    }

    public static void i(int i, List<?> list, gn4 gn4Var, sp4 sp4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            gn4Var.l(i, list.get(i2), sp4Var);
        }
    }

    public static void j(int i, List<Integer> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gn4Var.a.zzj(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int iZzv = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzv += zzjg.zzv(list.get(i3).intValue());
        }
        gn4Var.a.zzq(iZzv);
        while (i2 < list.size()) {
            gn4Var.a.zzk(list.get(i2).intValue());
            i2++;
        }
    }

    public static void k(int i, List<Long> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gn4Var.a.zzr(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int iZzB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzB += zzjg.zzB(list.get(i3).longValue());
        }
        gn4Var.a.zzq(iZzB);
        while (i2 < list.size()) {
            gn4Var.a.zzs(list.get(i2).longValue());
            i2++;
        }
    }

    public static void l(int i, List<?> list, gn4 gn4Var, sp4 sp4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            gn4Var.o(i, list.get(i2), sp4Var);
        }
    }

    public static void m(int i, List<Integer> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gn4Var.a.zzf(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).intValue();
            i3 += 4;
        }
        gn4Var.a.zzq(i3);
        while (i2 < list.size()) {
            gn4Var.a.zzg(list.get(i2).intValue());
            i2++;
        }
    }

    public static void n(int i, List<Long> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gn4Var.a.zzh(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            list.get(i4).longValue();
            i3 += 8;
        }
        gn4Var.a.zzq(i3);
        while (i2 < list.size()) {
            gn4Var.a.zzi(list.get(i2).longValue());
            i2++;
        }
    }

    public static void o(int i, List<Integer> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                zzjg zzjgVar = gn4Var.a;
                int iIntValue = list.get(i2).intValue();
                zzjgVar.zzp(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int iZzA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = list.get(i3).intValue();
            iZzA += zzjg.zzA((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        gn4Var.a.zzq(iZzA);
        while (i2 < list.size()) {
            zzjg zzjgVar2 = gn4Var.a;
            int iIntValue3 = list.get(i2).intValue();
            zzjgVar2.zzq((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    public static void p(int i, List<Long> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                zzjg zzjgVar = gn4Var.a;
                long jLongValue = list.get(i2).longValue();
                zzjgVar.zzr(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int iZzB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = list.get(i3).longValue();
            iZzB += zzjg.zzB((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        gn4Var.a.zzq(iZzB);
        while (i2 < list.size()) {
            zzjg zzjgVar2 = gn4Var.a;
            long jLongValue3 = list.get(i2).longValue();
            zzjgVar2.zzs((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public static void q(int i, List<String> list, gn4 gn4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!(list instanceof zzko)) {
            while (i2 < list.size()) {
                gn4Var.a.zzm(i, list.get(i2));
                i2++;
            }
            return;
        }
        zzko zzkoVar = (zzko) list;
        while (i2 < list.size()) {
            Object objZzf = zzkoVar.zzf(i2);
            if (objZzf instanceof String) {
                gn4Var.a.zzm(i, (String) objZzf);
            } else {
                gn4Var.a.zze(i, (zziy) objZzf);
            }
            i2++;
        }
    }

    public static void r(int i, List<Integer> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gn4Var.a.zzp(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int iZzA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzA += zzjg.zzA(list.get(i3).intValue());
        }
        gn4Var.a.zzq(iZzA);
        while (i2 < list.size()) {
            gn4Var.a.zzq(list.get(i2).intValue());
            i2++;
        }
    }

    public static void s(int i, List<Long> list, gn4 gn4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        gn4Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                gn4Var.a.zzr(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        gn4Var.a.zzo(i, 2);
        int iZzB = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzB += zzjg.zzB(list.get(i3).longValue());
        }
        gn4Var.a.zzq(iZzB);
        while (i2 < list.size()) {
            gn4Var.a.zzs(list.get(i2).longValue());
            i2++;
        }
    }

    public static lq4<?, ?> t(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (lq4) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static int u(int i, List<zziy> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzz = zzjg.zzz(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZzz += zzjg.zzt(list.get(i2));
        }
        return iZzz;
    }

    public static int v(List<Integer> list) {
        int iZzv;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof eo4) {
            eo4 eo4Var = (eo4) list;
            iZzv = 0;
            while (i < size) {
                iZzv += zzjg.zzv(eo4Var.b(i));
                i++;
            }
        } else {
            iZzv = 0;
            while (i < size) {
                iZzv += zzjg.zzv(list.get(i).intValue());
                i++;
            }
        }
        return iZzv;
    }

    public static int w(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjg.zzA(i << 3) + 4) * size;
    }

    public static int x(List<?> list) {
        return list.size() * 4;
    }

    public static int y(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjg.zzA(i << 3) + 8) * size;
    }

    public static int z(List<?> list) {
        return list.size() * 8;
    }
}
