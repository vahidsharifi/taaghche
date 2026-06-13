package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import defpackage.cw3;
import defpackage.ii2;
import defpackage.ju2;
import defpackage.oh2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.reader.pdf.NewPDFReaderActivity;
import ir.mservices.mybook.readingtime.viewmodel.ReadingReportViewModel;
import ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout;
import ir.taaghche.dataprovider.data.response.CoreUrlResponse;
import ir.taaghche.player.service.AudioPlayerService;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jm3 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jm3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SlidingUpPanelLayout.d dVar;
        switch (this.a) {
            case 0:
                ((km3) this.b).d();
                return;
            case 1:
                je jeVar = (je) this.b;
                jeVar.l.m = true;
                jeVar.o.m = true;
                jeVar.m.m = true;
                jeVar.n.m = true;
                jeVar.p.w();
                return;
            case 2:
                q10 q10Var = (q10) this.b;
                int i = q10.j;
                ((MainActivity) q10Var.a).H(q10Var.h.getDestination());
                return;
            case 3:
                ((NewPDFReaderActivity) this.b).i.dismiss();
                return;
            case 4:
                ju2 ju2Var = (ju2) this.b;
                ju2.a aVar = ju2.q;
                kb.f(ju2Var, "this$0");
                iu2 iu2Var = ju2Var.o;
                if (iu2Var != null) {
                    iu2Var.a();
                }
                ju2Var.n = true;
                uu2 uu2Var = ju2Var.l;
                if (uu2Var != null) {
                    uu2Var.setHour(ju2Var.z2());
                    uu2Var.setMinute(ju2Var.A2());
                    ReadingReportViewModel readingReportViewModelB2 = ju2Var.B2();
                    readingReportViewModelB2.getClass();
                    readingReportViewModelB2.d.e0(uu2Var);
                }
                uu2 uu2Var2 = ju2Var.l;
                if (uu2Var2 != null) {
                    ReadingReportViewModel readingReportViewModelB22 = ju2Var.B2();
                    Context contextRequireContext = ju2Var.requireContext();
                    kb.e(contextRequireContext, "requireContext()");
                    readingReportViewModelB22.b(contextRequireContext, uu2Var2, true);
                    Context contextRequireContext2 = ju2Var.requireContext();
                    kb.e(contextRequireContext2, "requireContext()");
                    contextRequireContext2.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putBoolean("keyFirstReminderSet", true).apply();
                    Context contextRequireContext3 = ju2Var.requireContext();
                    kb.e(contextRequireContext3, "requireContext()");
                    contextRequireContext3.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putBoolean("keyReminderActive", true).apply();
                }
                boolean z = ju2Var.n;
                Bundle bundle = new Bundle();
                bundle.putBoolean("ir.mservices.mybook.readingtime.ui.bottomsheet.ResultBundleKey", z);
                FragmentKt.setFragmentResult(ju2Var, "ir.mservices.book.readingtime.ui.view.ReminderBottomSheetBundleKeys", bundle);
                ju2Var.dismissAllowingStateLoss();
                return;
            case 5:
                yp2 yp2Var = (yp2) this.b;
                kb.f(yp2Var, "this$0");
                if (!ma0.l(yp2Var.a.getContext())) {
                    yp2Var.a.getParentActivity().a(yp2Var.a.getContext().getResources().getString(R.string.network_error), null);
                    return;
                }
                yp2Var.a.getParentActivity().W();
                AudioPlayerActivity parentActivity = yp2Var.a.getParentActivity();
                CoreUrlResponse coreUrlResponseG = yp2Var.b.g.g();
                Boolean bool = coreUrlResponseG.reportCardWebview;
                kb.e(bool, "urlResponse.reportCardWebview");
                String strB = wv2.b(bool.booleanValue(), coreUrlResponseG.reportCardUrl, yp2Var.b.g.i());
                Boolean bool2 = coreUrlResponseG.reportCardWebview;
                kb.e(bool2, "urlResponse.reportCardWebview");
                if (bool2.booleanValue()) {
                    cw3 cw3Var = new cw3();
                    cw3.a aVar2 = cw3.E;
                    kb.e(strB, "url");
                    cw3Var.setArguments(aVar2.a(strB));
                    parentActivity.V(cw3Var);
                } else {
                    rt0 rt0Var = yp2Var.b.h;
                    kb.e(strB, "url");
                    rt0Var.d(new ow0(strB));
                }
                int i2 = yp2Var.b.g.d().id;
                Calendar calendar = Calendar.getInstance(Locale.ENGLISH);
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i3 = calendar.get(11);
                int i4 = calendar.get(12);
                StringBuilder sb = new StringBuilder();
                sb.append(i3);
                sb.append(':');
                sb.append(i4);
                String string = sb.toString();
                bp2 bp2Var = kx0.f;
                if (bp2Var != null) {
                    bp2Var.c("dsk_reading_report_clicked", ze.c("keyReadingReportClickUserId", i2, "keyReadingReportClickTime", string));
                    return;
                }
                return;
            case 6:
                SlidingUpPanelLayout slidingUpPanelLayout = (SlidingUpPanelLayout) this.b;
                int[] iArr = SlidingUpPanelLayout.N;
                if (slidingUpPanelLayout.isEnabled() && slidingUpPanelLayout.f()) {
                    SlidingUpPanelLayout.d dVar2 = slidingUpPanelLayout.r;
                    SlidingUpPanelLayout.d dVar3 = SlidingUpPanelLayout.d.EXPANDED;
                    if (dVar2 == dVar3 || dVar2 == (dVar = SlidingUpPanelLayout.d.ANCHORED)) {
                        slidingUpPanelLayout.setPanelState(SlidingUpPanelLayout.d.COLLAPSED);
                        return;
                    } else if (slidingUpPanelLayout.A < 1.0f) {
                        slidingUpPanelLayout.setPanelState(dVar);
                        return;
                    } else {
                        slidingUpPanelLayout.setPanelState(dVar3);
                        return;
                    }
                }
                return;
            case 7:
                g40 g40Var = (g40) this.b;
                int i5 = g40.j;
                kb.f(g40Var, "this$0");
                g40Var.dismiss();
                return;
            case 8:
                hh2 hh2Var = (hh2) this.b;
                int i6 = hh2.l;
                kb.f(hh2Var, "this$0");
                zq zqVar = hh2Var.h;
                if (zqVar != null) {
                    ((AppCompatTextView) zqVar.a.findViewById(R.id.txtBottomSheetHeaderTitle)).setSelected(true);
                    return;
                } else {
                    kb.m("binding");
                    throw null;
                }
            case 9:
                oh2 oh2Var = (oh2) this.b;
                oh2.a aVar3 = oh2.H;
                kb.f(oh2Var, "this$0");
                AudioPlayerActivity audioPlayerActivity = oh2Var.i;
                kb.c(audioPlayerActivity);
                AudioPlayerService audioPlayerService = audioPlayerActivity.M;
                kb.c(audioPlayerService);
                zn znVarE = audioPlayerService.e();
                qg2 qg2Var = new qg2();
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable("ArgsActiveTrack", znVarE);
                qg2Var.setArguments(bundle2);
                qg2Var.j = new th2(oh2Var);
                qg2Var.show(oh2Var.getParentFragmentManager(), "PlaybackSpeedDialogTag");
                gh2 gh2Var = ug1.a;
                if (gh2Var != null) {
                    gh2Var.c("ply_speed_select", new Bundle());
                    return;
                }
                return;
            default:
                ii2 ii2Var = (ii2) this.b;
                ii2.a aVar4 = ii2.K;
                kb.f(ii2Var, "this$0");
                gh2 gh2Var2 = ug1.a;
                if (gh2Var2 != null) {
                    gh2Var2.c("ply_content_back", new Bundle());
                }
                FragmentActivity activity = ii2Var.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                    return;
                }
                return;
        }
    }
}
