package defpackage;

import android.widget.AbsListView;
import android.widget.ListView;

/* JADX INFO: loaded from: classes2.dex */
public final class ur implements AbsListView.OnScrollListener {
    public final /* synthetic */ ListView a;
    public final /* synthetic */ vr b;

    public ur(vr vrVar, ListView listView) {
        this.b = vrVar;
        this.a = listView;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    @Override // android.widget.AbsListView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onScroll(android.widget.AbsListView r7, int r8, int r9, int r10) {
        /*
            r6 = this;
            vr r7 = r6.b
            androidx.recyclerview.widget.LinearLayoutManager r7 = r7.e
            r8 = 0
            android.view.View r7 = r7.findViewByPosition(r8)
            r9 = 1
            if (r7 != 0) goto Ld
            goto L35
        Ld:
            boolean r10 = r7.isShown()
            if (r10 != 0) goto L14
            goto L35
        L14:
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>()
            boolean r0 = r7.getGlobalVisibleRect(r10)
            if (r0 == 0) goto L35
            int r0 = r7.getHeight()
            int r1 = r10.height()
            if (r0 != r1) goto L35
            int r0 = r7.getWidth()
            int r10 = r10.width()
            if (r0 != r10) goto L35
            r10 = 1
            goto L36
        L35:
            r10 = 0
        L36:
            if (r10 == 0) goto Lb6
            vr r10 = r6.b
            ir.mservices.mybook.core.MainActivity r0 = r10.g
            pk2 r10 = r10.f
            java.lang.String r1 = "activity"
            defpackage.kb.f(r0, r1)
            java.lang.String r1 = "pref"
            defpackage.kb.f(r10, r1)
            android.content.SharedPreferences r1 = r10.a
            java.lang.String r2 = "PREFS_LONG_PRESS_RECOMMENDATION_FEATURE_DISCOVERY_FLAG"
            boolean r1 = r1.getBoolean(r2, r8)
            if (r1 != 0) goto Lab
            if (r7 == 0) goto Lab
            r1 = 2131952792(0x7f130498, float:1.9542037E38)
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r3 = "activity.getString(R.str…ecommendation_long_press)"
            defpackage.kb.e(r1, r3)
            android.content.Context r3 = r7.getContext()
            r4 = 2131296256(0x7f090000, float:1.8210424E38)
            android.graphics.Typeface r3 = androidx.core.content.res.ResourcesCompat.getFont(r3, r4)
            ev3 r4 = new ev3
            java.lang.String r5 = "انگشت خود را روی کتاب نگه\u200cدارید"
            r4.<init>(r7, r5, r1)
            r7 = 2131100063(0x7f06019f, float:1.7812497E38)
            r4.i = r7
            r4.c()
            r7 = 2131100496(0x7f060350, float:1.7813375E38)
            r4.j = r7
            r1 = 20
            r4.n = r1
            r1 = 14
            r4.o = r1
            r4.l = r7
            r4.m = r7
            r4.d(r3)
            r7 = 2131099689(0x7f060029, float:1.7811738E38)
            r4.k = r7
            r4.p = r9
            r4.q = r9
            r4.r = r9
            r4.s = r9
            r7 = 108(0x6c, float:1.51E-43)
            r4.d = r7
            ms2 r7 = new ms2
            r7.<init>()
            defpackage.kj3.g(r0, r4, r7)
            android.content.SharedPreferences r7 = r10.a
            defpackage.z6.b(r7, r2, r9)
        Lab:
            android.widget.ListView r7 = r6.a
            r9 = 0
            r7.setOnScrollListener(r9)
            android.widget.ListView r7 = r6.a
            r7.smoothScrollBy(r8, r8)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur.onScroll(android.widget.AbsListView, int, int, int):void");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
    }
}
