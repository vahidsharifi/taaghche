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
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemRulesBinding extends ViewDataBinding {

    @NonNull
    public final TextView description;

    @NonNull
    public final LinearLayout subRules;

    @NonNull
    public final TextView title;

    public ItemRulesBinding(Object obj, View view, int i, TextView textView, LinearLayout linearLayout, TextView textView2) {
        super(obj, view, i);
        this.description = textView;
        this.subRules = linearLayout;
        this.title = textView2;
    }

    public static ItemRulesBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemRulesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemRulesBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemRulesBinding) ViewDataBinding.bind(obj, view, R.layout.item_rules);
    }

    @NonNull
    @Deprecated
    public static ItemRulesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemRulesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_rules, viewGroup, z, obj);
    }

    @NonNull
    public static ItemRulesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemRulesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemRulesBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_rules, null, false, obj);
    }
}
