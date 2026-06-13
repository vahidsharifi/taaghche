package defpackage;

import io.realm.RealmFieldType;
import io.realm.internal.Table;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class wo0 extends yx0 {
    public final Table l;

    public wo0(Table table, String str, Set<RealmFieldType> set, Set<RealmFieldType> set2) {
        super(str, set, set2);
        this.l = table;
    }

    @Override // defpackage.yx0
    public final void a(List<String> list) {
        int size = list.size();
        long[] jArr = new long[size];
        Table tableL = this.l;
        String strG = null;
        String str = null;
        RealmFieldType realmFieldTypeK = null;
        for (int i = 0; i < size; i++) {
            str = list.get(i);
            if (str == null || str.length() <= 0) {
                throw new IllegalArgumentException("Invalid query: Field descriptor contains an empty field.  A field description may not begin with or contain adjacent periods ('.').");
            }
            strG = tableL.g();
            long jI = tableL.i(str);
            if (jI < 0) {
                throw new IllegalArgumentException(String.format(Locale.US, "Invalid query: field '%s' not found in table '%s'.", str, strG));
            }
            realmFieldTypeK = tableL.k(jI);
            if (i < size - 1) {
                g(strG, str, realmFieldTypeK, this.b);
                tableL = tableL.l(jI);
            }
            jArr[i] = jI;
        }
        f(strG, str, realmFieldTypeK, jArr, new long[size]);
    }
}
