package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:gm.class */
public final class gm extends aae {
    private static gm a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private Vector i = new Vector();
    private int o = -1;
    private int p;
    private int q;

    public static gm e() {
        if (a != null) {
            return a;
        }
        gm gmVar = new gm();
        a = gmVar;
        return gmVar;
    }

    public final void a(int i, int i2, int i3) {
        this.o = i;
        this.p = i2;
        this.q = i3;
    }

    @Override // defpackage.aae
    public final void d() throws IOException {
        if (this.o > -1 && (System.currentTimeMillis() / 1000) - this.h > 30) {
            this.h = (int) (System.currentTimeMillis() / 1000);
            go.a().b(this.o, this.p, this.q);
        }
        this.f += 15;
        if (this.f >= 360) {
            this.f -= 360;
        }
        int i = this.f - 15;
        int i2 = i;
        if (i < 0) {
            i2 += 360;
        }
        int iB = (this.g * yg.b(yg.c(this.f))) >> 10;
        int i3 = (-(this.g * yg.a(yg.c(this.f)))) >> 10;
        int iB2 = (this.g * yg.b(yg.c(i2))) >> 10;
        int i4 = (-(this.g * yg.a(yg.c(i2)))) >> 10;
        if (this.g < 30) {
            this.g++;
        }
        this.b = acv.o + iB;
        this.c = acv.p + i3;
        int iB3 = vipp.b(yg.a(this.b - (acv.o + iB2), -(this.c - (acv.p + i4))));
        this.d = vipp.d[iB3];
        this.e = vipp.c[iB3];
        this.i.addElement(new kt(this.b, this.c));
        for (int i5 = 0; i5 < this.i.size(); i5++) {
            kt ktVar = (kt) this.i.elementAt(i5);
            ktVar.f = (short) (ktVar.f + 1);
            if (ktVar.f >= 20) {
                this.i.removeElement(ktVar);
            }
        }
    }

    @Override // defpackage.aae, defpackage.bg
    public final void a(Graphics graphics) {
        graphics.setColor(0);
        graphics.fillRect(0, 0, acv.m, acv.n);
        for (int i = 0; i < this.i.size(); i++) {
            kt ktVar = (kt) this.i.elementAt(i);
            if (yi.d(8) != null) {
                graphics.drawRegion(yi.d(8), 0, (ktVar.f / 2) * 10, 10, 10, 0, ktVar.a, ktVar.b, 3);
            }
        }
        if (yi.c(3) != null) {
            graphics.drawRegion(yi.c(3), 0, this.d * 24, 24, 24, this.e, this.b, this.c, 3);
        }
    }

    @Override // defpackage.aae
    public final void a() {
        this.f = 0;
        this.g = 5;
        this.i.removeAllElements();
        this.h = (int) (System.currentTimeMillis() / 1000);
        super.a();
    }
}
