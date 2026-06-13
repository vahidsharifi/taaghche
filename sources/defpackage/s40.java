package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.facebook.c;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class s40 {

    public static class a implements View.OnClickListener {
        public kt0 a;
        public WeakReference<View> b;
        public WeakReference<View> c;

        @Nullable
        public View.OnClickListener d;
        public boolean e;

        public a(kt0 kt0Var, View view, View view2) {
            this.e = false;
            if (view2 == null) {
                return;
            }
            this.d = du3.e(view2);
            this.a = kt0Var;
            this.b = new WeakReference<>(view2);
            this.c = new WeakReference<>(view);
            this.e = true;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener onClickListener = this.d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            if (this.c.get() == null || this.b.get() == null) {
                return;
            }
            s40.a(this.a, this.c.get(), this.b.get());
        }
    }

    public static class b implements AdapterView.OnItemClickListener {
        public kt0 a;
        public WeakReference<AdapterView> b;
        public WeakReference<View> c;

        @Nullable
        public AdapterView.OnItemClickListener d;
        public boolean e;

        public b(kt0 kt0Var, View view, AdapterView adapterView) {
            this.e = false;
            if (adapterView == null) {
                return;
            }
            this.d = adapterView.getOnItemClickListener();
            this.a = kt0Var;
            this.b = new WeakReference<>(adapterView);
            this.c = new WeakReference<>(view);
            this.e = true;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            AdapterView.OnItemClickListener onItemClickListener = this.d;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i, j);
            }
            if (this.c.get() == null || this.b.get() == null) {
                return;
            }
            s40.a(this.a, this.c.get(), this.b.get());
        }
    }

    public static void a(kt0 kt0Var, View view, View view2) {
        String str = kt0Var.a;
        Bundle bundleB = x40.b(kt0Var, view, view2);
        if (bundleB.containsKey("_valueToSum")) {
            bundleB.putDouble("_valueToSum", tb.c(bundleB.getString("_valueToSum")));
        }
        bundleB.putString("_is_fb_codeless", "1");
        c.b().execute(new r40(str, bundleB));
    }
}
