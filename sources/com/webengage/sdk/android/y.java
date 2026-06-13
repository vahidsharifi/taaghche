package com.webengage.sdk.android;

import com.webengage.sdk.android.utils.Gender;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
class y implements User {
    public Queue<f0> a;

    public y(Queue<f0> queue) {
        this.a = queue;
    }

    @Override // com.webengage.sdk.android.User
    public void deleteAttribute(String str) {
        this.a.add(new o0(19, str));
    }

    @Override // com.webengage.sdk.android.User
    public void deleteAttributes(List<String> list) {
        this.a.add(new o0(20, list));
    }

    @Override // com.webengage.sdk.android.User
    public void loggedIn(String str) {
        login(str);
    }

    @Override // com.webengage.sdk.android.User
    public void loggedOut() {
        logout();
    }

    @Override // com.webengage.sdk.android.User
    public void login(String str) {
        this.a.add(new o0(21, str));
    }

    @Override // com.webengage.sdk.android.User
    public void logout() {
        this.a.add(new o0(22, new Object[0]));
    }

    @Override // com.webengage.sdk.android.User
    public void setAttribute(String str, Boolean bool) {
        this.a.add(new o0(17, str, bool));
    }

    @Override // com.webengage.sdk.android.User
    public void setAttribute(String str, Number number) {
        this.a.add(new o0(25, str, number));
    }

    @Override // com.webengage.sdk.android.User
    public void setAttribute(String str, String str2) {
        this.a.add(new o0(16, str, str2));
    }

    @Override // com.webengage.sdk.android.User
    public void setAttribute(String str, Date date) {
        this.a.add(new o0(13, str, date));
    }

    @Override // com.webengage.sdk.android.User
    public void setAttribute(String str, List<? extends Object> list) {
        this.a.add(new o0(14, str, list));
    }

    @Override // com.webengage.sdk.android.User
    public void setAttributes(Map<String, ? extends Object> map) {
        this.a.add(new o0(15, map));
    }

    @Override // com.webengage.sdk.android.User
    public void setBirthDate(Integer num, Integer num2, Integer num3) {
        this.a.add(new o0(3, num, num2, num3));
    }

    @Override // com.webengage.sdk.android.User
    public void setBirthDate(String str) {
        this.a.add(new o0(4, str));
    }

    @Override // com.webengage.sdk.android.User
    public void setCompany(String str) {
        this.a.add(new o0(10, str));
    }

    @Override // com.webengage.sdk.android.User
    public void setEmail(String str) {
        this.a.add(new o0(1, str));
    }

    @Override // com.webengage.sdk.android.User
    public void setFirstName(String str) {
        this.a.add(new o0(7, str));
    }

    @Override // com.webengage.sdk.android.User
    public void setGender(Gender gender) {
        this.a.add(new o0(9, gender));
    }

    @Override // com.webengage.sdk.android.User
    public void setHashedEmail(String str) {
        this.a.add(new o0(2, str));
    }

    @Override // com.webengage.sdk.android.User
    public void setHashedPhoneNumber(String str) {
        this.a.add(new o0(6, str));
    }

    @Override // com.webengage.sdk.android.User
    public void setLastName(String str) {
        this.a.add(new o0(8, str));
    }

    @Override // com.webengage.sdk.android.User
    public void setLocation(double d, double d2) {
        this.a.add(new o0(24, Double.valueOf(d), Double.valueOf(d2)));
    }

    @Override // com.webengage.sdk.android.User
    public void setOptIn(Channel channel, boolean z) {
        this.a.add(new o0(23, channel, Boolean.valueOf(z)));
    }

    @Override // com.webengage.sdk.android.User
    public void setPhoneNumber(String str) {
        this.a.add(new o0(5, str));
    }

    @Override // com.webengage.sdk.android.User
    public void setUserProfile(UserProfile userProfile) {
        this.a.add(new o0(0, userProfile));
    }
}
