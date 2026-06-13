package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.Bm;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0844y6 implements InterfaceC0819x6 {

    @NonNull
    private final String a;

    @NonNull
    public final J9 b;

    @NonNull
    private Bm.a c;

    public C0844y6(@NonNull J9 j9, @NonNull String str) {
        this.b = j9;
        this.a = str;
        Bm.a aVar = new Bm.a();
        try {
            String strG = j9.g(str);
            if (!TextUtils.isEmpty(strG)) {
                aVar = new Bm.a(strG);
            }
        } catch (Throwable unused) {
        }
        this.c = aVar;
    }

    public C0844y6 a(long j) {
        a("SESSION_INIT_TIME", Long.valueOf(j));
        return this;
    }

    public C0844y6 b(long j) {
        a("SESSION_LAST_EVENT_OFFSET", Long.valueOf(j));
        return this;
    }

    @Nullable
    public Long c() {
        return this.c.a("SESSION_INIT_TIME");
    }

    public C0844y6 d(long j) {
        a("SESSION_ID", Long.valueOf(j));
        return this;
    }

    @Nullable
    public Long e() {
        return this.c.a("SESSION_COUNTER_ID");
    }

    @Nullable
    public Long f() {
        return this.c.a("SESSION_ID");
    }

    @Nullable
    public Long g() {
        return this.c.a("SESSION_SLEEP_START");
    }

    public boolean h() {
        return this.c.length() > 0;
    }

    @Nullable
    public Boolean i() {
        Bm.a aVar = this.c;
        aVar.getClass();
        try {
            return Boolean.valueOf(aVar.getBoolean("SESSION_IS_ALIVE_REPORT_NEEDED"));
        } catch (Throwable unused) {
            return null;
        }
    }

    public C0844y6 a(boolean z) {
        a("SESSION_IS_ALIVE_REPORT_NEEDED", Boolean.valueOf(z));
        return this;
    }

    public void b() {
        this.b.c(this.a, this.c.toString());
        this.b.d();
    }

    public C0844y6 c(long j) {
        a("SESSION_COUNTER_ID", Long.valueOf(j));
        return this;
    }

    @Nullable
    public Long d() {
        return this.c.a("SESSION_LAST_EVENT_OFFSET");
    }

    public C0844y6 e(long j) {
        a("SESSION_SLEEP_START", Long.valueOf(j));
        return this;
    }

    private void a(String str, Object obj) {
        try {
            this.c.put(str, obj);
        } catch (Throwable unused) {
        }
    }

    public void a() {
        this.c = new Bm.a();
        b();
    }
}
