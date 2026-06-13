package defpackage;

import android.app.Application;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class pk2 {
    public SharedPreferences a;

    public pk2(Application application) {
        this.a = application.getSharedPreferences("kfdsil37jbfj343jgndsfh364", 0);
    }

    public final int a() {
        return this.a.getInt("PREFS_CHANGE_SUBSCRIPTION_FLAG", 0);
    }

    public final int b() {
        return this.a.getInt("LAST_APP_VERSION", 0);
    }

    public final boolean c() {
        return this.a.getBoolean("LOCATION_PREFPERMISSION_FLAG", false);
    }

    public final int d() {
        return this.a.getInt("PREFS_LIBRARY_ACTIVE_BOOK_ID", -1);
    }

    public final void e(int i) {
        this.a.edit().putInt("PREFS_CHANGE_SUBSCRIPTION_FLAG", i).apply();
    }

    public final void f(int i, String str) {
        this.a.edit().putString(i + "_PREFS_DIRECT_Msg", str).apply();
    }

    public final void g(int i) {
        this.a.edit().putInt("LAST_APP_VERSION", i).apply();
    }

    public final void h(int i) {
        this.a.edit().putInt("PREFS_LIBRARY_ACTIVE_BOOK_ID", i).apply();
    }

    public final void i() {
        this.a.edit().putInt("PROFILE_IMAGE_UPLOAD_STATE", 0).apply();
    }

    public final void j(int i) {
        this.a.edit().putInt("PREFS_VIEW_TYPE_ID", i).apply();
    }

    public final void k(String str, int i) {
        this.a.edit().putInt(str, i).apply();
    }

    public final void l() {
        z6.b(this.a, "NEW_FEATURES_INDICATOR", true);
    }

    public final void m(String str, boolean z) {
        this.a.edit().putBoolean(str + "PERMISSION_FLAG", z).apply();
    }
}
