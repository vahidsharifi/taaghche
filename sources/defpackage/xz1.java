package defpackage;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public final class xz1 implements ip3 {
    public final o80 a;
    public final boolean b = false;

    public final class a<K, V> extends hp3<Map<K, V>> {
        public final hp3<K> a;
        public final hp3<V> b;
        public final ta2<? extends Map<K, V>> c;

        public a(y71 y71Var, Type type, hp3<K> hp3Var, Type type2, hp3<V> hp3Var2, ta2<? extends Map<K, V>> ta2Var) {
            this.a = new jp3(y71Var, hp3Var, type);
            this.b = new jp3(y71Var, hp3Var2, type2);
            this.c = ta2Var;
        }

        @Override // defpackage.hp3
        public final Object a(ln1 ln1Var) throws IOException {
            int iI0 = ln1Var.i0();
            if (iI0 == 9) {
                ln1Var.e0();
                return null;
            }
            Map<K, V> mapE = this.c.e();
            if (iI0 == 1) {
                ln1Var.a();
                while (ln1Var.N()) {
                    ln1Var.a();
                    K kA = this.a.a(ln1Var);
                    if (mapE.put(kA, this.b.a(ln1Var)) != null) {
                        throw new JsonSyntaxException(z6.a("duplicate key: ", kA));
                    }
                    ln1Var.y();
                }
                ln1Var.y();
            } else {
                ln1Var.b();
                while (ln1Var.N()) {
                    tj1.a.l(ln1Var);
                    K kA2 = this.a.a(ln1Var);
                    if (mapE.put(kA2, this.b.a(ln1Var)) != null) {
                        throw new JsonSyntaxException(z6.a("duplicate key: ", kA2));
                    }
                }
                ln1Var.E();
            }
            return mapE;
        }

        @Override // defpackage.hp3
        public final void b(rn1 rn1Var, Object obj) throws IOException {
            String strE;
            Map map = (Map) obj;
            if (map == null) {
                rn1Var.R();
                return;
            }
            if (!xz1.this.b) {
                rn1Var.g();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    rn1Var.I(String.valueOf(entry.getKey()));
                    this.b.b(rn1Var, entry.getValue());
                }
                rn1Var.E();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i = 0;
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                hp3<K> hp3Var = this.a;
                K key = entry2.getKey();
                hp3Var.getClass();
                try {
                    pn1 pn1Var = new pn1();
                    hp3Var.b(pn1Var, key);
                    hn1 hn1VarH0 = pn1Var.h0();
                    arrayList.add(hn1VarH0);
                    arrayList2.add(entry2.getValue());
                    hn1VarH0.getClass();
                    z |= (hn1VarH0 instanceof fn1) || (hn1VarH0 instanceof jn1);
                } catch (IOException e) {
                    throw new JsonIOException(e);
                }
            }
            if (z) {
                rn1Var.b();
                int size = arrayList.size();
                while (i < size) {
                    rn1Var.b();
                    ug1.l((hn1) arrayList.get(i), rn1Var);
                    this.b.b(rn1Var, (V) arrayList2.get(i));
                    rn1Var.y();
                    i++;
                }
                rn1Var.y();
                return;
            }
            rn1Var.g();
            int size2 = arrayList.size();
            while (i < size2) {
                hn1 hn1Var = (hn1) arrayList.get(i);
                hn1Var.getClass();
                if (hn1Var instanceof kn1) {
                    kn1 kn1VarC = hn1Var.c();
                    Serializable serializable = kn1VarC.a;
                    if (serializable instanceof Number) {
                        strE = String.valueOf(kn1VarC.g());
                    } else if (serializable instanceof Boolean) {
                        strE = Boolean.toString(kn1VarC.f());
                    } else {
                        if (!(serializable instanceof String)) {
                            throw new AssertionError();
                        }
                        strE = kn1VarC.e();
                    }
                } else {
                    if (!(hn1Var instanceof in1)) {
                        throw new AssertionError();
                    }
                    strE = "null";
                }
                rn1Var.I(strE);
                this.b.b(rn1Var, (V) arrayList2.get(i));
                i++;
            }
            rn1Var.E();
        }
    }

    public xz1(o80 o80Var) {
        this.a = o80Var;
    }

    @Override // defpackage.ip3
    public final <T> hp3<T> b(y71 y71Var, rp3<T> rp3Var) {
        Type[] actualTypeArguments;
        Type type = rp3Var.b;
        if (!Map.class.isAssignableFrom(rp3Var.a)) {
            return null;
        }
        Class<?> clsE = defpackage.a.e(type);
        if (type == Properties.class) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            Type typeF = defpackage.a.f(type, clsE, Map.class);
            actualTypeArguments = typeF instanceof ParameterizedType ? ((ParameterizedType) typeF).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = actualTypeArguments[0];
        return new a(y71Var, actualTypeArguments[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? kp3.f : y71Var.e(new rp3<>(type2)), actualTypeArguments[1], y71Var.e(new rp3<>(actualTypeArguments[1])), this.a.a(rp3Var));
    }
}
