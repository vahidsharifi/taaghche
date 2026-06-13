package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import carbon.widget.AutoCompleteEditText;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class dd<VH extends RecyclerView.ViewHolder, I> extends t2<VH, I> implements AutoCompleteEditText.a<I> {
    public I[] a;

    public dd() {
        new HashMap();
        this.a = (I[]) new Object[0];
    }

    @Override // carbon.widget.AutoCompleteEditText.a
    public final String[] a(int i) {
        return new String[]{getItem(i).toString()};
    }

    public abstract I getItem(int i);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }
}
