package com.yandex.metrica.impl.ob;

import defpackage.ah0;
import defpackage.o12;
import defpackage.p12;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0785vm {
    public static final a c = new a(null);
    private final long a;
    private final int b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vm$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ah0 ah0Var) {
            this();
        }
    }

    public C0785vm(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public final int a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0785vm)) {
            return false;
        }
        C0785vm c0785vm = (C0785vm) obj;
        return this.a == c0785vm.a && this.b == c0785vm.b;
    }

    public int hashCode() {
        long j = this.a;
        return (((int) (j ^ (j >>> 32))) * 31) + this.b;
    }

    public String toString() {
        StringBuilder sbA = p12.a("DecimalProtoModel(mantissa=");
        sbA.append(this.a);
        sbA.append(", exponent=");
        return o12.a(sbA, this.b, ")");
    }
}
