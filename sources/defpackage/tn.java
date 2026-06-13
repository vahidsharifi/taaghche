package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tn extends RecyclerView.ViewHolder {
    public LayoutInflater a;

    public tn(@NonNull View view) {
        super(view);
        this.a = (LayoutInflater) view.getContext().getSystemService("layout_inflater");
    }
}
