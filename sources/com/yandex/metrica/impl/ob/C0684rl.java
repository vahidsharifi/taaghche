package com.yandex.metrica.impl.ob;

import android.os.Build;
import android.widget.CheckBox;
import android.widget.Chronometer;
import android.widget.DigitalClock;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextClock;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.yandex.metrica.impl.ob.Zl;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0684rl implements Il {
    private final Set<Class> a;

    public C0684rl() {
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        hashSet.add(EditText.class);
        hashSet.add(Chronometer.class);
        hashSet.add(DigitalClock.class);
        if (Build.VERSION.SDK_INT >= 17) {
            hashSet.add(TextClock.class);
        }
        hashSet.add(RadioButton.class);
        hashSet.add(CheckBox.class);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0511km
    public boolean a(@NonNull TextView textView) {
        TextView textView2 = textView;
        Iterator<Class> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(textView2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0511km
    @NonNull
    public Zl.b a() {
        return Zl.b.IRRELEVANT_CLASS;
    }
}
