package com.yandex.metrica.impl.ob;

import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ye, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C0852ye extends AbstractC0752ue {
    private static final Be g = new Be("PREF_KEY_OFFSET", null);
    private Be f;

    public C0852ye(Context context, String str) {
        super(context, str);
        this.f = new Be(g.b(), null);
    }

    public long a(int i) {
        return this.b.getLong(this.f.a(), i);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0752ue
    public String d() {
        return "_servertimeoffset";
    }

    public void f() {
        a(this.f.a()).b();
    }
}
