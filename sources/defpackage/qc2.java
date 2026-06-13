package defpackage;

import android.text.SpannableStringBuilder;
import ir.taaghche.partial_reader.span.FontFamilySpan;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qc2 {
    public String a;
    public Serializable b;
    public Object c;

    public qc2(ea0 ea0Var) {
        this.b = new ArrayList();
        this.c = ea0Var;
        this.a = ea0Var.c;
    }

    public final void a(SpannableStringBuilder spannableStringBuilder) {
        boolean z;
        for (je3 je3Var : (List) this.b) {
            int i = je3Var.c;
            int i2 = je3Var.d;
            if (i != -1) {
                boolean z2 = false;
                while (true) {
                    z = false;
                    for (je3 je3Var2 : (List) this.b) {
                        if (je3Var2.a.equals("font-weight")) {
                            int iB = bd2.b("NORMAL");
                            try {
                                iB = bd2.b(je3Var2.b.trim().toUpperCase());
                            } catch (Exception unused) {
                            }
                            if (iB == 2) {
                                z2 = true;
                            }
                        } else if (je3Var2.a.equals("font-style")) {
                            try {
                                if (v6.b(je3Var2.b.trim().toUpperCase()) == 2) {
                                    z = true;
                                }
                            } catch (Exception unused2) {
                            }
                        } else {
                            continue;
                        }
                    }
                    break;
                }
                String str = this.a;
                Object obj = this.c;
                ea0 ea0Var = (ea0) obj;
                v11 v11Var = new v11(str, ea0Var.h);
                v11Var.b = ea0Var.i;
                v11Var.c = null;
                ((ea0) obj).getClass();
                v11Var.d = null;
                FontFamilySpan fontFamilySpan = new FontFamilySpan(v11Var);
                if (!z2 && !z) {
                    spannableStringBuilder.setSpan(fontFamilySpan, i, i2, 33);
                } else if (z2 && !z) {
                    fontFamilySpan.b = true;
                    spannableStringBuilder.setSpan(fontFamilySpan, i, i2, 33);
                } else if (z2) {
                    fontFamilySpan.c = true;
                    fontFamilySpan.b = true;
                    spannableStringBuilder.setSpan(fontFamilySpan, i, i2, 33);
                } else {
                    fontFamilySpan.c = true;
                    spannableStringBuilder.setSpan(fontFamilySpan, i, i2, 33);
                }
            }
        }
    }

    public final void b(je3 je3Var) {
        ((List) this.b).add(je3Var);
    }

    public final Method c(Class cls) {
        Method method;
        Class cls2;
        String str = this.a;
        if (str == null) {
            return null;
        }
        try {
            method = cls.getMethod(str, (Class[]) this.c);
        } catch (NoSuchMethodException unused) {
        }
        try {
            if ((method.getModifiers() & 1) == 0) {
                method = null;
            }
        } catch (NoSuchMethodException unused2) {
        }
        if (method == null || (cls2 = (Class) this.b) == null || cls2.isAssignableFrom(method.getReturnType())) {
            return method;
        }
        return null;
    }

    public final Object d(Object obj, Object... objArr) {
        Method methodC = c(obj.getClass());
        if (methodC == null) {
            StringBuilder sbA = p12.a("Method ");
            sbA.append(this.a);
            sbA.append(" not supported for object ");
            sbA.append(obj);
            throw new AssertionError(sbA.toString());
        }
        try {
            return methodC.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + methodC);
            assertionError.initCause(e);
            throw assertionError;
        }
    }

    public final Object e(Object obj, Object... objArr) {
        try {
            Method methodC = c(obj.getClass());
            if (methodC == null) {
                return null;
            }
            try {
                return methodC.invoke(obj, objArr);
            } catch (IllegalAccessException unused) {
                return null;
            }
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public final Object f(Object obj, Object... objArr) {
        try {
            return d(obj, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public /* synthetic */ qc2(Class cls, String str, Class[] clsArr) {
        this.b = cls;
        this.a = str;
        this.c = clsArr;
    }
}
