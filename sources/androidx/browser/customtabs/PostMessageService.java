package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.ag1;
import defpackage.hg1;

/* JADX INFO: loaded from: classes.dex */
public class PostMessageService extends Service {
    private hg1.a mBinder = new a();

    public class a extends hg1.a {
        @Override // defpackage.hg1
        public final void Z(@NonNull ag1 ag1Var, @NonNull String str, @Nullable Bundle bundle) {
            ag1Var.onPostMessage(str, bundle);
        }

        @Override // defpackage.hg1
        public final void l0(@NonNull ag1 ag1Var, @Nullable Bundle bundle) {
            ag1Var.j0(bundle);
        }
    }

    @Override // android.app.Service
    @NonNull
    public IBinder onBind(@Nullable Intent intent) {
        return this.mBinder;
    }
}
