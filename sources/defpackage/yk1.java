package defpackage;

import androidx.lifecycle.Observer;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yk1 implements Observer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yk1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onChanged(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.a
            java.lang.String r1 = "this$0"
            switch(r0) {
                case 0: goto L9;
                default: goto L7;
            }
        L7:
            goto L7a
        L9:
            java.lang.Object r0 = r3.b
            bl1 r0 = (defpackage.bl1) r0
            android.content.res.Configuration r4 = (android.content.res.Configuration) r4
            int r4 = defpackage.bl1.A
            defpackage.kb.f(r0, r1)
            android.widget.FrameLayout r4 = r0.s
            if (r4 == 0) goto L1b
            r4.removeAllViews()
        L1b:
            ir.mservices.mybook.invitation.link.InvitationLinkViewModel r4 = r0.P2()
            r4.getClass()
            boolean r4 = defpackage.wv2.m()
            r1 = 0
            if (r4 != 0) goto L54
            ir.mservices.mybook.invitation.link.InvitationLinkViewModel r4 = r0.P2()
            androidx.lifecycle.MutableLiveData<dl1> r4 = r4.g
            java.lang.Object r4 = r4.getValue()
            if (r4 == 0) goto L37
            r4 = 1
            goto L38
        L37:
            r4 = 0
        L38:
            if (r4 == 0) goto L3b
            goto L54
        L3b:
            r0.R2()
            android.widget.FrameLayout r4 = r0.s
            if (r4 == 0) goto L6d
            ir.mservices.presentation.databinding.NoConnectionLayoutBinding r2 = r0.y
            if (r2 == 0) goto L4e
            android.view.View r1 = r2.getRoot()
            r4.addView(r1)
            goto L6d
        L4e:
            java.lang.String r4 = "noConnectionBinding"
            defpackage.kb.m(r4)
            throw r1
        L54:
            r0.Q2()
            android.widget.FrameLayout r4 = r0.s
            if (r4 == 0) goto L6d
            ir.mservices.mybook.databinding.FragmentInvitationLinkBinding r2 = r0.q
            if (r2 == 0) goto L67
            android.view.View r1 = r2.getRoot()
            r4.addView(r1)
            goto L6d
        L67:
            java.lang.String r4 = "binding"
            defpackage.kb.m(r4)
            throw r1
        L6d:
            mc r4 = defpackage.qk3.b()
            java.lang.String r1 = "getCurrentTheme()"
            defpackage.kb.e(r4, r1)
            r0.N2(r4)
            return
        L7a:
            java.lang.Object r0 = r3.b
            db3 r0 = (defpackage.db3) r0
            mc r4 = (defpackage.mc) r4
            defpackage.kb.f(r0, r1)
            bb3 r4 = r0.b
            r4.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk1.onChanged(java.lang.Object):void");
    }
}
