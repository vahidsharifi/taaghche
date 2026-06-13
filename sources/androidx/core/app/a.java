package androidx.core.app;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.ArraySet;
import androidx.core.app.NotificationCompat;
import androidx.core.content.LocusIdCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class a implements NotificationBuilderWithBuilderAccessor {
    public final Context a;
    public final Notification.Builder b;
    public final NotificationCompat.Builder c;
    public RemoteViews d;
    public RemoteViews e;
    public final List<Bundle> f = new ArrayList();
    public final Bundle g = new Bundle();
    public int h;
    public RemoteViews i;

    /* JADX WARN: Type inference failed for: r3v68, types: [java.util.ArrayList, java.util.List<android.os.Bundle>] */
    public a(NotificationCompat.Builder builder) {
        int i;
        Icon icon;
        List<String> listB;
        this.c = builder;
        this.a = builder.mContext;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            this.b = new Notification.Builder(builder.mContext, builder.mChannelId);
        } else {
            this.b = new Notification.Builder(builder.mContext);
        }
        Notification notification = builder.mNotification;
        this.b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, builder.mTickerView).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(builder.mContentTitle).setContentText(builder.mContentText).setContentInfo(builder.mContentInfo).setContentIntent(builder.mContentIntent).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(builder.mFullScreenIntent, (notification.flags & 128) != 0).setLargeIcon(builder.mLargeIcon).setNumber(builder.mNumber).setProgress(builder.mProgressMax, builder.mProgress, builder.mProgressIndeterminate);
        if (i2 < 21) {
            this.b.setSound(notification.sound, notification.audioStreamType);
        }
        this.b.setSubText(builder.mSubText).setUsesChronometer(builder.mUseChronometer).setPriority(builder.mPriority);
        for (NotificationCompat.Action action : builder.mActions) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 20) {
                IconCompat iconCompat = action.getIconCompat();
                Notification.Action.Builder builder2 = i3 >= 23 ? new Notification.Action.Builder(iconCompat != null ? iconCompat.toIcon() : null, action.getTitle(), action.getActionIntent()) : new Notification.Action.Builder(iconCompat != null ? iconCompat.getResId() : 0, action.getTitle(), action.getActionIntent());
                if (action.getRemoteInputs() != null) {
                    for (android.app.RemoteInput remoteInput : RemoteInput.fromCompat(action.getRemoteInputs())) {
                        builder2.addRemoteInput(remoteInput);
                    }
                }
                Bundle bundle = action.getExtras() != null ? new Bundle(action.getExtras()) : new Bundle();
                bundle.putBoolean("android.support.allowGeneratedReplies", action.getAllowGeneratedReplies());
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 24) {
                    builder2.setAllowGeneratedReplies(action.getAllowGeneratedReplies());
                }
                bundle.putInt(NotificationCompat.Action.EXTRA_SEMANTIC_ACTION, action.getSemanticAction());
                if (i4 >= 28) {
                    builder2.setSemanticAction(action.getSemanticAction());
                }
                if (i4 >= 29) {
                    builder2.setContextual(action.isContextual());
                }
                if (i4 >= 31) {
                    builder2.setAuthenticationRequired(action.isAuthenticationRequired());
                }
                bundle.putBoolean(NotificationCompat.Action.EXTRA_SHOWS_USER_INTERFACE, action.getShowsUserInterface());
                builder2.addExtras(bundle);
                this.b.addAction(builder2.build());
            } else {
                ?? r3 = this.f;
                Notification.Builder builder3 = this.b;
                Object obj = b.a;
                IconCompat iconCompat2 = action.getIconCompat();
                builder3.addAction(iconCompat2 != null ? iconCompat2.getResId() : 0, action.getTitle(), action.getActionIntent());
                Bundle bundle2 = new Bundle(action.getExtras());
                if (action.getRemoteInputs() != null) {
                    bundle2.putParcelableArray(NotificationCompatExtras.EXTRA_REMOTE_INPUTS, b.j(action.getRemoteInputs()));
                }
                if (action.getDataOnlyRemoteInputs() != null) {
                    bundle2.putParcelableArray("android.support.dataRemoteInputs", b.j(action.getDataOnlyRemoteInputs()));
                }
                bundle2.putBoolean("android.support.allowGeneratedReplies", action.getAllowGeneratedReplies());
                r3.add(bundle2);
            }
        }
        Bundle bundle3 = builder.mExtras;
        if (bundle3 != null) {
            this.g.putAll(bundle3);
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 20) {
            if (builder.mLocalOnly) {
                this.g.putBoolean(NotificationCompatExtras.EXTRA_LOCAL_ONLY, true);
            }
            String str = builder.mGroupKey;
            if (str != null) {
                this.g.putString(NotificationCompatExtras.EXTRA_GROUP_KEY, str);
                if (builder.mGroupSummary) {
                    this.g.putBoolean(NotificationCompatExtras.EXTRA_GROUP_SUMMARY, true);
                } else {
                    this.g.putBoolean(NotificationManagerCompat.EXTRA_USE_SIDE_CHANNEL, true);
                }
            }
            String str2 = builder.mSortKey;
            if (str2 != null) {
                this.g.putString(NotificationCompatExtras.EXTRA_SORT_KEY, str2);
            }
        }
        this.d = builder.mContentView;
        this.e = builder.mBigContentView;
        if (i5 >= 17) {
            this.b.setShowWhen(builder.mShowWhen);
        }
        if (i5 >= 19 && i5 < 21 && (listB = b(c(builder.mPersonList), builder.mPeople)) != null && !listB.isEmpty()) {
            this.g.putStringArray(NotificationCompat.EXTRA_PEOPLE, (String[]) listB.toArray(new String[listB.size()]));
        }
        if (i5 >= 20) {
            this.b.setLocalOnly(builder.mLocalOnly).setGroup(builder.mGroupKey).setGroupSummary(builder.mGroupSummary).setSortKey(builder.mSortKey);
            this.h = builder.mGroupAlertBehavior;
        }
        if (i5 >= 21) {
            this.b.setCategory(builder.mCategory).setColor(builder.mColor).setVisibility(builder.mVisibility).setPublicVersion(builder.mPublicVersion).setSound(notification.sound, notification.audioAttributes);
            List listB2 = i5 < 28 ? b(c(builder.mPersonList), builder.mPeople) : builder.mPeople;
            if (listB2 != null && !listB2.isEmpty()) {
                Iterator it = listB2.iterator();
                while (it.hasNext()) {
                    this.b.addPerson((String) it.next());
                }
            }
            this.i = builder.mHeadsUpContentView;
            if (builder.mInvisibleActions.size() > 0) {
                Bundle bundle4 = builder.getExtras().getBundle(NotificationCompat.CarExtender.EXTRA_CAR_EXTENDER);
                bundle4 = bundle4 == null ? new Bundle() : bundle4;
                Bundle bundle5 = new Bundle(bundle4);
                Bundle bundle6 = new Bundle();
                for (int i6 = 0; i6 < builder.mInvisibleActions.size(); i6++) {
                    bundle6.putBundle(Integer.toString(i6), b.g(builder.mInvisibleActions.get(i6)));
                }
                bundle4.putBundle(NotificationCompat.CarExtender.EXTRA_INVISIBLE_ACTIONS, bundle6);
                bundle5.putBundle(NotificationCompat.CarExtender.EXTRA_INVISIBLE_ACTIONS, bundle6);
                builder.getExtras().putBundle(NotificationCompat.CarExtender.EXTRA_CAR_EXTENDER, bundle4);
                this.g.putBundle(NotificationCompat.CarExtender.EXTRA_CAR_EXTENDER, bundle5);
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 23 && (icon = builder.mSmallIcon) != null) {
            this.b.setSmallIcon(icon);
        }
        if (i7 >= 24) {
            this.b.setExtras(builder.mExtras).setRemoteInputHistory(builder.mRemoteInputHistory);
            RemoteViews remoteViews = builder.mContentView;
            if (remoteViews != null) {
                this.b.setCustomContentView(remoteViews);
            }
            RemoteViews remoteViews2 = builder.mBigContentView;
            if (remoteViews2 != null) {
                this.b.setCustomBigContentView(remoteViews2);
            }
            RemoteViews remoteViews3 = builder.mHeadsUpContentView;
            if (remoteViews3 != null) {
                this.b.setCustomHeadsUpContentView(remoteViews3);
            }
        }
        if (i7 >= 26) {
            this.b.setBadgeIconType(builder.mBadgeIcon).setSettingsText(builder.mSettingsText).setShortcutId(builder.mShortcutId).setTimeoutAfter(builder.mTimeout).setGroupAlertBehavior(builder.mGroupAlertBehavior);
            if (builder.mColorizedSet) {
                this.b.setColorized(builder.mColorized);
            }
            if (!TextUtils.isEmpty(builder.mChannelId)) {
                this.b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i7 >= 28) {
            Iterator<Person> it2 = builder.mPersonList.iterator();
            while (it2.hasNext()) {
                this.b.addPerson(it2.next().toAndroidPerson());
            }
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 29) {
            this.b.setAllowSystemGeneratedContextualActions(builder.mAllowSystemGeneratedContextualActions);
            this.b.setBubbleMetadata(NotificationCompat.BubbleMetadata.toPlatform(builder.mBubbleMetadata));
            LocusIdCompat locusIdCompat = builder.mLocusId;
            if (locusIdCompat != null) {
                this.b.setLocusId(locusIdCompat.toLocusId());
            }
        }
        if (i8 >= 31 && (i = builder.mFgsDeferBehavior) != 0) {
            this.b.setForegroundServiceBehavior(i);
        }
        if (builder.mSilent) {
            if (this.c.mGroupSummary) {
                this.h = 2;
            } else {
                this.h = 1;
            }
            this.b.setVibrate(null);
            this.b.setSound(null);
            int i9 = notification.defaults & (-2) & (-3);
            notification.defaults = i9;
            this.b.setDefaults(i9);
            if (i8 >= 26) {
                if (TextUtils.isEmpty(this.c.mGroupKey)) {
                    this.b.setGroup(NotificationCompat.GROUP_KEY_SILENT);
                }
                this.b.setGroupAlertBehavior(this.h);
            }
        }
    }

    @Nullable
    public static List<String> b(@Nullable List<String> list, @Nullable List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        ArraySet arraySet = new ArraySet(list2.size() + list.size());
        arraySet.addAll(list);
        arraySet.addAll(list2);
        return new ArrayList(arraySet);
    }

    @Nullable
    public static List<String> c(@Nullable List<Person> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Person> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().resolveToLegacyUri());
        }
        return arrayList;
    }

    public final Notification a() {
        Notification notificationBuild;
        Bundle extras;
        RemoteViews remoteViewsMakeHeadsUpContentView;
        RemoteViews remoteViewsMakeBigContentView;
        NotificationCompat.Style style = this.c.mStyle;
        if (style != null) {
            style.apply(this);
        }
        RemoteViews remoteViewsMakeContentView = style != null ? style.makeContentView(this) : null;
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            notificationBuild = this.b.build();
        } else if (i >= 24) {
            notificationBuild = this.b.build();
            if (this.h != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && this.h == 2) {
                    d(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && this.h == 1) {
                    d(notificationBuild);
                }
            }
        } else if (i >= 21) {
            this.b.setExtras(this.g);
            notificationBuild = this.b.build();
            RemoteViews remoteViews = this.d;
            if (remoteViews != null) {
                notificationBuild.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.e;
            if (remoteViews2 != null) {
                notificationBuild.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.i;
            if (remoteViews3 != null) {
                notificationBuild.headsUpContentView = remoteViews3;
            }
            if (this.h != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && this.h == 2) {
                    d(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && this.h == 1) {
                    d(notificationBuild);
                }
            }
        } else if (i >= 20) {
            this.b.setExtras(this.g);
            notificationBuild = this.b.build();
            RemoteViews remoteViews4 = this.d;
            if (remoteViews4 != null) {
                notificationBuild.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.e;
            if (remoteViews5 != null) {
                notificationBuild.bigContentView = remoteViews5;
            }
            if (this.h != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && this.h == 2) {
                    d(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && this.h == 1) {
                    d(notificationBuild);
                }
            }
        } else if (i >= 19) {
            SparseArray<Bundle> sparseArrayA = b.a(this.f);
            if (sparseArrayA != null) {
                this.g.putSparseParcelableArray(NotificationCompatExtras.EXTRA_ACTION_EXTRAS, sparseArrayA);
            }
            this.b.setExtras(this.g);
            notificationBuild = this.b.build();
            RemoteViews remoteViews6 = this.d;
            if (remoteViews6 != null) {
                notificationBuild.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.e;
            if (remoteViews7 != null) {
                notificationBuild.bigContentView = remoteViews7;
            }
        } else {
            notificationBuild = this.b.build();
            Bundle extras2 = NotificationCompat.getExtras(notificationBuild);
            Bundle bundle = new Bundle(this.g);
            for (String str : this.g.keySet()) {
                if (extras2.containsKey(str)) {
                    bundle.remove(str);
                }
            }
            extras2.putAll(bundle);
            SparseArray<Bundle> sparseArrayA2 = b.a(this.f);
            if (sparseArrayA2 != null) {
                NotificationCompat.getExtras(notificationBuild).putSparseParcelableArray(NotificationCompatExtras.EXTRA_ACTION_EXTRAS, sparseArrayA2);
            }
            RemoteViews remoteViews8 = this.d;
            if (remoteViews8 != null) {
                notificationBuild.contentView = remoteViews8;
            }
            RemoteViews remoteViews9 = this.e;
            if (remoteViews9 != null) {
                notificationBuild.bigContentView = remoteViews9;
            }
        }
        if (remoteViewsMakeContentView != null) {
            notificationBuild.contentView = remoteViewsMakeContentView;
        } else {
            RemoteViews remoteViews10 = this.c.mContentView;
            if (remoteViews10 != null) {
                notificationBuild.contentView = remoteViews10;
            }
        }
        int i2 = Build.VERSION.SDK_INT;
        if (style != null && (remoteViewsMakeBigContentView = style.makeBigContentView(this)) != null) {
            notificationBuild.bigContentView = remoteViewsMakeBigContentView;
        }
        if (i2 >= 21 && style != null && (remoteViewsMakeHeadsUpContentView = this.c.mStyle.makeHeadsUpContentView(this)) != null) {
            notificationBuild.headsUpContentView = remoteViewsMakeHeadsUpContentView;
        }
        if (style != null && (extras = NotificationCompat.getExtras(notificationBuild)) != null) {
            style.addCompatExtras(extras);
        }
        return notificationBuild;
    }

    public final void d(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults = notification.defaults & (-2) & (-3);
    }

    @Override // androidx.core.app.NotificationBuilderWithBuilderAccessor
    public final Notification.Builder getBuilder() {
        return this.b;
    }
}
