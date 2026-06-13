package defpackage;

import io.realm.a;
import io.realm.internal.OsObjectStore;
import io.realm.internal.Table;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class u52 extends xr2 {
    public u52(a aVar) {
        super(aVar, null);
    }

    public final or2 h(String str) {
        a(str);
        String strN = Table.n(str);
        int length = str.length();
        int i = Table.e;
        if (length > i) {
            throw new IllegalArgumentException(String.format(Locale.US, "Class name is too long. Limit is %1$d characters: %2$s", Integer.valueOf(i), Integer.valueOf(str.length())));
        }
        a aVar = this.e;
        return new t52(aVar, this, aVar.d.createTable(strN));
    }

    public final or2 i(String str) {
        a(str);
        String strN = Table.n(str);
        if (!this.e.d.hasTable(strN)) {
            return null;
        }
        return new t52(this.e, this, this.e.d.getTable(strN));
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashMap, java.util.Map<java.lang.String, or2>] */
    public final void j(String str) {
        this.e.b.getClass();
        a(str);
        String strN = Table.n(str);
        if (!OsObjectStore.b(this.e.d, str)) {
            throw new IllegalArgumentException(th3.a("Cannot remove class because it is not in this Realm: ", str));
        }
    }
}
