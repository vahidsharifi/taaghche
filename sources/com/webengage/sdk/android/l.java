package com.webengage.sdk.android;

import com.webengage.sdk.android.utils.DataType;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class l implements Serializable, com.webengage.sdk.android.utils.c {
    public String b;
    public String c;
    public Integer a = -1;
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public String h = "";
    public Date i = null;
    public Map<String, Object> j = null;
    public Map<String, Object> k = null;
    public Map<String, Object> l = null;

    public String a() {
        return this.f;
    }

    public void a(Integer num) {
        this.a = num;
    }

    public void a(String str) {
        this.f = str;
    }

    public void a(Date date) {
        this.i = date;
    }

    public void a(Map<String, Object> map) {
        this.j = map;
    }

    public String b() {
        return this.g;
    }

    public void b(String str) {
        this.g = str;
    }

    public void b(Map<String, Object> map) {
        this.l = map;
    }

    public Map<String, Object> c() {
        try {
            return (Map) DataType.cloneInternal(this.j);
        } catch (Exception unused) {
            return null;
        }
    }

    public void c(String str) {
        this.h = str;
    }

    public void c(Map<String, Object> map) {
        this.k = map;
    }

    public String d() {
        return this.h;
    }

    public void d(String str) {
        this.b = str;
    }

    public Date e() {
        try {
            return (Date) DataType.cloneInternal(this.i);
        } catch (Exception unused) {
            return null;
        }
    }

    public void e(String str) {
        this.d = str;
    }

    public boolean equals(Object obj) {
        return false;
    }

    public Map<String, Object> f() {
        try {
            return (Map) DataType.cloneInternal(this.l);
        } catch (Exception unused) {
            return null;
        }
    }

    public void f(String str) {
        this.c = str;
    }

    public Integer g() {
        return this.a;
    }

    public void g(String str) {
        this.e = str;
    }

    public String h() {
        return this.b;
    }

    public int hashCode() {
        return (this.h + this.d + this.e + this.f + this.i.toString()).hashCode();
    }

    public String i() {
        return this.d;
    }

    public String j() {
        return this.c;
    }

    public String k() {
        return this.e;
    }

    public Map<String, Object> l() {
        try {
            return (Map) DataType.cloneInternal(this.k);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.webengage.sdk.android.utils.c
    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        map.put("license_code", this.c);
        map.put("interface_id", this.b);
        map.put("suid", this.e);
        map.put("luid", this.d);
        map.put("cuid", this.f.isEmpty() ? null : this.f);
        map.put("category", this.g);
        map.put("event_name", this.h);
        map.put("event_time", e());
        map.put("event_data", c());
        map.put("system_data", l());
        return map;
    }

    public String toString() {
        try {
            return DataType.convert(toMap(), DataType.STRING, true).toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
