package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.presentation.actionbar.CheckInActionbar;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentCheckInListBinding extends ViewDataBinding {

    @NonNull
    public final CheckInActionbar actionBar;

    @NonNull
    public final RecyclerView recycler;

    public FragmentCheckInListBinding(Object obj, View view, int i, CheckInActionbar checkInActionbar, RecyclerView recyclerView) {
        super(obj, view, i);
        this.actionBar = checkInActionbar;
        this.recycler = recyclerView;
    }

    public static FragmentCheckInListBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentCheckInListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentCheckInListBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentCheckInListBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_check_in_list);
    }

    @NonNull
    @Deprecated
    public static FragmentCheckInListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentCheckInListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_check_in_list, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentCheckInListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentCheckInListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentCheckInListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_check_in_list, null, false, obj);
    }
}
