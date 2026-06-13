package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class vw extends ViewDataBinding {

    @NonNull
    public final TextView a;

    @NonNull
    public final TextView b;

    @Bindable
    public dh1 c;

    public vw(Object obj, View view, TextView textView, TextView textView2) {
        super(obj, view, 0);
        this.a = textView;
        this.b = textView2;
    }
}
