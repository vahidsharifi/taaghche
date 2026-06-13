package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.app.BundleCompat;
import defpackage.ag1;

/* JADX INFO: loaded from: classes.dex */
public class CustomTabsSessionToken {
    private static final String TAG = "CustomTabsSessionToken";

    @Nullable
    private final CustomTabsCallback mCallback;

    @Nullable
    public final ag1 mCallbackBinder;

    @Nullable
    private final PendingIntent mSessionId;

    public class a extends CustomTabsCallback {
        public a() {
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public final void extraCallback(@NonNull String str, @Nullable Bundle bundle) {
            try {
                CustomTabsSessionToken.this.mCallbackBinder.T(str, bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public final Bundle extraCallbackWithResult(@NonNull String str, @Nullable Bundle bundle) {
            try {
                return CustomTabsSessionToken.this.mCallbackBinder.t(str, bundle);
            } catch (RemoteException unused) {
                return null;
            }
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public final void onMessageChannelReady(@Nullable Bundle bundle) {
            try {
                CustomTabsSessionToken.this.mCallbackBinder.j0(bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public final void onNavigationEvent(int i, @Nullable Bundle bundle) {
            try {
                CustomTabsSessionToken.this.mCallbackBinder.b0(i, bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public final void onPostMessage(@NonNull String str, @Nullable Bundle bundle) {
            try {
                CustomTabsSessionToken.this.mCallbackBinder.onPostMessage(str, bundle);
            } catch (RemoteException unused) {
            }
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public final void onRelationshipValidationResult(int i, @NonNull Uri uri, boolean z, @Nullable Bundle bundle) {
            try {
                CustomTabsSessionToken.this.mCallbackBinder.k0(i, uri, z, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    public static class b extends ag1.a {
        @Override // defpackage.ag1
        public final void T(String str, Bundle bundle) {
        }

        @Override // ag1.a, android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // defpackage.ag1
        public final void b0(int i, Bundle bundle) {
        }

        @Override // defpackage.ag1
        public final void j0(Bundle bundle) {
        }

        @Override // defpackage.ag1
        public final void k0(int i, Uri uri, boolean z, Bundle bundle) {
        }

        @Override // defpackage.ag1
        public final void onPostMessage(String str, Bundle bundle) {
        }

        @Override // defpackage.ag1
        public final Bundle t(String str, Bundle bundle) {
            return null;
        }
    }

    public CustomTabsSessionToken(@Nullable ag1 ag1Var, @Nullable PendingIntent pendingIntent) {
        if (ag1Var == null && pendingIntent == null) {
            throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
        }
        this.mCallbackBinder = ag1Var;
        this.mSessionId = pendingIntent;
        this.mCallback = ag1Var == null ? null : new a();
    }

    @NonNull
    public static CustomTabsSessionToken createMockSessionTokenForTesting() {
        return new CustomTabsSessionToken(new b(), null);
    }

    private IBinder getCallbackBinderAssertNotNull() {
        ag1 ag1Var = this.mCallbackBinder;
        if (ag1Var != null) {
            return ag1Var.asBinder();
        }
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }

    @Nullable
    public static CustomTabsSessionToken getSessionTokenFromIntent(@NonNull Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return null;
        }
        IBinder binder = BundleCompat.getBinder(extras, CustomTabsIntent.EXTRA_SESSION);
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra(CustomTabsIntent.EXTRA_SESSION_ID);
        if (binder == null && pendingIntent == null) {
            return null;
        }
        return new CustomTabsSessionToken(binder != null ? ag1.a.q0(binder) : null, pendingIntent);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CustomTabsSessionToken)) {
            return false;
        }
        CustomTabsSessionToken customTabsSessionToken = (CustomTabsSessionToken) obj;
        PendingIntent id = customTabsSessionToken.getId();
        PendingIntent pendingIntent = this.mSessionId;
        if ((pendingIntent == null) != (id == null)) {
            return false;
        }
        return pendingIntent != null ? pendingIntent.equals(id) : getCallbackBinderAssertNotNull().equals(customTabsSessionToken.getCallbackBinderAssertNotNull());
    }

    @Nullable
    public CustomTabsCallback getCallback() {
        return this.mCallback;
    }

    @Nullable
    public IBinder getCallbackBinder() {
        ag1 ag1Var = this.mCallbackBinder;
        if (ag1Var == null) {
            return null;
        }
        return ag1Var.asBinder();
    }

    @Nullable
    public PendingIntent getId() {
        return this.mSessionId;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean hasCallback() {
        return this.mCallbackBinder != null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean hasId() {
        return this.mSessionId != null;
    }

    public int hashCode() {
        PendingIntent pendingIntent = this.mSessionId;
        return pendingIntent != null ? pendingIntent.hashCode() : getCallbackBinderAssertNotNull().hashCode();
    }

    public boolean isAssociatedWith(@NonNull CustomTabsSession customTabsSession) {
        return customTabsSession.getBinder().equals(this.mCallbackBinder);
    }
}
