package defpackage;

import android.app.Application;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
public final class xx2 {
    public static SharedPreferences b;
    public Application a;

    public xx2(Application application) {
        this.a = application;
    }

    public final String a() {
        return !e() ? "تومان" : c();
    }

    public final String b(float f) {
        return e() ? String.format("%.2f", Float.valueOf(f)) : String.format("%,.0f", Float.valueOf(f));
    }

    public final String c() {
        if (b == null) {
            b = this.a.getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
        }
        return b.getString("PREF_CURRENCY_UNIT", "");
    }

    public final String d() {
        if (b == null) {
            b = this.a.getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
        }
        return b.getString("PREF_CURRENCY_TITLE", c());
    }

    public final boolean e() {
        if (b == null) {
            b = this.a.getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
        }
        return b.getBoolean("PREF_IS_RESTRICTED", false);
    }

    public final boolean f() {
        if (b == null) {
            b = this.a.getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
        }
        return b.getBoolean("PREF_IS_RESTRICTED_CONFIGED", false);
    }

    public final boolean g() {
        if (b == null) {
            b = this.a.getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
        }
        return b.getBoolean("PREF_IS_RESTRICTED_RESPONSE_RECEIVED", false);
    }

    public final void h(boolean z) {
        if (b == null) {
            b = this.a.getSharedPreferences("kfdsiljgndsfh36437jbfj343", 0);
        }
        z6.b(b, "PREF_IS_RESTRICTED", z);
    }
}
