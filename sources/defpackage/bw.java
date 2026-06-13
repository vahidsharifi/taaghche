package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class bw extends ViewDataBinding {

    @NonNull
    public final TextView a;

    @NonNull
    public final TextView b;

    @NonNull
    public final TextView c;

    @Bindable
    public mh d;

    public bw(Object obj, View view, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, 0);
        this.a = textView;
        this.b = textView2;
        this.c = textView3;
    }
}
