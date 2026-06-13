package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.core.internal.view.SupportMenu;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k22 implements SupportMenu {
    public static final int[] h = {1, 4, 5, 3, 2, 0};
    public final Context a;
    public final Resources b;
    public boolean c;
    public ArrayList<n22> d;
    public ArrayList<n22> e;
    public boolean f;
    public ArrayList<n22> g = new ArrayList<>();

    public k22(Context context) {
        this.a = context;
        Resources resources = context.getResources();
        this.b = resources;
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
        this.f = true;
        int i = resources.getConfiguration().keyboard;
    }

    public final MenuItem a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 >= 0) {
            int[] iArr = h;
            if (i5 < 6) {
                int i6 = (iArr[i5] << 16) | (65535 & i3);
                n22 n22Var = new n22(i, i2, i3, charSequence);
                ArrayList<n22> arrayList = this.d;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        i4 = 0;
                        break;
                    }
                    if (arrayList.get(size).h <= i6) {
                        i4 = size + 1;
                        break;
                    }
                }
                arrayList.add(i4, n22Var);
                e(true);
                return n22Var;
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            n22 n22Var = (n22) a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            n22Var.d = resolveInfo.loadIcon(packageManager);
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = n22Var;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        addSubMenu(0, 0, 0, charSequence);
        throw null;
    }

    public final n22 b(int i, KeyEvent keyEvent) {
        ArrayList<n22> arrayList = this.g;
        arrayList.clear();
        c(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean z = this.c;
        for (int i2 = 0; i2 < size; i2++) {
            n22 n22Var = arrayList.get(i2);
            if (z) {
                n22Var.getClass();
            } else {
                n22Var.getClass();
            }
            char[] cArr = keyData.meta;
            if ((cArr[0] == 0 && (metaState & 2) == 0) || (cArr[2] == 0 && (metaState & 2) != 0)) {
                return n22Var;
            }
        }
        return null;
    }

    public final void c(List<n22> list, int i, KeyEvent keyEvent) {
        keyEvent.getMetaState();
        if (keyEvent.getKeyData(new KeyCharacterMap.KeyData()) || i == 67) {
            int size = this.d.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.d.get(i2).getClass();
            }
        }
    }

    @Override // android.view.Menu
    public final void clear() {
        this.d.clear();
        e(true);
    }

    @Override // android.view.Menu
    public final void close() {
    }

    public final ArrayList<n22> d() {
        if (!this.f) {
            return this.e;
        }
        this.e.clear();
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            n22 n22Var = this.d.get(i);
            if (n22Var.b) {
                this.e.add(n22Var);
            }
        }
        this.f = false;
        return this.e;
    }

    public final void e(boolean z) {
        this.f = true;
    }

    public final void f(int i, boolean z) {
        if (i < 0 || i >= this.d.size()) {
            return;
        }
        this.d.remove(i);
        if (z) {
            e(true);
        }
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            n22 n22Var = this.d.get(i2);
            if (n22Var.f == i) {
                return n22Var;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return this.d.get(i);
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.d.get(i).b) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return b(i, keyEvent) != null;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        n22 n22Var = (n22) findItem(i);
        return n22Var != null && n22Var.a;
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        n22 n22VarB = b(i, keyEvent);
        return n22VarB != null && n22VarB.a;
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        int size = size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (this.d.get(i2).g == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            int size2 = this.d.size() - i2;
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (i3 >= size2 || this.d.get(i2).g != i) {
                    break;
                }
                f(i2, false);
                i3 = i4;
            }
            e(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        int size = size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (this.d.get(i2).f == i) {
                break;
            } else {
                i2++;
            }
        }
        f(i2, true);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        throw new RuntimeException("not supported");
    }

    @Override // androidx.core.internal.view.SupportMenu, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        int size = this.d.size();
        for (int i2 = 0; i2 < size; i2++) {
            n22 n22Var = this.d.get(i2);
            if (n22Var.g == i) {
                n22Var.a = z;
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        int size = this.d.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            n22 n22Var = this.d.get(i2);
            if (n22Var.g == i && n22Var.b != z) {
                n22Var.b = z;
                z2 = true;
            }
        }
        if (z2) {
            e(true);
        }
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.c = z;
    }

    @Override // android.view.Menu
    public final int size() {
        return this.d.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return a(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        addSubMenu(0, 0, 0, this.b.getString(i));
        throw null;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        throw new RuntimeException("not supported");
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        addSubMenu(i, i2, i3, this.b.getString(i4));
        throw null;
    }
}
