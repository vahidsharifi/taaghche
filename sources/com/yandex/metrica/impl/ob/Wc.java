package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.ob.M;
import com.yandex.metrica.impl.ob.Zc;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class Wc {

    @Nullable
    private Long a;
    private long b;
    private long c;

    @Nullable
    private JSONArray d;

    @Nullable
    private JSONArray e;

    @Nullable
    private M.b.a f;

    @Nullable
    private Zc.a g;

    public void a(@Nullable Long l) {
        this.a = l;
    }

    public void b(long j) {
        this.b = j;
    }

    public long c() {
        return this.c;
    }

    public long d() {
        return this.b;
    }

    @Nullable
    public Zc.a e() {
        return this.g;
    }

    @Nullable
    public Long f() {
        return this.a;
    }

    @Nullable
    public JSONArray g() {
        return this.d;
    }

    @Nullable
    public JSONArray a() {
        return this.e;
    }

    public void b(@Nullable JSONArray jSONArray) {
        this.d = jSONArray;
    }

    public void a(@Nullable JSONArray jSONArray) {
        this.e = jSONArray;
    }

    @Nullable
    public M.b.a b() {
        return this.f;
    }

    public void a(long j) {
        this.c = j;
    }

    public void a(@NonNull M.b.a aVar) {
        this.f = aVar;
    }

    public void a(@NonNull Zc.a aVar) {
        this.g = aVar;
    }
}
