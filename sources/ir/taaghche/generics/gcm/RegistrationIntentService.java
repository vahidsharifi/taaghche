package ir.taaghche.generics.gcm;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.preference.PreferenceManager;
import com.google.firebase.iid.FirebaseInstanceId;
import defpackage.ad1;
import defpackage.c51;
import defpackage.kx3;
import defpackage.ma0;

/* JADX INFO: loaded from: classes3.dex */
public class RegistrationIntentService extends ad1 {
    public kx3 d;

    @Override // androidx.core.app.JobIntentService
    public final void onHandleWork(@NonNull Intent intent) {
        try {
            String token = FirebaseInstanceId.getInstance().getToken();
            if (ma0.m(token)) {
                return;
            }
            String strA = c51.a(this);
            PreferenceManager.getDefaultSharedPreferences(this).edit().putString("token", token).apply();
            if (ma0.m(strA) || !strA.equals(token)) {
                this.d.e(true);
            }
        } catch (Exception unused) {
        }
    }
}
