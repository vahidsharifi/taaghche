package ir.mservices.mybook.invitation.history;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingData;
import androidx.paging.PagingLiveData;
import androidx.paging.PagingSource;
import defpackage.fp1;
import defpackage.il1;
import defpackage.jl1;
import defpackage.jq3;
import defpackage.kb;
import defpackage.v9;
import defpackage.w31;
import defpackage.w8;
import defpackage.xj;
import defpackage.y31;
import defpackage.zx2;

/* JADX INFO: loaded from: classes2.dex */
public final class InvitationHistoryViewModel extends xj<jl1> {
    public final w8 h;
    public final v9 i;
    public y31<? super Integer, jq3> j;
    public MutableLiveData<Integer> k;
    public MutableLiveData<zx2<String>> l;

    public static final class a extends fp1 implements w31<il1> {
        public a() {
            super(0);
        }

        @Override // defpackage.w31
        public final il1 invoke() {
            InvitationHistoryViewModel invitationHistoryViewModel = InvitationHistoryViewModel.this;
            w8 w8Var = invitationHistoryViewModel.h;
            y31<? super Integer, jq3> y31Var = invitationHistoryViewModel.j;
            if (y31Var != null) {
                return new il1(w8Var, y31Var);
            }
            kb.m("totalPrizeListener");
            throw null;
        }
    }

    public InvitationHistoryViewModel(Application application, w8 w8Var, v9 v9Var) {
        super(application);
        this.h = w8Var;
        this.i = v9Var;
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
    }

    @Override // defpackage.xj
    public final PagingConfig a() {
        return new PagingConfig(10, 0, false, 0, 0, 0, 58, null);
    }

    @Override // defpackage.xj
    public final LiveData<PagingData<jl1>> b() {
        return PagingLiveData.cachedIn(PagingLiveData.getLiveData(new Pager((PagingConfig) this.c.getValue(), null, (w31) this.d.getValue(), 2, null)), ViewModelKt.getViewModelScope(this));
    }

    @Override // defpackage.xj
    public final w31<PagingSource<String, jl1>> c() {
        return new a();
    }
}
