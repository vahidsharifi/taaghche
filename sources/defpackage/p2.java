package defpackage;

import androidx.activity.ComponentActivity;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

/* JADX INFO: loaded from: classes2.dex */
public final class p2 implements i51<m2> {
    public final ViewModelProvider a;

    @Nullable
    public volatile m2 b;
    public final Object c = new Object();

    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        n2 k();
    }

    public static final class b extends ViewModel {
        public final m2 a;

        public b(m2 m2Var) {
            this.a = m2Var;
        }

        @Override // androidx.lifecycle.ViewModel
        public final void onCleared() {
            super.onCleared();
            ((gy2) ((c) je0.p(this.a, c.class)).a()).a();
        }
    }

    public interface c {
        q2 a();
    }

    public p2(ComponentActivity componentActivity) {
        this.a = new ViewModelProvider(componentActivity, new o2(componentActivity));
    }

    @Override // defpackage.i51
    public final m2 i() {
        if (this.b == null) {
            synchronized (this.c) {
                if (this.b == null) {
                    this.b = ((b) this.a.get(b.class)).a;
                }
            }
        }
        return this.b;
    }
}
