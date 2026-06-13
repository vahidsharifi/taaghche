package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.SearchEditText;

/* JADX INFO: loaded from: classes.dex */
public abstract class rw extends ViewDataBinding {

    @NonNull
    public final SearchEditText a;

    @Bindable
    public qg1 b;

    public rw(Object obj, View view, SearchEditText searchEditText) {
        super(obj, view, 0);
        this.a = searchEditText;
    }
}
