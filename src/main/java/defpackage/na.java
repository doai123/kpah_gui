package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:na.class */
public final class na extends aae {
    public static na a;
    public Vector b;
    public Vector c;
    private int g;
    private int h;
    private int i;
    private int o;
    private static int p;
    private static int q;
    private static int r;
    private static int s;
    public static int d;
    public static int e = 0;
    private String t;
    private aae u;
    private String[] E;
    public byte f = 0;
    private int v = 0;
    private boolean w = false;
    private int x = 0;
    private int y = 1;
    private int z = 25;
    private int A = 0;
    private int B = 1;
    private int C = 0;
    private int D = 1;

    public static na e() {
        if (a != null) {
            return a;
        }
        na naVar = new na();
        a = naVar;
        return naVar;
    }

    @Override // defpackage.aae
    public final void a() {
        if (acv.q == this) {
            return;
        }
        e = 0;
        this.f = (byte) 0;
        p = 0;
        q = 0;
        if (this.u == null) {
            this.u = acv.s;
        }
        super.a();
        b();
    }

    @Override // defpackage.aae
    public final void b() {
        this.g = acv.m - 41;
        this.h = acv.n - 56;
        int size = (this.c.size() * this.i) - (this.h - 32);
        d = size;
        if (size < 0) {
            d = 0;
        }
    }

    public na() {
        this.l = new s("Đóng", new mr(this));
        this.k = new s("Chọn", new ms(this));
        this.j = new s("Menu", new mx(this));
    }

    protected final void f() {
        Vector vector = new Vector();
        if (this.o == 4 || this.o == 3 || this.o == 5 || this.o == 1) {
            if (this.o == 5) {
                vector.addElement(new s("Danh sách quản lý bang.", new my(this)));
            }
            vector.addElement(new s("Xem thêm", new mv(this)));
        }
        if (this.o == 0) {
            vector.addElement(new s("Xóa bạn", new mw(this)));
        }
        if (this.o == 1) {
            if (((hw) this.c.elementAt(0)).cI == acv.s.t.cI) {
                vector.addElement(new s("Nhắn tin toàn bang", new lq(this)));
            }
            if (((hw) this.c.elementAt(e)).cI == acv.s.t.cI && ((acv.s.t.af == 0 || acv.s.t.af == 1) && !((hw) this.c.elementAt(e)).an.equals(acv.s.t.an))) {
                vector.addElement(new s("Mời khỏi bang", new hd(this)));
            }
        } else if (this.o == 2 && acv.s.t.af == 0) {
            vector.addElement(new s("Xóa tin nhắn", new hq(this)));
        }
        if (vector.size() > 0) {
            acv.u.a(vector, 0);
        }
    }

    public final void a(Object obj) throws IOException {
        if (this.o == 2) {
            jt.a().a(((kk) obj).c, "TIN NHẮN");
        } else if (this.o == 5) {
            go.a().n(((zy) obj).a);
        } else {
            acv.y.a("Nội dung tin nhắn", new hp(this, obj), 0, 100, false);
            acv.w = acv.y;
        }
    }

    public final void a(Vector vector, int i, String str) {
        e = 0;
        if (vector.size() == 0) {
            this.f = (byte) -1;
        } else {
            this.c = vector;
        }
        this.o = i;
        if (i == 2) {
            this.i = 30;
        } else {
            this.i = 40;
        }
        this.t = str;
        g();
        if (this.c != null) {
            d = (this.c.size() * this.i) - (this.h - 32);
        }
        if (d < 0) {
            d = 0;
        }
        if (i == 6 && this.E == null) {
            this.E = new String[]{"Bang chủ", "Phó bang", "Trưởng lão"};
        }
    }

    private void g() {
        if (this.o == 2 || this.o == 5) {
            return;
        }
        for (int i = 0; i < this.c.size(); i++) {
            hw hwVar = (hw) this.c.elementAt(i);
            hwVar.cL = (short) 25;
            hwVar.cM = (short) ((((i * this.i) + (this.i / 2)) + (hwVar.cN / 2)) - 5);
        }
    }

    @Override // defpackage.aae
    public final void d() {
        if (Math.abs(p - q) < 15 && q < 0) {
            p = 0;
        }
        if (Math.abs(p - q) >= 10 || q <= d) {
            return;
        }
        p = d;
    }

    @Override // defpackage.aae, defpackage.bg
    public final void c() {
        boolean z = false;
        if (acv.a(20, 46, this.g, this.h - 24)) {
            if (acv.f) {
                if (!this.w) {
                    this.v = q;
                    this.w = true;
                }
                int i = this.v + (acv.D - acv.k);
                p = i;
                if (i < -30) {
                    p = -30;
                }
                if (p > d + 30) {
                    p = d + 30;
                }
            }
            if (acv.g) {
                acv.g = false;
                this.w = false;
                if (Math.abs(acv.D - acv.k) < 10) {
                    int i2 = ((p + acv.k) - 46) / this.i;
                    if (i2 == e) {
                        if (this.k != null) {
                            this.k.b.a();
                        } else if (this.j != null) {
                            this.j.b.a();
                        }
                    }
                    e = i2;
                    if (i2 < 0) {
                        e = 0;
                    }
                    if (e >= this.c.size()) {
                        e = this.c.size() - 1;
                    }
                    this.x = 0;
                    z = true;
                }
            }
        }
        if (acv.b(2)) {
            int i3 = e - 1;
            e = i3;
            if (i3 < 0) {
                e = this.c.size() - 1;
            }
            this.x = 0;
            z = true;
        } else if (acv.b(8)) {
            int i4 = e + 1;
            e = i4;
            if (i4 >= this.c.size()) {
                e = 0;
            }
            z = true;
            this.x = 0;
        }
        if (z) {
            int i5 = (e * this.i) - ((this.h - 31) / 2);
            p = i5;
            if (i5 < 0) {
                p = 0;
            }
            if (p > d) {
                p = d;
            }
        }
        if (q != p) {
            s = (p - q) << 2;
            r += s;
            q += r >> 4;
            r &= 15;
        }
        super.c();
        if (this.u != null) {
            this.u.d();
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) throws IOException {
        int iA;
        if (this.u != null) {
            this.u.a(graphics);
        }
        acv.a(graphics);
        yi.d(graphics, 20, 20, this.g, this.h);
        graphics.setClip(25, 20, this.g - 10, 20);
        int iA2 = d.h.a(this.t);
        if (iA2 > this.g - 25) {
            if (this.y == 1) {
                this.z--;
                if (this.z < (this.g - 35) - iA2) {
                    this.y = -1;
                }
            } else {
                this.z++;
                if (this.z > 25) {
                    this.y = 1;
                }
            }
        }
        d.c.a(graphics, this.t, this.z, 24, 0);
        acv.a(graphics);
        graphics.translate(20, 47);
        graphics.setClip(4, 0, this.g - 8, this.h - 31);
        graphics.translate(0, -q);
        yi.b(graphics, 4, e * this.i, this.g - 9, this.i);
        if (this.o == 5) {
            int i = q / this.i;
            int i2 = i + (this.h / this.i) + 1;
            int size = i2;
            if (i2 >= this.c.size()) {
                size = this.c.size();
            }
            int i3 = i;
            while (i3 < size) {
                zy zyVar = (zy) this.c.elementAt(i3);
                int i4 = 0;
                if (zyVar.a != -1 && ko.a(zyVar.a) != null) {
                    i4 = 12;
                    ko.a(graphics, (short) (zyVar.a + 1000), 16, (i3 * this.i) + 12);
                }
                String string = new StringBuffer(String.valueOf(zyVar.b)).append(" - Cấp độ: ").append(zyVar.g > -1 ? new StringBuffer(String.valueOf((int) zyVar.g)).toString() : "?").toString();
                d.j[0].a(graphics, string, i4 + 11, (i3 * this.i) + 4, 0);
                int iA3 = d.j[0].a(string);
                if (zyVar.m > -1) {
                    graphics.drawRegion(yi.O, 0, zyVar.m * 11, 11, 11, 0, i4 + 11 + 17 + iA3, (i3 * this.i) + 4, 0);
                }
                String string2 = new StringBuffer("Bang chủ: ").append(zyVar.c).append(" - Tiền: ").append(zyVar.i).append("xu - Thành viên: ").append((int) zyVar.h).toString();
                if (i3 == e && (iA = d.h.a(string2)) > this.g - 10 && e == i3) {
                    if (this.B == 1) {
                        this.A--;
                        if (this.A < (this.g - 20) - iA) {
                            this.B = -1;
                        }
                    } else {
                        this.A++;
                        if (this.A > 5) {
                            this.B = 1;
                        }
                    }
                }
                d.h.a(graphics, string2, 11 + (i3 == e ? this.A : 0), (i3 * this.i) + 20, 0);
                i3++;
            }
        } else if (this.o == 2) {
            b(graphics);
        } else {
            c(graphics);
        }
        super.a(graphics);
    }

    private void b(Graphics graphics) {
        int i = q / this.i;
        int i2 = i + (this.h / this.i) + 1;
        int size = i2;
        if (i2 >= this.c.size()) {
            size = this.c.size();
        }
        for (int i3 = size - 1; i3 >= i; i3--) {
            kk kkVar = (kk) this.c.elementAt(i3);
            d.b.a(graphics, kkVar.a, 7, i3 * this.i, 0);
            d.h.a(graphics, d.h.a(kkVar.c) > this.g - 10 ? new StringBuffer(String.valueOf(d.e.a(kkVar.c, this.g - 10)[0])).append("...").toString() : kkVar.c, 7, (i3 * this.i) + 15, 0);
        }
    }

    private void c(Graphics graphics) throws IOException {
        int i = q / this.i;
        int i2 = i + (this.h / this.i) + 1;
        int size = i2;
        if (i2 >= this.c.size()) {
            size = this.c.size();
        }
        int i3 = i;
        while (i3 < size) {
            hw hwVar = (hw) this.c.elementAt(i3);
            hwVar.c(graphics);
            String string = new StringBuffer("Cấp độ: ").append(hwVar.N > -1 ? new StringBuffer(String.valueOf((int) hwVar.N)).toString() : "?").toString();
            for (int i4 = 0; i4 < hwVar.aU.size(); i4++) {
                ql qlVar = (ql) hwVar.aU.elementAt(i4);
                string = new StringBuffer(String.valueOf(string)).append(" - ").append(yc.b[yi.b((int) qlVar.r).c]).append(": ").append((int) qlVar.y).toString();
                if (qlVar.s > 0) {
                    string = new StringBuffer(String.valueOf(string)).append("+").append((int) qlVar.s).toString();
                }
            }
            int i5 = 0;
            if (hwVar.cI != -1 && ko.a(hwVar.cI) != null) {
                i5 = 8;
                ko.a(graphics, (short) (hwVar.cI + 1000), 45, (i3 * this.i) + 12);
            }
            String strA = acv.a(hwVar.bs, hwVar.aW);
            int iA = d.j[0].a(new StringBuffer(String.valueOf(hwVar.an)).append(strA).append((this.o != 6 || hwVar.af >= 3) ? "" : new StringBuffer(" - ").append(this.E[hwVar.af]).toString()).append(this.o == 7 ? new StringBuffer(" - CT: ").append(hwVar.bZ).append(" - LT: ").append(hwVar.ca).toString() : "").toString()) + 30;
            if (iA > this.g - 55 && e == i3) {
                if (this.D == 1) {
                    this.C--;
                    if (this.C < (this.g - 65) - iA) {
                        this.D = -1;
                    }
                } else {
                    this.C++;
                    if (this.C > 5) {
                        this.D = 1;
                    }
                }
            }
            graphics.setClip(45, q, this.g - 49, this.h - 31);
            d.j[0].a(graphics, new StringBuffer(String.valueOf(hwVar.an)).append(" - ").append(strA).append((this.o != 6 || hwVar.af >= 3) ? "" : new StringBuffer(" - ").append(this.E[hwVar.af]).toString()).append(this.o == 7 ? new StringBuffer(" - CT: ").append(hwVar.bZ).append(" - LT: ").append(hwVar.ca).toString() : "").toString(), i5 + 45 + (i3 == e ? this.C : 0), (i3 * this.i) + 5, 0);
            int iA2 = d.j[0].a(new StringBuffer(String.valueOf(hwVar.an)).append(" - ").append(strA).append((this.o != 6 || hwVar.af >= 3) ? "" : new StringBuffer(" - ").append(this.E[hwVar.af]).toString()).append(this.o == 7 ? new StringBuffer(" - CT: ").append(hwVar.bZ).append(" - LT: ").append(hwVar.ca).toString() : "").toString());
            if (hwVar.cT > -1) {
                graphics.drawRegion(yi.O, 0, hwVar.cT * 11, 11, 11, 0, i5 + 45 + (i3 == e ? this.C : 0) + iA2 + 5, (i3 * this.i) + 5, 0);
            }
            int iA3 = d.h.a(string);
            if (iA3 > this.g - 45 && e == i3) {
                if (this.y == 1) {
                    this.x--;
                    if (this.x < (this.g - 55) - iA3) {
                        this.y = -1;
                    }
                } else {
                    this.x++;
                    if (this.x > 5) {
                        this.y = 1;
                    }
                }
            }
            d.h.a(graphics, string, 45 + (i3 == e ? this.x : 0), (i3 * this.i) + 20, 0);
            graphics.setClip(0, q, this.g - 4, this.h - 31);
            i3++;
        }
    }

    static aae a(na naVar) {
        return naVar.u;
    }

    static void a(na naVar, aae aaeVar) {
        naVar.u = null;
    }

    static int b(na naVar) {
        return naVar.o;
    }

    static void c(na naVar) {
        naVar.g();
    }

    static int d(na naVar) {
        return naVar.i;
    }

    static int e(na naVar) {
        return naVar.h;
    }
}
