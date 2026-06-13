package ir.mservices.mybook.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;
import ir.mservices.mybook.invitation.link.InvitationLinkViewModel;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.components.TextWithIcon;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.mservices.presentation.views.SquareImageView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentInvitationLinkBinding extends ViewDataBinding {

    @NonNull
    public final ButtonWithLoading btnInvite;

    @Nullable
    public final Guideline guideline5;

    @Nullable
    public final Guideline guideline6;

    @Nullable
    public final Guideline guideline7;

    @NonNull
    public final SquareImageView imgInvitation;

    @Bindable
    public InvitationLinkViewModel mViewModel;

    @Nullable
    public final ConstraintLayout main;

    @NonNull
    public final LProgressWheel progress;

    @NonNull
    public final TextWithIcon txtCopy;

    @NonNull
    public final TextView txtDescription;

    @NonNull
    public final TextView txtLink;

    @NonNull
    public final TextView txtTitle;

    public FragmentInvitationLinkBinding(Object obj, View view, int i, ButtonWithLoading buttonWithLoading, Guideline guideline, Guideline guideline2, Guideline guideline3, SquareImageView squareImageView, ConstraintLayout constraintLayout, LProgressWheel lProgressWheel, TextWithIcon textWithIcon, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.btnInvite = buttonWithLoading;
        this.guideline5 = guideline;
        this.guideline6 = guideline2;
        this.guideline7 = guideline3;
        this.imgInvitation = squareImageView;
        this.main = constraintLayout;
        this.progress = lProgressWheel;
        this.txtCopy = textWithIcon;
        this.txtDescription = textView;
        this.txtLink = textView2;
        this.txtTitle = textView3;
    }

    public static FragmentInvitationLinkBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentInvitationLinkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public InvitationLinkViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setViewModel(@Nullable InvitationLinkViewModel invitationLinkViewModel);

    @Deprecated
    public static FragmentInvitationLinkBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentInvitationLinkBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_invitation_link);
    }

    @NonNull
    @Deprecated
    public static FragmentInvitationLinkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentInvitationLinkBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_invitation_link, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentInvitationLinkBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentInvitationLinkBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentInvitationLinkBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_invitation_link, null, false, obj);
    }
}
