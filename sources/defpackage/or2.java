package defpackage;

import defpackage.r50;
import io.realm.RealmFieldType;
import io.realm.internal.Table;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class or2 {
    public static final Map<Class<?>, b> e;
    public static final Map<Class<?>, b> f;
    public final xr2 a;
    public final io.realm.a b;
    public final Table c;
    public final r50 d;

    public static final class a extends r50 {
        public final Table c;

        public a(Table table) {
            this.c = table;
        }

        @Override // defpackage.r50
        public final void b(r50 r50Var, r50 r50Var2) {
            throw new UnsupportedOperationException("DynamicColumnIndices cannot copy");
        }

        @Override // defpackage.r50
        public final void c(r50 r50Var) {
            throw new UnsupportedOperationException("DynamicColumnIndices cannot be copied");
        }

        @Override // defpackage.r50
        public final r50.a d(String str) {
            throw new UnsupportedOperationException("DynamicColumnIndices do not support 'getColumnDetails'");
        }

        @Override // defpackage.r50
        public final long e() {
            return this.c.i("id");
        }
    }

    public static final class b {
        public final RealmFieldType a;
        public final RealmFieldType b;
        public final boolean c;

        public b(RealmFieldType realmFieldType, RealmFieldType realmFieldType2, boolean z) {
            this.a = realmFieldType;
            this.b = realmFieldType2;
            this.c = z;
        }
    }

    public interface c {
        void a(yo0 yo0Var);
    }

    static {
        HashMap map = new HashMap();
        map.put(String.class, new b(RealmFieldType.STRING, RealmFieldType.STRING_LIST, true));
        Class cls = Short.TYPE;
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        RealmFieldType realmFieldType2 = RealmFieldType.INTEGER_LIST;
        map.put(cls, new b(realmFieldType, realmFieldType2, false));
        map.put(Short.class, new b(realmFieldType, realmFieldType2, true));
        map.put(Integer.TYPE, new b(realmFieldType, realmFieldType2, false));
        map.put(Integer.class, new b(realmFieldType, realmFieldType2, true));
        map.put(Long.TYPE, new b(realmFieldType, realmFieldType2, false));
        map.put(Long.class, new b(realmFieldType, realmFieldType2, true));
        Class cls2 = Float.TYPE;
        RealmFieldType realmFieldType3 = RealmFieldType.FLOAT;
        RealmFieldType realmFieldType4 = RealmFieldType.FLOAT_LIST;
        map.put(cls2, new b(realmFieldType3, realmFieldType4, false));
        map.put(Float.class, new b(realmFieldType3, realmFieldType4, true));
        Class cls3 = Double.TYPE;
        RealmFieldType realmFieldType5 = RealmFieldType.DOUBLE;
        RealmFieldType realmFieldType6 = RealmFieldType.DOUBLE_LIST;
        map.put(cls3, new b(realmFieldType5, realmFieldType6, false));
        map.put(Double.class, new b(realmFieldType5, realmFieldType6, true));
        Class cls4 = Boolean.TYPE;
        RealmFieldType realmFieldType7 = RealmFieldType.BOOLEAN;
        RealmFieldType realmFieldType8 = RealmFieldType.BOOLEAN_LIST;
        map.put(cls4, new b(realmFieldType7, realmFieldType8, false));
        map.put(Boolean.class, new b(realmFieldType7, realmFieldType8, true));
        map.put(Byte.TYPE, new b(realmFieldType, realmFieldType2, false));
        map.put(Byte.class, new b(realmFieldType, realmFieldType2, true));
        map.put(byte[].class, new b(RealmFieldType.BINARY, RealmFieldType.BINARY_LIST, true));
        map.put(Date.class, new b(RealmFieldType.DATE, RealmFieldType.DATE_LIST, true));
        e = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put(lr2.class, new b(RealmFieldType.OBJECT, null, false));
        map2.put(fr2.class, new b(RealmFieldType.LIST, null, false));
        f = Collections.unmodifiableMap(map2);
    }

    public or2(io.realm.a aVar, xr2 xr2Var, Table table, r50 r50Var) {
        this.a = xr2Var;
        this.b = aVar;
        this.c = table;
        this.d = r50Var;
    }

    public static void f(String str) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Field name can not be null or empty");
        }
        if (str.contains(".")) {
            throw new IllegalArgumentException("Field name can not contain '.'");
        }
        if (str.length() > 63) {
            throw new IllegalArgumentException("Field name is currently limited to max 63 characters.");
        }
    }

    public abstract or2 a(String str, Class<?> cls, xx0... xx0VarArr);

    public abstract or2 b();

    public abstract or2 c(String str, or2 or2Var);

    public abstract or2 d(String str, or2 or2Var);

    public final void e(String str) {
        if (this.c.i(str) != -1) {
            return;
        }
        StringBuilder sbA = p12.a("Field name doesn't exist on object '");
        sbA.append(h());
        sbA.append("': ");
        sbA.append(str);
        throw new IllegalArgumentException(sbA.toString());
    }

    public final long g() {
        long jE = this.d.e();
        if (jE >= 0) {
            return jE;
        }
        throw new IllegalArgumentException("Field does not exist: id");
    }

    public final String h() {
        return this.c.g();
    }

    public final long i(String str) {
        long jI = this.c.i(str);
        if (jI != -1) {
            return jI;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "Field name '%s' does not exist on schema for '%s'", str, h()));
    }

    public final yx0 j(String str, RealmFieldType... realmFieldTypeArr) {
        f23 f23Var = new f23(this.a);
        Table table = this.c;
        Set<RealmFieldType> set = yx0.h;
        return yx0.c(f23Var, table, str, null, new HashSet(Arrays.asList(realmFieldTypeArr)));
    }

    public abstract or2 k(String str);

    public abstract or2 l(c cVar);
}
