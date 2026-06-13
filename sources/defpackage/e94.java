package defpackage;

import com.google.android.gms.internal.clearcut.zzbb;
import com.google.android.gms.internal.clearcut.zzbn;
import com.google.android.gms.internal.clearcut.zzca;
import com.google.android.gms.internal.clearcut.zzci;
import com.google.android.gms.internal.clearcut.zzcj;
import com.google.android.gms.internal.clearcut.zzcr;
import com.google.android.gms.internal.clearcut.zzdo;
import com.google.android.gms.internal.clearcut.zzdv;
import com.google.android.gms.internal.clearcut.zzfl;
import com.google.android.gms.internal.clearcut.zzfq;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class e94<FieldDescriptorType extends zzca<FieldDescriptorType>> {
    public static final e94 d = new e94(true);
    public final bf4<FieldDescriptorType, Object> a;
    public boolean b;
    public boolean c = false;

    public e94() {
        int i = bf4.h;
        this.a = new ef4(16);
    }

    public static int d(zzfl zzflVar, int i, Object obj) {
        int iZzr = zzbn.zzr(i);
        if (zzflVar == zzfl.zzql) {
            Charset charset = zzci.a;
            iZzr <<= 1;
        }
        return h(zzflVar, obj) + iZzr;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0013. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(com.google.android.gms.internal.clearcut.zzfl r2, java.lang.Object r3) {
        /*
            java.nio.charset.Charset r0 = com.google.android.gms.internal.clearcut.zzci.a
            r3.getClass()
            int[] r0 = defpackage.g94.a
            com.google.android.gms.internal.clearcut.zzfq r2 = r2.zzek()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L43;
                case 2: goto L40;
                case 3: goto L3d;
                case 4: goto L3a;
                case 5: goto L37;
                case 6: goto L34;
                case 7: goto L2b;
                case 8: goto L22;
                case 9: goto L17;
                default: goto L16;
            }
        L16:
            goto L46
        L17:
            boolean r2 = r3 instanceof com.google.android.gms.internal.clearcut.zzdo
            if (r2 != 0) goto L45
            boolean r2 = r3 instanceof com.google.android.gms.internal.clearcut.zzcr
            if (r2 == 0) goto L20
            goto L45
        L20:
            r0 = 0
            goto L45
        L22:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L45
            boolean r2 = r3 instanceof com.google.android.gms.internal.clearcut.zzcj
            if (r2 == 0) goto L20
            goto L45
        L2b:
            boolean r2 = r3 instanceof com.google.android.gms.internal.clearcut.zzbb
            if (r2 != 0) goto L45
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L20
            goto L45
        L34:
            boolean r0 = r3 instanceof java.lang.String
            goto L45
        L37:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L45
        L3a:
            boolean r0 = r3 instanceof java.lang.Double
            goto L45
        L3d:
            boolean r0 = r3 instanceof java.lang.Float
            goto L45
        L40:
            boolean r0 = r3 instanceof java.lang.Long
            goto L45
        L43:
            boolean r0 = r3 instanceof java.lang.Integer
        L45:
            r1 = r0
        L46:
            if (r1 == 0) goto L49
            return
        L49:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            goto L52
        L51:
            throw r2
        L52:
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e94.f(com.google.android.gms.internal.clearcut.zzfl, java.lang.Object):void");
    }

    public static int g(zzca<?> zzcaVar, Object obj) {
        zzfl zzflVarZzau = zzcaVar.zzau();
        int iZzc = zzcaVar.zzc();
        if (!zzcaVar.zzaw()) {
            return d(zzflVarZzau, iZzc, obj);
        }
        int iD = 0;
        List list = (List) obj;
        if (!zzcaVar.zzax()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iD += d(zzflVarZzau, iZzc, it.next());
            }
            return iD;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iD += h(zzflVarZzau, it2.next());
        }
        return zzbn.zzz(iD) + zzbn.zzr(iZzc) + iD;
    }

    public static int h(zzfl zzflVar, Object obj) {
        switch (g94.b[zzflVar.ordinal()]) {
            case 1:
                return zzbn.zzb(((Double) obj).doubleValue());
            case 2:
                return zzbn.zzb(((Float) obj).floatValue());
            case 3:
                return zzbn.zze(((Long) obj).longValue());
            case 4:
                return zzbn.zzf(((Long) obj).longValue());
            case 5:
                return zzbn.zzs(((Integer) obj).intValue());
            case 6:
                return zzbn.zzh(((Long) obj).longValue());
            case 7:
                return zzbn.zzv(((Integer) obj).intValue());
            case 8:
                return zzbn.zzb(((Boolean) obj).booleanValue());
            case 9:
                return zzbn.zzd((zzdo) obj);
            case 10:
                return obj instanceof zzcr ? zzbn.zza((zzcr) obj) : zzbn.zzc((zzdo) obj);
            case 11:
                return obj instanceof zzbb ? zzbn.zzb((zzbb) obj) : zzbn.zzh((String) obj);
            case 12:
                return obj instanceof zzbb ? zzbn.zzb((zzbb) obj) : zzbn.zzd((byte[]) obj);
            case 13:
                return zzbn.zzt(((Integer) obj).intValue());
            case 14:
                return zzbn.zzw(((Integer) obj).intValue());
            case 15:
                return zzbn.zzi(((Long) obj).longValue());
            case 16:
                return zzbn.zzu(((Integer) obj).intValue());
            case 17:
                return zzbn.zzg(((Long) obj).longValue());
            case 18:
                return obj instanceof zzcj ? zzbn.zzx(((zzcj) obj).zzc()) : zzbn.zzx(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static boolean i(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.zzav() == zzfq.MESSAGE) {
            boolean zZzaw = key.zzaw();
            Object value = entry.getValue();
            if (zZzaw) {
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    if (!((zzdo) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                if (!(value instanceof zzdo)) {
                    if (value instanceof zzcr) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((zzdo) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int k(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzav() != zzfq.MESSAGE || key.zzaw() || key.zzax()) {
            return g(key, value);
        }
        boolean z = value instanceof zzcr;
        int iZzc = entry.getKey().zzc();
        return z ? zzbn.zzb(iZzc, (zzcr) value) : zzbn.zzd(iZzc, (zzdo) value);
    }

    public static Object l(Object obj) {
        if (obj instanceof zzdv) {
            return ((zzdv) obj).zzci();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public final boolean a() {
        return this.a.isEmpty();
    }

    public final boolean b() {
        for (int i = 0; i < this.a.e(); i++) {
            if (!i(this.a.c(i))) {
                return false;
            }
        }
        Iterator it = this.a.f().iterator();
        while (it.hasNext()) {
            if (!i((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> c() {
        return this.c ? new sa4(((yf4) this.a.entrySet()).iterator()) : ((yf4) this.a.entrySet()).iterator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() {
        e94 e94Var = new e94();
        for (int i = 0; i < this.a.e(); i++) {
            Map.Entry<K, Object> entryC = this.a.c(i);
            e94Var.e((zzca) entryC.getKey(), entryC.getValue());
        }
        Iterator it = this.a.f().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            e94Var.e((zzca) entry.getKey(), entry.getValue());
        }
        e94Var.c = this.c;
        return e94Var;
    }

    public final void e(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.zzaw()) {
            f(fielddescriptortype.zzau(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                f(fielddescriptortype.zzau(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzcr) {
            this.c = true;
        }
        this.a.put(fielddescriptortype, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e94) {
            return this.a.equals(((e94) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void j(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzcr) {
            value = zzcr.zzbr();
        }
        if (key.zzaw()) {
            Object arrayList = this.a.get(key);
            if (arrayList instanceof zzcr) {
                arrayList = zzcr.zzbr();
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) arrayList).add(l(it.next()));
            }
            this.a.put(key, arrayList);
            return;
        }
        if (key.zzav() != zzfq.MESSAGE) {
            this.a.put(key, l(value));
            return;
        }
        Object objZzbr = this.a.get(key);
        if (objZzbr instanceof zzcr) {
            objZzbr = zzcr.zzbr();
        }
        if (objZzbr == null) {
            this.a.put(key, l(value));
        } else {
            this.a.put(key, objZzbr instanceof zzdv ? key.zza((zzdv) objZzbr, (zzdv) value) : key.zza(((zzdo) objZzbr).zzbc(), (zzdo) value).zzbj());
        }
    }

    public final void m() {
        if (this.b) {
            return;
        }
        this.a.i();
        this.b = true;
    }

    public e94(boolean z) {
        int i = bf4.h;
        this.a = new ef4(0);
        m();
    }
}
