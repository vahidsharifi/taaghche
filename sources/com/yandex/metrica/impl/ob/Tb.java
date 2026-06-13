package com.yandex.metrica.impl.ob;

import defpackage.b02;
import defpackage.p12;
import defpackage.qe2;
import defpackage.ug1;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class Tb {
    private final W0 a;

    public static final class a {
        private final boolean a;
        private final int b;
        private final int c;
        private final String d;

        public a() {
            this(false, 0, 0, null, 15);
        }

        public a(boolean z, int i, int i2, String str) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = str;
        }

        public final String a() {
            return this.d;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }

        public final boolean d() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && defpackage.kb.a(this.d, aVar.d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        public int hashCode() {
            boolean z = this.a;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = ((((r0 * 31) + this.b) * 31) + this.c) * 31;
            String str = this.d;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sbA = p12.a("RequestReport(success=");
            sbA.append(this.a);
            sbA.append(", httpStatus=");
            sbA.append(this.b);
            sbA.append(", size=");
            sbA.append(this.c);
            sbA.append(", failureReason=");
            return defpackage.h0.a(sbA, this.d, ")");
        }

        public /* synthetic */ a(boolean z, int i, int i2, String str, int i3) {
            this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : str);
        }
    }

    public Tb(C0831xi c0831xi, W0 w0) {
        this.a = c0831xi.e() ? w0 : null;
    }

    public final void a(a aVar) {
        W0 w0 = this.a;
        if (w0 != null) {
            qe2[] qe2VarArr = new qe2[3];
            qe2VarArr[0] = new qe2("status", aVar.d() ? "OK" : "FAILED");
            qe2VarArr[1] = new qe2("http_status", Integer.valueOf(aVar.b()));
            qe2VarArr[2] = new qe2(defpackage.zn.COL_SIZE, Integer.valueOf(aVar.c()));
            LinkedHashMap linkedHashMap = new LinkedHashMap(ug1.b(3));
            b02.n(linkedHashMap, qe2VarArr);
            String strA = aVar.a();
            if (strA != null) {
                linkedHashMap.put("reason", strA);
            }
            w0.reportEvent("egress_status", b02.q(linkedHashMap));
        }
    }

    public final void a() {
        W0 w0 = this.a;
        if (w0 != null) {
            w0.d("egress_diagnostics", "Unable to open url connection, check config url.");
        }
    }
}
