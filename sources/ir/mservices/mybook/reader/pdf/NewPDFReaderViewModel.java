package ir.mservices.mybook.reader.pdf;

import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import defpackage.kb;
import defpackage.sk;

/* JADX INFO: loaded from: classes2.dex */
public final class NewPDFReaderViewModel extends sk {
    public final MutableLiveData<Boolean> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPDFReaderViewModel(Application application) {
        super(application);
        kb.f(application, SettingsJsonConstants.APP_KEY);
        this.c = new MutableLiveData<>(Boolean.TRUE);
    }
}
