package defpackage;

import android.content.Context;
import androidx.preference.PreferenceManager;

/* JADX INFO: loaded from: classes3.dex */
public final class c51 {
    public static String a(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString("token", "");
    }
}
