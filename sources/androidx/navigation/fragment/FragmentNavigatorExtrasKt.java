package androidx.navigation.fragment;

import android.view.View;
import androidx.navigation.fragment.FragmentNavigator;
import defpackage.kb;
import defpackage.qe2;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentNavigatorExtrasKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final FragmentNavigator.Extras FragmentNavigatorExtras(qe2<? extends View, String>... qe2VarArr) {
        kb.g(qe2VarArr, "sharedElements");
        FragmentNavigator.Extras.Builder builder = new FragmentNavigator.Extras.Builder();
        for (qe2<? extends View, String> qe2Var : qe2VarArr) {
            builder.addSharedElement((View) qe2Var.a, qe2Var.b);
        }
        FragmentNavigator.Extras extrasBuild = builder.build();
        kb.b(extrasBuild, "FragmentNavigator.Extras…      }\n        }.build()");
        return extrasBuild;
    }
}
