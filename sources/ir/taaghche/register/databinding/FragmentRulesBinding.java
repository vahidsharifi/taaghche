package ir.taaghche.register.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentRulesBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout lnlRules;

    public FragmentRulesBinding(Object obj, View view, int i, LinearLayout linearLayout) {
        super(obj, view, i);
        this.lnlRules = linearLayout;
    }

    public static FragmentRulesBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentRulesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentRulesBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentRulesBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_rules);
    }

    @NonNull
    @Deprecated
    public static FragmentRulesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentRulesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_rules, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentRulesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentRulesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentRulesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_rules, null, false, obj);
    }
}
