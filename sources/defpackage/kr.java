package defpackage;

import defpackage.pw0;
import defpackage.s72;
import ir.taaghche.register.bottomSheet.BottomSheetViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class kr implements pw0.a {
    public final /* synthetic */ BottomSheetViewModel a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;

    public kr(BottomSheetViewModel bottomSheetViewModel, String str, boolean z) {
        this.a = bottomSheetViewModel;
        this.b = str;
        this.c = z;
    }

    @Override // pw0.a
    public final void a() {
        BottomSheetViewModel bottomSheetViewModel = this.a;
        String str = this.b;
        boolean z = this.c;
        bottomSheetViewModel.getClass();
        bottomSheetViewModel.d(new s72.b(new n52(str, z)));
    }
}
