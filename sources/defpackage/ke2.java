package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.paging.LoadState;
import androidx.paging.LoadStateAdapter;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import ir.mservices.mybook.databinding.ItemNetworkStateBinding;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public final class ke2<T, VH extends RecyclerView.ViewHolder> extends LoadStateAdapter<a> {
    public final PagingDataAdapter<T, VH> a;

    public static final class a extends RecyclerView.ViewHolder {
        public static final C0156a c = new C0156a();
        public final ItemNetworkStateBinding a;
        public final w31<jq3> b;

        /* JADX INFO: renamed from: ke2$a$a, reason: collision with other inner class name */
        public static final class C0156a {
        }

        public a(ItemNetworkStateBinding itemNetworkStateBinding, w31<jq3> w31Var) {
            super(itemNetworkStateBinding.getRoot());
            this.a = itemNetworkStateBinding;
            this.b = w31Var;
            itemNetworkStateBinding.retryButton.setOnClickListener(new im3(this, 5));
        }
    }

    public ke2(PagingDataAdapter<T, VH> pagingDataAdapter) {
        kb.f(pagingDataAdapter, "adapter");
        this.a = pagingDataAdapter;
    }

    @Override // androidx.paging.LoadStateAdapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, LoadState loadState) {
        Throwable error;
        a aVar = (a) viewHolder;
        kb.f(aVar, "holder");
        kb.f(loadState, "loadState");
        ItemNetworkStateBinding itemNetworkStateBinding = aVar.a;
        View view = itemNetworkStateBinding.progressBar;
        kb.e(view, "progressBar");
        view.setVisibility(loadState instanceof LoadState.Loading ? 0 : 8);
        ButtonWithLoading buttonWithLoading = itemNetworkStateBinding.retryButton;
        kb.e(buttonWithLoading, "retryButton");
        boolean z = loadState instanceof LoadState.Error;
        buttonWithLoading.setVisibility(z ? 0 : 8);
        TextView textView = itemNetworkStateBinding.errorMsg;
        kb.e(textView, "errorMsg");
        String message = null;
        LoadState.Error error2 = z ? (LoadState.Error) loadState : null;
        if (error2 != null && (error = error2.getError()) != null) {
            message = error.getMessage();
        }
        textView.setVisibility(true ^ (message == null || bg3.u(message)) ? 0 : 8);
    }

    @Override // androidx.paging.LoadStateAdapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, LoadState loadState) {
        kb.f(viewGroup, "parent");
        kb.f(loadState, "loadState");
        a.C0156a c0156a = a.c;
        le2 le2Var = new le2(this);
        ItemNetworkStateBinding itemNetworkStateBindingInflate = ItemNetworkStateBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        kb.e(itemNetworkStateBindingInflate, "inflate(inflater, parent, false)");
        return new a(itemNetworkStateBindingInflate, le2Var);
    }
}
