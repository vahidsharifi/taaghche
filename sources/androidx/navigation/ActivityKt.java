package androidx.navigation;

import android.app.Activity;
import androidx.annotation.IdRes;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityKt {
    public static final NavController findNavController(Activity activity, @IdRes int i) {
        kb.g(activity, "$this$findNavController");
        NavController navControllerFindNavController = Navigation.findNavController(activity, i);
        kb.b(navControllerFindNavController, "Navigation.findNavController(this, viewId)");
        return navControllerFindNavController;
    }
}
