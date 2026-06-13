package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C0827xe extends AbstractC0752ue {
    private static final Be h = new Be("SERVICE_API_LEVEL", null);
    private static final Be i = new Be("CLIENT_API_LEVEL", null);
    private Be f;
    private Be g;

    public C0827xe(Context context) {
        super(context, null);
        this.f = new Be(h.b());
        this.g = new Be(i.b());
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0752ue
    public String d() {
        return "_migrationpreferences";
    }

    public int f() {
        return this.b.getInt(this.f.a(), -1);
    }

    public C0827xe g() {
        a(this.g.a());
        return this;
    }

    @Deprecated
    public C0827xe h() {
        a(this.f.a());
        return this;
    }
}
