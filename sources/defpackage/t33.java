package defpackage;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.n43;
import ir.mservices.mybook.R;
import ir.taaghche.features.search.main.SearchViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class t33 extends fp1 implements m41<n43, Integer, jq3> {
    public final /* synthetic */ o33 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t33(o33 o33Var) {
        super(2);
        this.a = o33Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final jq3 mo4invoke(n43 n43Var, Integer num) {
        n43 n43Var2 = n43Var;
        num.intValue();
        kb.f(n43Var2, "searchItem");
        if (wv2.m()) {
            String str = n43Var2.value;
            n43.a aVar = n43Var2.data;
            String str2 = aVar.type;
            int i = aVar.id;
            String str3 = aVar.refId;
            o33 o33Var = this.a;
            int i2 = o33.B;
            int iE = o33Var.U2().c.e();
            if (iE == -1) {
                iE = 0;
            }
            y23 y23Var = ic.a;
            if (y23Var != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("user_id", iE);
                y23Var.c("sch_click_suggestions", bundle);
            }
            SearchViewModel searchViewModelU2 = this.a.U2();
            kb.e(str2, "itemType");
            searchViewModelU2.getClass();
            String str4 = searchViewModelU2.f;
            y23 y23Var2 = ic.a;
            if (y23Var2 != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("type", str2);
                bundle2.putString(FirebaseAnalytics.Param.SEARCH_TERM, str4);
                y23Var2.c("sch_click_result", bundle2);
            }
            switch (str2.hashCode()) {
                case -843595300:
                    if (str2.equals(n43.PUBLISHER_TYPE)) {
                        o33 o33Var2 = this.a;
                        kb.e(str, "value");
                        o33.R2(o33Var2, o33.P2(o33Var2, 3, i, str, str3));
                    }
                    break;
                case 73174740:
                    if (str2.equals(n43.LABEL_TYPE)) {
                        o33 o33Var3 = this.a;
                        kb.e(str, "value");
                        o33.R2(o33Var3, o33.P2(o33Var3, 4, i, str, str3));
                    }
                    break;
                case 115155230:
                    if (str2.equals(n43.CATEGORY_TYPE)) {
                        o33 o33Var4 = this.a;
                        kb.e(str, "value");
                        o33.R2(o33Var4, o33.P2(o33Var4, 1, i, str, str3));
                    }
                    break;
                case 1972506027:
                    if (str2.equals(n43.AUTHOR_TYPE)) {
                        o33 o33Var5 = this.a;
                        kb.e(str, "value");
                        o33.R2(o33Var5, o33.P2(o33Var5, 2, i, str, str3));
                    }
                    break;
            }
            if (n43Var2.isBookSupported()) {
                o33 o33Var6 = this.a;
                n43.a aVar2 = n43Var2.data;
                int i3 = aVar2.id;
                String str5 = aVar2.refId;
                o33Var6.getClass();
                LifecycleOwnerKt.getLifecycleScope(o33Var6).launchWhenCreated(new u33(o33Var6, i3, str5, null));
            } else if (n43Var2.isSupportedType()) {
                SearchViewModel searchViewModelU22 = this.a.U2();
                n43.a aVar3 = n43Var2.data;
                int i4 = aVar3.id;
                String str6 = aVar3.type;
                kb.e(str6, "searchItem.data.type");
                String str7 = n43Var2.value;
                kb.e(str7, "searchItem.value");
                l32 l32Var = new l32(i4, str6, str7);
                searchViewModelU22.getClass();
                m80.f(ViewModelKt.getViewModelScope(searchViewModelU22), null, 0, new k53(searchViewModelU22, l32Var, null), 3);
            }
        } else {
            o33 o33Var7 = this.a;
            int i5 = o33.B;
            o33Var7.h.a(o33Var7.getResources().getString(R.string.network_error), this.a.getResources().getString(R.string.ok));
        }
        return jq3.a;
    }
}
