package com.webengage.sdk.android;

import android.content.Context;
import com.webengage.sdk.android.actions.exception.ImageLoadException;
import com.webengage.sdk.android.utils.m.g;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
class u implements com.webengage.sdk.android.utils.m.c {
    @Override // com.webengage.sdk.android.utils.m.c
    public com.webengage.sdk.android.utils.m.g a(com.webengage.sdk.android.utils.m.g gVar, Context context) {
        g.b bVarA;
        if (gVar.k() != null) {
            try {
                if ("landscape".equalsIgnoreCase(gVar.k())) {
                    return gVar.d().b(new ByteArrayInputStream(com.webengage.sdk.android.utils.l.a(com.webengage.sdk.android.utils.g.a(gVar, 192.0f, context.getApplicationContext())))).a();
                }
                if ("portrait".equalsIgnoreCase(gVar.k())) {
                    return gVar.d().b(new ByteArrayInputStream(com.webengage.sdk.android.utils.l.a(com.webengage.sdk.android.utils.g.a(gVar, 192.0f, 192.0f, context.getApplicationContext())))).a();
                }
            } catch (Exception e) {
                bVarA = gVar.d().a(new ImageLoadException(e.getMessage()));
                return bVarA.b((InputStream) null).a();
            } catch (OutOfMemoryError unused) {
                bVarA = gVar.d().a(new ImageLoadException("OutOfMemoryError"));
                return bVarA.b((InputStream) null).a();
            }
        }
        return gVar;
    }

    @Override // com.webengage.sdk.android.utils.m.c
    public boolean a(com.webengage.sdk.android.utils.m.f fVar, Context context) {
        return true;
    }
}
