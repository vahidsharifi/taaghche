package com.webengage.sdk.android;

import android.content.Context;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class PushChannelConfiguration {
    private String a;
    private String b;
    private int c;
    private String d;
    private int e;
    private int f;
    private boolean g;
    private String h;
    private boolean i;
    private String j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;

    public static class Builder {
        private String a = "we_wk_push_channel";
        private String b = "Marketing";
        private String c = null;
        private int d = 3;
        private String e = null;
        private int f = -1;
        private int g = 1;
        private boolean h = true;
        private String i = null;
        private boolean j = true;
        private boolean k = false;
        private boolean l = false;
        private boolean m = false;
        private boolean n = false;
        private boolean o = false;
        private boolean p = false;
        private boolean q = false;
        private boolean r = false;
        private boolean s = false;
        private boolean t = false;

        public PushChannelConfiguration build() {
            return new PushChannelConfiguration(this);
        }

        public Builder setNotificationChannelDescription(String str) {
            this.c = str;
            this.m = true;
            return this;
        }

        public Builder setNotificationChannelGroup(String str) {
            this.e = str;
            this.o = true;
            return this;
        }

        public Builder setNotificationChannelImportance(int i) {
            this.d = i;
            this.n = true;
            return this;
        }

        public Builder setNotificationChannelLightColor(int i) {
            this.f = i;
            this.p = true;
            return this;
        }

        public Builder setNotificationChannelLockScreenVisibility(int i) {
            this.g = i;
            this.q = true;
            return this;
        }

        public Builder setNotificationChannelName(String str) {
            this.b = str;
            this.l = true;
            return this;
        }

        public Builder setNotificationChannelShowBadge(boolean z) {
            this.h = z;
            this.r = true;
            return this;
        }

        public Builder setNotificationChannelSound(String str) {
            this.i = str;
            this.s = true;
            return this;
        }

        public Builder setNotificationChannelVibration(boolean z) {
            this.j = z;
            this.t = true;
            return this;
        }
    }

    private PushChannelConfiguration(Builder builder) {
        this.a = builder.b;
        this.b = builder.c;
        this.c = builder.d;
        this.d = builder.e;
        this.e = builder.f;
        this.f = builder.g;
        this.g = builder.h;
        this.h = builder.i;
        this.i = builder.j;
        this.j = builder.a;
        this.k = builder.k;
        this.l = builder.l;
        this.m = builder.m;
        this.n = builder.n;
        this.o = builder.o;
        this.p = builder.p;
        this.q = builder.q;
        this.r = builder.r;
        this.s = builder.s;
        this.t = builder.t;
    }

    public boolean equals(Object obj) {
        if (obj instanceof PushChannelConfiguration) {
            return ((PushChannelConfiguration) obj).getNotificationChannelId().equals(getNotificationChannelId());
        }
        return false;
    }

    public String getNotificationChannelDescription() {
        return this.b;
    }

    public String getNotificationChannelGroup() {
        return this.d;
    }

    public String getNotificationChannelId() {
        return this.j;
    }

    public int getNotificationChannelImportance() {
        return this.c;
    }

    public int getNotificationChannelLightColor() {
        return this.e;
    }

    public int getNotificationChannelLockScreenVisibility() {
        return this.f;
    }

    public String getNotificationChannelName() {
        return this.a;
    }

    public String getNotificationChannelSound() {
        return this.h;
    }

    public int hashCode() {
        return this.j.hashCode();
    }

    public boolean isNotificationChannelDescriptionSet() {
        return this.m;
    }

    public boolean isNotificationChannelGroupSet() {
        return this.o;
    }

    public boolean isNotificationChannelIdSet() {
        return this.k;
    }

    public boolean isNotificationChannelImportanceSet() {
        return this.n;
    }

    public boolean isNotificationChannelNameSet() {
        return this.l;
    }

    public boolean isNotificationChannelShowBadge() {
        return this.g;
    }

    public boolean isNotificationChannelShowBadgeSet() {
        return this.r;
    }

    public boolean isNotificationChannelSoundSet() {
        return this.s;
    }

    public boolean isNotificationChannelVibration() {
        return this.i;
    }

    public boolean isNotificationChannelVibrationSet() {
        return this.t;
    }

    public boolean isNotificationLightColorSet() {
        return this.p;
    }

    public boolean isNotificationLockScreenVisibilitySet() {
        return this.q;
    }

    public boolean isValid(Context context) {
        String string;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            if (com.webengage.sdk.android.utils.l.c(getNotificationChannelId())) {
                string = " Notification channel cannot be null or empty";
            } else if (com.webengage.sdk.android.utils.l.c(getNotificationChannelName())) {
                string = " Notification channel name cannot be null or empty";
            } else if (getNotificationChannelImportance() < 0 || getNotificationChannelImportance() > 5) {
                string = " Notification channel importance should be >=0 && <= 5";
            } else {
                if (getNotificationChannelGroup() == null || w.a(getNotificationChannelGroup(), applicationContext)) {
                    return true;
                }
                StringBuilder sbA = p12.a(" Notification channel group with id: ");
                sbA.append(getNotificationChannelGroup());
                sbA.append(" is not yet registered");
                string = sbA.toString();
            }
            Logger.e("WebEngage", string);
        }
        return false;
    }

    public String toString() {
        StringBuilder sbA = p12.a("ChannelId: ");
        sbA.append(getNotificationChannelId());
        sbA.append("\nChannelName: ");
        sbA.append(getNotificationChannelName());
        sbA.append("\nChannelImportance: ");
        sbA.append(getNotificationChannelImportance());
        sbA.append("\nChannelDescription: ");
        sbA.append(getNotificationChannelDescription());
        sbA.append("\nChannelGroup: ");
        sbA.append(getNotificationChannelGroup());
        sbA.append("\nChannelColor: ");
        sbA.append(getNotificationChannelLightColor());
        sbA.append("\nLockScreenVisibility: ");
        sbA.append(getNotificationChannelLockScreenVisibility());
        sbA.append("\nShowBadge: ");
        sbA.append(isNotificationChannelShowBadge());
        sbA.append("\nSound: ");
        sbA.append(getNotificationChannelSound());
        sbA.append("\nVibration: ");
        sbA.append(isNotificationChannelVibration());
        return sbA.toString();
    }
}
