package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class wo implements xo<List<vo>> {
    @Override // com.yandex.metrica.impl.ob.xo
    public vo a(@Nullable List<vo> list) {
        LinkedList linkedList = new LinkedList();
        boolean z = true;
        for (vo voVar : list) {
            if (!voVar.b()) {
                linkedList.add(voVar.a());
                z = false;
            }
        }
        return z ? vo.a(this) : vo.a(this, TextUtils.join(", ", linkedList));
    }
}
