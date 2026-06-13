package defpackage;

import android.app.Activity;
import androidx.annotation.MainThread;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class et4 extends LifecycleCallback {
    public final List<WeakReference<tr4<?>>> b;

    public et4(LifecycleFragment lifecycleFragment) {
        super(lifecycleFragment);
        this.b = new ArrayList();
        lifecycleFragment.addCallback("TaskOnStopCallback", this);
    }

    public static et4 b(Activity activity) {
        LifecycleFragment fragment = LifecycleCallback.getFragment(activity);
        et4 et4Var = (et4) fragment.getCallbackOrNull("TaskOnStopCallback", et4.class);
        return et4Var == null ? new et4(fragment) : et4Var;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <T> void c(tr4<T> tr4Var) {
        synchronized (this.b) {
            this.b.add(new WeakReference<>(tr4Var));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<java.lang.ref.WeakReference<tr4<?>>>] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList, java.util.List<java.lang.ref.WeakReference<tr4<?>>>] */
    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    @MainThread
    public final void onStop() {
        synchronized (this.b) {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                tr4 tr4Var = (tr4) ((WeakReference) it.next()).get();
                if (tr4Var != null) {
                    tr4Var.zzc();
                }
            }
            this.b.clear();
        }
    }
}
