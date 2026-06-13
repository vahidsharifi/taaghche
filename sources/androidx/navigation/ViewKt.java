package androidx.navigation;

import android.view.View;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class ViewKt {
    public static final NavController findNavController(View view) {
        kb.g(view, "$this$findNavController");
        NavController navControllerFindNavController = Navigation.findNavController(view);
        kb.b(navControllerFindNavController, "Navigation.findNavController(this)");
        return navControllerFindNavController;
    }
}
