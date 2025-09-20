package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:yu.class */
public class yu extends di {
    private short[] o;
    private short[] p;
    private byte[] q;
    private byte[] r;
    int n;
    private int s;
    private int t;
    private int u;
    private boolean v;
    private boolean w;
    private int x = 0;

    public yu(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        this.v = z;
        this.t = i5;
        this.u = i6;
        this.s = i4;
        this.n = i3;
        this.d = i;
        this.e = i2;
        this.o = new short[6];
        this.p = new short[6];
        this.q = new byte[6];
        this.r = new byte[6];
        for (int i7 = 0; i7 < 6; i7++) {
            this.o[i7] = (short) (((i - 10) + yi.m(20)) - 10);
            this.p[i7] = (short) (i2 + yi.m(20));
            this.q[i7] = (byte) yi.m(6);
        }
        this.w = z2;
    }

    @Override // defpackage.di
    public final void a() {
        for (int i = 0; i < this.o.length; i++) {
            byte[] bArr = this.q;
            int i2 = i;
            bArr[i2] = (byte) (bArr[i2] + 1);
            if (this.q[i] >= this.s * 3) {
                this.o[i] = (short) ((this.d + yi.m(30)) - 15);
                this.p[i] = (short) (this.e + yi.m(14) + 3);
                this.q[i] = (byte) yi.m(6);
                byte[] bArr2 = this.r;
                int i3 = i;
                bArr2[i3] = (byte) (bArr2[i3] + 1);
                if (this.r[i] > 3) {
                    if (this.w) {
                        abm.b.removeElement(this);
                    } else {
                        abm.a.removeElement(this);
                    }
                }
            }
        }
        this.x++;
        if (this.x >= 6) {
            this.x = 0;
        }
    }

    @Override // defpackage.di
    public void a(Graphics graphics) {
        for (int i = 0; i < 6; i++) {
            yi.a(graphics, this.n, 0, (this.q[i] / 3) * this.u, this.t, this.u, this.o[i], this.p[i], 33);
        }
        if (this.v) {
            yi.a(graphics, 13, 0, (this.x / 2) * 38, 58, 38, this.d, this.e - 3, 3);
        }
    }
}
