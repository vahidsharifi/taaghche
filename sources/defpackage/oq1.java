package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.DiffUtil;

/* JADX INFO: loaded from: classes3.dex */
public final class oq1 extends ek {
    public static final DiffUtil.ItemCallback<x42> c = new a();

    public static final class a extends DiffUtil.ItemCallback<x42> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(x42 x42Var, x42 x42Var2) {
            x42 x42Var3 = x42Var;
            x42 x42Var4 = x42Var2;
            kb.f(x42Var3, "oldItem");
            kb.f(x42Var4, "newItem");
            Object obj = x42Var3.a;
            if (!(obj instanceof jp) || !(x42Var4.a instanceof jp)) {
                return false;
            }
            kb.d(obj, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.BookWrapper");
            int id = ((jp) obj).getId();
            Object obj2 = x42Var4.a;
            kb.d(obj2, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.BookWrapper");
            return id == ((jp) obj2).getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(x42 x42Var, x42 x42Var2) {
            x42 x42Var3 = x42Var;
            x42 x42Var4 = x42Var2;
            kb.f(x42Var3, "oldItem");
            kb.f(x42Var4, "newItem");
            Object obj = x42Var3.a;
            if (!(obj instanceof jp) || !(x42Var4.a instanceof jp)) {
                return false;
            }
            kb.d(obj, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.BookWrapper");
            int id = ((jp) obj).getId();
            Object obj2 = x42Var4.a;
            kb.d(obj2, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.BookWrapper");
            return id == ((jp) obj2).getId();
        }
    }

    public oq1(Context context, hs1 hs1Var) {
        super(context, hs1Var, c);
    }
}
