package defpackage;

import com.google.android.gms.internal.places.zzaj;
import com.google.android.gms.internal.places.zzax;
import com.google.android.gms.internal.places.zzbd;
import com.google.android.gms.internal.places.zzbg;
import com.google.android.gms.internal.places.zzbl;
import com.google.android.gms.internal.places.zzck;
import com.google.android.gms.internal.places.zzcp;
import com.google.android.gms.internal.places.zzef;
import com.google.android.gms.internal.places.zzem;
import com.google.android.gms.internal.places.zzw;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class y64<FieldDescriptorType extends zzax<FieldDescriptorType>> {
    public static final y64 d = new y64(true);
    public final vb4<FieldDescriptorType, Object> a;
    public boolean b;
    public boolean c = false;

    public y64() {
        int i = vb4.h;
        this.a = new fc4(16);
    }

    public static int c(zzef zzefVar, int i, Object obj) {
        int iZzr = zzaj.zzr(i);
        if (zzefVar == zzef.zzns) {
            Charset charset = zzbd.a;
            iZzr <<= 1;
        }
        return g(zzefVar, obj) + iZzr;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0013. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(com.google.android.gms.internal.places.zzef r2, java.lang.Object r3) {
        /*
            java.nio.charset.Charset r0 = com.google.android.gms.internal.places.zzbd.a
            r3.getClass()
            int[] r0 = defpackage.v64.a
            com.google.android.gms.internal.places.zzem r2 = r2.zzdr()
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
            boolean r2 = r3 instanceof com.google.android.gms.internal.places.zzck
            if (r2 != 0) goto L45
            boolean r2 = r3 instanceof com.google.android.gms.internal.places.zzbl
            if (r2 == 0) goto L20
            goto L45
        L20:
            r0 = 0
            goto L45
        L22:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L45
            boolean r2 = r3 instanceof com.google.android.gms.internal.places.zzbg
            if (r2 == 0) goto L20
            goto L45
        L2b:
            boolean r2 = r3 instanceof com.google.android.gms.internal.places.zzw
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y64.e(com.google.android.gms.internal.places.zzef, java.lang.Object):void");
    }

    public static int f(zzax<?> zzaxVar, Object obj) {
        zzef zzefVarZzax = zzaxVar.zzax();
        int iZzaw = zzaxVar.zzaw();
        if (!zzaxVar.zzaz()) {
            return c(zzefVarZzax, iZzaw, obj);
        }
        int iC = 0;
        if (!zzaxVar.zzba()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iC += c(zzefVarZzax, iZzaw, it.next());
            }
            return iC;
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iC += g(zzefVarZzax, it2.next());
        }
        return zzaj.zzz(iC) + zzaj.zzr(iZzaw) + iC;
    }

    public static int g(zzef zzefVar, Object obj) {
        switch (v64.b[zzefVar.ordinal()]) {
            case 1:
                return zzaj.zzc(((Double) obj).doubleValue());
            case 2:
                return zzaj.zze(((Float) obj).floatValue());
            case 3:
                return zzaj.zzf(((Long) obj).longValue());
            case 4:
                return zzaj.zzg(((Long) obj).longValue());
            case 5:
                return zzaj.zzs(((Integer) obj).intValue());
            case 6:
                return zzaj.zzi(((Long) obj).longValue());
            case 7:
                return zzaj.zzv(((Integer) obj).intValue());
            case 8:
                return zzaj.zzd(((Boolean) obj).booleanValue());
            case 9:
                return zzaj.zze((zzck) obj);
            case 10:
                return obj instanceof zzbl ? zzaj.zzb((zzbl) obj) : zzaj.zzd((zzck) obj);
            case 11:
                return obj instanceof zzw ? zzaj.zzc((zzw) obj) : zzaj.zzk((String) obj);
            case 12:
                return obj instanceof zzw ? zzaj.zzc((zzw) obj) : zzaj.zzd((byte[]) obj);
            case 13:
                return zzaj.zzt(((Integer) obj).intValue());
            case 14:
                return zzaj.zzw(((Integer) obj).intValue());
            case 15:
                return zzaj.zzj(((Long) obj).longValue());
            case 16:
                return zzaj.zzu(((Integer) obj).intValue());
            case 17:
                return zzaj.zzh(((Long) obj).longValue());
            case 18:
                return obj instanceof zzbg ? zzaj.zzx(((zzbg) obj).zzaw()) : zzaj.zzx(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static boolean h(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.zzay() == zzem.MESSAGE) {
            if (key.zzaz()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzck) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof zzck)) {
                    if (value instanceof zzbl) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((zzck) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int j(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        return (key.zzay() != zzem.MESSAGE || key.zzaz() || key.zzba()) ? f(key, value) : value instanceof zzbl ? zzaj.zzc(entry.getKey().zzaw(), (zzbl) value) : zzaj.zzc(entry.getKey().zzaw(), (zzck) value);
    }

    public static Object k(Object obj) {
        if (obj instanceof zzcp) {
            return ((zzcp) obj).zzcm();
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
        for (int i = 0; i < this.a.f(); i++) {
            if (!h(this.a.b(i))) {
                return false;
            }
        }
        Iterator it = this.a.g().iterator();
        while (it.hasNext()) {
            if (!h((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> b() {
        return this.c ? new o84(((bd4) this.a.entrySet()).iterator()) : ((bd4) this.a.entrySet()).iterator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() {
        y64 y64Var = new y64();
        for (int i = 0; i < this.a.f(); i++) {
            Map.Entry<K, Object> entryB = this.a.b(i);
            y64Var.d((zzax) entryB.getKey(), entryB.getValue());
        }
        Iterator it = this.a.g().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            y64Var.d((zzax) entry.getKey(), entry.getValue());
        }
        y64Var.c = this.c;
        return y64Var;
    }

    public final void d(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.zzaz()) {
            e(fielddescriptortype.zzax(), obj);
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
                e(fielddescriptortype.zzax(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzbl) {
            this.c = true;
        }
        this.a.put(fielddescriptortype, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y64) {
            return this.a.equals(((y64) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final void i(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzbl) {
            value = zzbl.zzbv();
        }
        if (key.zzaz()) {
            Object arrayList = this.a.get(key);
            if (arrayList instanceof zzbl) {
                arrayList = zzbl.zzbv();
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) arrayList).add(k(it.next()));
            }
            this.a.put(key, arrayList);
            return;
        }
        if (key.zzay() != zzem.MESSAGE) {
            this.a.put(key, k(value));
            return;
        }
        Object objZzbv = this.a.get(key);
        if (objZzbv instanceof zzbl) {
            objZzbv = zzbl.zzbv();
        }
        if (objZzbv == null) {
            this.a.put(key, k(value));
        } else {
            this.a.put(key, objZzbv instanceof zzcp ? key.zzb((zzcp) objZzbv, (zzcp) value) : key.zzb(((zzck) objZzbv).zzbk(), (zzck) value).zzbf());
        }
    }

    public y64(boolean z) {
        int i = vb4.h;
        fc4 fc4Var = new fc4(0);
        this.a = fc4Var;
        if (this.b) {
            return;
        }
        fc4Var.a();
        this.b = true;
    }
}
