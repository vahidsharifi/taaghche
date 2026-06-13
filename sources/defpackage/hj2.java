package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import ir.mservices.mybook.R;
import ir.taaghche.player.service.AudioPlayerService;

/* JADX INFO: loaded from: classes3.dex */
public final class hj2 {
    public final Context a;
    public int b = R.drawable.ic_notif_loading;
    public String c;
    public NotificationCompat.Builder d;
    public tj2 e;
    public RemoteViews f;
    public RemoteViews g;

    public hj2(Context context) {
        this.a = context;
    }

    public final PendingIntent a() {
        tj2 tj2Var = this.e;
        if (tj2Var == null) {
            kb.m("stateSwitcher");
            throw null;
        }
        sj2 sj2Var = tj2Var.e;
        if (sj2Var instanceof bj2 ? true : sj2Var instanceof fh2) {
            RemoteViews remoteViews = this.f;
            if (remoteViews == null) {
                kb.m("collapsedLayout");
                throw null;
            }
            remoteViews.setViewVisibility(R.id.prgNotifLoading, 0);
            RemoteViews remoteViews2 = this.f;
            if (remoteViews2 == null) {
                kb.m("collapsedLayout");
                throw null;
            }
            remoteViews2.setViewVisibility(R.id.imgNotifPlayPause, 4);
            RemoteViews remoteViews3 = this.g;
            if (remoteViews3 == null) {
                kb.m("expandedLayout");
                throw null;
            }
            remoteViews3.setViewVisibility(R.id.prgNotifLoading, 0);
            RemoteViews remoteViews4 = this.g;
            if (remoteViews4 != null) {
                remoteViews4.setViewVisibility(R.id.imgNotifPlayPause, 4);
                return null;
            }
            kb.m("expandedLayout");
            throw null;
        }
        if (sj2Var instanceof mj2) {
            RemoteViews remoteViews5 = this.f;
            if (remoteViews5 == null) {
                kb.m("collapsedLayout");
                throw null;
            }
            remoteViews5.setViewVisibility(R.id.prgNotifLoading, 8);
            RemoteViews remoteViews6 = this.f;
            if (remoteViews6 == null) {
                kb.m("collapsedLayout");
                throw null;
            }
            remoteViews6.setViewVisibility(R.id.imgNotifPlayPause, 0);
            RemoteViews remoteViews7 = this.g;
            if (remoteViews7 == null) {
                kb.m("expandedLayout");
                throw null;
            }
            remoteViews7.setViewVisibility(R.id.prgNotifLoading, 8);
            RemoteViews remoteViews8 = this.g;
            if (remoteViews8 == null) {
                kb.m("expandedLayout");
                throw null;
            }
            remoteViews8.setViewVisibility(R.id.imgNotifPlayPause, 0);
            RemoteViews remoteViews9 = this.f;
            if (remoteViews9 == null) {
                kb.m("collapsedLayout");
                throw null;
            }
            remoteViews9.setImageViewResource(R.id.imgNotifPlayPause, R.drawable.ic_play_notif);
            RemoteViews remoteViews10 = this.g;
            if (remoteViews10 != null) {
                remoteViews10.setImageViewResource(R.id.imgNotifPlayPause, R.drawable.ic_play_notif);
                return c(0);
            }
            kb.m("expandedLayout");
            throw null;
        }
        if (sj2Var instanceof qj2) {
            RemoteViews remoteViews11 = this.f;
            if (remoteViews11 == null) {
                kb.m("collapsedLayout");
                throw null;
            }
            remoteViews11.setViewVisibility(R.id.prgNotifLoading, 8);
            RemoteViews remoteViews12 = this.f;
            if (remoteViews12 == null) {
                kb.m("collapsedLayout");
                throw null;
            }
            remoteViews12.setViewVisibility(R.id.imgNotifPlayPause, 0);
            RemoteViews remoteViews13 = this.g;
            if (remoteViews13 == null) {
                kb.m("expandedLayout");
                throw null;
            }
            remoteViews13.setViewVisibility(R.id.prgNotifLoading, 8);
            RemoteViews remoteViews14 = this.g;
            if (remoteViews14 == null) {
                kb.m("expandedLayout");
                throw null;
            }
            remoteViews14.setViewVisibility(R.id.imgNotifPlayPause, 0);
            RemoteViews remoteViews15 = this.f;
            if (remoteViews15 == null) {
                kb.m("collapsedLayout");
                throw null;
            }
            remoteViews15.setImageViewResource(R.id.imgNotifPlayPause, R.drawable.ic_pause_notif);
            RemoteViews remoteViews16 = this.g;
            if (remoteViews16 != null) {
                remoteViews16.setImageViewResource(R.id.imgNotifPlayPause, R.drawable.ic_pause_notif);
                return c(1);
            }
            kb.m("expandedLayout");
            throw null;
        }
        if (sj2Var instanceof gi2) {
            RemoteViews remoteViews17 = this.f;
            if (remoteViews17 == null) {
                kb.m("collapsedLayout");
                throw null;
            }
            remoteViews17.setViewVisibility(R.id.prgNotifLoading, 8);
            RemoteViews remoteViews18 = this.f;
            if (remoteViews18 == null) {
                kb.m("collapsedLayout");
                throw null;
            }
            remoteViews18.setViewVisibility(R.id.imgNotifPlayPause, 0);
            RemoteViews remoteViews19 = this.g;
            if (remoteViews19 == null) {
                kb.m("expandedLayout");
                throw null;
            }
            remoteViews19.setViewVisibility(R.id.prgNotifLoading, 8);
            RemoteViews remoteViews20 = this.g;
            if (remoteViews20 == null) {
                kb.m("expandedLayout");
                throw null;
            }
            remoteViews20.setViewVisibility(R.id.imgNotifPlayPause, 0);
            RemoteViews remoteViews21 = this.f;
            if (remoteViews21 == null) {
                kb.m("collapsedLayout");
                throw null;
            }
            remoteViews21.setImageViewResource(R.id.imgNotifPlayPause, R.drawable.ic_play_notif);
            RemoteViews remoteViews22 = this.g;
            if (remoteViews22 != null) {
                remoteViews22.setImageViewResource(R.id.imgNotifPlayPause, R.drawable.ic_play_notif);
                return c(5);
            }
            kb.m("expandedLayout");
            throw null;
        }
        if ((sj2Var instanceof uj2 ? true : sj2Var instanceof pj2) || !(sj2Var instanceof fi2)) {
            return null;
        }
        RemoteViews remoteViews23 = this.f;
        if (remoteViews23 == null) {
            kb.m("collapsedLayout");
            throw null;
        }
        remoteViews23.setViewVisibility(R.id.prgNotifLoading, 8);
        RemoteViews remoteViews24 = this.f;
        if (remoteViews24 == null) {
            kb.m("collapsedLayout");
            throw null;
        }
        remoteViews24.setViewVisibility(R.id.imgNotifPlayPause, 0);
        RemoteViews remoteViews25 = this.g;
        if (remoteViews25 == null) {
            kb.m("expandedLayout");
            throw null;
        }
        remoteViews25.setViewVisibility(R.id.prgNotifLoading, 8);
        RemoteViews remoteViews26 = this.g;
        if (remoteViews26 == null) {
            kb.m("expandedLayout");
            throw null;
        }
        remoteViews26.setViewVisibility(R.id.imgNotifPlayPause, 0);
        RemoteViews remoteViews27 = this.f;
        if (remoteViews27 == null) {
            kb.m("collapsedLayout");
            throw null;
        }
        remoteViews27.setImageViewResource(R.id.imgNotifPlayPause, R.drawable.ic_play_notif);
        RemoteViews remoteViews28 = this.g;
        if (remoteViews28 != null) {
            remoteViews28.setImageViewResource(R.id.imgNotifPlayPause, R.drawable.ic_play_notif);
            return c(0);
        }
        kb.m("expandedLayout");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.core.app.NotificationCompat.Builder b(android.support.v4.media.session.MediaSessionCompat r17, defpackage.tj2 r18) {
        /*
            Method dump skipped, instruction units count: 812
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj2.b(android.support.v4.media.session.MediaSessionCompat, tj2):androidx.core.app.NotificationCompat$Builder");
    }

    public final PendingIntent c(int i) {
        Intent intent = new Intent(this.a, (Class<?>) AudioPlayerService.class);
        intent.addCategory("NotificationCategory");
        if (i == 0) {
            intent.setAction("ir.taaghche.player.service.ACTION_PLAY");
        } else if (i == 1) {
            intent.setAction("ir.taaghche.player.service.ACTION_PAUSE");
        } else if (i == 2) {
            intent.setAction("ir.taaghche.player.service.ACTION_NEXT");
        } else if (i == 3) {
            intent.setAction("ir.taaghche.player.service.ACTION_PREVIOUS");
        } else if (i == 4) {
            intent.setAction("ir.taaghche.player.service.ACTION_STOP");
        } else if (i == 5) {
            intent.setAction("ir.taaghche.player.service.ACTION_RESET");
        }
        return Build.VERSION.SDK_INT >= 23 ? PendingIntent.getService(this.a, i, intent, 201326592) : PendingIntent.getService(this.a, i, intent, 134217728);
    }
}
