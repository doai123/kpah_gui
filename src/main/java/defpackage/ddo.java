package defpackage;

import java.io.IOException;
import java.util.Vector;

/* loaded from: KPAH_225.jar:ddo.class */
public final class ddo {
    public short b;
    public short[] j;
    public short[] k;
    public short[] l;
    public byte m;
    public short[] n;
    public short[] o;
    public short[] p;
    byte t;
    public byte a = 0;
    public short c = 32000;
    public short d = 32000;
    public byte e = 0;
    public Vector f = new Vector();
    public Vector g = new Vector();
    public String h = "";
    public String i = "";
    public String q = "";
    public boolean r = false;
    public short s = 0;

    public ddo(int i) {
        this.m = (byte) 0;
        this.t = (byte) 0;
        this.t = (byte) 0;
        this.m = (byte) -1;
        this.b = (short) i;
    }

    public final void a(vh vhVar, vh vhVar2) {
        if (acv.c[5]) {
            acv.c[5] = false;
            if (vhVar2 != null && ((vhVar2.g() != this.c && this.m == 0) || (vhVar2.g() != this.d && this.m == 1))) {
                this.r = false;
                this.t = (byte) 0;
                return;
            }
            this.t = (byte) (this.t + 1);
            if (this.m == 0) {
                if (this.t >= this.f.size() - 1) {
                    if (this.a == 3) {
                        abj.a(vhVar2, (String) this.f.elementAt(this.t), 100);
                        this.m = (byte) 3;
                        go.a().e(1, this.b, this.e);
                        this.r = false;
                        this.t = (byte) 0;
                        return;
                    }
                    return;
                }
                String str = (String) this.f.elementAt(this.t);
                if (str.startsWith("1")) {
                    abj.a(vhVar2, str.substring(1), 100);
                } else {
                    abj.a(vhVar, str.substring(1), 100);
                }
                if (this.a == 3 || this.t < this.f.size() - 2) {
                    return;
                }
                this.t = (byte) (this.t + 1);
                acv.a((String) this.f.elementAt(this.t), new cn(this), new co(this));
                return;
            }
            if (this.m != 1) {
                if (this.m == 2) {
                    abj.a(vhVar2, this.h, 100);
                    this.r = false;
                    this.t = (byte) 0;
                    return;
                }
                return;
            }
            if (this.t >= this.g.size() - 1) {
                go.a().e(1, this.b, this.e);
                this.r = false;
                this.m = (byte) 3;
                acv.g();
                return;
            }
            String str2 = (String) this.g.elementAt(this.t);
            if (str2.startsWith("1")) {
                abj.a(vhVar2, str2.substring(1), 100);
            } else {
                abj.a(vhVar, str2.substring(1), 100);
            }
            if (this.t >= this.g.size() - 2) {
                this.t = (byte) (this.t + 1);
                go.a().e(1, this.b, this.e);
                this.r = false;
                this.m = (byte) 3;
                acv.g();
            }
        }
    }

    public final void a(vh vhVar, vh vhVar2, int i) throws IOException {
        this.t = (byte) 0;
        String str = "";
        if (i == 0) {
            str = (String) this.f.elementAt(this.t);
        } else if (i == 2) {
            abj.a(vhVar2, this.h, 100);
            return;
        } else if (i == 1) {
            str = (String) this.g.elementAt(this.t);
        }
        if (str.startsWith("1")) {
            abj.a(vhVar2, str.substring(1), 100);
        } else {
            abj.a(vhVar, str.substring(1), 100);
        }
        this.r = true;
        if (this.m == 0 && this.a != 3 && this.f.size() <= 2) {
            this.t = (byte) (this.t + 1);
            acv.a((String) this.f.elementAt(this.t), new cl(this), new cm(this));
        } else {
            if (this.m != 1 || this.a == 3 || this.g.size() > 2) {
                return;
            }
            this.t = (byte) (this.t + 1);
            go.a().e(1, this.b, this.e);
            this.r = false;
            this.m = (byte) 3;
            acv.g();
        }
    }

    public final String a(int i) {
        if (this.a != 2) {
            return "";
        }
        for (int i2 = 0; i2 < this.n.length; i2++) {
            if (this.n[i2] == i && this.o[i2] < this.p[i2]) {
                short[] sArr = this.o;
                int i3 = i2;
                sArr[i3] = (short) (sArr[i3] + 1);
                return this.o[i2] < this.p[i2] ? new StringBuffer("Nhặt được ").append((int) this.o[i2]).append("/").append((int) this.p[i2]).append(" ").append(aq.a[i]).toString() : new StringBuffer("Nhiệm vụ ").append(this.i).append(" đã hoàn thành").toString();
            }
        }
        return "";
    }

    public final String a(int i, String str) {
        if (this.a != 0) {
            return "";
        }
        for (int i2 = 0; i2 < this.j.length; i2++) {
            if (this.j[i2] == i && this.k[i2] < this.l[i2]) {
                short[] sArr = this.k;
                int i3 = i2;
                sArr[i3] = (short) (sArr[i3] + 1);
                return this.k[i2] < this.l[i2] ? new StringBuffer("Giết được ").append((int) this.k[i2]).append("/").append((int) this.l[i2]).append(" ").append(str).toString() : new StringBuffer("Nhiệm vụ ").append(this.i).append(" đã hoàn thành").toString();
            }
        }
        return "";
    }

    public final String b(int i) {
        if (this.a != 4 || i > this.s) {
            return "";
        }
        for (int i2 = 0; i2 < this.k.length; i2++) {
            if (this.k[i2] < this.l[i2]) {
                short[] sArr = this.k;
                int i3 = i2;
                sArr[i3] = (short) (sArr[i3] + 1);
                return this.k[i2] < this.l[i2] ? new StringBuffer("Giết được ").append((int) this.k[i2]).append("/").append((int) this.l[i2]).append(" ").toString() : new StringBuffer("Nhiệm vụ ").append(this.i).append(" đã hoàn thành").toString();
            }
        }
        return "";
    }

    public final String a() {
        String string = "";
        if (this.m == 1) {
            string = new StringBuffer(String.valueOf(this.h)).append("|").append(this.q).toString();
        } else if (this.m == 2) {
            switch (this.a) {
                case 0:
                    String string2 = new StringBuffer(String.valueOf(yi.T[this.j[0]].l)).append(": ").append((int) this.k[0]).append("/").append((int) this.l[0]).toString();
                    for (int i = 1; i < this.j.length; i++) {
                        string2 = new StringBuffer(String.valueOf(string2)).append("|").append(yi.T[this.j[i]]).append(": ").append((int) this.k[i]).append("/").append((int) this.l[i]).toString();
                    }
                    string = new StringBuffer(String.valueOf(string2)).append("|").append(this.q).toString();
                    break;
                case 2:
                    String string3 = new StringBuffer(String.valueOf(aq.a[this.n[0]])).append(": ").append((int) this.o[0]).append("/").append((int) this.p[0]).toString();
                    for (int i2 = 1; i2 < this.n.length; i2++) {
                        string3 = new StringBuffer(String.valueOf(string3)).append("|").append(aq.a[this.n[i2]]).append(": ").append((int) this.o[i2]).append("/").append((int) this.p[i2]).toString();
                    }
                    string = new StringBuffer(String.valueOf(string3)).append("|").append(this.q).toString();
                    break;
                case 4:
                    string = new StringBuffer(String.valueOf(new StringBuffer("Giết: ").append((int) this.k[0]).append("/").append((int) this.l[0]).toString())).append("|").append(this.q).toString();
                    break;
            }
        }
        return string;
    }

    public final boolean b() {
        return this.a == 0;
    }

    public final boolean c() {
        return this.a == 4;
    }

    public final boolean d() {
        return this.m == 2;
    }
}
