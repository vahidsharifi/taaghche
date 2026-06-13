package defpackage;

import android.content.Context;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class t21 {

    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        Set<Boolean> g();
    }

    public static boolean a(Context context) {
        Set<Boolean> setG = ((a) cr0.a(context, a.class)).g();
        y53.b(setG.size() <= 1, "Cannot bind the flag @DisableFragmentGetContextFix more than once.", new Object[0]);
        if (setG.isEmpty()) {
            return true;
        }
        return setG.iterator().next().booleanValue();
    }
}
