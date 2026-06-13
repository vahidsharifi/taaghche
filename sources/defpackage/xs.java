package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.annotation.Nullable;
import com.facebook.c;

/* JADX INFO: loaded from: classes.dex */
public final class xs implements AdapterView.OnItemClickListener {

    @Nullable
    public AdapterView.OnItemClickListener a;
    public String b;
    public boolean c;

    public xs(AdapterView adapterView, String str) {
        this.c = false;
        this.a = adapterView.getOnItemClickListener();
        this.b = str;
        this.c = true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        AdapterView.OnItemClickListener onItemClickListener = this.a;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, view, i, j);
        }
        c.b().execute(new vs(view, this.b));
    }
}
