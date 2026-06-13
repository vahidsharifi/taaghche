package android.support.v4.media;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.b;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.media.MediaBrowserCompatUtils;
import androidx.media.MediaBrowserProtocol;
import androidx.media.MediaBrowserServiceCompat;
import androidx.media.session.MediaButtonReceiver;
import defpackage.ad0;
import defpackage.l2;
import defpackage.o12;
import defpackage.p12;
import defpackage.ui1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MediaBrowserCompat {
    public static final boolean b = Log.isLoggable("MediaBrowserCompat", 3);
    public final d a;

    public static class CustomActionResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        public final void a(int i, Bundle bundle) {
        }
    }

    public static class ItemReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        public final void a(int i, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.e(bundle);
            }
            if (i != 0 || bundle == null || !bundle.containsKey(MediaBrowserServiceCompat.KEY_MEDIA_ITEM)) {
                throw null;
            }
            Parcelable parcelable = bundle.getParcelable(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
            if (parcelable != null && !(parcelable instanceof MediaItem)) {
                throw null;
            }
            throw null;
        }
    }

    public static class SearchResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        public final void a(int i, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.e(bundle);
            }
            if (i != 0 || bundle == null || !bundle.containsKey(MediaBrowserServiceCompat.KEY_SEARCH_RESULTS)) {
                throw null;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(MediaBrowserServiceCompat.KEY_SEARCH_RESULTS);
            parcelableArray.getClass();
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((MediaItem) parcelable);
            }
            throw null;
        }
    }

    @RequiresApi(21)
    public static class a {
        @DoNotInline
        public static MediaDescription a(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getDescription();
        }

        @DoNotInline
        public static int b(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getFlags();
        }
    }

    public static class b extends Handler {
        public final WeakReference<i> a;
        public WeakReference<Messenger> b;

        public b(i iVar) {
            this.a = new WeakReference<>(iVar);
        }

        public final void a(Messenger messenger) {
            this.b = new WeakReference<>(messenger);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            WeakReference<Messenger> weakReference = this.b;
            if (weakReference == null || weakReference.get() == null || this.a.get() == null) {
                return;
            }
            Bundle data = message.getData();
            MediaSessionCompat.a(data);
            i iVar = this.a.get();
            Messenger messenger = this.b.get();
            try {
                int i = message.what;
                if (i == 1) {
                    MediaSessionCompat.a(data.getBundle(MediaBrowserProtocol.DATA_ROOT_HINTS));
                    iVar.e(messenger, data.getString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID), (MediaSessionCompat.Token) data.getParcelable(MediaBrowserProtocol.DATA_MEDIA_SESSION_TOKEN));
                } else if (i == 2) {
                    iVar.d(messenger);
                } else if (i != 3) {
                    message.toString();
                } else {
                    Bundle bundle = data.getBundle(MediaBrowserProtocol.DATA_OPTIONS);
                    MediaSessionCompat.a(bundle);
                    MediaSessionCompat.a(data.getBundle(MediaBrowserProtocol.DATA_NOTIFY_CHILDREN_CHANGED_OPTIONS));
                    String string = data.getString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID);
                    data.getParcelableArrayList(MediaBrowserProtocol.DATA_MEDIA_ITEM_LIST);
                    iVar.c(messenger, string, bundle);
                }
            } catch (BadParcelableException unused) {
                if (message.what == 1) {
                    iVar.d(messenger);
                }
            }
        }
    }

    public static class c {
        public final a a;
        public b b;

        @RequiresApi(21)
        public class a extends MediaBrowser.ConnectionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnected() {
                b bVar = c.this.b;
                if (bVar != null) {
                    ((e) bVar).f();
                }
                c.this.a();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionFailed() {
                b bVar = c.this.b;
                if (bVar != null) {
                    bVar.getClass();
                }
                ((MediaButtonReceiver.a) c.this).b();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionSuspended() {
                b bVar = c.this.b;
                if (bVar != null) {
                    e eVar = (e) bVar;
                    eVar.f = null;
                    eVar.g = null;
                    eVar.h = null;
                    eVar.d.a(null);
                }
                ((MediaButtonReceiver.a) c.this).b();
            }
        }

        public interface b {
        }

        public c() {
            if (Build.VERSION.SDK_INT >= 21) {
                this.a = new a();
            } else {
                this.a = null;
            }
        }

        public void a() {
            throw null;
        }
    }

    public interface d {
        @NonNull
        MediaSessionCompat.Token a();

        void b();

        void disconnect();
    }

    @RequiresApi(21)
    public static class e implements d, i, c.b {
        public final Context a;
        public final MediaBrowser b;
        public final Bundle c;
        public final b d = new b(this);
        public final ArrayMap<String, k> e = new ArrayMap<>();
        public j f;
        public Messenger g;
        public MediaSessionCompat.Token h;

        public e(Context context, ComponentName componentName, c cVar) {
            this.a = context;
            Bundle bundle = new Bundle();
            this.c = bundle;
            bundle.putInt(MediaBrowserProtocol.EXTRA_CLIENT_VERSION, 1);
            bundle.putInt(MediaBrowserProtocol.EXTRA_CALLING_PID, Process.myPid());
            cVar.b = this;
            this.b = new MediaBrowser(context, componentName, cVar.a, bundle);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.d
        @NonNull
        public final MediaSessionCompat.Token a() {
            if (this.h == null) {
                this.h = MediaSessionCompat.Token.a(this.b.getSessionToken(), null);
            }
            return this.h;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.d
        public final void b() {
            this.b.connect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public final void c(Messenger messenger, String str, Bundle bundle) {
            if (this.g != messenger) {
                return;
            }
            k kVar = this.e.get(str);
            if (kVar == null) {
                boolean z = MediaBrowserCompat.b;
            } else {
                kVar.a(bundle);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public final void d(Messenger messenger) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.d
        public final void disconnect() {
            Messenger messenger;
            j jVar = this.f;
            if (jVar != null && (messenger = this.g) != null) {
                try {
                    jVar.a(7, null, messenger);
                } catch (RemoteException unused) {
                }
            }
            this.b.disconnect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public final void e(Messenger messenger, String str, MediaSessionCompat.Token token) {
        }

        public final void f() {
            try {
                Bundle extras = this.b.getExtras();
                if (extras == null) {
                    return;
                }
                extras.getInt(MediaBrowserProtocol.EXTRA_SERVICE_VERSION, 0);
                IBinder binder = BundleCompat.getBinder(extras, MediaBrowserProtocol.EXTRA_MESSENGER_BINDER);
                if (binder != null) {
                    this.f = new j(binder, this.c);
                    Messenger messenger = new Messenger(this.d);
                    this.g = messenger;
                    this.d.a(messenger);
                    try {
                        j jVar = this.f;
                        Context context = this.a;
                        Messenger messenger2 = this.g;
                        jVar.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putString(MediaBrowserProtocol.DATA_PACKAGE_NAME, context.getPackageName());
                        bundle.putInt(MediaBrowserProtocol.DATA_CALLING_PID, Process.myPid());
                        bundle.putBundle(MediaBrowserProtocol.DATA_ROOT_HINTS, jVar.b);
                        jVar.a(6, bundle, messenger2);
                    } catch (RemoteException unused) {
                    }
                }
                android.support.v4.media.session.b bVarQ0 = b.a.q0(BundleCompat.getBinder(extras, MediaBrowserProtocol.EXTRA_SESSION_BINDER));
                if (bVarQ0 != null) {
                    this.h = MediaSessionCompat.Token.a(this.b.getSessionToken(), bVarQ0);
                }
            } catch (IllegalStateException unused2) {
            }
        }
    }

    @RequiresApi(23)
    public static class f extends e {
        public f(Context context, ComponentName componentName, c cVar) {
            super(context, componentName, cVar);
        }
    }

    @RequiresApi(26)
    public static class g extends f {
        public g(Context context, ComponentName componentName, c cVar) {
            super(context, componentName, cVar);
        }
    }

    public static class h implements d, i {
        public final Context a;
        public final ComponentName b;
        public final c c;
        public final Bundle d;
        public final b e = new b(this);
        public final ArrayMap<String, k> f = new ArrayMap<>();
        public int g = 1;
        public c h;
        public j i;
        public Messenger j;
        public MediaSessionCompat.Token k;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                h hVar = h.this;
                if (hVar.g == 0) {
                    return;
                }
                hVar.g = 2;
                if (MediaBrowserCompat.b && hVar.h != null) {
                    StringBuilder sbA = p12.a("mServiceConnection should be null. Instead it is ");
                    sbA.append(h.this.h);
                    throw new RuntimeException(sbA.toString());
                }
                if (hVar.i != null) {
                    StringBuilder sbA2 = p12.a("mServiceBinderWrapper should be null. Instead it is ");
                    sbA2.append(h.this.i);
                    throw new RuntimeException(sbA2.toString());
                }
                if (hVar.j != null) {
                    StringBuilder sbA3 = p12.a("mCallbacksMessenger should be null. Instead it is ");
                    sbA3.append(h.this.j);
                    throw new RuntimeException(sbA3.toString());
                }
                Intent intent = new Intent(MediaBrowserServiceCompat.SERVICE_INTERFACE);
                intent.setComponent(h.this.b);
                h hVar2 = h.this;
                c cVar = hVar2.new c();
                hVar2.h = cVar;
                boolean zBindService = false;
                try {
                    zBindService = hVar2.a.bindService(intent, cVar, 1);
                } catch (Exception unused) {
                    l2.c(h.this.b);
                }
                if (!zBindService) {
                    h.this.g();
                    ((MediaButtonReceiver.a) h.this.c).b();
                }
                if (MediaBrowserCompat.b) {
                    h.this.f();
                }
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                h hVar = h.this;
                Messenger messenger = hVar.j;
                if (messenger != null) {
                    try {
                        hVar.i.a(2, null, messenger);
                    } catch (RemoteException unused) {
                        l2.c(h.this.b);
                    }
                }
                h hVar2 = h.this;
                int i = hVar2.g;
                hVar2.g();
                if (i != 0) {
                    h.this.g = i;
                }
                if (MediaBrowserCompat.b) {
                    h.this.f();
                }
            }
        }

        public class c implements ServiceConnection {

            public class a implements Runnable {
                public final /* synthetic */ ComponentName a;
                public final /* synthetic */ IBinder b;

                public a(ComponentName componentName, IBinder iBinder) {
                    this.a = componentName;
                    this.b = iBinder;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z = MediaBrowserCompat.b;
                    if (z) {
                        l2.c(this.a);
                        l2.c(this.b);
                        h.this.f();
                    }
                    if (c.this.a()) {
                        h hVar = h.this;
                        hVar.i = new j(this.b, hVar.d);
                        h.this.j = new Messenger(h.this.e);
                        h hVar2 = h.this;
                        hVar2.e.a(hVar2.j);
                        h hVar3 = h.this;
                        hVar3.g = 2;
                        if (z) {
                            try {
                                hVar3.f();
                            } catch (RemoteException unused) {
                                l2.c(h.this.b);
                                if (MediaBrowserCompat.b) {
                                    h.this.f();
                                    return;
                                }
                                return;
                            }
                        }
                        h hVar4 = h.this;
                        j jVar = hVar4.i;
                        Context context = hVar4.a;
                        Messenger messenger = hVar4.j;
                        jVar.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putString(MediaBrowserProtocol.DATA_PACKAGE_NAME, context.getPackageName());
                        bundle.putInt(MediaBrowserProtocol.DATA_CALLING_PID, Process.myPid());
                        bundle.putBundle(MediaBrowserProtocol.DATA_ROOT_HINTS, jVar.b);
                        jVar.a(1, bundle, messenger);
                    }
                }
            }

            public class b implements Runnable {
                public final /* synthetic */ ComponentName a;

                public b(ComponentName componentName) {
                    this.a = componentName;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (MediaBrowserCompat.b) {
                        l2.c(this.a);
                        l2.c(h.this.h);
                        h.this.f();
                    }
                    if (c.this.a()) {
                        h hVar = h.this;
                        hVar.i = null;
                        hVar.j = null;
                        hVar.e.a(null);
                        h hVar2 = h.this;
                        hVar2.g = 4;
                        ((MediaButtonReceiver.a) hVar2.c).b();
                    }
                }
            }

            public c() {
            }

            public final boolean a() {
                int i;
                h hVar = h.this;
                if (hVar.h == this && (i = hVar.g) != 0 && i != 1) {
                    return true;
                }
                int i2 = hVar.g;
                if (i2 == 0 || i2 == 1) {
                    return false;
                }
                l2.c(hVar.b);
                l2.c(h.this.h);
                return false;
            }

            public final void b(Runnable runnable) {
                if (Thread.currentThread() == h.this.e.getLooper().getThread()) {
                    runnable.run();
                } else {
                    h.this.e.post(runnable);
                }
            }

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                b(new a(componentName, iBinder));
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                b(new b(componentName));
            }
        }

        public h(Context context, ComponentName componentName, c cVar) {
            if (context == null) {
                throw new IllegalArgumentException("context must not be null");
            }
            this.a = context;
            this.b = componentName;
            this.c = cVar;
            this.d = null;
        }

        public static String h(int i) {
            return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? ad0.d("UNKNOWN/", i) : "CONNECT_STATE_SUSPENDED" : "CONNECT_STATE_CONNECTED" : "CONNECT_STATE_CONNECTING" : "CONNECT_STATE_DISCONNECTED" : "CONNECT_STATE_DISCONNECTING";
        }

        @Override // android.support.v4.media.MediaBrowserCompat.d
        @NonNull
        public final MediaSessionCompat.Token a() {
            if (this.g == 3) {
                return this.k;
            }
            throw new IllegalStateException(o12.a(p12.a("getSessionToken() called while not connected(state="), this.g, ")"));
        }

        @Override // android.support.v4.media.MediaBrowserCompat.d
        public final void b() {
            int i = this.g;
            if (i == 0 || i == 1) {
                this.g = 2;
                this.e.post(new a());
            } else {
                StringBuilder sbA = p12.a("connect() called while neigther disconnecting nor disconnected (state=");
                sbA.append(h(this.g));
                sbA.append(")");
                throw new IllegalStateException(sbA.toString());
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public final void c(Messenger messenger, String str, Bundle bundle) {
            if (i(messenger)) {
                if (MediaBrowserCompat.b) {
                    l2.c(this.b);
                }
                k kVar = this.f.get(str);
                if (kVar == null) {
                    return;
                }
                kVar.a(bundle);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public final void d(Messenger messenger) {
            l2.c(this.b);
            if (i(messenger)) {
                int i = this.g;
                if (i != 2) {
                    h(i);
                } else {
                    g();
                    ((MediaButtonReceiver.a) this.c).b();
                }
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.d
        public final void disconnect() {
            this.g = 0;
            this.e.post(new b());
        }

        /* JADX WARN: Type inference failed for: r12v6, types: [java.util.ArrayList, java.util.List<android.os.Bundle>] */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List, java.util.List<android.support.v4.media.MediaBrowserCompat$l>] */
        @Override // android.support.v4.media.MediaBrowserCompat.i
        public final void e(Messenger messenger, String str, MediaSessionCompat.Token token) {
            if (i(messenger)) {
                int i = this.g;
                if (i != 2) {
                    h(i);
                    return;
                }
                this.k = token;
                this.g = 3;
                if (MediaBrowserCompat.b) {
                    f();
                }
                this.c.a();
                try {
                    for (Map.Entry<String, k> entry : this.f.entrySet()) {
                        String key = entry.getKey();
                        k value = entry.getValue();
                        ?? r1 = value.a;
                        ?? r12 = value.b;
                        for (int i2 = 0; i2 < r1.size(); i2++) {
                            j jVar = this.i;
                            Binder binder = ((l) r1.get(i2)).a;
                            Bundle bundle = (Bundle) r12.get(i2);
                            Messenger messenger2 = this.j;
                            jVar.getClass();
                            Bundle bundle2 = new Bundle();
                            bundle2.putString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID, key);
                            BundleCompat.putBinder(bundle2, MediaBrowserProtocol.DATA_CALLBACK_TOKEN, binder);
                            bundle2.putBundle(MediaBrowserProtocol.DATA_OPTIONS, bundle);
                            jVar.a(3, bundle2, messenger2);
                        }
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        public final void f() {
            l2.c(this.b);
            l2.c(this.c);
            l2.c(this.d);
            h(this.g);
            l2.c(this.h);
            l2.c(this.i);
            l2.c(this.j);
            l2.c(this.k);
        }

        public final void g() {
            c cVar = this.h;
            if (cVar != null) {
                this.a.unbindService(cVar);
            }
            this.g = 1;
            this.h = null;
            this.i = null;
            this.j = null;
            this.e.a(null);
            this.k = null;
        }

        public final boolean i(Messenger messenger) {
            int i;
            if (this.j == messenger && (i = this.g) != 0 && i != 1) {
                return true;
            }
            int i2 = this.g;
            if (i2 == 0 || i2 == 1) {
                return false;
            }
            l2.c(this.b);
            l2.c(this.j);
            return false;
        }
    }

    public interface i {
        void c(Messenger messenger, String str, Bundle bundle);

        void d(Messenger messenger);

        void e(Messenger messenger, String str, MediaSessionCompat.Token token);
    }

    public static class j {
        public Messenger a;
        public Bundle b;

        public j(IBinder iBinder, Bundle bundle) {
            this.a = new Messenger(iBinder);
            this.b = bundle;
        }

        public final void a(int i, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.arg1 = 1;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            this.a.send(messageObtain);
        }
    }

    public static class k {
        public final List<l> a = new ArrayList();
        public final List<Bundle> b = new ArrayList();

        /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<android.os.Bundle>] */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<android.os.Bundle>] */
        /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList, java.util.List<android.support.v4.media.MediaBrowserCompat$l>] */
        public final l a(Bundle bundle) {
            for (int i = 0; i < this.b.size(); i++) {
                if (MediaBrowserCompatUtils.areSameOptions((Bundle) this.b.get(i), bundle)) {
                    return (l) this.a.get(i);
                }
            }
            return null;
        }
    }

    public static abstract class l {
        public final Binder a = new Binder();

        @RequiresApi(21)
        public class a extends MediaBrowser.SubscriptionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(@NonNull String str, List<MediaBrowser.MediaItem> list) {
                l.this.getClass();
                l lVar = l.this;
                MediaItem.a(list);
                lVar.getClass();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(@NonNull String str) {
                l.this.getClass();
            }
        }

        @RequiresApi(26)
        public class b extends a {
            public b() {
                super();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(@NonNull String str, @NonNull List<MediaBrowser.MediaItem> list, @NonNull Bundle bundle) {
                MediaSessionCompat.a(bundle);
                l lVar = l.this;
                MediaItem.a(list);
                lVar.getClass();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(@NonNull String str, @NonNull Bundle bundle) {
                MediaSessionCompat.a(bundle);
                l.this.getClass();
            }
        }

        public l() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                new b();
            } else if (i >= 21) {
                new a();
            }
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, c cVar) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            this.a = new g(context, componentName, cVar);
            return;
        }
        if (i2 >= 23) {
            this.a = new f(context, componentName, cVar);
        } else if (i2 >= 21) {
            this.a = new e(context, componentName, cVar);
        } else {
            this.a = new h(context, componentName, cVar);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new a();
        public final int a;
        public final MediaDescriptionCompat b;

        public class a implements Parcelable.Creator<MediaItem> {
            @Override // android.os.Parcelable.Creator
            public final MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final MediaItem[] newArray(int i) {
                return new MediaItem[i];
            }
        }

        public MediaItem(@NonNull MediaDescriptionCompat mediaDescriptionCompat, int i) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("description cannot be null");
            }
            if (TextUtils.isEmpty(mediaDescriptionCompat.a)) {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            this.a = i;
            this.b = mediaDescriptionCompat;
        }

        public static List<MediaItem> a(List<?> list) {
            MediaItem mediaItem;
            if (list == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            for (Object obj : list) {
                if (obj == null || Build.VERSION.SDK_INT < 21) {
                    mediaItem = null;
                } else {
                    MediaBrowser.MediaItem mediaItem2 = (MediaBrowser.MediaItem) obj;
                    mediaItem = new MediaItem(MediaDescriptionCompat.a(a.a(mediaItem2)), a.b(mediaItem2));
                }
                arrayList.add(mediaItem);
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NonNull
        public final String toString() {
            StringBuilder sbB = ui1.b("MediaItem{", "mFlags=");
            sbB.append(this.a);
            sbB.append(", mDescription=");
            sbB.append(this.b);
            sbB.append('}');
            return sbB.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            this.b.writeToParcel(parcel, i);
        }

        public MediaItem(Parcel parcel) {
            this.a = parcel.readInt();
            this.b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }
    }
}
