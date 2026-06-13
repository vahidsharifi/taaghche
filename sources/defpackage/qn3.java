package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.databinding.ItemProfileTransactionBinding;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class qn3 extends RecyclerView.ViewHolder {
    public static final a d = new a();
    public final ItemProfileTransactionBinding a;
    public nn3 b;
    public Context c;

    public static final class a {
    }

    public qn3(ItemProfileTransactionBinding itemProfileTransactionBinding, nn3 nn3Var, Context context) {
        super(itemProfileTransactionBinding.getRoot());
        this.a = itemProfileTransactionBinding;
        this.b = nn3Var;
        this.c = context;
    }

    @SuppressLint({"SimpleDateFormat"})
    public final void a(TextView textView, int i, String str) {
        textView.setCompoundDrawablePadding(16);
        textView.setText(str);
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, AppCompatResources.getDrawable(this.c, i), (Drawable) null);
    }
}
