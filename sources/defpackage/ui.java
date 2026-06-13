package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class ui implements ac2 {
    public final /* synthetic */ vi a;
    public final /* synthetic */ uc2 b;
    public final /* synthetic */ tc2 c;

    public ui(vi viVar, uc2 uc2Var, tc2 tc2Var) {
        this.a = viVar;
        this.b = uc2Var;
        this.c = tc2Var;
    }

    @Override // defpackage.ac2
    public final void a() {
        vi viVar = this.a;
        uc2 uc2Var = this.b;
        tc2 tc2Var = this.c;
        viVar.getClass();
        StringBuilder sb = new StringBuilder();
        ArrayList<bk2> arrayList = uc2Var.parameters;
        if (arrayList != null) {
            for (bk2 bk2Var : arrayList) {
                sb.append(bk2Var.key);
                sb.append("=");
                sb.append(bk2Var.value);
                sb.append("&");
            }
        }
        yf1 yf1Var = viVar.a;
        String str = uc2Var.paymentUrl;
        kb.e(str, "orderBookResponse.paymentUrl");
        String string = sb.toString();
        kb.e(string, "postData.toString()");
        yf1Var.t(str, string, tc2Var, new ni1(viVar));
    }
}
