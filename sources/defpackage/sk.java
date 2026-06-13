package defpackage;

import android.app.Application;
import android.content.res.Configuration;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes3.dex */
public abstract class sk extends AndroidViewModel {
    public MutableLiveData<Configuration> a;
    public m70 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk(Application application) {
        super(application);
        kb.f(application, MimeTypes.BASE_TYPE_APPLICATION);
        this.a = new MutableLiveData<>();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        m70 m70Var = this.b;
        if (m70Var != null) {
            m70Var.d();
            this.b = null;
        }
    }
}
