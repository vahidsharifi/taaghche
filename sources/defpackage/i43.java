package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.DiffUtil;

/* JADX INFO: loaded from: classes3.dex */
public final class i43 extends ek {
    public static final DiffUtil.ItemCallback<x42> c = new a();

    public static final class a extends DiffUtil.ItemCallback<x42> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(x42 x42Var, x42 x42Var2) {
            kb.f(x42Var, "oldItem");
            kb.f(x42Var2, "newItem");
            return false;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(x42 x42Var, x42 x42Var2) {
            kb.f(x42Var, "oldItem");
            kb.f(x42Var2, "newItem");
            return false;
        }
    }

    public i43(Context context, k43 k43Var) {
        super(context, k43Var, c);
    }
}
