package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentLibraryCategoryBinding;

/* JADX INFO: loaded from: classes2.dex */
public class a92 extends fc1 {
    public nr1 p;
    public final n70 q = new n70();

    @Override // defpackage.t42
    public final void N2(mc mcVar) {
    }

    @Override // defpackage.t42, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.p = new nr1((MainActivity) this.h);
        int i = 1;
        this.q.b(this.g.b(q3.class).a(new q00(this, i)));
        this.q.b(this.g.b(jv2.class).a(new p00(this, i)));
        this.q.b(this.g.b(v2.class).a(new cz1(this, i)));
        this.q.b(this.g.b(hv2.class).a(new yy1(this, 2)));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FragmentLibraryCategoryBinding fragmentLibraryCategoryBindingInflate = FragmentLibraryCategoryBinding.inflate(layoutInflater);
        fragmentLibraryCategoryBindingInflate.libraryCategoryListView.setAdapter((ListAdapter) this.p);
        return fragmentLibraryCategoryBindingInflate.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.q.a();
        super.onDestroy();
    }

    @Override // defpackage.t42
    public final CharSequence z2() {
        return this.h.getString(R.string.library_category);
    }
}
