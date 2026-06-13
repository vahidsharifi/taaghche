package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.CheckBox;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class jw extends ViewDataBinding {

    @NonNull
    public final CheckBox a;

    @NonNull
    public final TextView b;

    @Bindable
    public g00 c;

    public jw(Object obj, View view, CheckBox checkBox, TextView textView) {
        super(obj, view, 0);
        this.a = checkBox;
        this.b = textView;
    }
}
