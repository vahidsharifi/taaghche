package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ve, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C0777ve extends AbstractC0752ue {
    private static final Be l = new Be("UUID", null);
    private static final Be m = new Be("DEVICEID_3", null);
    private static final Be n = new Be("AD_URL_GET", null);
    private static final Be o = new Be("AD_URL_REPORT", null);
    private static final Be p = new Be("HOST_URL", null);
    private static final Be q = new Be("SERVER_TIME_OFFSET", null);
    private static final Be r = new Be("CLIDS", null);
    private Be f;
    private Be g;
    private Be h;
    private Be i;
    private Be j;
    private Be k;

    public C0777ve(Context context) {
        super(context, null);
        this.f = new Be(l.b());
        this.g = new Be(m.b());
        this.h = new Be(n.b());
        this.i = new Be(o.b());
        new Be(p.b());
        this.j = new Be(q.b());
        this.k = new Be(r.b());
    }

    public long a(long j) {
        return this.b.getLong(this.j.b(), j);
    }

    public String b(String str) {
        return this.b.getString(this.h.a(), null);
    }

    public String c(String str) {
        return this.b.getString(this.i.a(), null);
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC0752ue
    public String d() {
        return "_startupinfopreferences";
    }

    public String d(String str) {
        return this.b.getString(this.k.a(), null);
    }

    public String e(String str) {
        return this.b.getString(this.g.a(), null);
    }

    public String f(String str) {
        return this.b.getString(this.f.a(), null);
    }

    public Map<String, ?> g() {
        return this.b.getAll();
    }

    public C0777ve f() {
        return (C0777ve) e();
    }
}
