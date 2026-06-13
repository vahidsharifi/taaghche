package com.webengage.sdk.android;

import com.webengage.sdk.android.utils.Gender;
import defpackage.p12;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class UserProfile {
    private Map<String, Object> a;
    private Map<String, Object> b;

    public static class Builder {
        private Map<String, Object> locationData;
        private Map<String, Object> userData;

        public Builder() {
            this.userData = null;
            this.locationData = null;
            this.userData = new HashMap();
            this.locationData = new HashMap();
        }

        public UserProfile build() {
            return new UserProfile(this);
        }

        public Builder setBirthDate(Integer num, Integer num2, Integer num3) {
            try {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
                gregorianCalendar.clear();
                gregorianCalendar.set(num.intValue(), num2.intValue() - 1, num3.intValue());
                this.userData.put(n0.e.toString(), gregorianCalendar.getTime());
            } catch (Exception unused) {
            }
            return this;
        }

        public Builder setBirthDate(String str) {
            if (str != null && !str.isEmpty()) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                try {
                    this.userData.put(n0.e.toString(), simpleDateFormat.parse(str));
                } catch (ParseException unused) {
                }
            }
            return this;
        }

        public Builder setCompany(String str) {
            this.userData.put(n0.i.toString(), str);
            return this;
        }

        public Builder setEmail(String str) {
            this.userData.put(n0.c.toString(), str);
            return this;
        }

        public Builder setFirstName(String str) {
            this.userData.put(n0.a.toString(), str);
            return this;
        }

        public Builder setGender(Gender gender) {
            this.userData.put(n0.f.toString(), gender.toString());
            return this;
        }

        public Builder setHashedEmail(String str) {
            this.userData.put(n0.d.toString(), str);
            return this;
        }

        public Builder setHashedPhoneNumber(String str) {
            this.userData.put(n0.h.toString(), str);
            return this;
        }

        public Builder setLastName(String str) {
            this.userData.put(n0.b.toString(), str);
            return this;
        }

        public Builder setLocation(double d, double d2) {
            this.locationData.put("latitude", Double.valueOf(d));
            this.locationData.put("longitude", Double.valueOf(d2));
            return this;
        }

        public Builder setOptIn(Channel channel, boolean z) {
            this.userData.put(channel.toString(), Boolean.valueOf(z));
            return this;
        }

        public Builder setPhoneNumber(String str) {
            this.userData.put(n0.g.toString(), str);
            return this;
        }
    }

    private UserProfile(Builder builder) {
        this.a = null;
        this.b = null;
        HashMap map = new HashMap();
        for (Map.Entry entry : builder.userData.entrySet()) {
            if (entry.getValue() == null) {
                StringBuilder sbA = p12.a("Illegal Argument : ");
                sbA.append((String) entry.getKey());
                Logger.e("WebEngage", sbA.toString());
                Logger.e("WebEngage", "Rejecting attribute : " + ((String) entry.getKey()));
            } else {
                map.put((String) entry.getKey(), entry.getValue());
            }
        }
        this.a = map;
        this.b = builder.locationData;
    }

    public Map<String, Object> a() {
        return this.b;
    }

    public Map<String, Object> b() {
        return this.a;
    }
}
