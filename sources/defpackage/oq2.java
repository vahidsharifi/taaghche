package defpackage;

import android.widget.Toast;
import ir.mservices.mybook.R;
import ir.mservices.mybook.readingtime.viewmodel.ReadingTimeViewModel;
import ir.taaghche.generics.base.MservicesActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class oq2 extends b72<ap2> {
    public final /* synthetic */ MservicesActivity a;
    public final /* synthetic */ ReadingTimeViewModel b;
    public final /* synthetic */ int c;

    public oq2(MservicesActivity mservicesActivity, ReadingTimeViewModel readingTimeViewModel, int i) {
        this.a = mservicesActivity;
        this.b = readingTimeViewModel;
        this.c = i;
    }

    @Override // defpackage.b72
    public final void a(String str) {
        kb.f(str, "message");
        this.a.Y();
        if (ma0.m(str)) {
            return;
        }
        Toast.makeText(this.a, str, 0).show();
    }

    @Override // defpackage.b72
    public final void b(ap2 ap2Var) {
        this.a.Y();
        this.b.d.T(this.c, true, ap2Var);
        Toast.makeText(this.a, this.b.i.getString(R.string.reading_time_added_to_read), 0).show();
    }
}
