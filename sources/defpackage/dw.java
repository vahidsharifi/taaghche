package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class dw extends ViewDataBinding {

    @NonNull
    public final TextView a;

    @Bindable
    public Object b;

    public dw(Object obj, View view, TextView textView) {
        super(obj, view, 0);
        this.a = textView;
    }
}
