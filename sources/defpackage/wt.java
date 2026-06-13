package defpackage;

import defpackage.r50;
import defpackage.yx0;
import io.realm.RealmFieldType;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class wt extends yx0 {
    public final yx0.a l;
    public final String m;

    public wt(yx0.a aVar, String str, String str2, Set<RealmFieldType> set, Set<RealmFieldType> set2) {
        super(str2, set, set2);
        this.m = str;
        this.l = aVar;
    }

    @Override // defpackage.yx0
    public final void a(List<String> list) {
        long j;
        int size = list.size();
        long[] jArr = new long[size];
        long[] jArr2 = new long[size];
        String str = null;
        RealmFieldType realmFieldType = null;
        String str2 = this.m;
        int i = 0;
        while (i < size) {
            str = list.get(i);
            if (str == null || str.length() <= 0) {
                throw new IllegalArgumentException("Invalid query: Field descriptor contains an empty field.  A field description may not begin with or contain adjacent periods ('.').");
            }
            r50.a aVarD = ((f23) this.l).a.c(str2).d(str);
            if (aVarD == null) {
                throw new IllegalArgumentException(String.format(Locale.US, "Invalid query: field '%s' not found in class '%s'.", str, str2));
            }
            RealmFieldType realmFieldType2 = aVarD.b;
            if (i < size - 1) {
                g(str2, str, realmFieldType2, this.b);
                str2 = aVarD.c;
            }
            jArr[i] = aVarD.a;
            if (realmFieldType2 != RealmFieldType.LINKING_OBJECTS) {
                j = 0;
            } else {
                j = ((f23) this.l).a.g(aVarD.c).a;
            }
            jArr2[i] = j;
            i++;
            realmFieldType = realmFieldType2;
        }
        f(str2, str, realmFieldType, jArr, jArr2);
    }
}
