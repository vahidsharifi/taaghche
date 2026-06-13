package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.taaghche.register.databinding.LoginSliderBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class qw1 extends RecyclerView.Adapter<a> {

    public final class a extends RecyclerView.ViewHolder {
        public final LoginSliderBinding a;

        public a(LoginSliderBinding loginSliderBinding) {
            super(loginSliderBinding.getRoot());
            this.a = loginSliderBinding;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        kb.f(aVar, "holder");
        LoginSliderBinding loginSliderBinding = aVar.a;
        loginSliderBinding.image.setImageDrawable(ContextCompat.getDrawable(loginSliderBinding.getRoot().getContext(), i == 0 ? R.drawable.ic_welcome_slider_1 : R.drawable.ic_welcome_slider_2));
        aVar.a.executePendingBindings();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        LoginSliderBinding loginSliderBindingInflate = LoginSliderBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        kb.e(loginSliderBindingInflate, "inflate(inflater, parent, false)");
        return new a(loginSliderBindingInflate);
    }
}
