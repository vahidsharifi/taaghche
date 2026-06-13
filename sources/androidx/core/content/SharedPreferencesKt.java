package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import defpackage.jq3;
import defpackage.kb;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesKt {
    @SuppressLint({"ApplySharedPref"})
    public static final void edit(SharedPreferences sharedPreferences, boolean z, y31<? super SharedPreferences.Editor, jq3> y31Var) {
        kb.f(sharedPreferences, "<this>");
        kb.f(y31Var, "action");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        kb.e(editorEdit, "editor");
        y31Var.invoke(editorEdit);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    public static /* synthetic */ void edit$default(SharedPreferences sharedPreferences, boolean z, y31 y31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        kb.f(sharedPreferences, "<this>");
        kb.f(y31Var, "action");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        kb.e(editorEdit, "editor");
        y31Var.invoke(editorEdit);
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }
}
