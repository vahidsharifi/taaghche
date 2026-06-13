package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.te, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C0727te extends AbstractC0752ue {
    public static final /* synthetic */ int j = 0;
    private final Be f;
    private final Be g;
    private final Be h;
    private final Be i;

    public C0727te(Context context, String str) {
        super(context, str);
        this.f = new Be("init_event_pref_key", c());
        this.g = new Be("init_event_pref_key");
        this.h = new Be("first_event_pref_key", c());
        this.i = new Be("fitst_event_description_key", c());
    }

    private void a(Be be) {
        this.b.edit().remove(be.a()).apply();
    }

    @Deprecated
    public String b(String str) {
        return this.b.getString(this.g.a(), null);
    }

    public String c(String str) {
        return this.b.getString(this.h.a(), null);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0752ue
    public String d() {
        return "_initpreferences";
    }

    public String d(String str) {
        return this.b.getString(this.f.a(), null);
    }

    @Deprecated
    public void f() {
        a(this.g);
    }

    public void g() {
        a(this.i);
    }

    public void h() {
        a(this.h);
    }

    public void i() {
        a(this.f);
    }

    public void j() {
        a(this.f.a(), "DONE").b();
    }
}
