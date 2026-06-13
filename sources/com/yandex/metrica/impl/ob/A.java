package com.yandex.metrica.impl.ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public class A {
    private Jm a;
    private long b;
    private boolean c;

    @NonNull
    private final On d;

    public static final class a {
        public final String a;
        public final long b;

        public a(String str, long j) {
            this.a = str;
            this.b = j;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.b != aVar.b) {
                return false;
            }
            String str = this.a;
            String str2 = aVar.a;
            if (str != null) {
                if (str.equals(str2)) {
                    return true;
                }
            } else if (str2 == null) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            String str = this.a;
            int iHashCode = str != null ? str.hashCode() : 0;
            long j = this.b;
            return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
        }
    }

    public A(String str, long j, @NonNull Lm lm) {
        this(str, j, new On(lm, "[App Environment]"));
    }

    public synchronized void a(@NonNull Pair<String, String> pair) {
        if (this.d.b(this.a, (String) pair.first, (String) pair.second)) {
            this.c = true;
        }
    }

    public synchronized void b() {
        this.a = new Jm();
    }

    public synchronized String toString() {
        return "Map size " + this.a.size() + ". Is changed " + this.c + ". Current revision " + this.b;
    }

    @VisibleForTesting
    public A(String str, long j, @NonNull On on) {
        this.b = j;
        try {
            this.a = new Jm(str);
        } catch (Throwable unused) {
            this.a = new Jm();
        }
        this.d = on;
    }

    public synchronized a a() {
        if (this.c) {
            this.b++;
            this.c = false;
        }
        return new a(Bm.g(this.a), this.b);
    }
}
