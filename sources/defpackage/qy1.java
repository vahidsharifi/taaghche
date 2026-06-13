package defpackage;

import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.core.MyBookApplication;
import ir.mservices.mybook.utils.VersionFeature;
import ir.mservices.mybook.utils.VersionSummaryHolder;
import ir.taaghche.generics.base.MservicesActivity;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qy1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qy1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VersionFeature[] versionFeatureArr;
        switch (this.a) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.s0;
                if (!mainActivity.J()) {
                    try {
                        VersionSummaryHolder versionSummaryHolder = (VersionSummaryHolder) new y71().c(my0.o(mainActivity.getResources().openRawResource(R.raw.features)), VersionSummaryHolder.class);
                        if (versionSummaryHolder != null && (versionFeatureArr = versionSummaryHolder.versionSummaries) != null && versionFeatureArr.length != 0) {
                            ArrayList arrayList = new ArrayList();
                            for (VersionFeature versionFeature : versionSummaryHolder.versionSummaries) {
                                int i2 = versionFeature.version;
                                if (i2 > MyBookApplication.r && i2 <= 931) {
                                    arrayList.add(versionFeature);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                mainActivity.T(mainActivity.getResources().getString(R.string.new_features), mainActivity.r0(arrayList), null, 5, true, null);
                                break;
                            }
                        }
                    } catch (IOException e) {
                        pa.d(e);
                        pa.i(e);
                        e.printStackTrace();
                    }
                    z6.b(mainActivity.f.a, "NEW_FEATURES_INDICATOR", false);
                    break;
                }
                break;
            case 1:
                dy dyVar = (dy) this.b;
                int i3 = dy.s;
                f5 f5VarA = f5.a(dyVar.h);
                dyVar.getString(R.string.category);
                dyVar.h.getResources().getString(R.string.click_on_category);
                dyVar.z2();
                f5VarA.getClass();
                MservicesActivity mservicesActivity = dyVar.h;
                if (uw0.a == null) {
                    uw0.a = new uw0(mservicesActivity);
                }
                uw0 uw0Var = uw0.a;
                dyVar.z2();
                String.valueOf(dyVar.c.d().id);
                uw0Var.getClass();
                break;
            case 2:
                ((m62) this.b).d();
                break;
            default:
                as1.this.u3();
                break;
        }
    }
}
