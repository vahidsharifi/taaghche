package com.google.android.gms.internal.places;

import com.google.android.gms.internal.places.zzbc;
import defpackage.f64;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class zzap {
    public static volatile zzap b;
    public static final zzap c;
    public final Map<a, zzbc.zzf<?, ?>> a;

    public static final class a {
        public final Object a;
        public final int b;

        public a(Object obj, int i) {
            this.a = obj;
            this.b = i;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.a) * 65535) + this.b;
        }
    }

    static {
        try {
            Class.forName("com.google.protobuf.Extension");
        } catch (ClassNotFoundException unused) {
        }
        c = new zzap(true);
    }

    public zzap() {
        this.a = new HashMap();
    }

    public static zzap zzao() {
        zzap zzapVar = b;
        if (zzapVar == null) {
            synchronized (zzap.class) {
                zzapVar = b;
                if (zzapVar == null) {
                    Class<?> cls = f64.a;
                    if (cls != null) {
                        try {
                            zzapVar = (zzap) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                            zzapVar = c;
                        }
                        b = zzapVar;
                    }
                    zzapVar = c;
                    b = zzapVar;
                }
            }
        }
        return zzapVar;
    }

    public final <ContainingType extends zzck> zzbc.zzf<ContainingType, ?> zzb(ContainingType containingtype, int i) {
        return (zzbc.zzf) this.a.get(new a(containingtype, i));
    }

    public zzap(boolean z) {
        this.a = Collections.emptyMap();
    }
}
