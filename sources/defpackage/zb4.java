package defpackage;

import com.google.android.gms.internal.places.zzaj;
import com.google.android.gms.internal.places.zzax;
import com.google.android.gms.internal.places.zzbp;
import com.google.android.gms.internal.places.zzbr;
import com.google.android.gms.internal.places.zzck;
import com.google.android.gms.internal.places.zzw;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zb4 {
    public static final Class<?> a;
    public static final md4<?, ?> b;
    public static final md4<?, ?> c;
    public static final md4<?, ?> d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = r(false);
        c = r(true);
        d = new rd4();
    }

    public static void A(int i, List<Integer> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zze(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzt = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzt += zzaj.zzt(list.get(i3).intValue());
        }
        w54Var.a.zzo(iZzt);
        while (i2 < list.size()) {
            w54Var.a.zzo(list.get(i2).intValue());
            i2++;
        }
    }

    public static int B(List<Integer> list) {
        int iZzu;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y74) {
            y74 y74Var = (y74) list;
            iZzu = 0;
            while (i < size) {
                iZzu += zzaj.zzu(y74Var.b(i));
                i++;
            }
        } else {
            iZzu = 0;
            while (i < size) {
                iZzu += zzaj.zzu(list.get(i).intValue());
                i++;
            }
        }
        return iZzu;
    }

    public static void C(int i, List<Integer> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzf(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzu = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzu += zzaj.zzu(list.get(i3).intValue());
        }
        w54Var.a.zzo(iZzu);
        while (i2 < list.size()) {
            w54Var.a.zzp(list.get(i2).intValue());
            i2++;
        }
    }

    public static int D(List<?> list) {
        return list.size() << 2;
    }

    public static void E(int i, List<Integer> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzg(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzv = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzv += zzaj.zzv(list.get(i3).intValue());
        }
        w54Var.a.zzo(iZzv);
        while (i2 < list.size()) {
            w54Var.a.zzq(list.get(i2).intValue());
            i2++;
        }
    }

    public static int F(List<?> list) {
        return list.size() << 3;
    }

    public static void G(int i, List<Integer> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzg(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzw = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzw += zzaj.zzw(list.get(i3).intValue());
        }
        w54Var.a.zzo(iZzw);
        while (i2 < list.size()) {
            w54Var.a.zzq(list.get(i2).intValue());
            i2++;
        }
    }

    public static void H(int i, List<Integer> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzd(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzx = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzx += zzaj.zzx(list.get(i3).intValue());
        }
        w54Var.a.zzo(iZzx);
        while (i2 < list.size()) {
            w54Var.a.zzn(list.get(i2).intValue());
            i2++;
        }
    }

    public static void I(int i, List<Boolean> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzc(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzd = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzd += zzaj.zzd(list.get(i3).booleanValue());
        }
        w54Var.a.zzo(iZzd);
        while (i2 < list.size()) {
            w54Var.a.zzc(list.get(i2).booleanValue());
            i2++;
        }
    }

    public static int J(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzaj.zzr(i) * list.size()) + n(list);
    }

    public static int K(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzaj.zzk(i, 0) * size;
    }

    public static int L(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzaj.zzh(i, 0L) * size;
    }

    public static void a(int i, List<String> list, lf4 lf4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!(list instanceof zzbr)) {
            while (i2 < list.size()) {
                w54Var.a.zzb(i, list.get(i2));
                i2++;
            }
            return;
        }
        zzbr zzbrVar = (zzbr) list;
        while (i2 < list.size()) {
            Object objZzae = zzbrVar.zzae(i2);
            if (objZzae instanceof String) {
                w54Var.a.zzb(i, (String) objZzae);
            } else {
                w54Var.a.zzb(i, (zzw) objZzae);
            }
            i2++;
        }
    }

    public static void b(int i, List<?> list, lf4 lf4Var, sb4 sb4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            w54Var.f(i, list.get(i2), sb4Var);
        }
    }

    public static void c(int i, List<Double> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzb(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzc = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzc += zzaj.zzc(list.get(i3).doubleValue());
        }
        w54Var.a.zzo(iZzc);
        while (i2 < list.size()) {
            w54Var.a.zzb(list.get(i2).doubleValue());
            i2++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static <T, FT extends zzax<FT>> void d(k64<FT> k64Var, T t, T t2) {
        y64<T> y64VarC = k64Var.c(t2);
        if (y64VarC.a.isEmpty()) {
            return;
        }
        y64<T> y64VarE = k64Var.e(t);
        y64VarE.getClass();
        for (int i = 0; i < y64VarC.a.f(); i++) {
            y64VarE.i(y64VarC.a.b(i));
        }
        Iterator<T> it = y64VarC.a.g().iterator();
        while (it.hasNext()) {
            y64VarE.i((Map.Entry) it.next());
        }
    }

    public static void e(int i, List<zzw> list, lf4 lf4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            w54Var.a.zzb(i, list.get(i2));
        }
    }

    public static void f(int i, List<?> list, lf4 lf4Var, sb4 sb4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            w54Var.h(i, list.get(i2), sb4Var);
        }
    }

    public static void g(int i, List<Float> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzb(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZze = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZze += zzaj.zze(list.get(i3).floatValue());
        }
        w54Var.a.zzo(iZze);
        while (i2 < list.size()) {
            w54Var.a.zzd(list.get(i2).floatValue());
            i2++;
        }
    }

    public static int h(int i, Object obj, sb4 sb4Var) {
        if (obj instanceof zzbp) {
            return zzaj.zzb(i, (zzbp) obj);
        }
        return zzaj.a((zzck) obj, sb4Var) + zzaj.zzr(i);
    }

    public static int i(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzr = zzaj.zzr(i) * size;
        if (list instanceof zzbr) {
            zzbr zzbrVar = (zzbr) list;
            while (i2 < size) {
                Object objZzae = zzbrVar.zzae(i2);
                iZzr = (objZzae instanceof zzw ? zzaj.zzc((zzw) objZzae) : zzaj.zzk((String) objZzae)) + iZzr;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iZzr = (obj instanceof zzw ? zzaj.zzc((zzw) obj) : zzaj.zzk((String) obj)) + iZzr;
                i2++;
            }
        }
        return iZzr;
    }

    public static int j(int i, List<?> list, sb4 sb4Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzr = zzaj.zzr(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iZzr += obj instanceof zzbp ? zzaj.zzb((zzbp) obj) : zzaj.a((zzck) obj, sb4Var);
        }
        return iZzr;
    }

    public static void k(int i, List<Long> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzb(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzf = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzf += zzaj.zzf(list.get(i3).longValue());
        }
        w54Var.a.zzo(iZzf);
        while (i2 < list.size()) {
            w54Var.a.zzc(list.get(i2).longValue());
            i2++;
        }
    }

    public static int l(int i, List<zzw> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzr = zzaj.zzr(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZzr += zzaj.zzc(list.get(i2));
        }
        return iZzr;
    }

    public static int m(int i, List<zzck> list, sb4 sb4Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iC += zzaj.c(i, list.get(i2), sb4Var);
        }
        return iC;
    }

    public static int n(List<Long> list) {
        int iZzf;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof d94) {
            d94 d94Var = (d94) list;
            iZzf = 0;
            while (i < size) {
                iZzf += zzaj.zzf(d94Var.b(i));
                i++;
            }
        } else {
            iZzf = 0;
            while (i < size) {
                iZzf += zzaj.zzf(list.get(i).longValue());
                i++;
            }
        }
        return iZzf;
    }

    public static void o(int i, List<Long> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzb(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzg = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzg += zzaj.zzg(list.get(i3).longValue());
        }
        w54Var.a.zzo(iZzg);
        while (i2 < list.size()) {
            w54Var.a.zzc(list.get(i2).longValue());
            i2++;
        }
    }

    public static boolean p(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int q(List<Long> list) {
        int iZzg;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof d94) {
            d94 d94Var = (d94) list;
            iZzg = 0;
            while (i < size) {
                iZzg += zzaj.zzg(d94Var.b(i));
                i++;
            }
        } else {
            iZzg = 0;
            while (i < size) {
                iZzg += zzaj.zzg(list.get(i).longValue());
                i++;
            }
        }
        return iZzg;
    }

    public static md4<?, ?> r(boolean z) {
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
            return (md4) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void s(int i, List<Long> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzc(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzh = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzh += zzaj.zzh(list.get(i3).longValue());
        }
        w54Var.a.zzo(iZzh);
        while (i2 < list.size()) {
            w54Var.a.zzd(list.get(i2).longValue());
            i2++;
        }
    }

    public static int t(List<Long> list) {
        int iZzh;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof d94) {
            d94 d94Var = (d94) list;
            iZzh = 0;
            while (i < size) {
                iZzh += zzaj.zzh(d94Var.b(i));
                i++;
            }
        } else {
            iZzh = 0;
            while (i < size) {
                iZzh += zzaj.zzh(list.get(i).longValue());
                i++;
            }
        }
        return iZzh;
    }

    public static void u(int i, List<Long> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzd(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzi = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzi += zzaj.zzi(list.get(i3).longValue());
        }
        w54Var.a.zzo(iZzi);
        while (i2 < list.size()) {
            w54Var.a.zze(list.get(i2).longValue());
            i2++;
        }
    }

    public static int v(List<Integer> list) {
        int iZzx;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y74) {
            y74 y74Var = (y74) list;
            iZzx = 0;
            while (i < size) {
                iZzx += zzaj.zzx(y74Var.b(i));
                i++;
            }
        } else {
            iZzx = 0;
            while (i < size) {
                iZzx += zzaj.zzx(list.get(i).intValue());
                i++;
            }
        }
        return iZzx;
    }

    public static void w(int i, List<Long> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzd(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzj = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzj += zzaj.zzj(list.get(i3).longValue());
        }
        w54Var.a.zzo(iZzj);
        while (i2 < list.size()) {
            w54Var.a.zze(list.get(i2).longValue());
            i2++;
        }
    }

    public static int x(List<Integer> list) {
        int iZzs;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y74) {
            y74 y74Var = (y74) list;
            iZzs = 0;
            while (i < size) {
                iZzs += zzaj.zzs(y74Var.b(i));
                i++;
            }
        } else {
            iZzs = 0;
            while (i < size) {
                iZzs += zzaj.zzs(list.get(i).intValue());
                i++;
            }
        }
        return iZzs;
    }

    public static void y(int i, List<Integer> list, lf4 lf4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                w54Var.a.zzd(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        w54Var.a.zzc(i, 2);
        int iZzs = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzs += zzaj.zzs(list.get(i3).intValue());
        }
        w54Var.a.zzo(iZzs);
        while (i2 < list.size()) {
            w54Var.a.zzn(list.get(i2).intValue());
            i2++;
        }
    }

    public static int z(List<Integer> list) {
        int iZzt;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof y74) {
            y74 y74Var = (y74) list;
            iZzt = 0;
            while (i < size) {
                iZzt += zzaj.zzt(y74Var.b(i));
                i++;
            }
        } else {
            iZzt = 0;
            while (i < size) {
                iZzt += zzaj.zzt(list.get(i).intValue());
                i++;
            }
        }
        return iZzt;
    }
}
