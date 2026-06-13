package ir.taaghche.player.service;

import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.net.wifi.WifiManager;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media.session.MediaButtonReceiver;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.database.StandaloneDatabaseProvider;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSource;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import com.google.android.exoplayer2.upstream.cache.SimpleCache;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.firebase.messaging.Constants;
import defpackage.ab0;
import defpackage.b50;
import defpackage.bj2;
import defpackage.dj2;
import defpackage.ej2;
import defpackage.fi2;
import defpackage.fi3;
import defpackage.fp1;
import defpackage.g60;
import defpackage.gi2;
import defpackage.h22;
import defpackage.he0;
import defpackage.jp;
import defpackage.jq3;
import defpackage.kb;
import defpackage.kx3;
import defpackage.le3;
import defpackage.lf;
import defpackage.m80;
import defpackage.ma0;
import defpackage.mj2;
import defpackage.np;
import defpackage.nt;
import defpackage.oi3;
import defpackage.pa;
import defpackage.pe;
import defpackage.pq0;
import defpackage.qj2;
import defpackage.rm0;
import defpackage.rt0;
import defpackage.sj2;
import defpackage.st0;
import defpackage.t81;
import defpackage.tj2;
import defpackage.u12;
import defpackage.u4;
import defpackage.ug1;
import defpackage.uj2;
import defpackage.um1;
import defpackage.vs3;
import defpackage.w31;
import defpackage.wg2;
import defpackage.wm0;
import defpackage.wv2;
import defpackage.xm0;
import defpackage.ye;
import defpackage.zn;
import ir.taaghche.player.receiver.MediaButtonsReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioPlayerService extends Hilt_AudioPlayerService implements AudioManager.OnAudioFocusChangeListener, Player.Listener {
    public static final a G = new a();
    public static boolean H;
    public sj2 A;
    public SimpleCache B;
    public boolean C;
    public AudioManager D;
    public ExoPlayer E;
    public boolean F;
    public rm0 d;
    public g60 e;
    public oi3 f;
    public he0 g;
    public kx3 h;
    public nt i;
    public vs3 j;
    public rt0 k;
    public jp l;
    public tj2 m;
    public final fi3 n = (fi3) t81.o(new d());
    public final fi3 o = (fi3) t81.o(new c());
    public final fi3 p = (fi3) t81.o(new e());
    public AudioFocusRequest q;
    public ye r;
    public um1 s;
    public um1 y;
    public WifiManager.WifiLock z;

    public static final class a {
    }

    public final class b extends Binder {
        public b() {
        }
    }

    public static final class c extends fp1 implements w31<u4> {
        public c() {
            super(0);
        }

        @Override // defpackage.w31
        public final u4 invoke() {
            return new u4(AudioPlayerService.this);
        }
    }

    public static final class d extends fp1 implements w31<MediaButtonsReceiver> {
        public d() {
            super(0);
        }

        @Override // defpackage.w31
        public final MediaButtonsReceiver invoke() {
            return new MediaButtonsReceiver(AudioPlayerService.this);
        }
    }

    public static final class e extends fp1 implements w31<h22> {
        public e() {
            super(0);
        }

        @Override // defpackage.w31
        public final h22 invoke() {
            return new h22(AudioPlayerService.this);
        }
    }

    public final void A() {
        u12 u12Var;
        String strH;
        o();
        ExoPlayer exoPlayer = this.E;
        if (exoPlayer != null) {
            exoPlayer.addListener(this);
        }
        ExoPlayer exoPlayer2 = this.E;
        if (exoPlayer2 != null) {
            exoPlayer2.setPlayWhenReady(false);
        }
        zn znVarE = e();
        if (!t(znVarE)) {
            this.C = true;
            um1 um1Var = this.s;
            if (um1Var != null) {
                st0.a(um1Var);
            }
            this.s = l().b(pe.class).a(new lf(this, znVarE));
            ye yeVar = this.r;
            if (yeVar != null) {
                String link = e().getLink();
                kb.e(link, "getActiveBookFile().link");
                ye.a aVar = new ye.a(yeVar.a, link);
                aVar.b = (le3) m80.f(aVar.b(), null, 0, new ab0(aVar, new jq3[0], null), 3);
                return;
            }
            return;
        }
        this.C = false;
        try {
            if (ma0.m(znVarE.getWrappedKeyBase64())) {
                MediaItem mediaItemBuild = new MediaItem.Builder().setMimeType(MimeTypes.BASE_TYPE_AUDIO).setUri(znVarE.getStoragePath()).build();
                kb.e(mediaItemBuild, "Builder()\n              …                 .build()");
                ExoPlayer exoPlayer3 = this.E;
                if (exoPlayer3 != null) {
                    exoPlayer3.setMediaItem(mediaItemBuild);
                }
            } else {
                ye yeVar2 = this.r;
                if (yeVar2 != null) {
                    yeVar2.a();
                }
                ye yeVar3 = this.r;
                if (yeVar3 != null) {
                    String storagePath = znVarE.getStoragePath();
                    kb.e(storagePath, "activeFile.storagePath");
                    yeVar3.b(storagePath, znVarE);
                }
                ye yeVar4 = this.r;
                if (yeVar4 != null && (u12Var = yeVar4.b) != null && (strH = u12Var.h()) != null) {
                    MediaItem mediaItemBuild2 = new MediaItem.Builder().setMimeType(MimeTypes.BASE_TYPE_AUDIO).setUri(strH).build();
                    kb.e(mediaItemBuild2, "Builder()\n              …                 .build()");
                    ExoPlayer exoPlayer4 = this.E;
                    if (exoPlayer4 != null) {
                        exoPlayer4.setMediaItem(mediaItemBuild2);
                    }
                }
            }
            ExoPlayer exoPlayer5 = this.E;
            if (exoPlayer5 != null) {
                exoPlayer5.prepare();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void B(MediaItem mediaItem) {
        SimpleCache simpleCache;
        synchronized (this) {
            if (this.B == null) {
                this.B = new SimpleCache(new File(getExternalFilesDir(null), jp.COL_DOWNLOADS), new LeastRecentlyUsedCacheEvictor(838860800L), new StandaloneDatabaseProvider(this));
            }
            simpleCache = this.B;
            kb.c(simpleCache);
        }
        CacheDataSink.Factory cache = new CacheDataSink.Factory().setCache(simpleCache);
        kb.e(cache, "Factory()\n            .setCache(cache)");
        CacheDataSource.Factory flags = new CacheDataSource.Factory().setCache(simpleCache).setCacheWriteDataSinkFactory(cache).setCacheReadDataSourceFactory(new FileDataSource.Factory()).setUpstreamDataSourceFactory(new DefaultDataSource.Factory(this, new DefaultHttpDataSource.Factory())).setFlags(2);
        kb.e(flags, "Factory()\n            .s…AG_IGNORE_CACHE_ON_ERROR)");
        ProgressiveMediaSource progressiveMediaSourceCreateMediaSource = new ProgressiveMediaSource.Factory(flags).createMediaSource(mediaItem);
        kb.e(progressiveMediaSourceCreateMediaSource, "Factory(buildCacheDataSo…ateMediaSource(mediaItem)");
        ExoPlayer exoPlayer = this.E;
        if (exoPlayer != null) {
            exoPlayer.setMediaSource(progressiveMediaSourceCreateMediaSource);
        }
    }

    public final void C() {
        b();
        stopForeground(true);
        ExoPlayer exoPlayer = this.E;
        if (exoPlayer != null) {
            exoPlayer.removeListener(this);
        }
        ExoPlayer exoPlayer2 = this.E;
        if (exoPlayer2 != null) {
            exoPlayer2.release();
        }
        SimpleCache simpleCache = this.B;
        if (simpleCache != null) {
            simpleCache.release();
        }
        this.E = null;
        this.B = null;
        ye yeVar = this.r;
        if (yeVar != null) {
            yeVar.a();
        }
        WifiManager.WifiLock wifiLock = this.z;
        if (wifiLock != null && wifiLock.isHeld()) {
            WifiManager.WifiLock wifiLock2 = this.z;
            if (wifiLock2 != null) {
                wifiLock2.release();
            }
            this.z = null;
        }
        this.r = null;
        this.A = null;
        this.q = null;
        this.D = null;
        um1 um1Var = this.s;
        if (um1Var != null) {
            st0.a(um1Var);
        }
        um1 um1Var2 = this.y;
        if (um1Var2 != null) {
            st0.a(um1Var2);
        }
        if (r()) {
            l().e(new pq0(d().getId(), 3));
        }
    }

    public final void D(jp jpVar) {
        if (d().hasAudioFileOnLocal()) {
            k().W(jpVar.getId(), jpVar.getLastAudioFileIndex(), jpVar.getLastAudioFilePosition());
            k().Y(jpVar.getId());
            k().X(jpVar.getId(), jpVar.getLastAudioFileIndex(), jpVar.getLastAudioFilePosition());
        }
    }

    public final void E(jp jpVar) {
        if ((m().e instanceof bj2) || !jpVar.hasAudioFileOnLocal()) {
            return;
        }
        jpVar.setLastAudioFileIndex(h());
        jpVar.setLastAudioFilePosition(j());
        D(jpVar);
        m().f().a();
    }

    public final void F(int i, int i2, boolean z) {
        d().setLastAudioFilePosition(0);
        d().setLastAudioFileIndex(i2);
        if (z) {
            k().W(i, i2, 0);
            k().Y(i);
            k().X(i, i2, 0);
        }
    }

    public final void a() {
        f().a();
    }

    public final void b() {
        a();
        c();
    }

    public final void c() {
        CountDownTimer countDownTimer = ((u4) this.o.getValue()).b;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        f().a();
        Context baseContext = getBaseContext();
        kb.e(baseContext, "baseContext");
        baseContext.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("CdTimerActiveKey", false).apply();
        Context baseContext2 = getBaseContext();
        kb.e(baseContext2, "baseContext");
        baseContext2.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putInt("TurnOffAlarmIndexKey", 0).apply();
    }

    public final jp d() {
        jp jpVar = this.l;
        if (jpVar != null) {
            return jpVar;
        }
        kb.m("activeBook");
        throw null;
    }

    public final zn e() {
        Object obj = b50.f(d()).get(h());
        kb.e(obj, "files[index]");
        return (zn) obj;
    }

    public final nt f() {
        nt ntVar = this.i;
        if (ntVar != null) {
            return ntVar;
        }
        kb.m("cdTimer");
        throw null;
    }

    public final g60 g() {
        g60 g60Var = this.e;
        if (g60Var != null) {
            return g60Var;
        }
        kb.m("commonServiceProxy");
        throw null;
    }

    public final int h() {
        return d().getLastAudioFileIndex();
    }

    public final int j() {
        return d().getLastAudioFilePosition();
    }

    public final he0 k() {
        he0 he0Var = this.g;
        if (he0Var != null) {
            return he0Var;
        }
        kb.m("dbRepository");
        throw null;
    }

    public final rt0 l() {
        rt0 rt0Var = this.k;
        if (rt0Var != null) {
            return rt0Var;
        }
        kb.m("eventFlowBus");
        throw null;
    }

    public final tj2 m() {
        tj2 tj2Var = this.m;
        if (tj2Var != null) {
            return tj2Var;
        }
        kb.m("stateSwitcher");
        throw null;
    }

    public final boolean n(jp jpVar) {
        kb.f(jpVar, "book");
        for (zn znVar : b50.f(jpVar)) {
            kb.e(znVar, np.COL_BOOK_FILE);
            if (t(znVar)) {
                return true;
            }
        }
        return false;
    }

    public final void o() {
        if (this.E == null) {
            DefaultBandwidthMeter defaultBandwidthMeterBuild = new DefaultBandwidthMeter.Builder(getBaseContext()).build();
            kb.e(defaultBandwidthMeterBuild, "Builder(baseContext).build()");
            DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(getBaseContext(), new AdaptiveTrackSelection.Factory());
            DefaultLoadControl defaultLoadControlBuild = new DefaultLoadControl.Builder().setAllocator(new DefaultAllocator(true, 65536)).setBufferDurationsMs(5000, 300000, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 5000).setTargetBufferBytes(-1).setPrioritizeTimeOverSizeThresholds(false).build();
            kb.e(defaultLoadControlBuild, "Builder()\n              …\n                .build()");
            this.E = new ExoPlayer.Builder(getBaseContext()).setBandwidthMeter(defaultBandwidthMeterBuild).setHandleAudioBecomingNoisy(true).setTrackSelector(defaultTrackSelector).setLoadControl(defaultLoadControlBuild).build();
        }
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
        wg2.a(this, audioAttributes);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        ExoPlayer exoPlayer;
        if (i == -3) {
            if (!(m().e instanceof qj2) || (exoPlayer = this.E) == null) {
                return;
            }
            exoPlayer.setVolume(0.2f);
            return;
        }
        if (i == -2) {
            this.A = m().e;
            m().k();
            return;
        }
        if (i == -1) {
            this.A = m().e;
            m().k();
        } else {
            if (i != 1) {
                return;
            }
            if ((this.A instanceof qj2) && !(m().e instanceof fi2)) {
                m().l();
            }
            ExoPlayer exoPlayer2 = this.E;
            if (exoPlayer2 == null) {
                return;
            }
            exoPlayer2.setVolume(1.0f);
        }
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onAudioSessionIdChanged(int i) {
        wg2.b(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
        wg2.c(this, commands);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        registerReceiver((MediaButtonsReceiver) this.n.getValue(), new IntentFilter("android.intent.action.MEDIA_BUTTON"));
        dj2 dj2VarD = m().d();
        dj2VarD.getClass();
        MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(dj2VarD.a.getBaseContext(), new ComponentName(dj2VarD.a.getBaseContext(), (Class<?>) MediaButtonsReceiver.class));
        dj2VarD.b = mediaSessionCompat;
        MediaControllerCompat mediaControllerCompat = mediaSessionCompat.b;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.a.c();
        }
        MediaSessionCompat mediaSessionCompat2 = dj2VarD.b;
        if (mediaSessionCompat2 != null) {
            mediaSessionCompat2.a.j();
        }
        MediaSessionCompat mediaSessionCompat3 = dj2VarD.b;
        if (mediaSessionCompat3 != null) {
            Intent launchIntentForPackage = dj2VarD.a.getBaseContext().getPackageManager().getLaunchIntentForPackage(dj2VarD.a.getBaseContext().getPackageName());
            TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(dj2VarD.a.getBaseContext());
            kb.e(taskStackBuilderCreate, "create(playerService.baseContext)");
            taskStackBuilderCreate.addNextIntent(launchIntentForPackage);
            PendingIntent pendingIntent = Build.VERSION.SDK_INT >= 23 ? taskStackBuilderCreate.getPendingIntent(0, 201326592) : taskStackBuilderCreate.getPendingIntent(0, 134217728);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(536870912);
            }
            kb.e(pendingIntent, "resultPendingIntent");
            mediaSessionCompat3.a.b(pendingIntent);
        }
        MediaSessionCompat mediaSessionCompat4 = dj2VarD.b;
        if (mediaSessionCompat4 != null) {
            mediaSessionCompat4.c(new ej2(dj2VarD.a), null);
        }
        MediaSessionCompat mediaSessionCompat5 = dj2VarD.b;
        if (mediaSessionCompat5 != null) {
            mediaSessionCompat5.a.i();
            Iterator<MediaSessionCompat.j> it = mediaSessionCompat5.c.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
        dj2VarD.c = new ComponentName(dj2VarD.a.getPackageName(), MediaButtonsReceiver.class.getName());
        MediaSessionCompat mediaSessionCompat6 = dj2VarD.b;
        if (mediaSessionCompat6 != null) {
            ArrayList arrayList = new ArrayList();
            Context baseContext = dj2VarD.a.getBaseContext();
            kb.e(baseContext, "playerService.baseContext");
            mediaSessionCompat6.d(new PlaybackStateCompat(1, -1L, 0L, baseContext.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getFloat("PlaybackSpeedKey", 1.0f), 822L, 0, null, SystemClock.elapsedRealtime(), arrayList, -1L, null));
        }
        dj2 dj2VarD2 = m().d();
        dj2VarD2.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setClass(dj2VarD2.a.getBaseContext(), MediaButtonsReceiver.class);
            PendingIntent broadcast = i >= 23 ? PendingIntent.getBroadcast(dj2VarD2.a.getBaseContext(), 1003, intent2, 67108864) : PendingIntent.getBroadcast(dj2VarD2.a.getBaseContext(), 1003, intent2, 67108864);
            MediaSessionCompat mediaSessionCompat7 = dj2VarD2.b;
            if (mediaSessionCompat7 != null) {
                mediaSessionCompat7.a.f(broadcast);
            }
        } else {
            AudioManager audioManager = dj2VarD2.a.D;
            if (audioManager != null) {
                audioManager.registerMediaButtonEventReceiver(dj2VarD2.c);
            }
        }
        getBaseContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, (h22) this.p.getValue());
        return new b();
    }

    @Override // ir.taaghche.player.service.Hilt_AudioPlayerService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        Object systemService = getApplicationContext().getSystemService("wifi");
        kb.d(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiManager.WifiLock wifiLockCreateWifiLock = ((WifiManager) systemService).createWifiLock(3, "ir.taaghche.player.service.WIFI_LOCK_TAG");
        this.z = wifiLockCreateWifiLock;
        if (wifiLockCreateWifiLock != null) {
            wifiLockCreateWifiLock.acquire();
        }
        this.m = new tj2(this);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onCues(List list) {
        wg2.d(this, list);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        AudioManager audioManager;
        super.onDestroy();
        try {
            if (r()) {
                if (m().e == null || (m().e instanceof uj2)) {
                    C();
                } else {
                    m().p();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        unregisterReceiver((MediaButtonsReceiver) this.n.getValue());
        dj2 dj2VarD = m().d();
        dj2VarD.getClass();
        try {
            if (Build.VERSION.SDK_INT < 21 && (audioManager = dj2VarD.a.D) != null) {
                audioManager.unregisterMediaButtonEventReceiver(dj2VarD.c);
            }
            MediaSessionCompat mediaSessionCompat = dj2VarD.b;
            if (mediaSessionCompat != null) {
                mediaSessionCompat.a.release();
            }
        } catch (IllegalArgumentException e3) {
            e3.printStackTrace();
            pa.i(e3);
        }
        getApplicationContext().getContentResolver().unregisterContentObserver((h22) this.p.getValue());
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
        wg2.e(this, deviceInfo);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
        wg2.f(this, i, z);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onEvents(Player player, Player.Events events) {
        wg2.g(this, player, events);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onIsLoadingChanged(boolean z) {
        wg2.h(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onIsPlayingChanged(boolean z) {
        wg2.i(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onLoadingChanged(boolean z) {
        wg2.j(this, z);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        if (r()) {
            D(d());
        }
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
        wg2.k(this, j);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i) {
        wg2.l(this, mediaItem, i);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
        wg2.m(this, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onMetadata(Metadata metadata) {
        wg2.n(this, metadata);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPlayWhenReadyChanged(boolean z, int i) {
        wg2.o(this, z, i);
        if (z || i != 3) {
            return;
        }
        m().k();
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        wg2.p(this, playbackParameters);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    @Override // com.google.android.exoplayer2.Player.Listener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onPlaybackStateChanged(int r10) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.player.service.AudioPlayerService.onPlaybackStateChanged(int):void");
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        wg2.r(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPlayerError(PlaybackException playbackException) {
        kb.f(playbackException, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        switch (playbackException.errorCode) {
            case PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED /* 2001 */:
            case PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT /* 2002 */:
            case PlaybackException.ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE /* 2003 */:
            case PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS /* 2004 */:
                m().i(new fi2.a.C0134a(playbackException.errorCode));
                break;
            default:
                m().i(new fi2.a.b(playbackException.errorCode));
                break;
        }
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
        wg2.t(this, playbackException);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
        wg2.u(this, z, i);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
        wg2.v(this, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onPositionDiscontinuity(int i) {
        wg2.w(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        wg2.x(this, positionInfo, positionInfo2, i);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onRenderedFirstFrame() {
        wg2.y(this);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onRepeatModeChanged(int i) {
        wg2.z(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onSeekBackIncrementChanged(long j) {
        wg2.A(this, j);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onSeekForwardIncrementChanged(long j) {
        wg2.B(this, j);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onSeekProcessed() {
        wg2.C(this);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        wg2.D(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        wg2.E(this, z);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        if ((intent != null ? intent.getAction() : null) == null || !H) {
            return 2;
        }
        String action = intent.getAction();
        boolean z = false;
        if (action != null) {
            switch (action.hashCode()) {
                case -1579036904:
                    if (action.equals("ir.taaghche.player.service.ACTION_PREVIOUS")) {
                        m().n();
                    }
                    break;
                case -715627179:
                    if (action.equals("ir.taaghche.player.service.ACTION_PAUSE")) {
                        m().k();
                    }
                    break;
                case -713663314:
                    if (action.equals("ir.taaghche.player.service.ACTION_RESET")) {
                        z("notification");
                        Context baseContext = getBaseContext();
                        kb.e(baseContext, "baseContext");
                        baseContext.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).edit().putBoolean("FinishDialogDisplay", false).apply();
                        m().r();
                    }
                    break;
                case -139341859:
                    if (action.equals("ir.taaghche.player.ACTION_PLAYBACK_SPEED")) {
                        Bundle extras = intent.getExtras();
                        Float fValueOf = extras != null ? Float.valueOf(extras.getFloat("ir.taaghche.player.service.EXTRAS_PLAYBACK_SPEED")) : null;
                        if (fValueOf != null) {
                            m().a(fValueOf.floatValue());
                        }
                    }
                    break;
                case 561533057:
                    if (action.equals("ir.taaghche.player.service.ACTION_HEADSET_HOOK")) {
                        z("headphone");
                        m().r();
                    }
                    break;
                case 1540193516:
                    if (action.equals("ir.taaghche.player.service.ACTION_PLAY_PAUSE")) {
                        z("lock_screen");
                        m().r();
                    }
                    break;
                case 2055069588:
                    if (action.equals("ir.taaghche.player.service.ACTION_NEXT")) {
                        m().m();
                    }
                    break;
                case 2055135189:
                    if (action.equals("ir.taaghche.player.service.ACTION_PLAY")) {
                        if (!(m().e instanceof fi2)) {
                            m().l();
                        } else if (!p(e())) {
                            m().j();
                        }
                    }
                    break;
                case 2055232675:
                    if (action.equals("ir.taaghche.player.service.ACTION_STOP")) {
                        w();
                    }
                    break;
            }
        }
        Set<String> categories = intent.getCategories();
        if (categories != null && categories.contains("NotificationCategory")) {
            z = true;
        }
        if (z) {
            if (this.j == null) {
                kb.m("notificationEventHandler");
                throw null;
            }
            String action2 = intent.getAction();
            if (action2 != null) {
                switch (action2.hashCode()) {
                    case -1579036904:
                        if (action2.equals("ir.taaghche.player.service.ACTION_PREVIOUS")) {
                            ug1.e("notification");
                        }
                        break;
                    case -715627179:
                        if (action2.equals("ir.taaghche.player.service.ACTION_PAUSE")) {
                            ug1.g("notification");
                        }
                        break;
                    case 2055069588:
                        if (action2.equals("ir.taaghche.player.service.ACTION_NEXT")) {
                            ug1.f("notification");
                        }
                        break;
                    case 2055135189:
                        if (action2.equals("ir.taaghche.player.service.ACTION_PLAY")) {
                            ug1.h("notification");
                        }
                        break;
                    case 2055232675:
                        if (action2.equals("ir.taaghche.player.service.ACTION_STOP")) {
                            ug1.j("notification");
                        }
                        break;
                }
            }
        }
        MediaButtonReceiver.handleIntent(m().d().b, intent);
        return 2;
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        wg2.F(this, i, i2);
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        if (r()) {
            D(d());
        }
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onTimelineChanged(Timeline timeline, int i) {
        wg2.G(this, timeline, i);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
        wg2.H(this, trackSelectionParameters);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        wg2.I(this, trackGroupArray, trackSelectionArray);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onTracksInfoChanged(TracksInfo tracksInfo) {
        wg2.J(this, tracksInfo);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (r()) {
            D(d());
        }
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
        wg2.K(this, videoSize);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final /* synthetic */ void onVolumeChanged(float f) {
        wg2.L(this, f);
    }

    public final boolean p(zn znVar) {
        return (wv2.m() || t(znVar)) ? false : true;
    }

    public final boolean q(jp jpVar) {
        kb.f(jpVar, "book");
        return (wv2.m() || n(jpVar)) ? false : true;
    }

    public final boolean r() {
        return this.l != null;
    }

    public final boolean s(jp jpVar) {
        kb.f(jpVar, "newBook");
        return r() && jpVar.getId() != d().getId();
    }

    public final boolean t(zn znVar) {
        rm0 rm0Var = this.d;
        if (rm0Var != null) {
            wm0 wm0VarF = rm0Var.f(znVar.getDownloadId());
            return (wm0VarF == null || ((xm0) wm0VarF).f != 140 || znVar.getStoragePath() == null) ? false : true;
        }
        kb.m("downloadHandler");
        throw null;
    }

    public final boolean u() {
        return this.m != null;
    }

    public final boolean v() {
        AudioManager audioManager;
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequest = this.q;
            if (audioFocusRequest != null && (audioManager = this.D) != null) {
                kb.c(audioFocusRequest);
                if (1 == audioManager.abandonAudioFocusRequest(audioFocusRequest)) {
                    return true;
                }
            }
        } else {
            AudioManager audioManager2 = this.D;
            if (audioManager2 != null && 1 == audioManager2.abandonAudioFocus(this)) {
                return true;
            }
        }
        return false;
    }

    public final void w() {
        m().p();
    }

    public final void x(zn znVar) {
        u12 u12Var;
        String strH;
        try {
            if (ma0.m(znVar.getWrappedKeyBase64())) {
                MediaItem mediaItemBuild = new MediaItem.Builder().setMimeType(MimeTypes.BASE_TYPE_AUDIO).setUri(znVar.getLink()).build();
                kb.e(mediaItemBuild, "Builder()\n              …                 .build()");
                B(mediaItemBuild);
            } else {
                ye yeVar = this.r;
                if (yeVar != null) {
                    yeVar.a();
                }
                ye yeVar2 = this.r;
                if (yeVar2 != null) {
                    String link = znVar.getLink();
                    kb.e(link, "activeFile.link");
                    yeVar2.b(link, znVar);
                }
                ye yeVar3 = this.r;
                if (yeVar3 != null && (u12Var = yeVar3.b) != null && (strH = u12Var.h()) != null) {
                    MediaItem mediaItemBuild2 = new MediaItem.Builder().setMimeType(MimeTypes.BASE_TYPE_AUDIO).setUri(strH).build();
                    kb.e(mediaItemBuild2, "Builder()\n              …                 .build()");
                    B(mediaItemBuild2);
                }
            }
            ExoPlayer exoPlayer = this.E;
            if (exoPlayer != null) {
                exoPlayer.prepare();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final boolean y() {
        Integer numValueOf = null;
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest.Builder builder = new AudioFocusRequest.Builder(1);
            AudioAttributes.Builder builder2 = new AudioAttributes.Builder();
            builder2.setUsage(14);
            builder2.setContentType(2);
            builder.setAudioAttributes(builder2.build());
            builder.setAcceptsDelayedFocusGain(true);
            builder.setOnAudioFocusChangeListener(this, new Handler(Looper.getMainLooper()));
            AudioFocusRequest audioFocusRequestBuild = builder.build();
            this.q = audioFocusRequestBuild;
            AudioManager audioManager = this.D;
            if (audioManager != null) {
                kb.c(audioFocusRequestBuild);
                numValueOf = Integer.valueOf(audioManager.requestAudioFocus(audioFocusRequestBuild));
            }
        } else {
            AudioManager audioManager2 = this.D;
            if (audioManager2 != null) {
                numValueOf = Integer.valueOf(audioManager2.requestAudioFocus(this, 3, 1));
            }
        }
        return numValueOf != null && numValueOf.intValue() == 1;
    }

    public final void z(String str) {
        sj2 sj2Var = m().e;
        if (sj2Var instanceof mj2 ? true : sj2Var instanceof gi2) {
            ug1.h(str);
        } else if (sj2Var instanceof qj2) {
            ug1.g(str);
        }
    }
}
