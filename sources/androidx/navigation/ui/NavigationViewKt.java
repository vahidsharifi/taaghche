package androidx.navigation.ui;

import androidx.navigation.NavController;
import com.google.android.material.navigation.NavigationView;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class NavigationViewKt {
    public static final void setupWithNavController(NavigationView navigationView, NavController navController) {
        kb.g(navigationView, "$this$setupWithNavController");
        kb.g(navController, "navController");
        NavigationUI.setupWithNavController(navigationView, navController);
    }
}
