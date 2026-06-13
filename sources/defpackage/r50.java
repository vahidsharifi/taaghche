package defpackage;

import io.realm.RealmFieldType;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.Property;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r50 {
    public final Map<String, a> a;
    public final boolean b;

    public r50() {
        this.a = new HashMap(0);
        this.b = false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, r50$a>] */
    public final long a(String str, OsObjectSchemaInfo osObjectSchemaInfo) {
        Property propertyC = osObjectSchemaInfo.c(str);
        this.a.put(str, new a(propertyC));
        return propertyC.b();
    }

    public abstract void b(r50 r50Var, r50 r50Var2);

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void c(r50 r50Var) {
        if (!this.b) {
            throw new UnsupportedOperationException("Attempt to modify an immutable ColumnInfo");
        }
        if (r50Var == null) {
            throw new NullPointerException("Attempt to copy null ColumnInfo");
        }
        this.a.clear();
        this.a.putAll(r50Var.a);
        b(r50Var, this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, r50$a>] */
    public a d(String str) {
        return (a) this.a.get(str);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, r50$a>] */
    public long e() {
        a aVar = (a) this.a.get("id");
        if (aVar == null) {
            return -1L;
        }
        return aVar.a;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.HashMap, java.util.Map<java.lang.String, r50$a>] */
    public final String toString() {
        StringBuilder sb = new StringBuilder("ColumnInfo[");
        sb.append(this.b);
        sb.append(",");
        ?? r2 = this.a;
        if (r2 != 0) {
            boolean z = false;
            for (Map.Entry entry : r2.entrySet()) {
                if (z) {
                    sb.append(",");
                }
                sb.append((String) entry.getKey());
                sb.append("->");
                sb.append(entry.getValue());
                z = true;
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final class a {
        public final long a;
        public final RealmFieldType b;
        public final String c;

        public a(long j, RealmFieldType realmFieldType) {
            this.a = j;
            this.b = realmFieldType;
            this.c = jp.BOOK_WRAPPER_CLASS;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ColumnDetails[");
            sb.append(this.a);
            sb.append(", ");
            sb.append(this.b);
            sb.append(", ");
            return h0.a(sb, this.c, "]");
        }

        public a(Property property) {
            long jB = property.b();
            RealmFieldType realmFieldTypeD = property.d();
            String strC = property.c();
            this.a = jB;
            this.b = realmFieldTypeD;
            this.c = strC;
        }
    }

    public r50(int i) {
        this.a = new HashMap(i);
        this.b = true;
    }
}
