package ir.mservices.mybook.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import defpackage.he0;
import defpackage.jp;
import defpackage.oi3;
import defpackage.qd1;
import defpackage.qk2;
import defpackage.rm0;
import defpackage.wm0;
import defpackage.xm0;
import defpackage.zn;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.mybook.reader.pdf.NewPDFReaderActivity;

/* JADX INFO: loaded from: classes.dex */
public class TextWidgetProvider extends qd1 {
    public oi3 c;
    public rm0 d;

    public static void a(Context context) {
        Intent intent = new Intent(context, (Class<?>) TextWidgetProvider.class);
        intent.setAction("ir.mservices.mybook.widget.action.refresh");
        context.sendBroadcast(intent);
    }

    public final void b(Context context) {
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setFlags(268468224);
        context.startActivity(intent);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDeleted(Context context, int[] iArr) {
        super.onDeleted(context, iArr);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDisabled(Context context) {
        super.onDisabled(context);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onEnabled(Context context) {
        super.onEnabled(context);
    }

    @Override // defpackage.qd1, android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (intent.getAction() == null || !intent.getAction().equals("ir.mservices.mybook.widget.action.book")) {
            if (intent.getAction() == null || !intent.getAction().equals("ir.mservices.mybook.widget.action.refresh")) {
                return;
            }
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            appWidgetManager.notifyAppWidgetViewDataChanged(appWidgetManager.getAppWidgetIds(new ComponentName(context.getPackageName(), TextWidgetProvider.class.getName())), R.id.stack_view);
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            b(context);
            return;
        }
        int i = extras.getInt("ir.mservices.mybook.widget.intent.book", 0);
        jp jpVarP = ((he0) this.c.c).p(i);
        if (jpVarP == null) {
            b(context);
            return;
        }
        jpVarP.getTitle();
        boolean zMatchWithFilter = jpVarP.matchWithFilter(2);
        int downloadId = jpVarP.getDownloadId(zMatchWithFilter);
        wm0 wm0VarF = this.d.f(downloadId);
        if ((wm0VarF == null || ((xm0) wm0VarF).f != 140) && downloadId != -2) {
            b(context);
            return;
        }
        zn localFile = jpVarP.getLocalFile(zMatchWithFilter);
        if (localFile == null) {
            b(context);
            return;
        }
        if (localFile.getType() == 3 || localFile.getType() == 4) {
            Intent intent2 = new Intent(context, (Class<?>) EpubReaderActivity.class);
            intent2.putExtra("id", localFile.getId());
            intent2.setFlags(268468224);
            context.startActivity(intent2);
            qk2.x(-i, context);
            return;
        }
        if (localFile.getType() == 1 || localFile.getType() == 2) {
            Intent intent3 = new Intent(context, (Class<?>) NewPDFReaderActivity.class);
            intent3.putExtra("id", localFile.getId());
            intent3.setFlags(268468224);
            context.startActivity(intent3);
            qk2.x(-i, context);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    @SuppressLint({"WrongConstant"})
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        for (int i : iArr) {
            Intent intent = new Intent(context, (Class<?>) TextWidgetService.class);
            intent.putExtra("appWidgetId", i);
            intent.setData(Uri.parse(intent.toUri(1)));
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.text_books_widget_layout);
            remoteViews.setRemoteAdapter(R.id.stack_view, intent);
            remoteViews.setEmptyView(R.id.stack_view, R.id.empty_view);
            Intent intent2 = new Intent(context, (Class<?>) TextWidgetProvider.class);
            intent2.setAction("ir.mservices.mybook.widget.action.book");
            intent2.putExtra("appWidgetId", i);
            intent.setData(Uri.parse(intent.toUri(1)));
            remoteViews.setPendingIntentTemplate(R.id.stack_view, Build.VERSION.SDK_INT >= 31 ? PendingIntent.getBroadcast(context, 0, intent2, 167772160) : PendingIntent.getBroadcast(context, 0, intent2, 134217728));
            appWidgetManager.updateAppWidget(i, remoteViews);
        }
        super.onUpdate(context, appWidgetManager, iArr);
    }
}
