package androidx.core.view;

import android.view.Menu;
import android.view.MenuItem;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.xn1;
import defpackage.y31;
import defpackage.y73;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class MenuKt {

    /* JADX INFO: renamed from: androidx.core.view.MenuKt$iterator$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Iterator<MenuItem>, xn1 {
        public final /* synthetic */ Menu $this_iterator;
        private int index;

        public AnonymousClass1(Menu menu) {
            this.$this_iterator = menu;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.$this_iterator.size();
        }

        @Override // java.util.Iterator
        public void remove() {
            Menu menu = this.$this_iterator;
            int i = this.index - 1;
            this.index = i;
            menu.removeItem(i);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public MenuItem next() {
            Menu menu = this.$this_iterator;
            int i = this.index;
            this.index = i + 1;
            MenuItem item = menu.getItem(i);
            if (item != null) {
                return item;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public static final boolean contains(Menu menu, MenuItem menuItem) {
        kb.f(menu, "<this>");
        kb.f(menuItem, "item");
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            if (kb.a(menu.getItem(i), menuItem)) {
                return true;
            }
        }
        return false;
    }

    public static final void forEach(Menu menu, y31<? super MenuItem, jq3> y31Var) {
        kb.f(menu, "<this>");
        kb.f(y31Var, "action");
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = menu.getItem(i);
            kb.e(item, "getItem(index)");
            y31Var.invoke(item);
        }
    }

    public static final void forEachIndexed(Menu menu, m41<? super Integer, ? super MenuItem, jq3> m41Var) {
        kb.f(menu, "<this>");
        kb.f(m41Var, "action");
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            Integer numValueOf = Integer.valueOf(i);
            MenuItem item = menu.getItem(i);
            kb.e(item, "getItem(index)");
            m41Var.mo4invoke(numValueOf, item);
        }
    }

    public static final MenuItem get(Menu menu, int i) {
        kb.f(menu, "<this>");
        MenuItem item = menu.getItem(i);
        kb.e(item, "getItem(index)");
        return item;
    }

    public static final y73<MenuItem> getChildren(final Menu menu) {
        kb.f(menu, "<this>");
        return new y73<MenuItem>() { // from class: androidx.core.view.MenuKt$children$1
            @Override // defpackage.y73
            public Iterator<MenuItem> iterator() {
                return MenuKt.iterator(menu);
            }
        };
    }

    public static final int getSize(Menu menu) {
        kb.f(menu, "<this>");
        return menu.size();
    }

    public static final boolean isEmpty(Menu menu) {
        kb.f(menu, "<this>");
        return menu.size() == 0;
    }

    public static final boolean isNotEmpty(Menu menu) {
        kb.f(menu, "<this>");
        return menu.size() != 0;
    }

    public static final Iterator<MenuItem> iterator(Menu menu) {
        kb.f(menu, "<this>");
        return new AnonymousClass1(menu);
    }

    public static final void minusAssign(Menu menu, MenuItem menuItem) {
        kb.f(menu, "<this>");
        kb.f(menuItem, "item");
        menu.removeItem(menuItem.getItemId());
    }
}
