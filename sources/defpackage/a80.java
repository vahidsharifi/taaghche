package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.trusted.TrustedWebActivityServiceConnection;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import defpackage.lg1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a80 implements ServiceConnection {

    @NonNull
    public final Runnable a;

    @NonNull
    public final a b;
    public int c;

    @Nullable
    public TrustedWebActivityServiceConnection d;

    @NonNull
    public List<CallbackToFutureAdapter.Completer<TrustedWebActivityServiceConnection>> e;

    @Nullable
    public Exception f;

    public static class a {
    }

    @MainThread
    public a80(@NonNull Runnable runnable) {
        a aVar = new a();
        this.c = 0;
        this.e = new ArrayList();
        this.a = runnable;
        this.b = aVar;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList, java.util.List<androidx.concurrent.futures.CallbackToFutureAdapter$Completer<androidx.browser.trusted.TrustedWebActivityServiceConnection>>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList, java.util.List<androidx.concurrent.futures.CallbackToFutureAdapter$Completer<androidx.browser.trusted.TrustedWebActivityServiceConnection>>] */
    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        lg1 c0159a;
        this.b.getClass();
        int i = lg1.a.a;
        if (iBinder == null) {
            c0159a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("lg1");
            c0159a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof lg1)) ? new lg1.a.C0159a(iBinder) : (lg1) iInterfaceQueryLocalInterface;
        }
        this.d = new TrustedWebActivityServiceConnection(c0159a, componentName);
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((CallbackToFutureAdapter.Completer) it.next()).set(this.d);
        }
        this.e.clear();
        this.c = 1;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        this.d = null;
        this.a.run();
        this.c = 2;
    }
}
