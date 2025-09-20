package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:te.class */
public final class te extends di {
    private byte n;
    private int o;
    private int p;
    private int q;
    private int r;
    private byte[] s = {-2, -1, 0, 1, 2};

    public te(int i, int i2, int i3, int i4, int i5) {
        byte[] bArr = {0, 1, 2, 3};
        this.q = 1;
        byte[] bArr2 = {2, 10, 6};
        this.d = i;
        this.e = i2;
        this.o = i3;
        this.p = i4;
        this.g = (short) -1;
        if (i5 == -1) {
            this.q = acv.a(5, 15);
            this.n = this.s[Math.abs(acv.t.nextInt() % this.s.length)];
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        graphics.setColor(15267833);
        graphics.fillRect(this.d, this.e, 2, 2);
    }

    @Override // defpackage.di
    public final void a() {
        if (this.o >= 0) {
            this.o--;
        }
        if (this.o < 0) {
            this.e += this.r;
        }
        this.d += this.n;
        if (this.r < 10) {
            this.r++;
        }
        if (this.q != 0) {
            this.d += this.s[Math.abs(acv.t.nextInt() % this.s.length)];
            this.r = -this.q;
            this.q = 0;
        }
        if (this.e >= this.p) {
            this.i = true;
        }
    }
}
