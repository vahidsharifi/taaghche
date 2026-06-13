package defpackage;

import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class aj0 {

    public interface a {
        c a();
    }

    public interface b {
        c a();
    }

    public static final class c {
        public final Set<String> a;
        public final mu3 b;

        public c(Set<String> set, mu3 mu3Var) {
            this.a = set;
            this.b = mu3Var;
        }
    }

    public static ViewModelProvider.Factory a(ComponentActivity componentActivity, ViewModelProvider.Factory factory) {
        c cVarA = ((a) je0.p(componentActivity, a.class)).a();
        cVarA.getClass();
        if (componentActivity.getIntent() != null) {
            componentActivity.getIntent().getExtras();
        }
        Set<String> set = cVarA.a;
        factory.getClass();
        return new v91(set, factory, cVarA.b);
    }

    public static ViewModelProvider.Factory b(Fragment fragment, ViewModelProvider.Factory factory) {
        c cVarA = ((b) je0.p(fragment, b.class)).a();
        cVarA.getClass();
        fragment.getArguments();
        Set<String> set = cVarA.a;
        factory.getClass();
        return new v91(set, factory, cVarA.b);
    }
}
