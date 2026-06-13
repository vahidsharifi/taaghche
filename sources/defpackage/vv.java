package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class vv extends ViewDataBinding {

    @NonNull
    public final TextView a;

    @Bindable
    public kh b;

    public vv(Object obj, View view, TextView textView) {
        super(obj, view, 0);
        this.a = textView;
    }
}
