package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class ma3 {

    @SuppressLint({"StaticFieldLeak"})
    public static Context a;
    public static SharedPreferences b;

    public static boolean a(@NonNull String str, boolean z) {
        return b.getBoolean(str, z);
    }

    public static void b(@NonNull String str) {
        SharedPreferences.Editor editorEdit = b.edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }
}
