package defpackage;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.c;

/* JADX INFO: loaded from: classes.dex */
public final class ws implements View.OnClickListener {

    @Nullable
    public View.OnClickListener a;
    public String b;
    public boolean c;

    public ws(View view, String str) {
        this.c = false;
        this.a = du3.e(view);
        this.b = str;
        this.c = true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        c.b().execute(new vs(view, this.b));
    }
}
