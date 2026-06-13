package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class xx1<T, Y> {
    public final Map<T, Y> a = new LinkedHashMap(100, 0.75f, true);
    public long b;
    public long c;

    public xx1(long j) {
        this.b = j;
    }

    @Nullable
    public final synchronized Y a(@NonNull T t) {
        return (Y) this.a.get(t);
    }

    public int b(@Nullable Y y) {
        return 1;
    }

    public void c(@NonNull T t, @Nullable Y y) {
    }

    @Nullable
    public final synchronized Y d(@NonNull T t, @Nullable Y y) {
        long jB = b(y);
        if (jB >= this.b) {
            c(t, y);
            return null;
        }
        if (y != null) {
            this.c += jB;
        }
        Y yPut = this.a.put(t, y);
        if (yPut != null) {
            this.c -= (long) b(yPut);
            if (!yPut.equals(y)) {
                c(t, yPut);
            }
        }
        e(this.b);
        return yPut;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void e(long j) {
        while (this.c > j) {
            Iterator it = this.a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            Object value = entry.getValue();
            this.c -= (long) b(value);
            Object key = entry.getKey();
            it.remove();
            c(key, value);
        }
    }
}
