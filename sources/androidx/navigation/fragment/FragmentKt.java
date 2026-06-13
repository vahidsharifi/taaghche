package androidx.navigation.fragment;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentKt {
    public static final NavController findNavController(Fragment fragment) {
        kb.g(fragment, "$this$findNavController");
        NavController navControllerFindNavController = NavHostFragment.findNavController(fragment);
        kb.b(navControllerFindNavController, "NavHostFragment.findNavController(this)");
        return navControllerFindNavController;
    }
}
