package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
public abstract class ItemInvitationRooyeshBinding extends ViewDataBinding {

    @NonNull
    public final FrameLayout carbonLayout;

    @NonNull
    public final ImageView imgLeaf;

    @Bindable
    public jl1 mPrize;

    @NonNull
    public final TextView txtAddLeaf;

    @NonNull
    public final TextView txtDescription;

    @NonNull
    public final TextView txtPrizeTitle;

    @NonNull
    public final TextView txtPrizeValue;

    public ItemInvitationRooyeshBinding(Object obj, View view, int i, FrameLayout frameLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.carbonLayout = frameLayout;
        this.imgLeaf = imageView;
        this.txtAddLeaf = textView;
        this.txtDescription = textView2;
        this.txtPrizeTitle = textView3;
        this.txtPrizeValue = textView4;
    }

    public static ItemInvitationRooyeshBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemInvitationRooyeshBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public jl1 getPrize() {
        return this.mPrize;
    }

    public abstract void setPrize(@Nullable jl1 jl1Var);

    @Deprecated
    public static ItemInvitationRooyeshBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemInvitationRooyeshBinding) ViewDataBinding.bind(obj, view, R.layout.item_invitation_rooyesh);
    }

    @NonNull
    @Deprecated
    public static ItemInvitationRooyeshBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemInvitationRooyeshBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_invitation_rooyesh, viewGroup, z, obj);
    }

    @NonNull
    public static ItemInvitationRooyeshBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemInvitationRooyeshBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemInvitationRooyeshBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_invitation_rooyesh, null, false, obj);
    }
}
