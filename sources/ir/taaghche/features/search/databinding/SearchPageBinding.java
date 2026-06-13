package ir.taaghche.features.search.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import carbon.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SearchPageBinding extends ViewDataBinding {

    @NonNull
    public final AppBarLayout appbar;

    @NonNull
    public final RelativeLayout bottomLayout;

    @NonNull
    public final RecyclerView categoryRCV;

    @NonNull
    public final ConstraintLayout csvLibrary;

    @NonNull
    public final CollapsingToolbarLayout indexCollapsingLayout;

    @NonNull
    public final TextView itemBoxHeaderTitle;

    @NonNull
    public final androidx.recyclerview.widget.RecyclerView libraryRCV;

    @NonNull
    public final CoordinatorLayout mainContent;

    @NonNull
    public final androidx.recyclerview.widget.RecyclerView searchRCV;

    @NonNull
    public final android.widget.TextView tagTitle;

    public SearchPageBinding(Object obj, View view, int i, AppBarLayout appBarLayout, RelativeLayout relativeLayout, RecyclerView recyclerView, ConstraintLayout constraintLayout, CollapsingToolbarLayout collapsingToolbarLayout, TextView textView, androidx.recyclerview.widget.RecyclerView recyclerView2, CoordinatorLayout coordinatorLayout, androidx.recyclerview.widget.RecyclerView recyclerView3, android.widget.TextView textView2) {
        super(obj, view, i);
        this.appbar = appBarLayout;
        this.bottomLayout = relativeLayout;
        this.categoryRCV = recyclerView;
        this.csvLibrary = constraintLayout;
        this.indexCollapsingLayout = collapsingToolbarLayout;
        this.itemBoxHeaderTitle = textView;
        this.libraryRCV = recyclerView2;
        this.mainContent = coordinatorLayout;
        this.searchRCV = recyclerView3;
        this.tagTitle = textView2;
    }

    public static SearchPageBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static SearchPageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static SearchPageBinding bind(@NonNull View view, @Nullable Object obj) {
        return (SearchPageBinding) ViewDataBinding.bind(obj, view, R.layout.search_page);
    }

    @NonNull
    @Deprecated
    public static SearchPageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (SearchPageBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.search_page, viewGroup, z, obj);
    }

    @NonNull
    public static SearchPageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static SearchPageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (SearchPageBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.search_page, null, false, obj);
    }
}
