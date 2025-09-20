package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:vh.class */
public abstract class vh {
    public boolean cF;
    public byte cG;
    public short cL;
    public short cM;
    public short cN;
    public short cO;
    public short cP;
    public short cQ;
    public short cR;
    public byte cV;
    public byte cW;
    public boolean cX;
    public boolean cY;
    public boolean cZ;
    public long da;
    public rx db;
    public String dc;
    public short dg;
    public long dh;
    public boolean dj;
    public short cH = 32001;
    public short cI = -1;
    public short cJ = -1;
    public short cK = -1;
    public byte cS = -1;
    public byte cT = -1;
    public byte cU = -1;
    public boolean dd = false;
    public int de = -1;
    public Vector df = new Vector();
    public short di = 0;
    public boolean dk = true;

    public vh() {
        System.currentTimeMillis();
    }

    public abstract void a(Graphics graphics);

    public void E() {
    }

    public abstract void a(short s, short s2);

    public void b() {
        if (this.db != null) {
            this.db.a(this.cL, (this.cM - this.cN) - 10);
            rx rxVar = this.db;
            if (rxVar.a > 0) {
                rxVar.a--;
            }
            if (rxVar.a == 0) {
                this.db = null;
            }
        }
    }

    public boolean d() {
        return false;
    }

    public final void a(zx zxVar) {
        int i = 0;
        while (true) {
            if (i >= this.df.size()) {
                break;
            }
            if (((zx) this.df.elementAt(i)).g == zxVar.g) {
                this.df.removeElementAt(i);
                break;
            }
            i++;
        }
        this.df.addElement(zxVar);
    }

    public void a(short s) {
    }

    public void a(Graphics graphics, int i, int i2) {
        graphics.translate((-this.cL) + i, (-this.cM) + 20);
        a(graphics);
    }

    public void a_(Graphics graphics) {
        if (this.db != null) {
            rx rxVar = this.db;
            int i = rxVar.b - (rxVar.e / 2);
            int i2 = (rxVar.c - rxVar.d) - 4;
            int i3 = rxVar.e;
            int i4 = rxVar.d;
            graphics.drawRegion(rx.h, 0, 0, 8, 8, 0, i, i2, 0);
            graphics.drawRegion(rx.h, 0, 8, 8, 8, 0, (i + i3) - 8, i2, 0);
            graphics.drawRegion(rx.h, 0, 24, 8, 8, 0, i, (i2 + i4) - 8, 0);
            graphics.drawRegion(rx.h, 0, 16, 8, 8, 0, (i + i3) - 8, (i2 + i4) - 8, 0);
            graphics.setColor(16777215);
            graphics.fillRect(i + 8, i2, i3 - 16, 8);
            graphics.fillRect(i + 8, (i2 + i4) - 8, i3 - 16, 7);
            graphics.fillRect(i, i2 + 8, i3, i4 - 16);
            graphics.setColor(1);
            graphics.fillRect(i + 8, i2, i3 - 16, 1);
            graphics.fillRect(i + 8, (i2 + i4) - 1, i3 - 16, 1);
            graphics.fillRect(i, i2 + 8, 1, i4 - 16);
            graphics.fillRect((i + i3) - 1, i2 + 8, 1, i4 - 16);
            if (rxVar.f == 1) {
                graphics.drawImage(rx.i, rxVar.b, rxVar.c - 5, 17);
            }
            int i5 = rxVar.c - rxVar.d;
            for (int i6 = 0; i6 < rxVar.g.length; i6++) {
                d.d.a(graphics, rxVar.g[i6], rxVar.b, i5, 2);
                i5 += 14;
            }
        }
    }

    public int e_() {
        return this.cM;
    }

    public String a() {
        return new StringBuffer("Actor C=").append((int) this.cG).append(" ID=").append((int) this.cH).toString();
    }

    public boolean S() {
        return false;
    }

    public void t() {
    }

    public boolean g_() {
        return false;
    }

    public boolean x() {
        return false;
    }

    public boolean y() {
        return false;
    }

    public boolean O() {
        return false;
    }

    public boolean c() {
        return false;
    }

    public int f() {
        return 0;
    }

    public int g() {
        return 32000;
    }

    public boolean N() {
        return false;
    }

    public void j(int i) {
    }

    public void k(int i) {
    }

    public void l(int i) {
    }

    public void m(int i) {
    }

    public int L() {
        return 0;
    }

    public int M() {
        return 0;
    }

    public void h(int i) {
    }

    public short p() {
        return (short) 0;
    }

    public byte o() {
        return (byte) 0;
    }

    public short q() {
        return (short) 0;
    }

    public boolean r() {
        return false;
    }

    public void a(int i, int i2, int i3, long j) {
    }

    public void a(Vector vector, byte b, short s, int[] iArr, int[] iArr2) {
    }

    public void b(int i) {
    }

    public void a(int i, int i2, int i3, long j, boolean z, boolean z2, boolean z3, int i4, byte b, byte b2) {
    }

    public short P() {
        return (short) 0;
    }
}
