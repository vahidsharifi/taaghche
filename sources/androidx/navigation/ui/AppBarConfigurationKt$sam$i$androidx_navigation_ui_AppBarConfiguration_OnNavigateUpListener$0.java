package androidx.navigation.ui;

import androidx.navigation.ui.AppBarConfiguration;
import defpackage.kb;
import defpackage.w31;

/* JADX INFO: loaded from: classes.dex */
public final class AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0 implements AppBarConfiguration.OnNavigateUpListener {
    private final /* synthetic */ w31 function;

    public AppBarConfigurationKt$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(w31 w31Var) {
        this.function = w31Var;
    }

    @Override // androidx.navigation.ui.AppBarConfiguration.OnNavigateUpListener
    public final /* synthetic */ boolean onNavigateUp() {
        Object objInvoke = this.function.invoke();
        kb.b(objInvoke, "invoke(...)");
        return ((Boolean) objInvoke).booleanValue();
    }
}
