package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:bg.class */
public abstract class bg {
    public s j;
    public s k;
    public s l;
    public static Image m;
    boolean n = false;

    public void a(Graphics graphics) {
        acv.a(graphics);
        if (this.j != null) {
            d.b.a(graphics, this.j.a, 5, acv.n - aae.an, 0);
        }
        if (this.k != null) {
            d.b.a(graphics, this.k.a, acv.o, acv.n - aae.an, 2);
        }
        if (this.l != null) {
            d.b.a(graphics, this.l.a, acv.m - 5, acv.n - aae.an, 1);
        }
        if (act.b > 0) {
            graphics.drawImage(yi.G, acv.m - 7, 7, 3);
        }
        if (abj.aq.size() > 0 || m == null) {
            return;
        }
        graphics.drawImage(m, acv.o, 0, 17);
    }

    public void c() {
        if (acv.g) {
            if (m != null && acv.a(acv.o - 40, 0, 80, 20)) {
                if (acv.q != acv.s) {
                    if (acv.G) {
                        if (this.n) {
                            bz.b = true;
                        }
                    } else if (bz.b) {
                        this.n = true;
                        bz.b = false;
                    }
                    acv.G = !acv.G;
                    acv.a.sizeChanged(0, 0);
                    acv.g = false;
                } else if (acv.G) {
                    if (this.n) {
                        bz.b = true;
                    }
                    acv.G = !acv.G;
                    acv.a.sizeChanged(0, 0);
                    acv.g = false;
                } else {
                    Vector vector = new Vector();
                    vector.addElement(new s("Bàn phím", new cr(this)));
                    vector.addElement(new s("Thay đồ", new cp(this)));
                    vector.addElement(new s("Tìm bạn", new cq(this)));
                    acv.u.a(vector, 3);
                }
            }
            if (Math.abs(acv.D - acv.k) <= 10 && Math.abs(acv.E - acv.j) <= 10) {
                switch (acv.i()) {
                    case 0:
                        if (this.j != null && this.j.b != null) {
                            this.j.b.a();
                            acv.g = false;
                            break;
                        }
                        break;
                    case 1:
                        if (this.k != null && this.k.b != null) {
                            acv.g();
                            this.k.b.a();
                            acv.g = false;
                            break;
                        }
                        break;
                    case 2:
                        if (this.l != null && this.l.b != null) {
                            this.l.b.a();
                            acv.g = false;
                            break;
                        }
                        break;
                }
            }
        }
        if (acv.c[5]) {
            if (this.k == null || this.k.b == null) {
                return;
            }
            this.k.b.a();
            acv.c[5] = false;
            return;
        }
        if (acv.c[12]) {
            if (this.j == null || this.j.b == null) {
                return;
            }
            this.j.b.a();
            acv.c[12] = false;
            return;
        }
        if (acv.A) {
            if (!acv.d[13] || this.l == null || this.l.b == null) {
                return;
            }
            this.l.b.a();
            acv.d[13] = false;
            return;
        }
        if (!acv.c[13] || this.l == null || this.l.b == null) {
            return;
        }
        this.l.b.a();
        acv.c[13] = false;
    }
}
