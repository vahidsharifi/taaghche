package com.google.protobuf;

import com.google.protobuf.p;
import defpackage.lw0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class k {
    public static volatile k b;
    public static final k c = new k(true);
    public final Map<a, p.e<?, ?>> a;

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

    public k() {
        this.a = new HashMap();
    }

    public static k a() {
        k kVar = b;
        if (kVar == null) {
            synchronized (k.class) {
                kVar = b;
                if (kVar == null) {
                    Class<?> cls = lw0.a;
                    k kVar2 = null;
                    if (cls != null) {
                        try {
                            kVar2 = (k) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    if (kVar2 == null) {
                        kVar2 = c;
                    }
                    b = kVar2;
                    kVar = kVar2;
                }
            }
        }
        return kVar;
    }

    public k(boolean z) {
        this.a = Collections.emptyMap();
    }
}
