package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.FloatingActionButton;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class ov extends ViewDataBinding {

    @NonNull
    public final FloatingActionButton a;

    @NonNull
    public final TextView b;

    @Bindable
    public n22 c;

    public ov(Object obj, View view, FloatingActionButton floatingActionButton, TextView textView) {
        super(obj, view, 0);
        this.a = floatingActionButton;
        this.b = textView;
    }
}
