package defpackage;

import com.google.auto.value.AutoValue;
import defpackage.dh;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@AutoValue
public abstract class x13 {

    @AutoValue
    public static abstract class a {

        /* JADX INFO: renamed from: x13$a$a, reason: collision with other inner class name */
        @AutoValue.Builder
        public static abstract class AbstractC0199a {
            public abstract a a();

            public abstract AbstractC0199a b(long j);

            public abstract AbstractC0199a c();
        }

        public static AbstractC0199a a() {
            dh.b bVar = new dh.b();
            Set<b> setEmptySet = Collections.emptySet();
            if (setEmptySet == null) {
                throw new NullPointerException("Null flags");
            }
            bVar.c = setEmptySet;
            return bVar;
        }

        public abstract long b();

        public abstract Set<b> c();

        public abstract long d();
    }

    public enum b {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    public abstract m40 a();

    public final long b(uk2 uk2Var, long j, int i) {
        long jA = j - a().a();
        a aVar = c().get(uk2Var);
        long jB = aVar.b();
        int i2 = i - 1;
        double dMax = Math.max(1.0d, Math.log(10000.0d) / Math.log((jB > 1 ? jB : 2L) * ((long) i2)));
        double dPow = Math.pow(3.0d, i2);
        double d = jB;
        Double.isNaN(d);
        Double.isNaN(d);
        return Math.min(Math.max((long) (dPow * d * dMax), jA), aVar.d());
    }

    public abstract Map<uk2, a> c();
}
