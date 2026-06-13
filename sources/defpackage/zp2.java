package defpackage;

import ir.mservices.mybook.readingtime.viewmodel.ReadingReportViewModel;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public final class zp2 implements Callback<su2> {
    public final /* synthetic */ yp2 a;
    public final /* synthetic */ ReadingReportViewModel b;

    public zp2(yp2 yp2Var, ReadingReportViewModel readingReportViewModel) {
        this.a = yp2Var;
        this.b = readingReportViewModel;
    }

    @Override // retrofit.Callback
    public final void failure(RetrofitError retrofitError) {
    }

    @Override // retrofit.Callback
    public final void success(su2 su2Var, Response response) {
        su2 su2Var2 = su2Var;
        uu2 uu2VarA = this.a.b.a();
        if (uu2VarA != null) {
            ReadingReportViewModel readingReportViewModel = this.b;
            uu2VarA.setTitle(su2Var2 != null ? su2Var2.getMessage(su2.REMINDER_TIME_KEY) : null);
            readingReportViewModel.d.e0(uu2VarA);
        }
    }
}
