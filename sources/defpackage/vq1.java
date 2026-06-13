package defpackage;

import android.content.Context;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.content.ContextCompat;
import defpackage.oh2;
import defpackage.pw0;
import defpackage.s72;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.reader.pdf.NewPDFReaderActivity;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;
import ir.taaghche.generics.base.MservicesActivity;
import ir.taaghche.register.bottomSheet.BottomSheetViewModel;
import ir.taaghche.register.bottomSheet.MultipleDeviceBottomSheet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vq1 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vq1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i = 1;
        switch (this.a) {
            case 0:
                xq1 xq1Var = (xq1) this.b;
                int i2 = xq1Var.C;
                if (!wv2.m()) {
                    xq1Var.J.U(null, xq1Var.getResources().getString(R.string.network_error_message_library_category), xq1Var.getResources().getString(R.string.ok), null);
                    return;
                } else {
                    xq1Var.J.W();
                    xq1Var.p.b.v0(new iv2(xq1Var.B.getId(), i2), new yq1(xq1Var, i2));
                    return;
                }
            case 1:
                je jeVar = (je) this.b;
                jeVar.l.l = true;
                jeVar.m.l = true;
                jeVar.n.l = true;
                jeVar.p.l = true;
                if (jeVar.h.d() == jeVar.j.getId()) {
                    jeVar.g();
                    return;
                }
                if (jeVar.h.a() == 1) {
                    MainActivity mainActivity = jeVar.i;
                    jeVar.j.getId();
                    mainActivity.n0(new p90(jeVar, 4), new u0(jeVar, i));
                    return;
                } else {
                    if (jeVar.h.a() == 0) {
                        jeVar.h.e(1);
                    }
                    jeVar.b();
                    return;
                }
            case 2:
                q10 q10Var = (q10) this.b;
                int i3 = q10.j;
                ma0.c(q10Var.a, "Taaghche CheckIn Prize", q10Var.h.coupon);
                Toast.makeText(q10Var.a, "هدیه شما در clipboard کپی شد", 1).show();
                return;
            case 3:
                ((NewPDFReaderActivity) this.b).i.dismiss();
                return;
            case 4:
                gk0 gk0Var = (gk0) this.b;
                int i4 = gk0.U;
                kb.f(gk0Var, "this$0");
                gk0Var.I2(false, null);
                return;
            case 5:
                g40 g40Var = (g40) this.b;
                int i5 = g40.j;
                kb.f(g40Var, "this$0");
                w31<jq3> w31Var = g40Var.h;
                if (w31Var == null) {
                    kb.m("onClear");
                    throw null;
                }
                w31Var.invoke();
                g40Var.dismiss();
                return;
            case 6:
                ((MservicesActivity) this.b).s.dismiss();
                return;
            case 7:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar = oh2.H;
                kb.f(oh2Var, "this$0");
                oh2Var.l3(Build.VERSION.SDK_INT >= 21);
                gh2 gh2Var = ug1.a;
                if (gh2Var != null) {
                    gh2Var.c("ply_driving_select", new Bundle());
                    return;
                }
                return;
            default:
                MultipleDeviceBottomSheet multipleDeviceBottomSheet = (MultipleDeviceBottomSheet) this.b;
                int i6 = MultipleDeviceBottomSheet.q;
                kb.f(multipleDeviceBottomSheet, "this$0");
                BottomSheetViewModel bottomSheetViewModelB2 = multipleDeviceBottomSheet.B2();
                Context context = multipleDeviceBottomSheet.b;
                kb.e(context, "context");
                boolean z2 = multipleDeviceBottomSheet.n;
                bottomSheetViewModelB2.getClass();
                CoreUrlResponse coreUrlResponseG = bottomSheetViewModelB2.f.g();
                Boolean bool = coreUrlResponseG.deviceManagementWebview;
                kb.e(bool, "coreUrl.deviceManagementWebview");
                String strB = wv2.b(bool.booleanValue(), coreUrlResponseG.deviceManagementUrl, bottomSheetViewModelB2.f.i());
                Boolean bool2 = coreUrlResponseG.deviceManagementWebview;
                kb.e(bool2, "coreUrl.deviceManagementWebview");
                if (bool2.booleanValue()) {
                    kb.e(strB, "url");
                    bottomSheetViewModelB2.d(new s72.b(new n52(strB, z2)));
                    return;
                }
                kb.e(strB, "url");
                pw0 pw0Var = new pw0(context, strB, new kr(bottomSheetViewModelB2, strB, z2));
                if (!pw0Var.e.isEmpty()) {
                    Iterator<ResolveInfo> it = pw0Var.e.iterator();
                    while (it.hasNext()) {
                        if (kb.a(it.next().activityInfo.packageName, pw0Var.a.getPackageName())) {
                            z = true;
                        }
                    }
                    z = false;
                } else {
                    z = false;
                }
                if (!z) {
                    if (!bg3.x(pw0Var.b, "http://") && !bg3.x(pw0Var.b, "https://")) {
                        StringBuilder sbA = p12.a("http://");
                        sbA.append(pw0Var.b);
                        pw0Var.b = sbA.toString();
                    }
                    new CustomTabsIntent.Builder().setToolbarColor(ContextCompat.getColor(pw0Var.a, R.color.white)).setSecondaryToolbarColor(ContextCompat.getColor(pw0Var.a, R.color.gray_light)).build().launchUrl(pw0Var.a, Uri.parse(pw0Var.b));
                    return;
                }
                try {
                    Iterator<ResolveInfo> it2 = pw0Var.e.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!kb.a(it2.next().activityInfo.packageName, pw0Var.a.getPackageName())) {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        pw0Var.a.startActivity(pw0Var.b());
                        return;
                    }
                    pw0Var.a(pw0Var.b);
                    Context context2 = pw0Var.a;
                    Toast.makeText(context2, context2.getResources().getString(R.string.url_pasted_to_clipboard), 1).show();
                    pw0.a aVar2 = pw0Var.c;
                    if (aVar2 != null) {
                        aVar2.a();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    pa.d(e);
                    pa.i(e);
                    pw0Var.a(pw0Var.b);
                    Context context3 = pw0Var.a;
                    Toast.makeText(context3, context3.getResources().getString(R.string.url_pasted_to_clipboard), 1).show();
                    pw0.a aVar3 = pw0Var.c;
                    if (aVar3 != null) {
                        aVar3.a();
                        return;
                    }
                    return;
                }
        }
    }
}
