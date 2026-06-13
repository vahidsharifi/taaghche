package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0565n1 {
    private static final Pattern a = Pattern.compile("com\\.yandex\\.metrica\\.(?!push)");
    private static final Pattern b = Pattern.compile("com\\.yandex\\.metrica\\.push\\..*");

    public boolean a(@NonNull List<StackTraceElement> list) {
        return a(list, a);
    }

    public boolean b(@NonNull List<StackTraceElement> list) {
        return a(list, b);
    }

    private boolean a(@NonNull List<StackTraceElement> list, @NonNull Pattern pattern) {
        Iterator<StackTraceElement> it = list.iterator();
        while (it.hasNext()) {
            if (pattern.matcher(it.next().getClassName()).find()) {
                return true;
            }
        }
        return false;
    }
}
