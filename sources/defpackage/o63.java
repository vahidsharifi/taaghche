package defpackage;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import defpackage.y51;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o63 extends AccessibilityDelegateCompat {
    public final /* synthetic */ List<y51.a> a;
    public final /* synthetic */ int b;

    public o63(List<y51.a> list, int i) {
        this.a = list;
        this.b = i;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        kb.f(view, "host");
        kb.f(accessibilityNodeInfoCompat, "info");
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, this.a.get(this.b).isSelected ? "deselect" : "select");
        accessibilityNodeInfoCompat.setRoleDescription("CheckBox");
        accessibilityNodeInfoCompat.addAction(accessibilityActionCompat);
    }
}
