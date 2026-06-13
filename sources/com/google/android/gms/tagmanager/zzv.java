package com.google.android.gms.tagmanager;

import com.google.android.gms.tagmanager.Container;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzv implements zzaq {
    public final /* synthetic */ Container zza;

    @Override // com.google.android.gms.tagmanager.zzaq
    public final Object zza(String str, Map<String, Object> map) {
        Container.FunctionCallMacroCallback functionCallMacroCallbackZza = this.zza.zza(str);
        if (functionCallMacroCallbackZza == null) {
            return null;
        }
        return functionCallMacroCallbackZza.getValue(str, map);
    }
}
