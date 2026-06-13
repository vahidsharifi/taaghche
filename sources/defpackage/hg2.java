package defpackage;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hg2<S> extends Fragment {
    public final LinkedHashSet<cc2<S>> a = new LinkedHashSet<>();

    public boolean u2(cc2<S> cc2Var) {
        return this.a.add(cc2Var);
    }
}
