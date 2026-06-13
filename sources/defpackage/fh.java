package defpackage;

import android.os.Bundle;
import com.facebook.c;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class fh {
    public static final pj1 a;

    public static class a {
        public BigDecimal a;
        public Currency b;
        public Bundle c;

        public a(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
            this.a = bigDecimal;
            this.b = currency;
            this.c = bundle;
        }
    }

    static {
        HashSet<uv1> hashSet = c.a;
        at3.d();
        a = new pj1(c.i);
    }

    public static boolean a() {
        HashSet<uv1> hashSet = c.a;
        at3.d();
        ux0 ux0VarB = vx0.b(c.c);
        return ux0VarB != null && c.a() && ux0VarB.f;
    }
}
