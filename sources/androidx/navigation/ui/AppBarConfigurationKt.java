package androidx.navigation.ui;

import android.view.Menu;
import androidx.customview.widget.Openable;
import androidx.navigation.NavGraph;
import androidx.navigation.ui.AppBarConfiguration;
import defpackage.fp1;
import defpackage.kb;
import defpackage.w31;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class AppBarConfigurationKt {

    /* JADX INFO: renamed from: androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$1, reason: invalid class name */
    public static final class AnonymousClass1 extends fp1 implements w31<Boolean> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Override // defpackage.w31
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$2, reason: invalid class name */
    public static final class AnonymousClass2 extends fp1 implements w31<Boolean> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(0);
        }

        @Override // defpackage.w31
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.ui.AppBarConfigurationKt$AppBarConfiguration$3, reason: invalid class name */
    public static final class AnonymousClass3 extends fp1 implements w31<Boolean> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(0);
        }

        @Override // defpackage.w31
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return false;
        }
    }

    public static final AppBarConfiguration AppBarConfiguration(NavGraph navGraph, Openable openable, w31<Boolean> w31Var) {
        kb.g(navGraph, "navGraph");
        kb.g(w31Var, "fallbackOnNavigateUpListener");
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder(navGraph).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(w31Var)).build();
        kb.b(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        return appBarConfigurationBuild;
    }

    public static /* synthetic */ AppBarConfiguration AppBarConfiguration$default(NavGraph navGraph, Openable openable, w31 w31Var, int i, Object obj) {
        if ((i & 2) != 0) {
            openable = null;
        }
        if ((i & 4) != 0) {
            w31Var = AnonymousClass1.INSTANCE;
        }
        kb.g(navGraph, "navGraph");
        kb.g(w31Var, "fallbackOnNavigateUpListener");
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder(navGraph).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(w31Var)).build();
        kb.b(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        return appBarConfigurationBuild;
    }

    public static final AppBarConfiguration AppBarConfiguration(Menu menu, Openable openable, w31<Boolean> w31Var) {
        kb.g(menu, "topLevelMenu");
        kb.g(w31Var, "fallbackOnNavigateUpListener");
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder(menu).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(w31Var)).build();
        kb.b(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        return appBarConfigurationBuild;
    }

    public static /* synthetic */ AppBarConfiguration AppBarConfiguration$default(Menu menu, Openable openable, w31 w31Var, int i, Object obj) {
        if ((i & 2) != 0) {
            openable = null;
        }
        if ((i & 4) != 0) {
            w31Var = AnonymousClass2.INSTANCE;
        }
        kb.g(menu, "topLevelMenu");
        kb.g(w31Var, "fallbackOnNavigateUpListener");
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder(menu).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(w31Var)).build();
        kb.b(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        return appBarConfigurationBuild;
    }

    public static final AppBarConfiguration AppBarConfiguration(Set<Integer> set, Openable openable, w31<Boolean> w31Var) {
        kb.g(set, "topLevelDestinationIds");
        kb.g(w31Var, "fallbackOnNavigateUpListener");
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder(set).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(w31Var)).build();
        kb.b(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        return appBarConfigurationBuild;
    }

    public static /* synthetic */ AppBarConfiguration AppBarConfiguration$default(Set set, Openable openable, w31 w31Var, int i, Object obj) {
        if ((i & 2) != 0) {
            openable = null;
        }
        if ((i & 4) != 0) {
            w31Var = AnonymousClass3.INSTANCE;
        }
        kb.g(set, "topLevelDestinationIds");
        kb.g(w31Var, "fallbackOnNavigateUpListener");
        AppBarConfiguration appBarConfigurationBuild = new AppBarConfiguration.Builder((Set<Integer>) set).setOpenableLayout(openable).setFallbackOnNavigateUpListener(new AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(w31Var)).build();
        kb.b(appBarConfigurationBuild, "AppBarConfiguration.Buil…eUpListener)\n    .build()");
        return appBarConfigurationBuild;
    }
}
