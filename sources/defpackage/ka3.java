package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
public class ka3 {
    public static final /* synthetic */ int b = 0;
    public final String a;

    static {
        f72.b("SharedPreferencesHelper");
    }

    public ka3() {
        this.a = null;
    }

    public final void a(boolean z) {
        SharedPreferences.Editor editorClear = b().edit().clear();
        if (z) {
            editorClear.apply();
        } else {
            editorClear.commit();
        }
    }

    public final SharedPreferences b() {
        return e72.a.getSharedPreferences(this.a, 0);
    }

    public String c() {
        return b().getString("DOWNLOAD_ITEMS_ORDER", null);
    }

    public void d(String str) {
        b().edit().putString("DOWNLOAD_ITEMS_ORDER", str).apply();
    }

    public ka3(String str) {
        this.a = str;
    }
}
