package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:vo.class */
public final class vo extends vh {
    public gl a;
    private int c;
    private int d;
    private long e;
    private byte f;
    private byte g;
    public boolean b;
    private String h = "";

    public vo(int i, int i2, int i3, int i4, String str, int i5, int i6, boolean z, byte b, byte b2) {
        this.c = 0;
        this.e = 0L;
        this.cH = (short) i;
        this.cL = (short) i3;
        this.cM = (short) i4;
        this.cG = (byte) 10;
        this.dc = str;
        this.c = i6 / 60;
        this.d = i6 % 60;
        this.a = null;
        this.b = z;
        this.e = System.currentTimeMillis();
        this.g = b2;
        if (i2 > -1) {
            this.a = new gl(i2, i3 + 16, i4 + 16 + b, i5);
            acv.s.o.addElement(this.a);
        }
    }

    public final void a(int i, int i2, int i3, int i4, String str, int i5, int i6, boolean z, byte b, byte b2) {
        this.cH = (short) i;
        this.cL = (short) i3;
        this.cM = (short) i4;
        this.cG = (byte) 10;
        this.dc = str;
        this.c = i6 / 60;
        this.d = i6 % 60;
        this.b = z;
        this.e = System.currentTimeMillis();
        this.g = b2;
        if (i2 <= -1) {
            if (this.a != null) {
                acv.s.o.removeElement(this.a);
                this.a = null;
                return;
            }
            return;
        }
        if (this.a == null) {
            this.a = new gl(i2, i3 + 16, i4 + 16 + b, i5);
            acv.s.o.addElement(this.a);
            return;
        }
        this.a.a = 1;
        this.a.c = (short) i2;
        this.a.b = (byte) i5;
    }

    @Override // defpackage.vh
    public final void a(Graphics graphics) {
        if (yi.x != null) {
            if (!this.b) {
                graphics.drawImage(yi.x[1], this.cL, this.cM, 0);
            } else if (this.a == null) {
                graphics.drawImage(yi.x[0], this.cL, this.cM, 0);
            } else {
                graphics.drawImage(yi.x[2], this.cL, this.cM, 0);
            }
        }
        if (this.cY) {
            if (this.c > -1 && this.a != null) {
                int iA = d.j[this.g].a(this.h);
                graphics.setColor(1593912);
                graphics.fillRect(((this.cL + 16) - (iA / 2)) - 3, this.cM - (this.a == null ? 8 : this.a.a + 15), iA + 5, 14);
                graphics.setColor(16772608);
                graphics.drawRect(((this.cL + 16) - (iA / 2)) - 3, this.cM - (this.a == null ? 8 : this.a.a + 15), iA + 5, 14);
                d.j[this.g].a(graphics, this.h, this.cL + 16, this.cM - (this.a == null ? 8 : this.a.a + 15), 2);
            }
            if (pw.c != null) {
                pw.c.a(0, this.cL + 16, (this.cM - (this.a == null ? 8 : this.a.a)) + (acv.l % 8), 0, 33, graphics);
            }
        }
    }

    @Override // defpackage.vh
    public final void b() {
        this.f = (byte) (this.d - ((System.currentTimeMillis() - this.e) / 1000));
        if (this.f <= 0) {
            this.c--;
            this.e = System.currentTimeMillis();
            this.d = 59;
        }
        if (this.cY && this.c > -1 && this.a != null) {
            this.h = new StringBuffer(String.valueOf(this.c < 10 ? new StringBuffer("0").append(this.c).toString() : new StringBuffer(String.valueOf(this.c)).toString())).append(" : ").append(this.f < 10 ? new StringBuffer("0").append((int) this.f).toString() : new StringBuffer(String.valueOf((int) this.f)).toString()).toString();
        }
        super.b();
    }

    @Override // defpackage.vh
    public final void a(short s, short s2) {
    }
}
