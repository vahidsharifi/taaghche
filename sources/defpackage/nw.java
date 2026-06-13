package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public abstract class nw extends ViewDataBinding {

    @NonNull
    public final EditText a;

    @Bindable
    public og1 b;

    public nw(Object obj, View view, EditText editText) {
        super(obj, view, 0);
        this.a = editText;
    }
}
