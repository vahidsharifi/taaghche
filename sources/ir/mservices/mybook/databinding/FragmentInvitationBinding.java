package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import ir.mservices.mybook.R;
import ir.mservices.mybook.invitation.main.InvitationViewModel;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentInvitationBinding extends ViewDataBinding {

    @NonNull
    public final View divider;

    @Bindable
    public InvitationViewModel mViewModel;

    @NonNull
    public final TabLayout tabLayout;

    @NonNull
    public final ViewPager2 viewPager;

    public FragmentInvitationBinding(Object obj, View view, int i, View view2, TabLayout tabLayout, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.divider = view2;
        this.tabLayout = tabLayout;
        this.viewPager = viewPager2;
    }

    public static FragmentInvitationBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentInvitationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public InvitationViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(@Nullable InvitationViewModel invitationViewModel);

    @Deprecated
    public static FragmentInvitationBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentInvitationBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_invitation);
    }

    @NonNull
    @Deprecated
    public static FragmentInvitationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentInvitationBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_invitation, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentInvitationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentInvitationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentInvitationBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_invitation, null, false, obj);
    }
}
