package com.yandex.metrica.impl.ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class Va implements A8 {

    @NonNull
    private final A8 a;

    public Va(@NonNull Context context, @NonNull E8 e8, @NonNull A8 a8) {
        this.a = a8;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public int a(String str, int i) {
        return this.a.a(str, i);
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public void b() {
        this.a.b();
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public long a(String str, long j) {
        return this.a.a(str, j);
    }

    @Override // com.yandex.metrica.impl.ob.A8
    @Nullable
    public String b(String str, String str2) {
        return this.a.b(str, str2);
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public A8 a(String str, String str2) {
        this.a.a(str, str2);
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public boolean b(String str, boolean z) {
        return this.a.b(str, z);
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public A8 a(String str, boolean z) {
        this.a.a(str, z);
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public A8 b(String str) {
        this.a.b(str);
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public boolean a(@NonNull String str) {
        return this.a.a(str);
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public A8 b(String str, long j) {
        this.a.b(str, j);
        return this;
    }

    @Override // com.yandex.metrica.impl.ob.A8
    @NonNull
    public Set<String> a() {
        return this.a.a();
    }

    @Override // com.yandex.metrica.impl.ob.A8
    public A8 b(String str, int i) {
        this.a.b(str, i);
        return this;
    }
}
