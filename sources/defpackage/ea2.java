package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.taaghche.crashyticshelper.AnalyticNotificationReceiver;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ea2 {

    /* JADX INFO: loaded from: classes2.dex */
    public static class a extends pc0<Bitmap> {
        public static final ArrayList<a> h = new ArrayList<>(0);
        public final Context d;
        public final Notification e;
        public final RemoteViews f;
        public final int g;

        public a(Context context, Notification notification, RemoteViews remoteViews, int i) {
            this.d = context;
            this.e = notification;
            this.f = remoteViews;
            this.g = i;
        }

        @Override // defpackage.mj3
        public final void e(@NonNull Object obj) {
            this.f.setImageViewBitmap(R.id.notification_background, (Bitmap) obj);
            Notification notification = this.e;
            notification.priority = 2;
            notification.bigContentView = this.f;
            ((NotificationManager) this.d.getSystemService("notification")).notify(this.g, this.e);
            h.remove(this);
        }

        @Override // defpackage.pc0, defpackage.mj3
        public final void g(@Nullable Drawable drawable) {
            this.e.priority = 2;
            ((NotificationManager) this.d.getSystemService("notification")).notify(this.g, this.e);
            h.remove(this);
        }

        @Override // defpackage.mj3
        public final void j(@Nullable Drawable drawable) {
        }
    }

    public static void a(Context context, d92 d92Var) {
        NotificationCompat.Builder builder;
        d92Var.getTitle();
        try {
            ((NotificationManager) context.getSystemService("notification")).cancel(d92Var.getId());
        } catch (Exception unused) {
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            builder = new NotificationCompat.Builder(context);
        } else {
            ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel("ir.mservices.mybook.NotificationChannelID.NotificationUtils", "اعلان\u200cهای عمومی", 3));
            builder = new NotificationCompat.Builder(context, "ir.mservices.mybook.NotificationChannelID.NotificationUtils");
        }
        builder.setSmallIcon(R.drawable.notif_icon).setContentTitle(d92Var.getTitle()).setContentText(d92Var.getDescription()).setAutoCancel(true).setPriority(2).build();
        builder.setVisibility(1);
        Notification notificationBuild = builder.build();
        Intent intent = new Intent(context, (Class<?>) AnalyticNotificationReceiver.class);
        intent.setAction("ir.mservices.mybook.TG_NOTIFICATION_ACTION_DISMISS");
        intent.putExtra("ir.mservices.mybook.TG_NOTIFICATION_EXTRA_DISMISS", d92Var.getTitle());
        if (i >= 23) {
            notificationBuild.deleteIntent = PendingIntent.getBroadcast(context, d92Var.getId(), intent, 67108864);
        } else {
            notificationBuild.deleteIntent = PendingIntent.getBroadcast(context, d92Var.getId(), intent, 0);
        }
        Intent intent2 = new Intent(context, (Class<?>) MainActivity.class);
        intent2.putExtra("FIRST_FRAGMENT", 1018);
        intent2.putExtra("NOTIFY_ID", d92Var.getId());
        intent2.putExtras(d92Var.getDestination().serialize());
        if (i >= 23) {
            notificationBuild.deleteIntent = PendingIntent.getBroadcast(context, d92Var.getId(), intent, 1140850688);
        } else {
            notificationBuild.deleteIntent = PendingIntent.getBroadcast(context, d92Var.getId(), intent, 1073741824);
        }
        if (ma0.m(d92Var.getBanner())) {
            ((NotificationManager) context.getSystemService("notification")).notify(d92Var.getId(), notificationBuild);
            return;
        }
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.notification_no_text);
        remoteViews.setInt(R.id.notification_background, "setBackgroundColor", d92Var.getBackground() != null ? ma0.o(d92Var.getBackground()) : ma0.o("#FFFFFF"));
        a aVar = new a(context, notificationBuild, remoteViews, d92Var.getId());
        String strF = ma0.f(d92Var.getBanner(), 0, qk2.c(150.0f, context));
        a.h.add(aVar);
        ew2<Bitmap> ew2VarB = qk2.f(aVar.d).b();
        ew2VarB.K = strF;
        ew2VarB.M = true;
        ew2VarB.z(aVar);
    }
}
