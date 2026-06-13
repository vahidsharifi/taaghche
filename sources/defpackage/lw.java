package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.DropDown;

/* JADX INFO: loaded from: classes.dex */
public abstract class lw extends ViewDataBinding {

    @NonNull
    public final DropDown a;

    @Bindable
    public ng1 b;

    public lw(Object obj, View view, DropDown dropDown) {
        super(obj, view, 0);
        this.a = dropDown;
    }
}
