package androidx.navigation.ui;

import androidx.navigation.NavController;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import defpackage.kb;

/* JADX INFO: loaded from: classes.dex */
public final class BottomNavigationViewKt {
    public static final void setupWithNavController(BottomNavigationView bottomNavigationView, NavController navController) {
        kb.g(bottomNavigationView, "$this$setupWithNavController");
        kb.g(navController, "navController");
        NavigationUI.setupWithNavController(bottomNavigationView, navController);
    }
}
