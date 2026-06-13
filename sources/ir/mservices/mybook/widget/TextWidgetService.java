package ir.mservices.mybook.widget;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import defpackage.dg1;
import defpackage.ew2;
import defpackage.he0;
import defpackage.jp;
import defpackage.lw2;
import defpackage.oi3;
import defpackage.om;
import defpackage.pa;
import defpackage.pk2;
import defpackage.qk2;
import defpackage.rd1;
import defpackage.su0;
import defpackage.vr2;
import defpackage.wr2;
import defpackage.wv2;
import io.realm.l;
import ir.mservices.mybook.R;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TextWidgetService extends rd1 {
    public oi3 d;
    public om e;
    public pk2 f;

    public class a implements RemoteViewsService.RemoteViewsFactory {
        public List<jp> a = new ArrayList();
        public Context b;
        public boolean c;

        public a(Context context) {
            this.c = wv2.l() && TextWidgetService.this.d.g.d().subscriptionRemainingTime > 0;
            this.b = context;
        }

        public final List<jp> a() {
            List<jp> arrayList;
            ArrayList arrayList2 = new ArrayList();
            dg1 dg1Var = TextWidgetService.this.d.c;
            boolean z = this.c;
            he0 he0Var = (he0) dg1Var;
            synchronized (he0Var) {
                l lVarB = he0Var.a.b();
                String str = lVarB.b.c;
                try {
                    try {
                        vr2<jp> vr2VarM0 = lVarB.m0(jp.class);
                        vr2VarM0.x(jp.COL_OWNERSHIP_STATE, 0);
                        vr2VarM0.j("type", "Text");
                        vr2VarM0.h(jp.COL_PRESENT_FILE_FILTER, 1);
                        if (z) {
                            vr2VarM0.x(jp.COL_OWNERSHIP_STATE, 0);
                        } else {
                            vr2VarM0.h(jp.COL_OWNERSHIP_STATE, 10);
                        }
                        wr2<jp> wr2VarV = he0Var.V(2, vr2VarM0);
                        if (wr2VarV.size() <= 0) {
                            arrayList = new ArrayList();
                            lVarB.close();
                        } else {
                            arrayList = lVarB.a0(wr2VarV.subList(0, Math.min(wr2VarV.size(), 50)));
                            lVarB.close();
                        }
                    } catch (Exception e) {
                        pa.d(e);
                        pa.i(e);
                        e.printStackTrace();
                        arrayList = new ArrayList();
                    }
                } finally {
                    lVarB.close();
                }
            }
            for (jp jpVar : arrayList) {
                if (((TextWidgetService.this.f.d() == jpVar.getId()) && this.c) || !jpVar.isBorrowed()) {
                    arrayList2.add(jpVar);
                }
            }
            return arrayList2;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<jp>] */
        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getCount() {
            return this.a.size();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final RemoteViews getLoadingView() {
            return new RemoteViews(this.b.getPackageName(), R.layout.text_book_widget_item);
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<jp>] */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList, java.util.List<jp>] */
        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final RemoteViews getViewAt(int i) {
            Bitmap bitmap;
            RemoteViews remoteViews = new RemoteViews(this.b.getPackageName(), R.layout.text_book_widget_item);
            if (this.a.isEmpty()) {
                return remoteViews;
            }
            jp jpVar = (jp) this.a.get(i);
            Uri uriB = TextWidgetService.this.e.b(false, jpVar.getId(), jpVar.getCoverUri());
            try {
                if (uriB.toString().startsWith("/") || uriB.toString().startsWith("file:/")) {
                    ew2<Bitmap> ew2VarB = qk2.f(this.b).b();
                    ew2VarB.K = new File(uriB.toString());
                    ew2VarB.M = true;
                    lw2 lw2Var = new lw2(this.b.getResources().getDimensionPixelSize(R.dimen.widget_book_item_width), this.b.getResources().getDimensionPixelSize(R.dimen.widget_book_item_height));
                    ew2VarB.A(lw2Var, lw2Var, ew2VarB, su0.b);
                    bitmap = (Bitmap) lw2Var.get();
                } else {
                    ew2<Bitmap> ew2VarB2 = qk2.f(this.b).b();
                    ew2VarB2.K = uriB;
                    ew2VarB2.M = true;
                    lw2 lw2Var2 = new lw2(this.b.getResources().getDimensionPixelSize(R.dimen.widget_book_item_width), this.b.getResources().getDimensionPixelSize(R.dimen.widget_book_item_height));
                    ew2VarB2.A(lw2Var2, lw2Var2, ew2VarB2, su0.b);
                    bitmap = (Bitmap) lw2Var2.get();
                }
                remoteViews.setImageViewBitmap(R.id.cover, bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
            Bundle bundle = new Bundle();
            bundle.putInt("ir.mservices.mybook.widget.intent.book", jpVar.getId());
            Intent intent = new Intent();
            intent.putExtras(bundle);
            remoteViews.setOnClickFillInIntent(R.id.cover, intent);
            return remoteViews;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final boolean hasStableIds() {
            return true;
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onCreate() {
            this.a = (ArrayList) a();
        }

        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDataSetChanged() {
            this.a = (ArrayList) a();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<jp>] */
        @Override // android.widget.RemoteViewsService.RemoteViewsFactory
        public final void onDestroy() {
            this.a.clear();
        }
    }

    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        return new a(getApplicationContext());
    }
}
