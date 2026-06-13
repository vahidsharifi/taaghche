package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class bl2 {
    public static dl2 a;

    public static void a(String str) {
        dl2 dl2Var = a;
        if (dl2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("type", str);
            dl2Var.c("pf_click_SN", bundle);
        }
    }

    public static void b(int i) {
        dl2 dl2Var = a;
        if (dl2Var != null) {
            dl2Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putInt("status", i);
            dl2Var.c("pf_click_aboutus", bundle);
        }
    }

    public static void c(int i) {
        dl2 dl2Var = a;
        if (dl2Var != null) {
            dl2Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putInt("status", i);
            dl2Var.c("pf_click_blog", bundle);
        }
    }

    public static void d(String str) {
        dl2 dl2Var = a;
        if (dl2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("type", str);
            dl2Var.c("pf_click_charge", bundle);
        }
    }

    public static void e(int i) {
        dl2 dl2Var = a;
        if (dl2Var != null) {
            dl2Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putInt("status", i);
            dl2Var.c("pf_click_contactus", bundle);
        }
    }

    public static void f(String str) {
        dl2 dl2Var = a;
        if (dl2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("type", str);
            dl2Var.c("pf_click_myaccount", bundle);
        }
    }

    public static void g(String str) {
        dl2 dl2Var = a;
        if (dl2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("title", str);
            dl2Var.c("pf_click_myactivity", bundle);
        }
    }

    public static void h(String str) {
        dl2 dl2Var = a;
        if (dl2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("title", str);
            dl2Var.c("pf_click_theme", bundle);
        }
    }

    public static void i(int i) {
        dl2 dl2Var = a;
        if (dl2Var != null) {
            dl2Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putInt("status", i);
            dl2Var.c("pf_click_update", bundle);
        }
    }

    public static void j(String str) {
        dl2 dl2Var = a;
        if (dl2Var != null) {
            Bundle bundle = new Bundle();
            bundle.putString("title", str);
            dl2Var.c("pf_exit_theme", bundle);
        }
    }
}
