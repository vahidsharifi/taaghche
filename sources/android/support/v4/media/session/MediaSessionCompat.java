package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.RemoteControlClient;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.b;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.annotation.DoNotInline;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.BundleCompat;
import androidx.core.os.BuildCompat;
import androidx.media.MediaBrowserProtocol;
import androidx.media.MediaSessionManager;
import androidx.media.VolumeProviderCompat;
import androidx.versionedparcelable.ParcelUtils;
import androidx.versionedparcelable.VersionedParcelable;
import com.google.android.exoplayer2.util.MimeTypes;
import defpackage.p12;
import defpackage.v1;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MediaSessionCompat {

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final int d;
    public static int e;
    public final b a;
    public final MediaControllerCompat b;
    public final ArrayList<j> c = new ArrayList<>();

    @SuppressLint({"BanParcelableUsage"})
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new a();
        public ResultReceiver a;

        public class a implements Parcelable.Creator<ResultReceiverWrapper> {
            @Override // android.os.Parcelable.Creator
            public final ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final ResultReceiverWrapper[] newArray(int i) {
                return new ResultReceiverWrapper[i];
            }
        }

        public ResultReceiverWrapper(Parcel parcel) {
            this.a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            this.a.writeToParcel(parcel, i);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new a();
        public final Object b;

        @GuardedBy("mLock")
        public android.support.v4.media.session.b c;
        public final Object a = new Object();

        @GuardedBy("mLock")
        public VersionedParcelable d = null;

        public class a implements Parcelable.Creator<Token> {
            @Override // android.os.Parcelable.Creator
            public final Token createFromParcel(Parcel parcel) {
                return new Token(Build.VERSION.SDK_INT >= 21 ? parcel.readParcelable(null) : parcel.readStrongBinder(), null);
            }

            @Override // android.os.Parcelable.Creator
            public final Token[] newArray(int i) {
                return new Token[i];
            }
        }

        public Token(Object obj, android.support.v4.media.session.b bVar) {
            this.b = obj;
            this.c = bVar;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static Token a(Object obj, android.support.v4.media.session.b bVar) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            if (obj instanceof MediaSession.Token) {
                return new Token(obj, bVar);
            }
            throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public final android.support.v4.media.session.b c() {
            android.support.v4.media.session.b bVar;
            synchronized (this.a) {
                bVar = this.c;
            }
            return bVar;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            Object obj2 = this.b;
            if (obj2 == null) {
                return token.b == null;
            }
            Object obj3 = token.b;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public final int hashCode() {
            Object obj = this.b;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            if (Build.VERSION.SDK_INT >= 21) {
                parcel.writeParcelable((Parcelable) this.b, i);
            } else {
                parcel.writeStrongBinder((IBinder) this.b);
            }
        }
    }

    public static abstract class a {
        public final Object a = new Object();
        public final b b;
        public boolean c;

        @GuardedBy("mLock")
        public WeakReference<b> d;

        @GuardedBy("mLock")
        public HandlerC0003a e;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$a$a, reason: collision with other inner class name */
        public class HandlerC0003a extends Handler {
            public HandlerC0003a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                b bVar;
                a aVar;
                HandlerC0003a handlerC0003a;
                if (message.what == 1) {
                    synchronized (a.this.a) {
                        bVar = a.this.d.get();
                        aVar = a.this;
                        handlerC0003a = aVar.e;
                    }
                    if (bVar == null || aVar != bVar.d() || handlerC0003a == null) {
                        return;
                    }
                    bVar.g((MediaSessionManager.RemoteUserInfo) message.obj);
                    a.this.a(bVar, handlerC0003a);
                    bVar.g(null);
                }
            }
        }

        @RequiresApi(21)
        public class b extends MediaSession.Callback {
            public b() {
            }

            public final e a() {
                e eVar;
                a aVar;
                synchronized (a.this.a) {
                    eVar = (e) a.this.d.get();
                }
                if (eVar != null) {
                    a aVar2 = a.this;
                    synchronized (eVar.c) {
                        aVar = eVar.i;
                    }
                    if (aVar2 == aVar) {
                        return eVar;
                    }
                }
                return null;
            }

            public final void b(b bVar) {
                if (Build.VERSION.SDK_INT >= 28) {
                    return;
                }
                String strM = ((e) bVar).m();
                if (TextUtils.isEmpty(strM)) {
                    strM = MediaSessionManager.RemoteUserInfo.LEGACY_CONTROLLER;
                }
                bVar.g(new MediaSessionManager.RemoteUserInfo(strM, -1, -1));
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
                VersionedParcelable versionedParcelable;
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                b(eVarA);
                try {
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        Bundle bundle2 = new Bundle();
                        Token token = eVarA.b;
                        android.support.v4.media.session.b bVarC = token.c();
                        BundleCompat.putBinder(bundle2, "android.support.v4.media.session.EXTRA_BINDER", bVarC == null ? null : bVarC.asBinder());
                        synchronized (token.a) {
                            versionedParcelable = token.d;
                        }
                        ParcelUtils.putVersionedParcelable(bundle2, "android.support.v4.media.session.SESSION_TOKEN2", versionedParcelable);
                        resultReceiver.send(0, bundle2);
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        a aVar = a.this;
                        aVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        a aVar2 = a.this;
                        bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX");
                        aVar2.getClass();
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        a aVar3 = a.this;
                        aVar3.getClass();
                    } else if (!str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                        a.this.getClass();
                    }
                } catch (BadParcelableException unused) {
                }
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCustomAction(String str, Bundle bundle) {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                b(eVarA);
                try {
                    if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                        MediaSessionCompat.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        a.this.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                        a.this.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                        bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                        MediaSessionCompat.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        a.this.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                        bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                        MediaSessionCompat.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        a.this.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                        MediaSessionCompat.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        a.this.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                        bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                        a.this.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                        bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE");
                        a.this.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                        bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE");
                        a.this.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                        MediaSessionCompat.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        a.this.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                        bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                        a.this.getClass();
                    } else {
                        a.this.getClass();
                    }
                } catch (BadParcelableException unused) {
                }
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onFastForward() {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                b(eVarA);
                a.this.getClass();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final boolean onMediaButtonEvent(Intent intent) {
                e eVarA = a();
                if (eVarA == null) {
                    return false;
                }
                b(eVarA);
                boolean zB = a.this.b(intent);
                eVarA.g(null);
                return zB || super.onMediaButtonEvent(intent);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPause() {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                b(eVarA);
                a.this.c();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlay() {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                b(eVarA);
                a.this.d();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromMediaId(String str, Bundle bundle) {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                b(eVarA);
                a.this.getClass();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromSearch(String str, Bundle bundle) {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                b(eVarA);
                a.this.getClass();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(23)
            public final void onPlayFromUri(Uri uri, Bundle bundle) {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                b(eVarA);
                a.this.getClass();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(24)
            public final void onPrepare() {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                b(eVarA);
                a.this.getClass();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(24)
            public final void onPrepareFromMediaId(String str, Bundle bundle) {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                b(eVarA);
                a.this.getClass();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(24)
            public final void onPrepareFromSearch(String str, Bundle bundle) {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                b(eVarA);
                a.this.getClass();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(24)
            public final void onPrepareFromUri(Uri uri, Bundle bundle) {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                b(eVarA);
                a.this.getClass();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onRewind() {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                b(eVarA);
                a.this.getClass();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSeekTo(long j) {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                b(eVarA);
                a.this.e(j);
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            @RequiresApi(29)
            public final void onSetPlaybackSpeed(float f) {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                b(eVarA);
                a.this.getClass();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetRating(Rating rating) {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                b(eVarA);
                a aVar = a.this;
                RatingCompat.a(rating);
                aVar.getClass();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToNext() {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                b(eVarA);
                a.this.f();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToPrevious() {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                b(eVarA);
                a.this.g();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToQueueItem(long j) {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                b(eVarA);
                a.this.getClass();
                eVarA.g(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onStop() {
                e eVarA = a();
                if (eVarA == null) {
                    return;
                }
                b(eVarA);
                a.this.h();
                eVarA.g(null);
            }
        }

        public a() {
            if (Build.VERSION.SDK_INT >= 21) {
                this.b = new b();
            } else {
                this.b = null;
            }
            this.d = new WeakReference<>(null);
        }

        public final void a(b bVar, Handler handler) {
            if (this.c) {
                this.c = false;
                handler.removeMessages(1);
                PlaybackStateCompat playbackState = bVar.getPlaybackState();
                long j = playbackState == null ? 0L : playbackState.e;
                boolean z = playbackState != null && playbackState.a == 3;
                boolean z2 = (516 & j) != 0;
                boolean z3 = (j & 514) != 0;
                if (z && z3) {
                    c();
                } else {
                    if (z || !z2) {
                        return;
                    }
                    d();
                }
            }
        }

        public final boolean b(Intent intent) {
            b bVar;
            HandlerC0003a handlerC0003a;
            KeyEvent keyEvent;
            if (Build.VERSION.SDK_INT >= 27) {
                return false;
            }
            synchronized (this.a) {
                bVar = this.d.get();
                handlerC0003a = this.e;
            }
            if (bVar == null || handlerC0003a == null || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
                return false;
            }
            MediaSessionManager.RemoteUserInfo remoteUserInfoK = bVar.k();
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 79 && keyCode != 85) {
                a(bVar, handlerC0003a);
                return false;
            }
            if (keyEvent.getRepeatCount() != 0) {
                a(bVar, handlerC0003a);
            } else if (this.c) {
                handlerC0003a.removeMessages(1);
                this.c = false;
                PlaybackStateCompat playbackState = bVar.getPlaybackState();
                if (((playbackState == null ? 0L : playbackState.e) & 32) != 0) {
                    f();
                }
            } else {
                this.c = true;
                handlerC0003a.sendMessageDelayed(handlerC0003a.obtainMessage(1, remoteUserInfoK), ViewConfiguration.getDoubleTapTimeout());
            }
            return true;
        }

        public void c() {
        }

        public void d() {
        }

        public void e(long j) {
        }

        public void f() {
        }

        public void g() {
        }

        public void h() {
        }

        public final void i(b bVar, Handler handler) {
            synchronized (this.a) {
                this.d = new WeakReference<>(bVar);
                HandlerC0003a handlerC0003a = this.e;
                HandlerC0003a handlerC0003a2 = null;
                if (handlerC0003a != null) {
                    handlerC0003a.removeCallbacksAndMessages(null);
                }
                if (bVar != null && handler != null) {
                    handlerC0003a2 = new HandlerC0003a(handler.getLooper());
                }
                this.e = handlerC0003a2;
            }
        }
    }

    public interface b {
        Token a();

        void b(PendingIntent pendingIntent);

        void c(a aVar, Handler handler);

        a d();

        void e(MediaMetadataCompat mediaMetadataCompat);

        void f(PendingIntent pendingIntent);

        void g(MediaSessionManager.RemoteUserInfo remoteUserInfo);

        PlaybackStateCompat getPlaybackState();

        void h(PlaybackStateCompat playbackStateCompat);

        void i();

        void j();

        MediaSessionManager.RemoteUserInfo k();

        void release();
    }

    @RequiresApi(18)
    public static class c extends i {
        public static boolean w = true;

        public class a implements RemoteControlClient.OnPlaybackPositionUpdateListener {
            public a() {
            }

            @Override // android.media.RemoteControlClient.OnPlaybackPositionUpdateListener
            public final void onPlaybackPositionUpdate(long j) {
                c.this.o(18, -1, -1, Long.valueOf(j), null);
            }
        }

        public c(Context context, ComponentName componentName, PendingIntent pendingIntent) {
            super(context, componentName, pendingIntent);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.i, android.support.v4.media.session.MediaSessionCompat.b
        public void c(a aVar, Handler handler) {
            super.c(aVar, handler);
            if (aVar == null) {
                this.i.setPlaybackPositionUpdateListener(null);
            } else {
                this.i.setPlaybackPositionUpdateListener(new a());
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.i
        public int n(long j) {
            int iN = super.n(j);
            return (j & 256) != 0 ? iN | 256 : iN;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.i
        public final void p(PendingIntent pendingIntent, ComponentName componentName) {
            if (w) {
                try {
                    this.h.registerMediaButtonEventReceiver(pendingIntent);
                } catch (NullPointerException unused) {
                    w = false;
                }
            }
            if (w) {
                return;
            }
            this.h.registerMediaButtonEventReceiver(componentName);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.i
        public final void q(PlaybackStateCompat playbackStateCompat) {
            long j = playbackStateCompat.b;
            float f = playbackStateCompat.d;
            long j2 = playbackStateCompat.h;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i = playbackStateCompat.a;
            if (i == 3) {
                long j3 = 0;
                if (j > 0) {
                    if (j2 > 0) {
                        j3 = jElapsedRealtime - j2;
                        if (f > 0.0f && f != 1.0f) {
                            j3 = (long) (j3 * f);
                        }
                    }
                    j += j3;
                }
            }
            this.i.setPlaybackState(m(i), j, f);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.i
        public final void r(PendingIntent pendingIntent, ComponentName componentName) {
            if (w) {
                this.h.unregisterMediaButtonEventReceiver(pendingIntent);
            } else {
                this.h.unregisterMediaButtonEventReceiver(componentName);
            }
        }
    }

    @RequiresApi(19)
    public static class d extends c {

        public class a implements RemoteControlClient.OnMetadataUpdateListener {
            public a() {
            }

            @Override // android.media.RemoteControlClient.OnMetadataUpdateListener
            public final void onMetadataUpdate(int i, Object obj) {
                if (i == 268435457 && (obj instanceof Rating)) {
                    d.this.o(19, -1, -1, RatingCompat.a(obj), null);
                }
            }
        }

        public d(Context context, ComponentName componentName, PendingIntent pendingIntent) {
            super(context, componentName, pendingIntent);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c, android.support.v4.media.session.MediaSessionCompat.i, android.support.v4.media.session.MediaSessionCompat.b
        public final void c(a aVar, Handler handler) {
            super.c(aVar, handler);
            if (aVar == null) {
                this.i.setMetadataUpdateListener(null);
            } else {
                this.i.setMetadataUpdateListener(new a());
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.i
        public final RemoteControlClient.MetadataEditor l(Bundle bundle) {
            RemoteControlClient.MetadataEditor metadataEditorL = super.l(bundle);
            PlaybackStateCompat playbackStateCompat = this.s;
            if (((playbackStateCompat == null ? 0L : playbackStateCompat.e) & 128) != 0) {
                metadataEditorL.addEditableKey(268435457);
            }
            if (bundle == null) {
                return metadataEditorL;
            }
            if (bundle.containsKey("android.media.metadata.YEAR")) {
                metadataEditorL.putLong(8, bundle.getLong("android.media.metadata.YEAR"));
            }
            if (bundle.containsKey("android.media.metadata.RATING")) {
                metadataEditorL.putObject(101, (Object) bundle.getParcelable("android.media.metadata.RATING"));
            }
            if (bundle.containsKey("android.media.metadata.USER_RATING")) {
                metadataEditorL.putObject(268435457, (Object) bundle.getParcelable("android.media.metadata.USER_RATING"));
            }
            return metadataEditorL;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.c, android.support.v4.media.session.MediaSessionCompat.i
        public final int n(long j) {
            int iN = super.n(j);
            return (j & 128) != 0 ? iN | 512 : iN;
        }
    }

    @RequiresApi(21)
    public static class e implements b {
        public final MediaSession a;
        public final Token b;
        public Bundle d;
        public PlaybackStateCompat g;
        public MediaMetadataCompat h;

        @GuardedBy("mLock")
        public a i;

        @GuardedBy("mLock")
        public MediaSessionManager.RemoteUserInfo j;
        public final Object c = new Object();
        public boolean e = false;
        public final RemoteCallbackList<android.support.v4.media.session.a> f = new RemoteCallbackList<>();

        public class a extends b.a {
            public a() {
            }

            @Override // android.support.v4.media.session.b
            public final void A(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void B(int i, int i2) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void C() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void D(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final boolean H(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void K(RatingCompat ratingCompat, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void N(MediaDescriptionCompat mediaDescriptionCompat, int i) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void Q(boolean z) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void U() {
                e.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final void V(int i) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void X() {
                e.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final void a0(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void b(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void c(android.support.v4.media.session.a aVar) {
                if (e.this.e) {
                    return;
                }
                e.this.f.register(aVar, new MediaSessionManager.RemoteUserInfo(MediaSessionManager.RemoteUserInfo.LEGACY_CONTROLLER, Binder.getCallingPid(), Binder.getCallingUid()));
            }

            /* JADX WARN: Incorrect return type in method signature: ()Ljava/util/List<Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;>; */
            @Override // android.support.v4.media.session.b
            public final void c0() {
            }

            @Override // android.support.v4.media.session.b
            public final String e() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void e0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void f() {
            }

            @Override // android.support.v4.media.session.b
            public final void g(RatingCompat ratingCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void g0(long j) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final Bundle getExtras() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final long getFlags() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final MediaMetadataCompat getMetadata() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final String getPackageName() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final PlaybackStateCompat getPlaybackState() {
                e eVar = e.this;
                return MediaSessionCompat.b(eVar.g, eVar.h);
            }

            @Override // android.support.v4.media.session.b
            public final void getRepeatMode() {
                e.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final void h(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final ParcelableVolumeInfo h0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void i(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void i0(int i) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final boolean j() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void k() {
            }

            @Override // android.support.v4.media.session.b
            public final void l(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final PendingIntent n() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void next() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void p() {
                e.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final void pause() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void play() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void prepare() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void previous() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void q(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void r(int i, int i2) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final CharSequence s() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void seekTo(long j) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void setPlaybackSpeed(float f) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void setRepeatMode(int i) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void stop() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void v(String str, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final Bundle x() {
                if (e.this.d == null) {
                    return null;
                }
                return new Bundle(e.this.d);
            }

            @Override // android.support.v4.media.session.b
            public final void y(android.support.v4.media.session.a aVar) {
                e.this.f.unregister(aVar);
            }

            @Override // android.support.v4.media.session.b
            public final void z(String str, Bundle bundle) {
                throw new AssertionError();
            }
        }

        public e(Context context) {
            MediaSession mediaSessionL = l(context);
            this.a = mediaSessionL;
            this.b = new Token(mediaSessionL.getSessionToken(), new a());
            this.d = null;
            mediaSessionL.setFlags(3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final Token a() {
            return this.b;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void b(PendingIntent pendingIntent) {
            this.a.setSessionActivity(pendingIntent);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void c(a aVar, Handler handler) {
            synchronized (this.c) {
                this.i = aVar;
                this.a.setCallback(aVar == null ? null : aVar.b, handler);
                if (aVar != null) {
                    aVar.i(this, handler);
                }
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final a d() {
            a aVar;
            synchronized (this.c) {
                aVar = this.i;
            }
            return aVar;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void e(MediaMetadataCompat mediaMetadataCompat) {
            this.h = mediaMetadataCompat;
            MediaSession mediaSession = this.a;
            if (mediaMetadataCompat.b == null && Build.VERSION.SDK_INT >= 21) {
                Parcel parcelObtain = Parcel.obtain();
                mediaMetadataCompat.writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(parcelObtain);
                parcelObtain.recycle();
            }
            mediaSession.setMetadata(mediaMetadataCompat.b);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void f(PendingIntent pendingIntent) {
            this.a.setMediaButtonReceiver(pendingIntent);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void g(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            synchronized (this.c) {
                this.j = remoteUserInfo;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final PlaybackStateCompat getPlaybackState() {
            return this.g;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void h(PlaybackStateCompat playbackStateCompat) {
            this.g = playbackStateCompat;
            int iBeginBroadcast = this.f.beginBroadcast();
            while (true) {
                iBeginBroadcast--;
                if (iBeginBroadcast < 0) {
                    break;
                } else {
                    try {
                        ((android.support.v4.media.session.a) this.f.getBroadcastItem(iBeginBroadcast)).n0(playbackStateCompat);
                    } catch (RemoteException unused) {
                    }
                }
            }
            this.f.finishBroadcast();
            MediaSession mediaSession = this.a;
            if (playbackStateCompat.l == null && Build.VERSION.SDK_INT >= 21) {
                PlaybackState.Builder builderD = PlaybackStateCompat.b.d();
                PlaybackStateCompat.b.x(builderD, playbackStateCompat.a, playbackStateCompat.b, playbackStateCompat.d, playbackStateCompat.h);
                PlaybackStateCompat.b.u(builderD, playbackStateCompat.c);
                PlaybackStateCompat.b.s(builderD, playbackStateCompat.e);
                PlaybackStateCompat.b.v(builderD, playbackStateCompat.g);
                for (PlaybackStateCompat.CustomAction customAction : playbackStateCompat.i) {
                    PlaybackState.CustomAction customActionB = customAction.e;
                    if (customActionB == null && Build.VERSION.SDK_INT >= 21) {
                        PlaybackState.CustomAction.Builder builderE = PlaybackStateCompat.b.e(customAction.a, customAction.b, customAction.c);
                        PlaybackStateCompat.b.w(builderE, customAction.d);
                        customActionB = PlaybackStateCompat.b.b(builderE);
                    }
                    PlaybackStateCompat.b.a(builderD, customActionB);
                }
                PlaybackStateCompat.b.t(builderD, playbackStateCompat.j);
                if (Build.VERSION.SDK_INT >= 22) {
                    PlaybackStateCompat.c.b(builderD, playbackStateCompat.k);
                }
                playbackStateCompat.l = PlaybackStateCompat.b.c(builderD);
            }
            mediaSession.setPlaybackState(playbackStateCompat.l);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void i() {
            this.a.setActive(true);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        @SuppressLint({"WrongConstant"})
        public final void j() {
            this.a.setFlags(3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public MediaSessionManager.RemoteUserInfo k() {
            MediaSessionManager.RemoteUserInfo remoteUserInfo;
            synchronized (this.c) {
                remoteUserInfo = this.j;
            }
            return remoteUserInfo;
        }

        public MediaSession l(Context context) {
            return new MediaSession(context, "ir.taaghche.player.service.MEDIA_SESSION_TAG");
        }

        public final String m() {
            if (Build.VERSION.SDK_INT < 24) {
                return null;
            }
            try {
                return (String) this.a.getClass().getMethod("getCallingPackage", new Class[0]).invoke(this.a, new Object[0]);
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void release() {
            this.e = true;
            this.f.kill();
            if (Build.VERSION.SDK_INT == 27) {
                try {
                    Field declaredField = this.a.getClass().getDeclaredField("mCallback");
                    declaredField.setAccessible(true);
                    Handler handler = (Handler) declaredField.get(this.a);
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                } catch (Exception unused) {
                }
            }
            this.a.setCallback(null);
            this.a.release();
        }
    }

    @RequiresApi(22)
    public static class f extends e {
        public f(Context context) {
            super(context);
        }
    }

    @RequiresApi(28)
    public static class g extends f {
        public g(Context context) {
            super(context);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.e, android.support.v4.media.session.MediaSessionCompat.b
        public final void g(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.e, android.support.v4.media.session.MediaSessionCompat.b
        @NonNull
        public final MediaSessionManager.RemoteUserInfo k() {
            return new MediaSessionManager.RemoteUserInfo(this.a.getCurrentControllerInfo());
        }
    }

    @RequiresApi(29)
    public static class h extends g {
        public h(Context context) {
            super(context);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.e
        public final MediaSession l(Context context) {
            return new MediaSession(context, "ir.taaghche.player.service.MEDIA_SESSION_TAG", null);
        }
    }

    public static class i implements b {
        public final Context a;
        public final ComponentName b;
        public final PendingIntent c;
        public final Token d;
        public final String e;
        public final Bundle f;
        public final String g;
        public final AudioManager h;
        public final RemoteControlClient i;
        public d l;
        public volatile a o;
        public MediaSessionManager.RemoteUserInfo p;
        public MediaMetadataCompat r;
        public PlaybackStateCompat s;
        public PendingIntent t;
        public int u;
        public int v;
        public final Object j = new Object();
        public final RemoteCallbackList<android.support.v4.media.session.a> k = new RemoteCallbackList<>();
        public boolean m = false;
        public boolean n = false;
        public int q = 3;

        public class a extends VolumeProviderCompat.Callback {
            public a() {
            }

            @Override // androidx.media.VolumeProviderCompat.Callback
            public final void onVolumeChanged(VolumeProviderCompat volumeProviderCompat) {
                i.this.getClass();
                if (volumeProviderCompat != null) {
                    return;
                }
                i iVar = i.this;
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo(iVar.u, iVar.v, volumeProviderCompat.getVolumeControl(), volumeProviderCompat.getMaxVolume(), volumeProviderCompat.getCurrentVolume());
                i iVar2 = i.this;
                int iBeginBroadcast = iVar2.k.beginBroadcast();
                while (true) {
                    iBeginBroadcast--;
                    if (iBeginBroadcast < 0) {
                        iVar2.k.finishBroadcast();
                        return;
                    }
                    try {
                        ((android.support.v4.media.session.a) iVar2.k.getBroadcastItem(iBeginBroadcast)).p0(parcelableVolumeInfo);
                    } catch (RemoteException unused) {
                    }
                }
            }
        }

        public static final class b {
            public final String a;

            public b(String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.a = str;
            }
        }

        public class c extends b.a {
            public c() {
            }

            @Override // android.support.v4.media.session.b
            public final void A(String str, Bundle bundle) {
                u0(9, str, bundle);
            }

            @Override // android.support.v4.media.session.b
            public final void B(int i, int i2) {
                i iVar = i.this;
                if (iVar.u == 2) {
                    return;
                }
                iVar.h.setStreamVolume(iVar.v, i, i2);
            }

            @Override // android.support.v4.media.session.b
            public final void C() {
                r0(16);
            }

            @Override // android.support.v4.media.session.b
            public final void D(Uri uri, Bundle bundle) {
                u0(10, uri, bundle);
            }

            @Override // android.support.v4.media.session.b
            public final boolean H(KeyEvent keyEvent) {
                t0(21, keyEvent);
                return true;
            }

            @Override // android.support.v4.media.session.b
            public final void K(RatingCompat ratingCompat, Bundle bundle) {
                u0(31, ratingCompat, bundle);
            }

            @Override // android.support.v4.media.session.b
            public final void N(MediaDescriptionCompat mediaDescriptionCompat, int i) {
                i.this.o(26, i, 0, mediaDescriptionCompat, null);
            }

            @Override // android.support.v4.media.session.b
            public final void Q(boolean z) {
                t0(29, Boolean.valueOf(z));
            }

            @Override // android.support.v4.media.session.b
            public final void U() {
                i.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final void V(int i) {
                s0(28, i);
            }

            @Override // android.support.v4.media.session.b
            public final void X() {
                i.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final void a0(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                t0(1, new b(str, bundle, resultReceiverWrapper == null ? null : resultReceiverWrapper.a));
            }

            @Override // android.support.v4.media.session.b
            public final void b(String str, Bundle bundle) {
                u0(20, str, bundle);
            }

            @Override // android.support.v4.media.session.b
            public final void c(android.support.v4.media.session.a aVar) {
                if (i.this.m) {
                    try {
                        aVar.M();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                String nameForUid = i.this.a.getPackageManager().getNameForUid(Binder.getCallingUid());
                if (TextUtils.isEmpty(nameForUid)) {
                    nameForUid = MediaSessionManager.RemoteUserInfo.LEGACY_CONTROLLER;
                }
                i.this.k.register(aVar, new MediaSessionManager.RemoteUserInfo(nameForUid, Binder.getCallingPid(), Binder.getCallingUid()));
            }

            /* JADX WARN: Incorrect return type in method signature: ()Ljava/util/List<Landroid/support/v4/media/session/MediaSessionCompat$QueueItem;>; */
            @Override // android.support.v4.media.session.b
            public final void c0() {
                synchronized (i.this.j) {
                    i.this.getClass();
                }
            }

            @Override // android.support.v4.media.session.b
            public final String e() {
                return i.this.g;
            }

            @Override // android.support.v4.media.session.b
            public final void e0() {
                r0(17);
            }

            @Override // android.support.v4.media.session.b
            public final void f() {
            }

            @Override // android.support.v4.media.session.b
            public final void g(RatingCompat ratingCompat) {
                t0(19, ratingCompat);
            }

            @Override // android.support.v4.media.session.b
            public final void g0(long j) {
                t0(11, Long.valueOf(j));
            }

            @Override // android.support.v4.media.session.b
            public final Bundle getExtras() {
                synchronized (i.this.j) {
                    i.this.getClass();
                }
                return null;
            }

            @Override // android.support.v4.media.session.b
            public final long getFlags() {
                long j;
                synchronized (i.this.j) {
                    j = i.this.q;
                }
                return j;
            }

            @Override // android.support.v4.media.session.b
            public final MediaMetadataCompat getMetadata() {
                return i.this.r;
            }

            @Override // android.support.v4.media.session.b
            public final String getPackageName() {
                return i.this.e;
            }

            @Override // android.support.v4.media.session.b
            public final PlaybackStateCompat getPlaybackState() {
                PlaybackStateCompat playbackStateCompat;
                MediaMetadataCompat mediaMetadataCompat;
                synchronized (i.this.j) {
                    i iVar = i.this;
                    playbackStateCompat = iVar.s;
                    mediaMetadataCompat = iVar.r;
                }
                return MediaSessionCompat.b(playbackStateCompat, mediaMetadataCompat);
            }

            @Override // android.support.v4.media.session.b
            public final void getRepeatMode() {
                i.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final void h(Uri uri, Bundle bundle) {
                u0(6, uri, bundle);
            }

            @Override // android.support.v4.media.session.b
            public final ParcelableVolumeInfo h0() {
                int i;
                int i2;
                int streamMaxVolume;
                int streamVolume;
                synchronized (i.this.j) {
                    i iVar = i.this;
                    i = iVar.u;
                    i2 = iVar.v;
                    iVar.getClass();
                    if (i == 2) {
                        throw null;
                    }
                    streamMaxVolume = i.this.h.getStreamMaxVolume(i2);
                    streamVolume = i.this.h.getStreamVolume(i2);
                }
                return new ParcelableVolumeInfo(i, i2, 2, streamMaxVolume, streamVolume);
            }

            @Override // android.support.v4.media.session.b
            public final void i(MediaDescriptionCompat mediaDescriptionCompat) {
                t0(27, mediaDescriptionCompat);
            }

            @Override // android.support.v4.media.session.b
            public final void i0(int i) {
                s0(30, i);
            }

            @Override // android.support.v4.media.session.b
            public final boolean j() {
                return true;
            }

            @Override // android.support.v4.media.session.b
            public final void k() {
            }

            @Override // android.support.v4.media.session.b
            public final void l(MediaDescriptionCompat mediaDescriptionCompat) {
                t0(25, mediaDescriptionCompat);
            }

            @Override // android.support.v4.media.session.b
            public final PendingIntent n() {
                PendingIntent pendingIntent;
                synchronized (i.this.j) {
                    pendingIntent = i.this.t;
                }
                return pendingIntent;
            }

            @Override // android.support.v4.media.session.b
            public final void next() {
                r0(14);
            }

            @Override // android.support.v4.media.session.b
            public final void p() {
                i.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final void pause() {
                r0(12);
            }

            @Override // android.support.v4.media.session.b
            public final void play() {
                r0(7);
            }

            @Override // android.support.v4.media.session.b
            public final void prepare() {
                r0(3);
            }

            @Override // android.support.v4.media.session.b
            public final void previous() {
                r0(15);
            }

            @Override // android.support.v4.media.session.b
            public final void q(String str, Bundle bundle) {
                u0(5, str, bundle);
            }

            @Override // android.support.v4.media.session.b
            public final void r(int i, int i2) {
                i iVar = i.this;
                if (iVar.u == 2) {
                    return;
                }
                iVar.h.adjustStreamVolume(iVar.v, i, i2);
            }

            public final void r0(int i) {
                i.this.o(i, 0, 0, null, null);
            }

            @Override // android.support.v4.media.session.b
            public final CharSequence s() {
                i.this.getClass();
                return null;
            }

            public final void s0(int i, int i2) {
                i.this.o(i, i2, 0, null, null);
            }

            @Override // android.support.v4.media.session.b
            public final void seekTo(long j) {
                t0(18, Long.valueOf(j));
            }

            @Override // android.support.v4.media.session.b
            public final void setPlaybackSpeed(float f) {
                t0(32, Float.valueOf(f));
            }

            @Override // android.support.v4.media.session.b
            public final void setRepeatMode(int i) {
                s0(23, i);
            }

            @Override // android.support.v4.media.session.b
            public final void stop() {
                r0(13);
            }

            public final void t0(int i, Object obj) {
                i.this.o(i, 0, 0, obj, null);
            }

            public final void u0(int i, Object obj, Bundle bundle) {
                i.this.o(i, 0, 0, obj, bundle);
            }

            @Override // android.support.v4.media.session.b
            public final void v(String str, Bundle bundle) {
                u0(4, str, bundle);
            }

            @Override // android.support.v4.media.session.b
            public final Bundle x() {
                if (i.this.f == null) {
                    return null;
                }
                return new Bundle(i.this.f);
            }

            @Override // android.support.v4.media.session.b
            public final void y(android.support.v4.media.session.a aVar) {
                i.this.k.unregister(aVar);
            }

            @Override // android.support.v4.media.session.b
            public final void z(String str, Bundle bundle) {
                u0(8, str, bundle);
            }
        }

        public class d extends Handler {
            public d(Looper looper) {
                super(looper);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                long j;
                a aVar = i.this.o;
                if (aVar == null) {
                    return;
                }
                Bundle data = message.getData();
                MediaSessionCompat.a(data);
                i.this.g(new MediaSessionManager.RemoteUserInfo(data.getString("data_calling_pkg"), data.getInt(MediaBrowserProtocol.DATA_CALLING_PID), data.getInt(MediaBrowserProtocol.DATA_CALLING_UID)));
                MediaSessionCompat.a(data.getBundle("data_extras"));
                try {
                    switch (message.what) {
                        case 1:
                            String str = ((b) message.obj).a;
                            break;
                        case 2:
                            i iVar = i.this;
                            int i = message.arg1;
                            if (iVar.u != 2) {
                                iVar.h.adjustStreamVolume(iVar.v, i, 0);
                            }
                            break;
                        case 4:
                            break;
                        case 5:
                            break;
                        case 6:
                            break;
                        case 7:
                            aVar.d();
                            break;
                        case 8:
                            break;
                        case 9:
                            break;
                        case 10:
                            break;
                        case 11:
                            ((Long) message.obj).longValue();
                            break;
                        case 12:
                            aVar.c();
                            break;
                        case 13:
                            aVar.h();
                            break;
                        case 14:
                            aVar.f();
                            break;
                        case 15:
                            aVar.g();
                            break;
                        case 18:
                            aVar.e(((Long) message.obj).longValue());
                            break;
                        case 19:
                            break;
                        case 20:
                            break;
                        case 21:
                            KeyEvent keyEvent = (KeyEvent) message.obj;
                            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                            intent.putExtra("android.intent.extra.KEY_EVENT", keyEvent);
                            if (!aVar.b(intent) && keyEvent != null && keyEvent.getAction() == 0) {
                                PlaybackStateCompat playbackStateCompat = i.this.s;
                                long j2 = playbackStateCompat == null ? 0L : playbackStateCompat.e;
                                int keyCode = keyEvent.getKeyCode();
                                if (keyCode != 126) {
                                    if (keyCode != 127) {
                                        switch (keyCode) {
                                            case 86:
                                                if ((j2 & 1) != 0) {
                                                    aVar.h();
                                                }
                                                break;
                                            case 87:
                                                if ((j2 & 32) != 0) {
                                                    aVar.f();
                                                }
                                                break;
                                            case 88:
                                                if ((j2 & 16) != 0) {
                                                    aVar.g();
                                                }
                                                break;
                                            case 89:
                                                j = 8;
                                                int i2 = ((j2 & j) > 0L ? 1 : ((j2 & j) == 0L ? 0 : -1));
                                                break;
                                            case 90:
                                                j = 64;
                                                int i22 = ((j2 & j) > 0L ? 1 : ((j2 & j) == 0L ? 0 : -1));
                                                break;
                                        }
                                    } else {
                                        if ((j2 & 2) != 0) {
                                            aVar.c();
                                        }
                                        break;
                                    }
                                } else {
                                    if ((j2 & 4) != 0) {
                                        aVar.d();
                                    }
                                    break;
                                }
                            }
                            break;
                        case 22:
                            i iVar2 = i.this;
                            int i3 = message.arg1;
                            if (iVar2.u != 2) {
                                iVar2.h.setStreamVolume(iVar2.v, i3, 0);
                            }
                            break;
                        case 25:
                            break;
                        case 26:
                            break;
                        case 27:
                            break;
                        case 28:
                            i.this.getClass();
                            break;
                        case 29:
                            ((Boolean) message.obj).booleanValue();
                            break;
                        case 31:
                            break;
                        case 32:
                            ((Float) message.obj).floatValue();
                            break;
                    }
                } finally {
                    i.this.g(null);
                }
            }
        }

        public i(Context context, ComponentName componentName, PendingIntent pendingIntent) {
            new a();
            if (componentName == null) {
                throw new IllegalArgumentException("MediaButtonReceiver component may not be null");
            }
            this.a = context;
            this.e = context.getPackageName();
            this.f = null;
            this.h = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            this.g = "ir.taaghche.player.service.MEDIA_SESSION_TAG";
            this.b = componentName;
            this.c = pendingIntent;
            this.d = new Token(new c(), null);
            this.u = 1;
            this.v = 3;
            this.i = new RemoteControlClient(pendingIntent);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final Token a() {
            return this.d;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void b(PendingIntent pendingIntent) {
            synchronized (this.j) {
                this.t = pendingIntent;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void c(a aVar, Handler handler) {
            synchronized (this.j) {
                d dVar = this.l;
                if (dVar != null) {
                    dVar.removeCallbacksAndMessages(null);
                }
                this.l = (aVar == null || handler == null) ? null : new d(handler.getLooper());
                if (this.o != aVar && this.o != null) {
                    this.o.i(null, null);
                }
                this.o = aVar;
                if (this.o != null) {
                    this.o.i(this, handler);
                }
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final a d() {
            a aVar;
            synchronized (this.j) {
                aVar = this.o;
            }
            return aVar;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void e(MediaMetadataCompat mediaMetadataCompat) {
            if (mediaMetadataCompat != null) {
                mediaMetadataCompat = new MediaMetadataCompat(new MediaMetadataCompat.b(mediaMetadataCompat, MediaSessionCompat.e).a);
            }
            synchronized (this.j) {
                this.r = mediaMetadataCompat;
            }
            int iBeginBroadcast = this.k.beginBroadcast();
            while (true) {
                iBeginBroadcast--;
                if (iBeginBroadcast < 0) {
                    break;
                } else {
                    try {
                        ((android.support.v4.media.session.a) this.k.getBroadcastItem(iBeginBroadcast)).O(mediaMetadataCompat);
                    } catch (RemoteException unused) {
                    }
                }
            }
            this.k.finishBroadcast();
            if (this.n) {
                l(mediaMetadataCompat == null ? null : new Bundle(mediaMetadataCompat.a)).apply();
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void f(PendingIntent pendingIntent) {
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void g(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            synchronized (this.j) {
                this.p = remoteUserInfo;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final PlaybackStateCompat getPlaybackState() {
            PlaybackStateCompat playbackStateCompat;
            synchronized (this.j) {
                playbackStateCompat = this.s;
            }
            return playbackStateCompat;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void h(PlaybackStateCompat playbackStateCompat) {
            synchronized (this.j) {
                this.s = playbackStateCompat;
            }
            int iBeginBroadcast = this.k.beginBroadcast();
            while (true) {
                iBeginBroadcast--;
                if (iBeginBroadcast < 0) {
                    break;
                } else {
                    try {
                        ((android.support.v4.media.session.a) this.k.getBroadcastItem(iBeginBroadcast)).n0(playbackStateCompat);
                    } catch (RemoteException unused) {
                    }
                }
            }
            this.k.finishBroadcast();
            if (this.n) {
                if (playbackStateCompat == null) {
                    this.i.setPlaybackState(0);
                    this.i.setTransportControlFlags(0);
                } else {
                    q(playbackStateCompat);
                    this.i.setTransportControlFlags(n(playbackStateCompat.e));
                }
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void i() {
            if (true == this.n) {
                return;
            }
            this.n = true;
            s();
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void j() {
            synchronized (this.j) {
                this.q = 3;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final MediaSessionManager.RemoteUserInfo k() {
            MediaSessionManager.RemoteUserInfo remoteUserInfo;
            synchronized (this.j) {
                remoteUserInfo = this.p;
            }
            return remoteUserInfo;
        }

        public RemoteControlClient.MetadataEditor l(Bundle bundle) {
            RemoteControlClient.MetadataEditor metadataEditorEditMetadata = this.i.editMetadata(true);
            if (bundle == null) {
                return metadataEditorEditMetadata;
            }
            if (bundle.containsKey("android.media.metadata.ART")) {
                Bitmap bitmapCopy = (Bitmap) bundle.getParcelable("android.media.metadata.ART");
                if (bitmapCopy != null) {
                    bitmapCopy = bitmapCopy.copy(bitmapCopy.getConfig(), false);
                }
                metadataEditorEditMetadata.putBitmap(100, bitmapCopy);
            } else if (bundle.containsKey("android.media.metadata.ALBUM_ART")) {
                Bitmap bitmapCopy2 = (Bitmap) bundle.getParcelable("android.media.metadata.ALBUM_ART");
                if (bitmapCopy2 != null) {
                    bitmapCopy2 = bitmapCopy2.copy(bitmapCopy2.getConfig(), false);
                }
                metadataEditorEditMetadata.putBitmap(100, bitmapCopy2);
            }
            if (bundle.containsKey("android.media.metadata.ALBUM")) {
                metadataEditorEditMetadata.putString(1, bundle.getString("android.media.metadata.ALBUM"));
            }
            if (bundle.containsKey("android.media.metadata.ALBUM_ARTIST")) {
                metadataEditorEditMetadata.putString(13, bundle.getString("android.media.metadata.ALBUM_ARTIST"));
            }
            if (bundle.containsKey("android.media.metadata.ARTIST")) {
                metadataEditorEditMetadata.putString(2, bundle.getString("android.media.metadata.ARTIST"));
            }
            if (bundle.containsKey("android.media.metadata.AUTHOR")) {
                metadataEditorEditMetadata.putString(3, bundle.getString("android.media.metadata.AUTHOR"));
            }
            if (bundle.containsKey("android.media.metadata.COMPILATION")) {
                metadataEditorEditMetadata.putString(15, bundle.getString("android.media.metadata.COMPILATION"));
            }
            if (bundle.containsKey("android.media.metadata.COMPOSER")) {
                metadataEditorEditMetadata.putString(4, bundle.getString("android.media.metadata.COMPOSER"));
            }
            if (bundle.containsKey("android.media.metadata.DATE")) {
                metadataEditorEditMetadata.putString(5, bundle.getString("android.media.metadata.DATE"));
            }
            if (bundle.containsKey("android.media.metadata.DISC_NUMBER")) {
                metadataEditorEditMetadata.putLong(14, bundle.getLong("android.media.metadata.DISC_NUMBER"));
            }
            if (bundle.containsKey("android.media.metadata.DURATION")) {
                metadataEditorEditMetadata.putLong(9, bundle.getLong("android.media.metadata.DURATION"));
            }
            if (bundle.containsKey("android.media.metadata.GENRE")) {
                metadataEditorEditMetadata.putString(6, bundle.getString("android.media.metadata.GENRE"));
            }
            if (bundle.containsKey("android.media.metadata.TITLE")) {
                metadataEditorEditMetadata.putString(7, bundle.getString("android.media.metadata.TITLE"));
            }
            if (bundle.containsKey("android.media.metadata.TRACK_NUMBER")) {
                metadataEditorEditMetadata.putLong(0, bundle.getLong("android.media.metadata.TRACK_NUMBER"));
            }
            if (bundle.containsKey("android.media.metadata.WRITER")) {
                metadataEditorEditMetadata.putString(11, bundle.getString("android.media.metadata.WRITER"));
            }
            return metadataEditorEditMetadata;
        }

        public final int m(int i) {
            switch (i) {
                case 0:
                    return 0;
                case 1:
                    return 1;
                case 2:
                    return 2;
                case 3:
                    return 3;
                case 4:
                    return 4;
                case 5:
                    return 5;
                case 6:
                case 8:
                    return 8;
                case 7:
                    return 9;
                case 9:
                    return 7;
                case 10:
                case 11:
                    return 6;
                default:
                    return -1;
            }
        }

        public int n(long j) {
            int i = (1 & j) != 0 ? 32 : 0;
            if ((2 & j) != 0) {
                i |= 16;
            }
            if ((4 & j) != 0) {
                i |= 4;
            }
            if ((8 & j) != 0) {
                i |= 2;
            }
            if ((16 & j) != 0) {
                i |= 1;
            }
            if ((32 & j) != 0) {
                i |= 128;
            }
            if ((64 & j) != 0) {
                i |= 64;
            }
            return (j & 512) != 0 ? i | 8 : i;
        }

        public final void o(int i, int i2, int i3, Object obj, Bundle bundle) {
            synchronized (this.j) {
                d dVar = this.l;
                if (dVar != null) {
                    Message messageObtainMessage = dVar.obtainMessage(i, i2, i3, obj);
                    Bundle bundle2 = new Bundle();
                    int callingUid = Binder.getCallingUid();
                    bundle2.putInt(MediaBrowserProtocol.DATA_CALLING_UID, callingUid);
                    String nameForUid = this.a.getPackageManager().getNameForUid(callingUid);
                    if (TextUtils.isEmpty(nameForUid)) {
                        nameForUid = MediaSessionManager.RemoteUserInfo.LEGACY_CONTROLLER;
                    }
                    bundle2.putString("data_calling_pkg", nameForUid);
                    int callingPid = Binder.getCallingPid();
                    if (callingPid > 0) {
                        bundle2.putInt(MediaBrowserProtocol.DATA_CALLING_PID, callingPid);
                    } else {
                        bundle2.putInt(MediaBrowserProtocol.DATA_CALLING_PID, -1);
                    }
                    if (bundle != null) {
                        bundle2.putBundle("data_extras", bundle);
                    }
                    messageObtainMessage.setData(bundle2);
                    messageObtainMessage.sendToTarget();
                }
            }
        }

        public void p(PendingIntent pendingIntent, ComponentName componentName) {
            this.h.registerMediaButtonEventReceiver(componentName);
        }

        public void q(PlaybackStateCompat playbackStateCompat) {
            this.i.setPlaybackState(m(playbackStateCompat.a));
        }

        public void r(PendingIntent pendingIntent, ComponentName componentName) {
            this.h.unregisterMediaButtonEventReceiver(componentName);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final void release() {
            this.n = false;
            this.m = true;
            s();
            int iBeginBroadcast = this.k.beginBroadcast();
            while (true) {
                iBeginBroadcast--;
                if (iBeginBroadcast < 0) {
                    this.k.finishBroadcast();
                    this.k.kill();
                    c(null, null);
                    return;
                }
                try {
                    ((android.support.v4.media.session.a) this.k.getBroadcastItem(iBeginBroadcast)).M();
                } catch (RemoteException unused) {
                }
            }
        }

        public final void s() {
            if (!this.n) {
                r(this.c, this.b);
                this.i.setPlaybackState(0);
                this.h.unregisterRemoteControlClient(this.i);
            } else {
                p(this.c, this.b);
                this.h.registerRemoteControlClient(this.i);
                e(this.r);
                h(this.s);
            }
        }
    }

    public interface j {
        void a();
    }

    static {
        d = BuildCompat.isAtLeastS() ? 33554432 : 0;
    }

    public MediaSessionCompat(@NonNull Context context, @Nullable ComponentName componentName) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        if (TextUtils.isEmpty("ir.taaghche.player.service.MEDIA_SESSION_TAG")) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, d);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 21) {
            if (i2 >= 29) {
                this.a = new h(context);
            } else if (i2 >= 28) {
                this.a = new g(context);
            } else if (i2 >= 22) {
                this.a = new f(context);
            } else {
                this.a = new e(context);
            }
            c(new android.support.v4.media.session.c(), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
            this.a.f(broadcast);
        } else if (i2 >= 19) {
            this.a = new d(context, componentName, broadcast);
        } else if (i2 >= 18) {
            this.a = new c(context, componentName, broadcast);
        } else {
            this.a = new i(context, componentName, broadcast);
        }
        this.b = new MediaControllerCompat(context, this);
        if (e == 0) {
            e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void a(@Nullable Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    public static PlaybackStateCompat b(PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat) {
        if (playbackStateCompat == null) {
            return playbackStateCompat;
        }
        long jD = -1;
        if (playbackStateCompat.b == -1) {
            return playbackStateCompat;
        }
        int i2 = playbackStateCompat.a;
        if (i2 != 3 && i2 != 4 && i2 != 5) {
            return playbackStateCompat;
        }
        if (playbackStateCompat.h <= 0) {
            return playbackStateCompat;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = ((long) (playbackStateCompat.d * (jElapsedRealtime - r2))) + playbackStateCompat.b;
        if (mediaMetadataCompat != null && mediaMetadataCompat.a.containsKey("android.media.metadata.DURATION")) {
            jD = mediaMetadataCompat.d("android.media.metadata.DURATION");
        }
        long j3 = (jD < 0 || j2 <= jD) ? j2 < 0 ? 0L : j2 : jD;
        ArrayList arrayList = new ArrayList();
        long j4 = playbackStateCompat.c;
        long j5 = playbackStateCompat.e;
        int i3 = playbackStateCompat.f;
        CharSequence charSequence = playbackStateCompat.g;
        List<PlaybackStateCompat.CustomAction> list = playbackStateCompat.i;
        if (list != null) {
            arrayList.addAll(list);
        }
        return new PlaybackStateCompat(playbackStateCompat.a, j3, j4, playbackStateCompat.d, j5, i3, charSequence, jElapsedRealtime, arrayList, playbackStateCompat.j, playbackStateCompat.k);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static Bundle e(@Nullable Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        a(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            return null;
        }
    }

    public final void c(a aVar, Handler handler) {
        b bVar = this.a;
        if (handler == null) {
            handler = new Handler();
        }
        bVar.c(aVar, handler);
    }

    public final void d(PlaybackStateCompat playbackStateCompat) {
        this.a.h(playbackStateCompat);
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new a();
        public final MediaDescriptionCompat a;
        public final long b;

        public class a implements Parcelable.Creator<QueueItem> {
            @Override // android.os.Parcelable.Creator
            public final QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final QueueItem[] newArray(int i) {
                return new QueueItem[i];
            }
        }

        @RequiresApi(21)
        public static class b {
            @DoNotInline
            public static MediaSession.QueueItem a(MediaDescription mediaDescription, long j) {
                return new MediaSession.QueueItem(mediaDescription, j);
            }

            @DoNotInline
            public static MediaDescription b(MediaSession.QueueItem queueItem) {
                return queueItem.getDescription();
            }

            @DoNotInline
            public static long c(MediaSession.QueueItem queueItem) {
                return queueItem.getQueueId();
            }
        }

        public QueueItem(MediaDescriptionCompat mediaDescriptionCompat, long j) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (j == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.a = mediaDescriptionCompat;
            this.b = j;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sbA = p12.a("MediaSession.QueueItem {Description=");
            sbA.append(this.a);
            sbA.append(", Id=");
            return v1.d(sbA, this.b, " }");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            this.a.writeToParcel(parcel, i);
            parcel.writeLong(this.b);
        }

        public QueueItem(Parcel parcel) {
            this.a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.b = parcel.readLong();
        }
    }
}
