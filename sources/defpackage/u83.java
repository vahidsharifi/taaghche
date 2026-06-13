package defpackage;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class u83 {
    public static u83 c;
    public final NavigableMap<Long, a> a = new TreeMap();
    public final long b = System.currentTimeMillis();

    public static class a {
        public final long a;
        public final UUID b;
        public final long c;

        public a(long j, UUID uuid, long j2) {
            this.a = j;
            this.b = uuid;
            this.c = j2;
        }

        @NonNull
        public final String toString() {
            String strD = v1.d(new StringBuilder(), this.a, "/");
            if (this.b != null) {
                StringBuilder sbA = p12.a(strD);
                sbA.append(this.b);
                strD = sbA.toString();
            }
            StringBuilder sbE = v1.e(strD, "/");
            sbE.append(this.c);
            return sbE.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.NavigableMap<java.lang.Long, u83$a>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.NavigableMap<java.lang.Long, u83$a>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.NavigableMap<java.lang.Long, u83$a>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.NavigableMap<java.lang.Long, u83$a>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.NavigableMap<java.lang.Long, u83$a>, java.util.TreeMap] */
    @WorkerThread
    public u83() {
        Set<String> stringSet = ma3.b.getStringSet("sessions", null);
        if (stringSet != null) {
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                String[] strArrSplit = it.next().split("/", -1);
                try {
                    long j = Long.parseLong(strArrSplit[0]);
                    String str = strArrSplit[1];
                    this.a.put(Long.valueOf(j), new a(j, str.isEmpty() ? null : UUID.fromString(str), strArrSplit.length > 2 ? Long.parseLong(strArrSplit[2]) : j));
                } catch (RuntimeException unused) {
                }
            }
        }
        l2.c(this.a);
        synchronized (this) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.a.put(Long.valueOf(jCurrentTimeMillis), new a(jCurrentTimeMillis, null, this.b));
            if (this.a.size() > 10) {
                this.a.pollFirstEntry();
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = this.a.values().iterator();
            while (it2.hasNext()) {
                linkedHashSet.add(((a) it2.next()).toString());
            }
            SharedPreferences.Editor editorEdit = ma3.b.edit();
            editorEdit.putStringSet("sessions", linkedHashSet);
            editorEdit.apply();
        }
    }

    @WorkerThread
    public static synchronized u83 a() {
        if (c == null) {
            c = new u83();
        }
        return c;
    }
}
