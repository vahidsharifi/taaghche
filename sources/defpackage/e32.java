package defpackage;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e32 {
    public static List<String> a(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof EditText) {
            return arrayList;
        }
        if (!(view instanceof TextView)) {
            Iterator it = ((ArrayList) du3.a(view)).iterator();
            while (it.hasNext()) {
                arrayList.addAll(a((View) it.next()));
            }
            return arrayList;
        }
        String string = ((TextView) view).getText().toString();
        if (!string.isEmpty() && string.length() < 100) {
            arrayList.add(string.toLowerCase());
        }
        return arrayList;
    }

    public static boolean b(List<String> list, List<String> list2) {
        boolean z;
        Iterator<String> it = list.iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                return false;
            }
            String next = it.next();
            Iterator<String> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (next.contains(it2.next())) {
                    z = true;
                    break;
                }
            }
        } while (!z);
        return true;
    }
}
