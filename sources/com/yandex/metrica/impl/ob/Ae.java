package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class Ae extends AbstractC0752ue {
    private Be f;

    public Ae(Context context, String str) {
        super(context, null);
        this.f = new Be("LOCATION_TRACKING_ENABLED");
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0752ue
    public String d() {
        return "_serviceproviderspreferences";
    }

    public boolean f() {
        return this.b.getBoolean(this.f.a(), false);
    }

    public void g() {
        a(this.f.a()).b();
    }
}
