package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:dl.class */
public final class dl extends di {
    private gx p;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;
    private int A;
    private int B;
    public String[] n;
    private ap D;
    boolean o;
    private int q = 7;
    private int r = -1;
    private Vector C = new Vector();

    public dl(int i, int i2, ap apVar, ap apVar2, byte b) {
        this.g = b;
        this.D = apVar2;
        this.p = new gx();
        this.w = i;
        this.x = i2;
        if (b == 5) {
            this.w = apVar2.cL;
            this.x = apVar2.cM;
            apVar2.cL = (short) this.w;
            apVar2.cM = (short) (this.x - 200);
            this.D = apVar2;
            this.p.a(b, this.w, this.x, apVar2.D, apVar2);
            this.p.a(yg.c(yg.a(this.w - this.d, -(this.x - this.e)) - 45));
        } else {
            this.p.a(b, i, i2, apVar.D, apVar2);
            this.p.a(yg.c(yg.a(i - this.d, -(i2 - this.e)) - 180));
        }
        this.n = new String[2];
    }

    @Override // defpackage.di
    public final void a() {
        if (this.p != null) {
            this.p.a();
            if (this.p.i) {
                if (this.g != 5) {
                    abm.b(this.p.a, this.p.b, this.g == 4 ? 30 : 28);
                }
                abm.b.removeElement(this);
                this.D.a_();
                if (this.n[0] != null) {
                    acv.s.a(this.n[0], 0, this.d, this.e - 15, 1, -2);
                }
                if (this.n[1] != null) {
                    acv.s.a(this.n[1], 0, this.d, this.e - 15, 2, -2);
                    return;
                }
                return;
            }
            this.d = this.p.a;
            this.e = this.p.b;
            int iA = yg.a(this.w - this.d, -(this.x - this.e));
            int iC = yg.c(iA + 90);
            int iB = (this.q * yg.b(iC)) >> 10;
            int i = (-(this.q * yg.a(iC))) >> 10;
            this.s = this.d + iB;
            this.t = this.e + i;
            int iC2 = yg.c(iA - 90);
            int iB2 = (this.q * yg.b(iC2)) >> 10;
            int i2 = (-(this.q * yg.a(iC2))) >> 10;
            this.u = this.d + iB2;
            this.v = this.e + i2;
            if (this.g == 5 && this.o) {
                int iC3 = yg.c(iA + 135);
                int iB3 = (this.q * yg.b(iC3)) >> 10;
                int i3 = (-(this.q * yg.a(iC3))) >> 10;
                this.y = this.d + iB3 + 10;
                this.z = (this.e + i3) - 10;
                int iC4 = yg.c(iA - 135);
                int iB4 = (this.q * yg.b(iC4)) >> 10;
                int i4 = (-(this.q * yg.a(iC4))) >> 10;
                this.A = this.d + iB4 + 10;
                this.B = (this.e + i4) - 10;
            }
            this.q += this.r * 3;
            if (yg.d(this.q) > 9) {
                this.r = -this.r;
            }
            this.C.addElement(new kt(this.s, this.t, 0));
            this.C.addElement(new kt(this.u, this.v, 0));
            if (this.g == 5 && this.o) {
                this.C.addElement(new kt(this.y, this.z, 0));
                this.C.addElement(new kt(this.A, this.B, 0));
            }
            this.w = this.d;
            this.x = this.e;
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        if (this.g == 4) {
            for (int i = 0; i < this.C.size(); i++) {
                kt ktVar = (kt) this.C.elementAt(i);
                yi.a(graphics, 29, 0, (17 - ktVar.c) * 11, 11, 11, ktVar.a, ktVar.b, 3);
                ktVar.c = (byte) (ktVar.c + 1);
                if (ktVar.c >= 18) {
                    this.C.removeElement(ktVar);
                }
            }
        } else {
            for (int i2 = 0; i2 < this.C.size(); i2++) {
                kt ktVar2 = (kt) this.C.elementAt(i2);
                yi.a(graphics, 8, 0, ktVar2.c * 10, 10, 10, ktVar2.a, ktVar2.b, 3);
                ktVar2.c = (byte) (ktVar2.c + 1);
                if (ktVar2.c >= 10) {
                    this.C.removeElement(ktVar2);
                }
            }
        }
        if (yi.c(this.g) == null || this.p.i) {
            return;
        }
        if (this.g != 5) {
            Image imageC = yi.c(this.g);
            if (imageC != null) {
                graphics.drawRegion(imageC, 0, this.p.g * 24, 24, 24, this.p.h, this.s, this.t, 3);
                graphics.drawRegion(imageC, 0, this.p.g * 24, 24, 24, this.p.h, this.u, this.v, 3);
                return;
            }
            return;
        }
        Image imageC2 = yi.c(3);
        if (imageC2 != null) {
            graphics.drawRegion(imageC2, 0, this.p.g * 24, 24, 24, this.p.h, this.s, this.t, 3);
            graphics.drawRegion(imageC2, 0, this.p.g * 24, 24, 24, this.p.h, this.u, this.v, 3);
            if (this.o) {
                graphics.drawRegion(imageC2, 0, this.p.g * 24, 24, 24, this.p.h, this.y, this.z, 3);
                graphics.drawRegion(imageC2, 0, this.p.g * 24, 24, 24, this.p.h, this.A, this.B, 3);
            }
        }
    }
}
