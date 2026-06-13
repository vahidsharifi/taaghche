package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.analytics.FirebaseAnalytics;
import ir.mservices.mybook.core.MainActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ym extends kx {
    public final MainActivity h;
    public ArrayList<jp> i;
    public pk0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym(MainActivity mainActivity, ArrayList<jp> arrayList, pk0 pk0Var) {
        super(mainActivity);
        kb.f(arrayList, qs1.COL_BOOKS);
        this.h = mainActivity;
        this.i = arrayList;
        this.j = pk0Var;
    }

    @Override // defpackage.wi
    public final int b(RecyclerView recyclerView) {
        kb.f(recyclerView, "recyclerView");
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(0);
        return (viewHolderFindViewHolderForAdapterPosition == null || !(viewHolderFindViewHolderForAdapterPosition instanceof dk3)) ? (viewHolderFindViewHolderForAdapterPosition == null || !(viewHolderFindViewHolderForAdapterPosition instanceof je)) ? qk2.c(20.0f, this.h) : qk2.p(((je) viewHolderFindViewHolderForAdapterPosition).q.bookDetailsAudioMainButton).b : qk2.p(((dk3) viewHolderFindViewHolderForAdapterPosition).r.bookDetailsBuyOriginTextBtn).b;
    }

    @Override // defpackage.wi
    public final int c(Context context) {
        return qk2.c(15.0f, context);
    }

    @Override // defpackage.wi
    public RecyclerView.Adapter<RecyclerView.ViewHolder> d(int i) {
        return s() && i == this.i.size() ? new jn(this.h, this.j) : new um(this.h, this.i.get(i));
    }

    @Override // defpackage.wi
    public final int e(Context context) {
        return qk3.b().S1(context);
    }

    @Override // defpackage.wi
    public final int f() {
        return !s() ? this.i.size() : this.i.size() + 1;
    }

    @Override // defpackage.wi
    public final int g(Context context) {
        return qk3.b().I1(context);
    }

    @Override // defpackage.wi
    public final View.OnClickListener h(Context context) {
        return new ul3(this, 3);
    }

    @Override // defpackage.wi
    public final void l(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        if (adapter instanceof um) {
            um umVar = (um) adapter;
            if (umVar.a.f.a.getBoolean("PREFS_BD_SWIPE_VIEW_FLAG", false)) {
                z6.b(umVar.a.f.a, "PREFS_BD_SWIPE_VIEW_FLAG", false);
                return;
            }
            String title = umVar.e.getTitle();
            String str = umVar.e.isAudioBook() ? "Audio" : "Text";
            int id = umVar.e.getId();
            int i = umVar.a.e.d().id;
            xm xmVar = da.e;
            if (xmVar != null) {
                Bundle bundleD = xmVar.d(id, i, str);
                bundleD.putString("title", title);
                xmVar.c("bd_swipe_view", bundleD);
            }
        }
    }

    @Override // defpackage.wi
    public void m(int i, View view) {
        if (s() && i == this.i.size()) {
            return;
        }
        Object tag = view.getTag();
        kb.d(tag, "null cannot be cast to non-null type ir.mservices.mybook.fragments.bookDetails.viewHolders.BookDetailsActionbarViewHolder");
        ((sm) tag).b(this.i.get(i));
    }

    @Override // defpackage.wi
    public final void n(int i, int i2) {
        ArrayList arrayList;
        String str;
        if (i == -1 || i2 != 0) {
            return;
        }
        jp jpVar = this.i.get(i - (s() ? 1 : 0));
        kb.e(jpVar, "books[position - (if (ha…inationCard()) 1 else 0)]");
        jp jpVar2 = jpVar;
        String title = jpVar2.getTitle();
        String str2 = "Audio";
        String str3 = jpVar2.isAudioBook() ? "Audio" : "Text";
        int id = jpVar2.getId();
        int iE = this.h.e.e();
        xm xmVar = da.e;
        if (xmVar != null) {
            Bundle bundleD = xmVar.d(id, iE, str3);
            bundleD.putString("title", title);
            xmVar.c("bd_open", bundleD);
        }
        if (jpVar2.getCategories() != null) {
            ArrayList<hy> categories = jpVar2.getCategories();
            kb.e(categories, "bookWrapper.categories");
            arrayList = new ArrayList(g50.s(categories, 10));
            for (hy hyVar : categories) {
                arrayList.add(hyVar != null ? hyVar.title : null);
            }
        } else {
            arrayList = new ArrayList();
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.addAll(arrayList);
        if (jpVar2.isAudioBook()) {
            str = str2;
        } else if (jpVar2.getHasPhysicalEdition()) {
            str2 = "Text physical";
            str = str2;
        } else {
            str = "Text";
        }
        String strValueOf = String.valueOf(jpVar2.getId());
        String title2 = jpVar2.getTitle();
        String publisher = jpVar2.getPublisher();
        double price = jpVar2.getPrice();
        double price2 = jpVar2.getPrice();
        String strValueOf2 = String.valueOf(this.h.e.d().id);
        cp0 cp0Var = t81.b;
        if (cp0Var != null) {
            cp0Var.b(FirebaseAnalytics.Event.VIEW_ITEM, cp0Var.e(arrayList2, strValueOf, title2, publisher, str, price, price2), strValueOf2);
        }
    }

    @Override // defpackage.wi
    public final void o(RecyclerView.Adapter adapter) {
        if (adapter instanceof um) {
            ((um) adapter).c();
        }
    }

    @Override // defpackage.wi
    public final View p() {
        MainActivity mainActivity = this.h;
        sm smVar = new sm(mainActivity, mainActivity.a, mainActivity.f, mainActivity.c, mainActivity.i);
        smVar.c.getRoot().setTag(smVar);
        View root = smVar.c.getRoot();
        kb.e(root, "actionbarViewHolder.rootView");
        return root;
    }

    @Override // defpackage.wi
    public final void q(RecyclerView recyclerView) {
        kb.f(recyclerView, "recyclerView");
    }

    public final boolean s() {
        pk0 pk0Var = this.j;
        if (pk0Var != null) {
            if (!(pk0Var != null && pk0Var.type == 0)) {
                return true;
            }
        }
        return false;
    }
}
