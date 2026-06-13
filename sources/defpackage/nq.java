package defpackage;

import androidx.annotation.NonNull;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes2.dex */
public final class nq extends FloatingActionButton.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ BottomAppBar b;

    public class a extends FloatingActionButton.a {
        public a() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
        public final void b() {
            BottomAppBar bottomAppBar = nq.this.b;
            int i = BottomAppBar.z;
            bottomAppBar.getClass();
        }
    }

    public nq(BottomAppBar bottomAppBar, int i) {
        this.b = bottomAppBar;
        this.a = i;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.a
    public final void a(@NonNull FloatingActionButton floatingActionButton) {
        BottomAppBar bottomAppBar = this.b;
        int i = this.a;
        int i2 = BottomAppBar.z;
        floatingActionButton.setTranslationX(bottomAppBar.l(i));
        floatingActionButton.o(new a(), true);
    }
}
