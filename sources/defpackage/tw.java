package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class tw extends ViewDataBinding {

    @NonNull
    public final TextView a;

    @Bindable
    public rg1 b;

    public tw(Object obj, View view, TextView textView) {
        super(obj, view, 0);
        this.a = textView;
    }
}
