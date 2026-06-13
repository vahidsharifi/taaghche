package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class M2 {
    private final a a;

    @Nullable
    private Boolean b;
    private final HashSet<String> c = new HashSet<>();
    private final HashSet<String> d = new HashSet<>();

    public interface a {
    }

    public static class b implements a {
        private final L9 a;

        public b(@NonNull L9 l9) {
            this.a = l9;
        }

        public void a(boolean z) {
            this.a.b(z).d();
        }

        @Nullable
        public Boolean a() {
            return this.a.f();
        }
    }

    public M2(@NonNull a aVar) {
        this.a = aVar;
        this.b = ((b) aVar).a();
    }

    private boolean b() {
        Boolean bool = this.b;
        return bool == null ? !this.c.isEmpty() || this.d.isEmpty() : bool.booleanValue();
    }

    public synchronized void a(@Nullable Boolean bool) {
        if (U2.a(bool) || this.b == null) {
            Boolean boolValueOf = Boolean.valueOf(Boolean.FALSE.equals(bool));
            this.b = boolValueOf;
            ((b) this.a).a(boolValueOf.booleanValue());
        }
    }

    public synchronized boolean c() {
        Boolean bool;
        bool = this.b;
        return bool == null ? this.d.isEmpty() && this.c.isEmpty() : bool.booleanValue();
    }

    public synchronized boolean d() {
        return b();
    }

    public synchronized boolean e() {
        return b();
    }

    public synchronized void a(@NonNull String str, @Nullable Boolean bool) {
        if (U2.a(bool) || (!this.d.contains(str) && !this.c.contains(str))) {
            Boolean bool2 = Boolean.TRUE;
            if (bool == null) {
                bool = bool2;
            }
            if (bool.booleanValue()) {
                this.d.add(str);
                this.c.remove(str);
            } else {
                this.c.add(str);
                this.d.remove(str);
            }
        }
    }

    public synchronized boolean a() {
        Boolean bool;
        bool = this.b;
        return bool == null ? this.d.isEmpty() : bool.booleanValue();
    }
}
