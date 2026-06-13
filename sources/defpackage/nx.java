package defpackage;

import android.os.Handler;
import android.view.View;
import com.google.android.gms.maps.model.LatLng;
import ir.mservices.mybook.adapters.MyCategoriesListAdapter;
import ir.mservices.mybook.adapters.a;
import ir.mservices.mybook.checkInBox.a;
import ir.mservices.mybook.core.MainActivity;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nx implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nx(Object obj, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<ir.mservices.mybook.checkInBox.a$a>] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList, java.util.List<hy>] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList, java.util.List<hy>] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList, java.util.List<hy>] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                final a aVar = (a) this.c;
                final int i = this.b;
                if (!aVar.i) {
                    aVar.i = true;
                    int itemViewType = aVar.getItemViewType(i);
                    if (itemViewType == 0) {
                        if (((hy) aVar.c.get(i)).children != null) {
                            if (aVar.d.size() == 0) {
                                int iE = aVar.a.g.e();
                                String str = ((hy) aVar.c.get(i)).title;
                                g51 g51Var = l.g;
                                if (g51Var != null) {
                                    g51Var.c("tg_main_category_item", ze.c("user_id", iE, "Title", str));
                                }
                            }
                            aVar.d.push(Integer.valueOf(((MyCategoriesListAdapter) aVar).l.getFirstVisiblePosition()));
                            aVar.i(i, new Runnable() { // from class: ox
                                /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<hy>] */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    a aVar2 = aVar;
                                    aVar2.e((hy) aVar2.c.get(i));
                                    aVar2.f(0);
                                    aVar2.e = true;
                                    aVar2.i = false;
                                    new Handler().post(new lu1(aVar2, 1));
                                }
                            }, true);
                        } else {
                            aVar.i = false;
                            ((MainActivity) ((MyCategoriesListAdapter) aVar).k).H(((hy) aVar.c.get(i)).getDestination());
                        }
                    } else if (itemViewType == 3) {
                        aVar.i = false;
                        aVar.c();
                        aVar.d();
                        aVar.a.j.d(new gt2(2));
                    } else {
                        aVar.i = false;
                    }
                    break;
                }
                break;
            default:
                n00 n00Var = (n00) this.c;
                int i2 = this.b;
                if (n00Var.j != null) {
                    ir.mservices.mybook.checkInBox.a aVarA = ir.mservices.mybook.checkInBox.a.a();
                    LatLng latLng = n00Var.j;
                    aVarA.getClass();
                    Iterator it = ir.mservices.mybook.checkInBox.a.b.iterator();
                    while (it.hasNext()) {
                        ((a.InterfaceC0145a) it.next()).x(latLng, i2);
                    }
                }
                break;
        }
    }
}
