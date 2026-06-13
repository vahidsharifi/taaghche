package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class H9 extends K9 {
    private final Be c;
    private final Be d;

    public H9(A8 a8) {
        super(a8);
        this.c = new Be("init_event_pref_key");
        this.d = new Be("first_event_pref_key");
    }

    @Deprecated
    public boolean f() {
        return a(this.d.a(), (String) null) != null;
    }

    @Deprecated
    public String g(String str) {
        return a(this.c.a(), (String) null);
    }

    @NonNull
    @Deprecated
    public H9 h() {
        return (H9) f(this.d.a());
    }

    @NonNull
    @Deprecated
    public H9 i() {
        return (H9) f(this.c.a());
    }

    @Deprecated
    public void j() {
        b(this.d.a(), "DONE").d();
    }

    @Deprecated
    public void k() {
        b(this.c.a(), "DONE").d();
    }

    @Deprecated
    public boolean g() {
        return a(this.c.a(), (String) null) != null;
    }
}
