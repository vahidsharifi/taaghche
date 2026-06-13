package com.google.android.gms.location.places.internal;

import android.os.Parcelable;
import com.google.android.gms.common.data.DataBufferRef;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.internal.places.zzbk;
import com.google.android.gms.internal.places.zzl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class zzaw extends DataBufferRef {
    public zzaw(DataHolder dataHolder, int i) {
        super(dataHolder, i);
    }

    public final float c(String str, float f) {
        return (!hasColumn(str) || a(str)) ? f : this.a.zab(str, this.b, this.c);
    }

    public final <E extends SafeParcelable> E d(String str, Parcelable.Creator<E> creator) {
        byte[] bArrH = h(str);
        if (bArrH == null) {
            return null;
        }
        return (E) SafeParcelableSerializer.deserializeFromBytes(bArrH, creator);
    }

    public final String e(String str, String str2) {
        return (!hasColumn(str) || a(str)) ? str2 : this.a.getString(str, this.b, this.c);
    }

    public final <E extends SafeParcelable> List<E> f(String str, Parcelable.Creator<E> creator, List<E> list) {
        byte[] bArrH = h(str);
        if (bArrH == null) {
            return list;
        }
        try {
            zzl zzlVarZzb = zzl.zzb(bArrH);
            if (zzlVarZzb.zzt() == 0) {
                return list;
            }
            ArrayList arrayList = new ArrayList(zzlVarZzb.zzt());
            Iterator<com.google.android.gms.internal.places.zzw> it = zzlVarZzb.zzs().iterator();
            while (it.hasNext()) {
                arrayList.add(SafeParcelableSerializer.deserializeFromBytes(it.next().toByteArray(), creator));
            }
            return arrayList;
        } catch (zzbk unused) {
            return list;
        }
    }

    public final List<Integer> g(String str, List<Integer> list) {
        byte[] bArrH = h(str);
        if (bArrH == null) {
            return list;
        }
        try {
            zzl zzlVarZzb = zzl.zzb(bArrH);
            return zzlVarZzb.zzr() == 0 ? list : zzlVarZzb.zzq();
        } catch (zzbk unused) {
            return list;
        }
    }

    public final byte[] h(String str) {
        if (!hasColumn(str) || a(str)) {
            return null;
        }
        return this.a.getByteArray(str, this.b, this.c);
    }

    public final int i(String str, int i) {
        return (!hasColumn(str) || a(str)) ? i : this.a.getInteger(str, this.b, this.c);
    }
}
