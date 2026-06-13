package ir.mservices.mybook.selectgenre;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import defpackage.dk2;
import defpackage.g50;
import defpackage.ht0;
import defpackage.kb;
import defpackage.oi3;
import defpackage.x51;
import defpackage.y51;
import defpackage.zx2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class SelectGenreViewModel extends AndroidViewModel {
    public oi3 a;
    public MutableLiveData<ht0<zx2<y51>>> b;
    public final LiveData<ht0<zx2<y51>>> c;
    public MutableLiveData<ht0<zx2<String>>> d;
    public final LiveData<ht0<zx2<String>>> e;

    public static final class a implements dk2 {
        public a() {
        }

        @Override // defpackage.dk2
        public final void b(String str) {
            SelectGenreViewModel.this.d.setValue(new ht0<>(new zx2.a(false)));
            if (str != null) {
                SelectGenreViewModel.this.d.setValue(new ht0<>(new zx2.b(str)));
            }
        }

        @Override // defpackage.dk2
        public final void c(String str) {
            if (str != null) {
                SelectGenreViewModel.this.d.setValue(new ht0<>(new zx2.c(str)));
            }
            SelectGenreViewModel.this.d.setValue(new ht0<>(new zx2.a(false)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectGenreViewModel(Application application, oi3 oi3Var) {
        super(application);
        kb.f(oi3Var, "repository");
        this.a = oi3Var;
        MutableLiveData<ht0<zx2<y51>>> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        MutableLiveData<ht0<zx2<String>>> mutableLiveData2 = new MutableLiveData<>();
        this.d = mutableLiveData2;
        this.e = mutableLiveData2;
    }

    public final void a(y51 y51Var) {
        this.d.setValue(new ht0<>(new zx2.a(true)));
        x51 x51Var = new x51();
        List<y51.a> list = y51Var.genres;
        kb.e(list, "genreResponse.genres");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((y51.a) obj).isSelected) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(g50.s(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((y51.a) it.next()).Id));
        }
        x51Var.genreIds = arrayList2;
        this.a.b.U(x51Var, new a());
    }

    public final List<Integer> b(y51 y51Var) {
        List<y51.a> list = y51Var.genres;
        kb.e(list, "genreResponse.genres");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((y51.a) obj).isSelected) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(g50.s(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((y51.a) it.next()).Id));
        }
        return arrayList2;
    }
}
