package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class bx extends ViewDataBinding {

    @NonNull
    public final TextView a;

    @Bindable
    public String b;

    public bx(Object obj, View view, TextView textView) {
        super(obj, view, 0);
        this.a = textView;
    }
}
