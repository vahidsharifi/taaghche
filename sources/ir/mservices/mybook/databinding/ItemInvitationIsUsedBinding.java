package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import carbon.widget.FrameLayout;
import defpackage.jl1;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ItemInvitationIsUsedBinding extends ViewDataBinding {

    @NonNull
    public final FrameLayout carbonLayout;

    @Bindable
    public jl1 mPrize;

    @NonNull
    public final TextView txtDescription;

    @NonNull
    public final TextView txtUsed;

    public ItemInvitationIsUsedBinding(Object obj, View view, int i, FrameLayout frameLayout, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.carbonLayout = frameLayout;
        this.txtDescription = textView;
        this.txtUsed = textView2;
    }

    public static ItemInvitationIsUsedBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemInvitationIsUsedBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public jl1 getPrize() {
        return this.mPrize;
    }

    public abstract void setPrize(@Nullable jl1 jl1Var);

    @Deprecated
    public static ItemInvitationIsUsedBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemInvitationIsUsedBinding) ViewDataBinding.bind(obj, view, R.layout.item_invitation_is_used);
    }

    @NonNull
    @Deprecated
    public static ItemInvitationIsUsedBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemInvitationIsUsedBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_invitation_is_used, viewGroup, z, obj);
    }

    @NonNull
    public static ItemInvitationIsUsedBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemInvitationIsUsedBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemInvitationIsUsedBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_invitation_is_used, null, false, obj);
    }
}
