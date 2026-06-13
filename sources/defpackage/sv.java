package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.ImageView;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class sv extends ViewDataBinding {

    @NonNull
    public final ImageView a;

    @NonNull
    public final TextView b;

    @Bindable
    public n22 c;

    public sv(Object obj, View view, ImageView imageView, TextView textView) {
        super(obj, view, 0);
        this.a = imageView;
        this.b = textView;
    }
}
