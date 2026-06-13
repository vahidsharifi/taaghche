package io.realm.internal;

import defpackage.cd3;
import defpackage.yx0;
import io.realm.RealmFieldType;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class SortDescriptor {
    public static final Set<RealmFieldType> DISTINCT_VALID_FIELD_TYPES;
    public static final Set<RealmFieldType> SORT_VALID_FIELD_TYPES;
    private final boolean[] ascendings;
    private final long[][] columnIndices;
    private final Table table;

    static {
        RealmFieldType realmFieldType = RealmFieldType.BOOLEAN;
        RealmFieldType realmFieldType2 = RealmFieldType.INTEGER;
        RealmFieldType realmFieldType3 = RealmFieldType.STRING;
        RealmFieldType realmFieldType4 = RealmFieldType.DATE;
        SORT_VALID_FIELD_TYPES = Collections.unmodifiableSet(new HashSet(Arrays.asList(realmFieldType, realmFieldType2, RealmFieldType.FLOAT, RealmFieldType.DOUBLE, realmFieldType3, realmFieldType4)));
        DISTINCT_VALID_FIELD_TYPES = Collections.unmodifiableSet(new HashSet(Arrays.asList(realmFieldType, realmFieldType2, realmFieldType3, realmFieldType4)));
    }

    private SortDescriptor(Table table, long[][] jArr, cd3[] cd3VarArr) {
        this.table = table;
        this.columnIndices = jArr;
        if (cd3VarArr == null) {
            this.ascendings = null;
            return;
        }
        this.ascendings = new boolean[cd3VarArr.length];
        for (int i = 0; i < cd3VarArr.length; i++) {
            this.ascendings[i] = cd3VarArr[i].a;
        }
    }

    private static void checkFieldType(yx0 yx0Var, Set<RealmFieldType> set, String str, String str2) {
        yx0Var.b();
        if (set.contains(yx0Var.e)) {
            return;
        }
        Locale locale = Locale.US;
        yx0Var.b();
        yx0Var.b();
        throw new IllegalArgumentException(String.format(locale, "%s on '%s' field '%s' in '%s'.", str, yx0Var.e, yx0Var.d, str2));
    }

    private static SortDescriptor getInstance(yx0.a aVar, Table table, String[] strArr, cd3[] cd3VarArr, Set<RealmFieldType> set, Set<RealmFieldType> set2, String str) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("You must provide at least one field name.");
        }
        long[][] jArr = new long[strArr.length][];
        for (int i = 0; i < strArr.length; i++) {
            yx0 yx0VarC = yx0.c(aVar, table, strArr[i], set, null);
            checkFieldType(yx0VarC, set2, str, strArr[i]);
            jArr[i] = yx0VarC.d();
        }
        return new SortDescriptor(table, jArr, cd3VarArr);
    }

    public static SortDescriptor getInstanceForDistinct(yx0.a aVar, Table table, String str) {
        return getInstanceForDistinct(aVar, table, new String[]{str});
    }

    public static SortDescriptor getInstanceForSort(yx0.a aVar, Table table, String str, cd3 cd3Var) {
        return getInstanceForSort(aVar, table, new String[]{str}, new cd3[]{cd3Var});
    }

    private long getTablePtr() {
        return this.table.a;
    }

    public static SortDescriptor getTestInstance(Table table, long[] jArr) {
        return new SortDescriptor(table, new long[][]{jArr}, null);
    }

    public boolean[] getAscendings() {
        return this.ascendings;
    }

    public long[][] getColumnIndices() {
        return this.columnIndices;
    }

    public static SortDescriptor getInstanceForDistinct(yx0.a aVar, Table table, String[] strArr) {
        return getInstance(aVar, table, strArr, null, yx0.k, DISTINCT_VALID_FIELD_TYPES, "Distinct is not supported");
    }

    public static SortDescriptor getInstanceForSort(yx0.a aVar, Table table, String[] strArr, cd3[] cd3VarArr) {
        if (cd3VarArr == null || cd3VarArr.length == 0) {
            throw new IllegalArgumentException("You must provide at least one sort order.");
        }
        if (strArr.length == cd3VarArr.length) {
            return getInstance(aVar, table, strArr, cd3VarArr, yx0.j, SORT_VALID_FIELD_TYPES, "Sort is not supported");
        }
        throw new IllegalArgumentException("Number of fields and sort orders do not match.");
    }
}
