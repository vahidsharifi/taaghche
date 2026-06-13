package com.webengage.sdk.android.actions.database;

import android.content.Context;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.m.f;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class k extends com.webengage.sdk.android.a {
    public Context c;
    public String d;
    public com.webengage.sdk.android.actions.rules.c e;

    public k(Context context) {
        super(context);
        this.d = null;
        this.e = null;
        this.c = context;
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        String str;
        Map<String, Object> mapA;
        if (((Boolean) obj).booleanValue()) {
            try {
                str = (String) DataType.convert(DataHolder.get().z(), DataType.STRING, false);
            } catch (Exception e) {
                b(e);
                str = null;
            }
            com.webengage.sdk.android.utils.m.g gVarA = new f.b(WebEngageConstant.d.b(g(), d(), WebEngage.get().getWebEngageConfig().getWebEngageKey(), str), com.webengage.sdk.android.utils.m.e.GET, this.c).a(3).a().a();
            if (gVarA != null && gVarA.n()) {
                this.d = d().isEmpty() ? g() : d();
                try {
                    mapA = com.webengage.sdk.android.utils.g.a(gVarA.h(), true);
                } catch (Exception e2) {
                    b(e2);
                    mapA = null;
                }
                if (mapA != null) {
                    DataHolder.get().b(f.JOURNEY.toString(), mapA.get("journey"));
                }
            } else if (gVarA != null) {
                gVarA.a();
            }
        }
        return null;
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        return Boolean.valueOf(DataHolder.get().z() != null && DataHolder.get().B());
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
