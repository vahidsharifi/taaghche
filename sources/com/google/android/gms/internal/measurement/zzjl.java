package com.google.android.gms.internal.measurement;

import defpackage.in4;
import defpackage.rn4;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzjl {
    public static volatile zzjl b;
    public static volatile zzjl c;
    public static final zzjl d = new zzjl(true);
    public final Map<in4, zzjx<?, ?>> a;

    public zzjl() {
        this.a = new HashMap();
    }

    public static zzjl zza() {
        zzjl zzjlVar = b;
        if (zzjlVar == null) {
            synchronized (zzjl.class) {
                zzjlVar = b;
                if (zzjlVar == null) {
                    zzjlVar = d;
                    b = zzjlVar;
                }
            }
        }
        return zzjlVar;
    }

    public static zzjl zzb() {
        zzjl zzjlVar = c;
        if (zzjlVar != null) {
            return zzjlVar;
        }
        synchronized (zzjl.class) {
            zzjl zzjlVar2 = c;
            if (zzjlVar2 != null) {
                return zzjlVar2;
            }
            zzjl zzjlVarB = rn4.b();
            c = zzjlVarB;
            return zzjlVarB;
        }
    }

    public final <ContainingType extends zzlg> zzjx<ContainingType, ?> zzc(ContainingType containingtype, int i) {
        return (zzjx) this.a.get(new in4(containingtype, i));
    }

    public zzjl(boolean z) {
        this.a = Collections.emptyMap();
    }
}
