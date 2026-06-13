package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import carbon.widget.ImageView;
import carbon.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class xv extends ViewDataBinding {

    @NonNull
    public final ImageView a;

    @NonNull
    public final TextView b;

    @NonNull
    public final AppCompatRatingBar c;

    @NonNull
    public final TextView d;

    @NonNull
    public final TextView e;

    @Bindable
    public lh f;

    public xv(Object obj, View view, ImageView imageView, TextView textView, AppCompatRatingBar appCompatRatingBar, TextView textView2, TextView textView3) {
        super(obj, view, 0);
        this.a = imageView;
        this.b = textView;
        this.c = appCompatRatingBar;
        this.d = textView2;
        this.e = textView3;
    }
}
