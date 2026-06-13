package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.collection.ArrayMap;
import ir.taaghche.player.service.AudioPlayerService;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class dj2 {
    public final AudioPlayerService a;
    public MediaSessionCompat b;
    public ComponentName c;

    public dj2(AudioPlayerService audioPlayerService) {
        kb.f(audioPlayerService, "playerService");
        this.a = audioPlayerService;
    }

    public static final void a(dj2 dj2Var, Bitmap bitmap) {
        zn znVarE = dj2Var.a.e();
        MediaSessionCompat mediaSessionCompat = dj2Var.b;
        if (mediaSessionCompat != null) {
            MediaMetadataCompat.b bVar = new MediaMetadataCompat.b();
            bVar.a("android.media.metadata.ALBUM_ART", bitmap);
            bVar.b("android.media.metadata.ARTIST", znVarE.getTitle());
            bVar.b("android.media.metadata.ALBUM", dj2Var.a.d().getTitle());
            bVar.b("android.media.metadata.TITLE", dj2Var.a.d().getTitle());
            long duration = znVarE.getDuration();
            ArrayMap<String, Integer> arrayMap = MediaMetadataCompat.d;
            if (arrayMap.containsKey("android.media.metadata.DURATION") && arrayMap.get("android.media.metadata.DURATION").intValue() != 0) {
                throw new IllegalArgumentException("The android.media.metadata.DURATION key cannot be used to put a long");
            }
            bVar.a.putLong("android.media.metadata.DURATION", duration);
            mediaSessionCompat.a.e(new MediaMetadataCompat(bVar.a));
        }
    }

    public final void b(int i) {
        ArrayList arrayList = new ArrayList();
        long j = this.a.j();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MediaSessionCompat mediaSessionCompat = this.b;
        if (mediaSessionCompat != null) {
            mediaSessionCompat.d(new PlaybackStateCompat(i, j, 0L, 1.0f, 822L, 0, null, jElapsedRealtime, arrayList, -1L, null));
        }
    }

    public final void c() {
        int i;
        MediaSessionCompat mediaSessionCompat = this.b;
        if (mediaSessionCompat != null) {
            ArrayList arrayList = new ArrayList();
            sj2 sj2Var = this.a.m().e;
            if (sj2Var instanceof uj2 ? true : sj2Var instanceof pj2) {
                i = 1;
            } else {
                if (sj2Var instanceof mj2 ? true : sj2Var instanceof gi2) {
                    i = 2;
                } else if (sj2Var instanceof qj2) {
                    i = 3;
                } else {
                    i = sj2Var instanceof bj2 ? true : sj2Var instanceof fh2 ? 6 : sj2Var instanceof fi2 ? 7 : 0;
                }
            }
            long j = this.a.j();
            Context baseContext = this.a.getBaseContext();
            kb.e(baseContext, "playerService.baseContext");
            mediaSessionCompat.d(new PlaybackStateCompat(i, j, 0L, baseContext.getSharedPreferences(" ir.taaghche.player.persistence.STORAGE", 0).getFloat("PlaybackSpeedKey", 1.0f), 822L, 0, null, SystemClock.elapsedRealtime(), arrayList, -1L, null));
        }
    }
}
