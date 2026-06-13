package defpackage;

import com.google.android.gms.internal.clearcut.zzbb;
import com.google.android.gms.internal.clearcut.zzbn;
import com.google.android.gms.internal.clearcut.zzca;
import com.google.android.gms.internal.clearcut.zzcv;
import com.google.android.gms.internal.clearcut.zzcx;
import com.google.android.gms.internal.clearcut.zzdo;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class xe4 {
    public static final Class<?> a;
    public static final dg4<?, ?> b;
    public static final dg4<?, ?> c;
    public static final dg4<?, ?> d;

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
        d = new fg4();
    }

    public static int A(List<?> list) {
        return list.size() << 2;
    }

    public static void B(int i, List<Integer> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zzc(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzs = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzs += zzbn.zzs(list.get(i3).intValue());
        }
        k84Var.a.zzo(iZzs);
        while (i2 < list.size()) {
            k84Var.a.zzn(list.get(i2).intValue());
            i2++;
        }
    }

    public static int C(List<?> list) {
        return list.size() << 3;
    }

    public static void D(int i, List<Integer> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zzd(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzt = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzt += zzbn.zzt(list.get(i3).intValue());
        }
        k84Var.a.zzo(iZzt);
        while (i2 < list.size()) {
            k84Var.a.zzo(list.get(i2).intValue());
            i2++;
        }
    }

    public static void E(int i, List<Integer> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zze(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzu = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzu += zzbn.zzu(list.get(i3).intValue());
        }
        k84Var.a.zzo(iZzu);
        while (i2 < list.size()) {
            k84Var.a.zzp(list.get(i2).intValue());
            i2++;
        }
    }

    public static void F(int i, List<Integer> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zzf(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzv = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzv += zzbn.zzv(list.get(i3).intValue());
        }
        k84Var.a.zzo(iZzv);
        while (i2 < list.size()) {
            k84Var.a.zzq(list.get(i2).intValue());
            i2++;
        }
    }

    public static void G(int i, List<Integer> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zzf(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzw = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzw += zzbn.zzw(list.get(i3).intValue());
        }
        k84Var.a.zzo(iZzw);
        while (i2 < list.size()) {
            k84Var.a.zzq(list.get(i2).intValue());
            i2++;
        }
    }

    public static void H(int i, List<Integer> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zzc(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzx = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzx += zzbn.zzx(list.get(i3).intValue());
        }
        k84Var.a.zzo(iZzx);
        while (i2 < list.size()) {
            k84Var.a.zzn(list.get(i2).intValue());
            i2++;
        }
    }

    public static void I(int i, List<Boolean> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zzb(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzb = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzb += zzbn.zzb(list.get(i3).booleanValue());
        }
        k84Var.a.zzo(iZzb);
        while (i2 < list.size()) {
            k84Var.a.zza(list.get(i2).booleanValue());
            i2++;
        }
    }

    public static int J(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzbn.zzr(i) * list.size()) + a(list);
    }

    public static int K(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzbn.zzj(i, 0) * size;
    }

    public static int L(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzbn.zzg(i, 0L) * size;
    }

    public static int a(List<Long> list) {
        int iZze;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof xb4) {
            xb4 xb4Var = (xb4) list;
            iZze = 0;
            while (i < size) {
                iZze += zzbn.zze(xb4Var.b(i));
                i++;
            }
        } else {
            iZze = 0;
            while (i < size) {
                iZze += zzbn.zze(list.get(i).longValue());
                i++;
            }
        }
        return iZze;
    }

    public static void b(int i, List<String> list, nh4 nh4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!(list instanceof zzcx)) {
            while (i2 < list.size()) {
                k84Var.a.zza(i, list.get(i2));
                i2++;
            }
            return;
        }
        zzcx zzcxVar = (zzcx) list;
        while (i2 < list.size()) {
            Object raw = zzcxVar.getRaw(i2);
            if (raw instanceof String) {
                k84Var.a.zza(i, (String) raw);
            } else {
                k84Var.a.zza(i, (zzbb) raw);
            }
            i2++;
        }
    }

    public static void c(int i, List<?> list, nh4 nh4Var, te4 te4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            k84Var.f(i, list.get(i2), te4Var);
        }
    }

    public static void d(int i, List<Double> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zza(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzb = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzb += zzbn.zzb(list.get(i3).doubleValue());
        }
        k84Var.a.zzo(iZzb);
        while (i2 < list.size()) {
            k84Var.a.zza(list.get(i2).doubleValue());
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
    public static <T, FT extends zzca<FT>> void e(v84<FT> v84Var, T t, T t2) {
        e94<T> e94VarA = v84Var.a(t2);
        if (e94VarA.a()) {
            return;
        }
        e94<T> e94VarD = v84Var.d(t);
        e94VarD.getClass();
        for (int i = 0; i < e94VarA.a.e(); i++) {
            e94VarD.j(e94VarA.a.c(i));
        }
        Iterator<T> it = e94VarA.a.f().iterator();
        while (it.hasNext()) {
            e94VarD.j((Map.Entry) it.next());
        }
    }

    public static int f(List<Long> list) {
        int iZzf;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof xb4) {
            xb4 xb4Var = (xb4) list;
            iZzf = 0;
            while (i < size) {
                iZzf += zzbn.zzf(xb4Var.b(i));
                i++;
            }
        } else {
            iZzf = 0;
            while (i < size) {
                iZzf += zzbn.zzf(list.get(i).longValue());
                i++;
            }
        }
        return iZzf;
    }

    public static void g(int i, List<zzbb> list, nh4 nh4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            k84Var.a.zza(i, list.get(i2));
        }
    }

    public static void h(int i, List<?> list, nh4 nh4Var, te4 te4Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            k84Var.h(i, list.get(i2), te4Var);
        }
    }

    public static void i(int i, List<Float> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zza(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzb = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzb += zzbn.zzb(list.get(i3).floatValue());
        }
        k84Var.a.zzo(iZzb);
        while (i2 < list.size()) {
            k84Var.a.zza(list.get(i2).floatValue());
            i2++;
        }
    }

    public static int j(int i, Object obj, te4 te4Var) {
        if (obj instanceof zzcv) {
            return zzbn.zza(i, (zzcv) obj);
        }
        return zzbn.c((zzdo) obj, te4Var) + zzbn.zzr(i);
    }

    public static int k(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzr = zzbn.zzr(i) * size;
        if (list instanceof zzcx) {
            zzcx zzcxVar = (zzcx) list;
            while (i2 < size) {
                Object raw = zzcxVar.getRaw(i2);
                iZzr = (raw instanceof zzbb ? zzbn.zzb((zzbb) raw) : zzbn.zzh((String) raw)) + iZzr;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iZzr = (obj instanceof zzbb ? zzbn.zzb((zzbb) obj) : zzbn.zzh((String) obj)) + iZzr;
                i2++;
            }
        }
        return iZzr;
    }

    public static int l(int i, List<?> list, te4 te4Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzr = zzbn.zzr(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iZzr += obj instanceof zzcv ? zzbn.zza((zzcv) obj) : zzbn.c((zzdo) obj, te4Var);
        }
        return iZzr;
    }

    public static int m(List<Long> list) {
        int iZzg;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof xb4) {
            xb4 xb4Var = (xb4) list;
            iZzg = 0;
            while (i < size) {
                iZzg += zzbn.zzg(xb4Var.b(i));
                i++;
            }
        } else {
            iZzg = 0;
            while (i < size) {
                iZzg += zzbn.zzg(list.get(i).longValue());
                i++;
            }
        }
        return iZzg;
    }

    public static void n(int i, List<Long> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zza(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZze = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZze += zzbn.zze(list.get(i3).longValue());
        }
        k84Var.a.zzo(iZze);
        while (i2 < list.size()) {
            k84Var.a.zzb(list.get(i2).longValue());
            i2++;
        }
    }

    public static int o(int i, List<zzbb> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzr = zzbn.zzr(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZzr += zzbn.zzb(list.get(i2));
        }
        return iZzr;
    }

    public static int p(int i, List<zzdo> list, te4 te4Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iD += zzbn.d(i, list.get(i2), te4Var);
        }
        return iD;
    }

    public static int q(List<Integer> list) {
        int iZzx;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ca4) {
            ca4 ca4Var = (ca4) list;
            iZzx = 0;
            while (i < size) {
                iZzx += zzbn.zzx(ca4Var.b(i));
                i++;
            }
        } else {
            iZzx = 0;
            while (i < size) {
                iZzx += zzbn.zzx(list.get(i).intValue());
                i++;
            }
        }
        return iZzx;
    }

    public static dg4<?, ?> r(boolean z) {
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
            return (dg4) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void s(int i, List<Long> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zza(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzf = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzf += zzbn.zzf(list.get(i3).longValue());
        }
        k84Var.a.zzo(iZzf);
        while (i2 < list.size()) {
            k84Var.a.zzb(list.get(i2).longValue());
            i2++;
        }
    }

    public static boolean t(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int u(List<Integer> list) {
        int iZzs;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ca4) {
            ca4 ca4Var = (ca4) list;
            iZzs = 0;
            while (i < size) {
                iZzs += zzbn.zzs(ca4Var.b(i));
                i++;
            }
        } else {
            iZzs = 0;
            while (i < size) {
                iZzs += zzbn.zzs(list.get(i).intValue());
                i++;
            }
        }
        return iZzs;
    }

    public static void v(int i, List<Long> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zzb(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzg = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzg += zzbn.zzg(list.get(i3).longValue());
        }
        k84Var.a.zzo(iZzg);
        while (i2 < list.size()) {
            k84Var.a.zzc(list.get(i2).longValue());
            i2++;
        }
    }

    public static int w(List<Integer> list) {
        int iZzt;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ca4) {
            ca4 ca4Var = (ca4) list;
            iZzt = 0;
            while (i < size) {
                iZzt += zzbn.zzt(ca4Var.b(i));
                i++;
            }
        } else {
            iZzt = 0;
            while (i < size) {
                iZzt += zzbn.zzt(list.get(i).intValue());
                i++;
            }
        }
        return iZzt;
    }

    public static void x(int i, List<Long> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zzc(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzh = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzh += zzbn.zzh(list.get(i3).longValue());
        }
        k84Var.a.zzo(iZzh);
        while (i2 < list.size()) {
            k84Var.a.zzd(list.get(i2).longValue());
            i2++;
        }
    }

    public static int y(List<Integer> list) {
        int iZzu;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ca4) {
            ca4 ca4Var = (ca4) list;
            iZzu = 0;
            while (i < size) {
                iZzu += zzbn.zzu(ca4Var.b(i));
                i++;
            }
        } else {
            iZzu = 0;
            while (i < size) {
                iZzu += zzbn.zzu(list.get(i).intValue());
                i++;
            }
        }
        return iZzu;
    }

    public static void z(int i, List<Long> list, nh4 nh4Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                k84Var.a.zzc(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        k84Var.a.zzb(i, 2);
        int iZzi = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzi += zzbn.zzi(list.get(i3).longValue());
        }
        k84Var.a.zzo(iZzi);
        while (i2 < list.size()) {
            k84Var.a.zzd(list.get(i2).longValue());
            i2++;
        }
    }
}
