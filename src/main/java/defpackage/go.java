package defpackage;

import game.GameMidlet;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Vector;

/* loaded from: KPAH_225.jar:go.class */
public final class go extends kr {
    public aco a;
    private static go b;

    public static go a() {
        if (b == null) {
            b = new go();
        }
        return b;
    }

    private static abs b(byte b2) {
        return new abs(b2);
    }

    public final void a(int i, int i2) throws IOException {
        abs absVarB = b((byte) -25);
        try {
            absVarB.c().writeByte(i);
            absVarB.c().writeByte(i2);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void b(int i, int i2) throws IOException {
        abs absVarB = b((byte) 109);
        try {
            absVarB.c().writeByte(i);
            absVarB.c().writeByte(i2);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void a(byte b2, byte b3) throws IOException {
        abs absVarB = b((byte) -62);
        try {
            absVarB.c().writeByte(b2);
            if (b3 != 100) {
                absVarB.c().writeByte(b3);
            }
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [aco] */
    public final void a(byte b2) throws IOException {
        Object B = b((byte) 108);
        try {
            B.c().writeByte(b2);
            B = this.a;
            B.a(B);
        } catch (Exception e) {
            B.printStackTrace();
        }
    }

    public final void a(int i) throws IOException {
        abs absVarB = b((byte) 104);
        try {
            absVarB.c().writeByte(i);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void a(int i, String str, String str2, String str3) throws IOException {
        abs absVarB = b((byte) 107);
        try {
            absVarB.c().writeByte(i);
            absVarB.c().writeUTF(str);
            absVarB.c().writeUTF(str2);
            absVarB.c().writeUTF(str3);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void c(int i, int i2) throws IOException {
        abs absVarB = b((byte) 94);
        try {
            absVarB.c().writeByte(0);
            absVarB.c().writeByte(i);
            absVarB.c().writeByte(i2);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void a(int i, int i2, int i3) throws IOException {
        abs absVarB = b((byte) 94);
        try {
            absVarB.c().writeByte(1);
            absVarB.c().writeByte(i);
            absVarB.c().writeByte(i2);
            absVarB.c().writeShort(i3);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void a(int i, int i2, ql qlVar, short s, int i3, boolean z) throws IOException {
        abs absVarB = b((byte) 92);
        try {
            absVarB.c().writeBoolean(z);
            absVarB.c().writeByte(i);
            absVarB.c().writeByte(i2);
            if (qlVar != null) {
                absVarB.c().writeShort(qlVar.i);
            } else {
                absVarB.c().writeShort(s);
            }
            absVarB.c().writeInt(i3);
            if (qlVar != null) {
                absVarB.c().writeByte(0);
            } else {
                absVarB.c().writeByte(1);
            }
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void a(int i, int i2, int i3, int i4, int i5) throws IOException {
        abs absVarB = b((byte) 95);
        try {
            absVarB.c().writeByte(i2);
            absVarB.c().writeByte(i3);
            absVarB.c().writeShort(i);
            absVarB.c().writeShort(i4);
            absVarB.c().writeByte(i5);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void d(int i, int i2) throws IOException {
        abs absVarB = b((byte) 100);
        try {
            absVarB.c().writeByte(0);
            absVarB.c().writeShort(i2);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void b(int i) throws IOException {
        abs absVarB = b((byte) 86);
        try {
            absVarB.c().writeShort(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void c(int i) throws IOException {
        abs absVarB = b((byte) 85);
        try {
            absVarB.c().writeByte(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void b() {
        try {
            this.a.a(b((byte) 82));
        } catch (Exception unused) {
        }
    }

    public final void a(byte b2, int i) throws IOException {
        abs absVarB = b((byte) 79);
        try {
            absVarB.c().writeByte(b2);
            absVarB.c().writeShort(i);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void a(short s) throws IOException {
        abs absVarB = b((byte) 75);
        try {
            absVarB.c().writeShort(s);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v8, types: [aco] */
    public final void a(short s, byte b2) throws IOException {
        Object B = b((byte) 76);
        try {
            B.c().writeShort(s);
            B.c().writeByte(b2);
            B = this.a;
            B.a(B);
        } catch (Exception e) {
            B.printStackTrace();
        }
    }

    public final void d(int i) throws IOException {
        abs absVarB = b((byte) 72);
        try {
            absVarB.c().writeByte(i);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void e(int i) throws IOException {
        abs absVarB = b((byte) 71);
        try {
            absVarB.c().writeByte(0);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void f(int i) throws IOException {
        abs absVarB = b((byte) 77);
        try {
            absVarB.c().writeByte(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void a(String str, String str2, String str3) throws IOException {
        abs absVarB = b((byte) 1);
        try {
            absVarB.c().writeUTF(str);
            absVarB.c().writeUTF(str2);
            absVarB.c().writeUTF(str3);
            absVarB.c().writeUTF(System.getProperty("microedition.platform"));
            GameMidlet.c.trim();
            absVarB.c().writeUTF(GameMidlet.c);
            absVarB.c().writeUTF(GameMidlet.d);
            absVarB.c().writeUTF(GameMidlet.e);
            absVarB.c().writeByte(0);
            absVarB.c().writeShort(acv.m);
            absVarB.c().writeByte(acv.b ? -1 : 0);
            DataOutputStream dataOutputStreamC = absVarB.c();
            int i = yv.a;
            dataOutputStreamC.writeByte(i > yv.e.length - 1 ? (byte) 0 : yv.e[i]);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void c() throws IOException {
        abs absVarB = b((byte) 67);
        try {
            absVarB.c().writeByte(1);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void g(int i) throws IOException {
        abs absVarB = b((byte) 48);
        try {
            absVarB.c().writeInt(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void e(int i, int i2) throws IOException {
        abs absVarB = b((byte) 49);
        try {
            absVarB.c().writeByte(i2);
            absVarB.c().writeShort(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void h(int i) throws IOException {
        abs absVarB = b((byte) 66);
        try {
            absVarB.c().writeByte(0);
            absVarB.c().writeShort(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void f(int i, int i2) throws IOException {
        abs absVarB = b((byte) 101);
        try {
            absVarB.c().writeShort(i);
            absVarB.c().writeByte(i2);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void g(int i, int i2) throws IOException {
        abs absVarB = b((byte) 66);
        try {
            absVarB.c().writeByte(i2);
            absVarB.c().writeShort(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void i(int i) throws IOException {
        abs absVarB = b((byte) 66);
        try {
            absVarB.c().writeByte(4);
            absVarB.c().writeShort(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void j(int i) throws IOException {
        abs absVarB = b((byte) 66);
        try {
            absVarB.c().writeByte(3);
            absVarB.c().writeShort(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void a(short s, int i, int i2) throws IOException {
        abs absVarB = b((byte) 66);
        try {
            absVarB.c().writeByte(2);
            absVarB.c().writeByte(i);
            if (i == 0) {
                absVarB.c().writeShort(s);
            } else if (i == 1) {
                absVarB.c().writeByte(s);
                absVarB.c().writeShort(i2);
            } else if (i == 2) {
                absVarB.c().writeByte(s);
            }
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void a(int i, byte b2) throws IOException {
        abs absVarB = b((byte) 50);
        try {
            absVarB.c().writeByte(b2);
            absVarB.c().writeShort(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void h(int i, int i2) throws IOException {
        if (ls.m || ls.a(i, i2, 2) || ((i2 / 16) * ls.a) + (i / 16) >= ls.g.length) {
            return;
        }
        abs absVarB = b((byte) 4);
        try {
            absVarB.c().writeShort(i);
            absVarB.c().writeShort(i2);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
        absVarB.d();
    }

    public final void b(short s) throws IOException {
        abs absVarB = b((byte) 5);
        try {
            absVarB.c().writeShort(s);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
        absVarB.d();
    }

    public final void b(short s, byte b2) throws IOException {
        abs absVarB = b((byte) 9);
        try {
            absVarB.c().writeShort(s);
            absVarB.c().writeByte(b2);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
        absVarB.d();
    }

    public final void a(byte b2, Vector vector) throws IOException {
        abs absVarB = b((byte) 106);
        try {
            absVarB.c().writeByte(b2);
            absVarB.c().writeByte(vector.size());
            for (int i = 0; i < vector.size(); i++) {
                absVarB.c().writeShort(((vh) vector.elementAt(i)).cH);
            }
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
        absVarB.d();
    }

    public final void c(short s, byte b2) throws IOException {
        abs absVarB = b((byte) 6);
        try {
            absVarB.c().writeShort(s);
            absVarB.c().writeByte(b2);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
        absVarB.d();
    }

    public final void a(short s, byte b2, byte b3, short s2) throws IOException {
        abs absVarB = b((byte) 51);
        try {
            absVarB.c().writeByte(1);
            absVarB.c().writeShort(s);
            absVarB.c().writeByte(0);
            absVarB.c().writeByte(b3);
            absVarB.c().writeShort(0);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
        absVarB.d();
    }

    public final void c(short s) throws IOException {
        abs absVarB = b((byte) 7);
        try {
            absVarB.c().writeShort(s);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
        absVarB.d();
    }

    public final void d() {
        b((byte) 11).d();
    }

    public final void i(int i, int i2) throws IOException {
        try {
            abs absVarB = b((byte) 13);
            absVarB.c().writeByte(i2);
            absVarB.c().writeInt(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void a(String str, int i, int i2, int i3, int i4) throws IOException {
        abs absVarB = b((byte) 14);
        try {
            absVarB.c().writeUTF(str);
            absVarB.c().writeByte(i);
            absVarB.c().writeByte(i2);
            absVarB.c().writeByte(i3);
            absVarB.c().writeByte(i4);
            absVarB.c().writeByte(yv.e[yv.a]);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void e() throws IOException {
        abs absVarB = b((byte) -1);
        try {
            absVarB.c().writeByte(2);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
        absVarB.d();
    }

    public final void a(byte b2, short s) throws IOException {
        try {
            if (b2 == 3) {
                abs absVarB = b((byte) 18);
                absVarB.c().writeShort(s);
                this.a.a(absVarB);
                absVarB.d();
                return;
            }
            if (b2 == 4) {
                abs absVarB2 = b((byte) 19);
                absVarB2.c().writeShort(s);
                this.a.a(absVarB2);
                absVarB2.d();
                return;
            }
            if (b2 == 7 || b2 == 6) {
                abs absVarB3 = b((byte) -41);
                absVarB3.c().writeByte(b2);
                absVarB3.c().writeShort(s);
                this.a.a(absVarB3);
                absVarB3.d();
                return;
            }
            if (b2 == 14) {
                abs absVarB4 = b((byte) -65);
                absVarB4.c().writeShort(s);
                this.a.a(absVarB4);
            }
        } catch (IOException unused) {
        }
    }

    public final void f() {
        abs absVarB = b((byte) 88);
        try {
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
        absVarB.d();
    }

    public final void g() {
        abs absVarB = b((byte) 81);
        try {
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void a(short s, short s2) throws IOException {
        abs absVarB = b((byte) 21);
        try {
            absVarB.c().writeShort(s);
            absVarB.c().writeShort(s2);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void k(int i) throws IOException {
        abs absVarB = b((byte) 22);
        try {
            absVarB.c().writeByte(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void b(int i, int i2, int i3) throws IOException {
        gm.e().a(i, i2, i3);
        acv.s.B = null;
        abs absVarB = b((byte) 12);
        try {
            absVarB.c().writeShort(i);
            absVarB.c().writeShort(i2);
            absVarB.c().writeShort(i3);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void c(int i, int i2, int i3) throws IOException {
        abs absVarB = b((byte) 12);
        try {
            absVarB.c().writeShort(-500);
            absVarB.c().writeShort(0);
            absVarB.c().writeShort(0);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void l(int i) throws IOException {
        abs absVarB = b((byte) 23);
        try {
            absVarB.c().writeByte(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void j(int i, int i2) throws IOException {
        abs absVarB = b((byte) 23);
        try {
            absVarB.c().writeByte(i);
            absVarB.c().writeByte(i2);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    public final void a(Vector vector) throws IOException {
        abs absVarB = b((byte) 74);
        int i = 0;
        Object r0 = 0;
        int i2 = 0;
        while (i2 < vector.size()) {
            try {
                int i3 = i + ((xv) vector.elementAt(i2)).n;
                i = i3;
                i2++;
                r0 = i3;
            } catch (Exception e) {
                r0.printStackTrace();
                return;
            }
        }
        absVarB.c().writeShort(i);
        for (int i4 = 0; i4 < vector.size(); i4++) {
            xv xvVar = (xv) vector.elementAt(i4);
            for (int i5 = 0; i5 < xvVar.n; i5++) {
                absVarB.c().writeShort(xvVar.o);
            }
        }
        this.a.a(absVarB);
        r0 = absVarB;
        r0.d();
    }

    public final void b(byte b2, short s) throws IOException {
        abs absVarB = b((byte) -76);
        try {
            absVarB.c().writeShort(s);
            absVarB.c().writeByte(b2);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void h() throws IOException {
        abs absVarB = b((byte) -76);
        try {
            absVarB.c().writeShort(-10000);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void b(Vector vector) throws IOException {
        abs absVarB = b((byte) 24);
        try {
            absVarB.c().writeByte(vector.size());
            for (int i = 0; i < vector.size(); i++) {
                ql qlVar = (ql) vector.elementAt(i);
                yc ycVarB = yi.b((int) qlVar.r);
                absVarB.c().writeByte(qlVar.g);
                absVarB.c().writeShort(ycVarB.m);
                absVarB.c().writeShort(1);
                if (qlVar.g == 3) {
                    if (nu.e().B >= 0) {
                        absVarB.c().writeByte(nu.e().B);
                    } else {
                        absVarB.c().writeByte(ycVarB.l);
                    }
                }
            }
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void c(Vector vector) throws IOException {
        abs absVarB = b((byte) 24);
        try {
            absVarB.c().writeByte(vector.size());
            for (int i = 0; i < vector.size(); i++) {
                ql qlVar = (ql) vector.elementAt(i);
                absVarB.c().writeByte(4);
                absVarB.c().writeShort(qlVar.l);
                absVarB.c().writeShort(qlVar.j);
            }
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void a(String str) throws IOException {
        abs absVarB = b((byte) 27);
        try {
            absVarB.c().writeUTF(str);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void i() {
        abs absVarB = b((byte) 70);
        try {
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void d(short s) throws IOException {
        abs absVarB = b((byte) 68);
        try {
            absVarB.c().writeShort(s);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void e(short s) throws IOException {
        abs absVarB = b((byte) 69);
        try {
            absVarB.c().writeShort(s);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void f(short s) throws IOException {
        abs absVarB = b((byte) 28);
        try {
            absVarB.c().writeShort(s);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void d(short s, byte b2) throws IOException {
        abs absVarB = b((byte) 78);
        try {
            absVarB.c().writeShort(s);
            absVarB.c().writeByte(b2);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void g(short s) throws IOException {
        abs absVarB = b((byte) 29);
        try {
            absVarB.c().writeShort(s);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void h(short s) throws IOException {
        abs absVarB = b((byte) 61);
        try {
            absVarB.c().writeShort(s);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void j() {
        abs absVarB = b((byte) 31);
        this.a.a(absVarB);
        absVarB.d();
    }

    public final void k(int i, int i2) throws IOException {
        abs absVarB = b((byte) 34);
        try {
            absVarB.c().writeByte(i);
            absVarB.c().writeShort(i2);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void m(int i) throws IOException {
        abs absVarB = b((byte) 36);
        try {
            absVarB.c().writeByte(i);
            this.a.a(absVarB);
            absVarB.d();
        } catch (IOException unused) {
        }
    }

    public final void a(String str, String str2) throws IOException {
        abs absVarB = b((byte) 39);
        try {
            absVarB.c().writeUTF(str);
            absVarB.c().writeUTF(str2);
            GameMidlet.c.trim();
            absVarB.c().writeUTF(GameMidlet.c);
            absVarB.c().writeUTF(GameMidlet.d);
            absVarB.c().writeUTF(GameMidlet.e);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
        absVarB.d();
    }

    public final void a(short s, byte b2, boolean z) throws IOException {
        abs absVarB = b((byte) -11);
        try {
            absVarB.c().writeByte(b2);
            absVarB.c().writeShort(s);
            if (b2 == 1) {
                absVarB.c().writeBoolean(z);
            }
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void b(String str, String str2) throws IOException {
        abs absVarB = b((byte) -5);
        try {
            absVarB.c().writeUTF(str);
            absVarB.c().writeUTF(str2);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void b(String str) throws IOException {
        abs absVarB = b((byte) -6);
        try {
            absVarB.c().writeUTF(str);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void b(int i, byte b2) throws IOException {
        abs absVarB = b((byte) -7);
        try {
            absVarB.c().writeByte(b2);
            absVarB.c().writeShort(i);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void b(byte b2, int i) {
        abs absVarB = b((byte) -8);
        try {
            absVarB.c().writeByte(b2);
            absVarB.c().writeByte(i);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void k() {
        this.a.a(b((byte) -9));
    }

    public final void a(short s, String str) throws IOException {
        abs absVarB = b((byte) -10);
        try {
            absVarB.c().writeShort(s);
            absVarB.c().writeUTF(str);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void n(int i) throws IOException {
        acv.h();
        abs absVarB = b((byte) -12);
        try {
            absVarB.c().writeShort(i);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void c(String str) throws IOException {
        abs absVarB = b((byte) -13);
        try {
            absVarB.c().writeUTF(str);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void l() {
        this.a.a(b((byte) -14));
    }

    public final void m() {
        this.a.a(b((byte) -15));
    }

    public final void d(String str) throws IOException {
        abs absVarB = b((byte) -16);
        try {
            absVarB.c().writeUTF(str);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void a(String str, byte b2, int i) throws IOException {
        abs absVarB = b((byte) -17);
        try {
            absVarB.c().writeByte(b2);
            if (b2 == 0) {
                absVarB.c().writeUTF(str);
            } else if (b2 == 2) {
                absVarB.c().writeInt(i);
            }
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void e(String str) throws IOException {
        abs absVarB = b((byte) -18);
        try {
            absVarB.c().writeUTF(str);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void l(int i, int i2) throws IOException {
        acv.h();
        abs absVarB = b((byte) -19);
        try {
            absVarB.c().writeByte(i);
            absVarB.c().writeByte(i2);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void o(int i) throws IOException {
        abs absVarB = b((byte) -20);
        try {
            absVarB.c().writeInt(i);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void p(int i) throws IOException {
        abs absVarB = b((byte) -21);
        try {
            absVarB.c().writeShort(i);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void e(short s, byte b2) throws IOException {
        abs absVarB = b((byte) -22);
        try {
            absVarB.c().writeShort(s);
            absVarB.c().writeByte(b2);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void a(short s, int i, byte b2) throws IOException {
        abs absVarB = b((byte) -23);
        try {
            absVarB.c().writeByte(i);
            absVarB.c().writeShort(s);
            if (i == 0) {
                absVarB.c().writeByte(b2);
            }
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void q(int i) throws IOException {
        abs absVarB = b((byte) -24);
        try {
            absVarB.c().writeByte(0);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
    }

    public final void a(int i, int i2, int i3, byte b2) throws IOException {
        abs absVarB = b((byte) -27);
        try {
            absVarB.c().writeByte(i);
            absVarB.c().writeByte(i2);
            absVarB.c().writeByte(i3);
            absVarB.c().writeByte(b2);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.DataOutputStream] */
    public final void f(String str) throws IOException {
        Object B = b((byte) -28);
        try {
            B = B.c();
            B.writeUTF(str);
        } catch (IOException e) {
            B.printStackTrace();
        }
        this.a.a(B);
    }

    public final void a(int i, byte b2, int i2) throws IOException {
        abs absVarB = b((byte) -30);
        try {
            absVarB.c().writeShort(i);
            absVarB.c().writeByte(b2);
            absVarB.c().writeByte(i2);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void a(int i, byte b2, String str) throws IOException {
        abs absVarB = b((byte) -31);
        try {
            absVarB.c().writeShort(i);
            absVarB.c().writeByte(b2);
            absVarB.c().writeUTF(str);
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void a(int i, byte b2, String str, int i2) throws IOException {
        abs absVarB = b((byte) -32);
        try {
            absVarB.c().writeShort(i);
            absVarB.c().writeByte(b2);
            absVarB.c().writeUTF(str);
            absVarB.c().writeByte(i2);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
    }

    public final void a(int i, int i2, short s) throws IOException {
        abs absVarB = b((byte) -33);
        try {
            absVarB.c().writeByte(i / 16);
            absVarB.c().writeByte(i2 / 16);
            absVarB.c().writeShort(s);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
    }

    public final void r(int i) throws IOException {
        abs absVarB = b((byte) -34);
        try {
            absVarB.c().writeByte(0);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
    }

    public final void s(int i) throws IOException {
        abs absVarB = b((byte) -35);
        try {
            absVarB.c().writeByte(i);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
    }

    public final void a(int i, Vector vector) throws IOException {
        abs absVarB = b((byte) -36);
        try {
            absVarB.c().writeByte(i);
            if (i == 1) {
                absVarB.c().writeByte(vector.size());
                for (int i2 = 0; i2 < vector.size(); i2++) {
                    absVarB.c().writeShort(((dq) vector.elementAt(i2)).a);
                }
            }
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void a(Vector vector, byte[] bArr) throws IOException {
        abs absVarB = b((byte) -61);
        try {
            absVarB.c().writeByte(vector.size());
            for (int i = 0; i < vector.size(); i++) {
                absVarB.c().writeShort(((ql) vector.elementAt(i)).i);
            }
            for (byte b2 : bArr) {
                absVarB.c().writeByte(b2);
            }
        } catch (IOException unused) {
        }
        this.a.a(absVarB);
    }

    public final void t(int i) throws IOException {
        abs absVarB = b((byte) -37);
        try {
            absVarB.c().writeByte(i);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
    }

    public final void f(short s, byte b2) throws IOException {
        abs absVarB = b((byte) -45);
        try {
            absVarB.c().writeByte(b2);
            absVarB.c().writeShort(s);
        } catch (Exception unused) {
        }
        this.a.a(absVarB);
    }

    public final void d(int i, int i2, int i3) throws IOException {
        abs absVar = new abs((byte) -48);
        try {
            if (i == -1) {
                absVar.c().writeByte(i);
                absVar.c().writeByte(i2);
                absVar.c().writeByte(i3);
            } else {
                absVar.c().writeByte(i);
            }
        } catch (Exception unused) {
        }
        this.a.a(absVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.DataOutputStream] */
    public final void i(short s) throws IOException {
        Object absVar = new abs((byte) -49);
        try {
            absVar = absVar.c();
            absVar.writeByte(s);
        } catch (Exception e) {
            absVar.printStackTrace();
        }
        this.a.a(absVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [aco] */
    /* JADX WARN: Type inference failed for: r6v4, types: [int] */
    public final void a(short s, short s2, byte[][] bArr) throws IOException {
        Object absVar = new abs((byte) -52);
        try {
            absVar.c().writeByte(nu.ad);
            absVar.c().writeShort(s2);
            for (short s3 = 0; s3 < s; s3++) {
                int i = 0;
                while (true) {
                    absVar = i;
                    if (absVar >= bArr[s3].length) {
                        break;
                    }
                    absVar.c().writeByte(bArr[s3][i]);
                    i++;
                }
            }
        } catch (Exception e) {
            absVar.printStackTrace();
        }
        this.a.a(absVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.DataOutputStream] */
    /* JADX WARN: Type inference failed for: r0v3, types: [aco] */
    public final void a(short s, int i, int i2, int i3) throws IOException {
        Object absVar = new abs((byte) -68);
        try {
            absVar.c().writeByte(i);
            absVar.c().writeShort(s);
            absVar.c().writeShort(i2);
            absVar = absVar.c();
            absVar.writeByte(i3);
        } catch (Exception e) {
            absVar.printStackTrace();
        }
        this.a.a(absVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.DataOutputStream] */
    public final void a(int i, short s) throws IOException {
        Object absVar = new abs((byte) -52);
        try {
            absVar.c().writeByte(i);
            absVar = absVar.c();
            absVar.writeShort(s);
        } catch (Exception e) {
            absVar.printStackTrace();
        }
        this.a.a(absVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.DataOutputStream] */
    public final void j(short s) {
        Object absVar = new abs((byte) -51);
        try {
            absVar = absVar.c();
            absVar.writeShort(s);
        } catch (Exception e) {
            absVar.printStackTrace();
        }
        this.a.a(absVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.DataOutputStream] */
    public final void m(int i, int i2) throws IOException {
        Object absVar = new abs((byte) -57);
        try {
            absVar.c().writeByte(i);
            absVar = absVar.c();
            absVar.writeShort(i2);
        } catch (Exception e) {
            absVar.printStackTrace();
        }
        this.a.a(absVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.DataOutputStream] */
    public final void u(int i) throws IOException {
        Object absVar = new abs((byte) -57);
        try {
            absVar.c().writeByte(-1);
            absVar = absVar.c();
            absVar.writeShort(i);
        } catch (Exception e) {
            absVar.printStackTrace();
        }
        this.a.a(absVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.DataOutputStream] */
    public final void b(byte b2, byte b3) throws IOException {
        Object absVar = new abs((byte) -59);
        try {
            absVar.c().writeByte(b2);
            absVar = absVar.c();
            absVar.writeByte(b3);
        } catch (Exception e) {
            absVar.printStackTrace();
        }
        this.a.a(absVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.DataOutputStream] */
    public final void v(int i) throws IOException {
        Object absVar = new abs((byte) 87);
        try {
            absVar = absVar.c();
            absVar.writeByte(i);
        } catch (Exception e) {
            absVar.printStackTrace();
        }
        this.a.a(absVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [abs] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [aco] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.DataOutputStream] */
    public final void e(int i, int i2, int i3) throws IOException {
        Object absVar = new abs((byte) -64);
        try {
            absVar.c().writeByte(i);
            absVar.c().writeShort(i2);
            absVar = absVar.c();
            absVar.writeByte(i3);
        } catch (Exception e) {
            absVar.printStackTrace();
        }
        this.a.a(absVar);
    }

    public final void n() throws IOException {
        abs absVarB = b((byte) 66);
        try {
            absVarB.c().writeByte(5);
            this.a.a(absVarB);
            absVarB.d();
        } catch (Exception unused) {
        }
    }

    public final void n(int i, int i2) throws IOException {
        abs absVarB = b((byte) -66);
        try {
            absVarB.c().writeByte(i2);
            absVarB.c().writeByte(i);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void c(int i, byte b2) throws IOException {
        abs absVarB = b((byte) -67);
        try {
            absVarB.c().writeShort(i);
            absVarB.c().writeByte(b2);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void a(int i, Vector vector, int i2, Vector vector2, int i3) throws IOException, NumberFormatException {
        abs absVarB = b((byte) -69);
        try {
            absVarB.c().writeShort(i);
            absVarB.c().writeByte(i2);
            absVarB.c().writeByte(vector.size());
            for (int i4 = 0; i4 < vector.size(); i4++) {
                absVarB.c().writeShort(Short.parseShort((String) vector.elementAt(i4)));
                absVarB.c().writeByte(Byte.parseByte((String) vector2.elementAt(i4)));
            }
            absVarB.c().writeByte(-1);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void a(int i, int i2, int i3, int i4) throws IOException {
        abs absVarB = b((byte) 62);
        try {
            absVarB.c().writeByte(0);
            absVarB.c().writeShort(i2);
            absVarB.c().writeInt(i3);
            absVarB.c().writeInt(i4);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void o(int i, int i2) throws IOException {
        abs absVarB = b((byte) 62);
        try {
            absVarB.c().writeByte(3);
            absVarB.c().writeByte(i2);
            absVarB.c().writeShort(i);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void f(int i, int i2, int i3) throws IOException {
        abs absVarB = b((byte) 62);
        try {
            absVarB.c().writeByte(6);
            absVarB.c().writeByte(i2);
            absVarB.c().writeShort(i);
            absVarB.c().writeInt(i3);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void w(int i) throws IOException {
        abs absVarB = b((byte) 62);
        try {
            absVarB.c().writeByte(4);
            absVarB.c().writeByte(i);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void o() throws IOException {
        abs absVarB = b((byte) 62);
        try {
            absVarB.c().writeByte(5);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void b(int i, int i2, int i3, int i4, int i5) throws IOException {
        abs absVarB = b((byte) 62);
        try {
            absVarB.c().writeByte(2);
            absVarB.c().writeByte(i);
            absVarB.c().writeByte(i2);
            absVarB.c().writeByte(i3);
            absVarB.c().writeByte(i4);
            absVarB.c().writeByte(i5);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }

    public final void g(String str) throws IOException {
        abs absVarB = b((byte) 62);
        try {
            absVarB.c().writeByte(7);
            absVarB.c().writeUTF(str);
            this.a.a(absVarB);
        } catch (Exception unused) {
        }
    }
}
