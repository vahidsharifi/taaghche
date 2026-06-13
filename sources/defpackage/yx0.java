package defpackage;

import io.realm.RealmFieldType;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class yx0 {
    public static final Set<RealmFieldType> h;
    public static final Set<RealmFieldType> i;
    public static final Set<RealmFieldType> j;
    public static final Set<RealmFieldType> k;
    public final List<String> a;
    public final Set<RealmFieldType> b;
    public final Set<RealmFieldType> c;
    public String d;
    public RealmFieldType e;
    public long[] f;
    public long[] g;

    public interface a {
    }

    static {
        HashSet hashSet = new HashSet(3);
        RealmFieldType realmFieldType = RealmFieldType.OBJECT;
        hashSet.add(realmFieldType);
        RealmFieldType realmFieldType2 = RealmFieldType.LIST;
        hashSet.add(realmFieldType2);
        hashSet.add(RealmFieldType.LINKING_OBJECTS);
        h = Collections.unmodifiableSet(hashSet);
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(realmFieldType);
        hashSet2.add(realmFieldType2);
        i = Collections.unmodifiableSet(hashSet2);
        HashSet hashSet3 = new HashSet(1);
        hashSet3.add(realmFieldType2);
        Collections.unmodifiableSet(hashSet3);
        HashSet hashSet4 = new HashSet(1);
        hashSet4.add(realmFieldType);
        j = Collections.unmodifiableSet(hashSet4);
        k = Collections.emptySet();
    }

    public yx0(String str, Set<RealmFieldType> set, Set<RealmFieldType> set2) {
        if (str == null || str.equals("")) {
            throw new IllegalArgumentException("Invalid query: field name is empty");
        }
        if (str.endsWith(".")) {
            throw new IllegalArgumentException("Invalid query: field name must not end with a period ('.')");
        }
        List<String> listAsList = Arrays.asList(str.split("\\."));
        this.a = listAsList;
        if (listAsList.size() <= 0) {
            throw new IllegalArgumentException("Invalid query: Empty field descriptor");
        }
        this.b = set;
        this.c = set2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.yx0 c(yx0.a r7, io.realm.internal.Table r8, java.lang.String r9, java.util.Set<io.realm.RealmFieldType> r10, java.util.Set<io.realm.RealmFieldType> r11) {
        /*
            if (r7 == 0) goto L25
            r0 = r7
            f23 r0 = (defpackage.f23) r0
            xr2 r0 = r0.a
            q50 r0 = r0.f
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 != 0) goto L11
            goto L25
        L11:
            wt r0 = new wt
            java.lang.String r3 = r8.g()
            if (r10 == 0) goto L1a
            goto L1c
        L1a:
            java.util.Set<io.realm.RealmFieldType> r10 = defpackage.yx0.h
        L1c:
            r5 = r10
            r1 = r0
            r2 = r7
            r4 = r9
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            goto L2f
        L25:
            wo0 r0 = new wo0
            if (r10 == 0) goto L2a
            goto L2c
        L2a:
            java.util.Set<io.realm.RealmFieldType> r10 = defpackage.yx0.i
        L2c:
            r0.<init>(r8, r9, r10, r11)
        L2f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx0.c(yx0$a, io.realm.internal.Table, java.lang.String, java.util.Set, java.util.Set):yx0");
    }

    public abstract void a(List<String> list);

    public final void b() {
        if (this.e == null) {
            a(this.a);
        }
    }

    public final long[] d() {
        b();
        long[] jArr = this.f;
        return Arrays.copyOf(jArr, jArr.length);
    }

    public final long[] e() {
        b();
        long[] jArr = this.g;
        return Arrays.copyOf(jArr, jArr.length);
    }

    public final void f(String str, String str2, RealmFieldType realmFieldType, long[] jArr, long[] jArr2) {
        Set<RealmFieldType> set = this.c;
        if (set != null && set.size() > 0) {
            g(str, str2, realmFieldType, this.c);
        }
        this.d = str2;
        this.e = realmFieldType;
        this.f = jArr;
        this.g = jArr2;
    }

    public final void g(String str, String str2, RealmFieldType realmFieldType, Set<RealmFieldType> set) {
        if (!set.contains(realmFieldType)) {
            throw new IllegalArgumentException(String.format(Locale.US, "Invalid query: field '%s' in class '%s' is of invalid type '%s'.", str2, str, realmFieldType.toString()));
        }
    }
}
