package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:kc.class */
public final class kc extends di {
    private ap p;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int[] y;
    public String[] n;
    private int z;
    private static byte[][] A = {new byte[]{15, 28}, new byte[]{4, 4}, new byte[]{15, 28}};
    private static byte[][] B = {new byte[]{17, 36}, new byte[]{32, 31}, new byte[]{14, 14}, new byte[]{17, 36}, new byte[]{17, 36}};
    private static byte[] C = {3, 5, 3};
    private boolean q = false;
    public boolean o = false;
    private boolean r = true;

    public kc(int i, int i2, ap apVar, int i3, boolean z) {
        this.s = 0;
        this.z = 0;
        this.z = i3;
        this.d = apVar.cL;
        this.e = apVar.cM - 10;
        this.w = i;
        this.x = i2 - 40;
        this.p = apVar;
        this.s = yg.a((apVar.cL - 10) - this.w, -(apVar.cM - this.x));
        this.t = yg.a(this.w, this.x, apVar.cL - 10, apVar.cM);
        this.y = new int[3];
        for (int i4 = 0; i4 < 3; i4++) {
            this.y[i4] = yi.m(6);
        }
        this.n = new String[2];
    }

    @Override // defpackage.di
    public final void a() {
        yu yuVar;
        this.s = yg.a(this.d - this.w, -(this.e - this.x));
        this.t = yg.a(this.w, this.x, this.d, this.e);
        this.u += 6;
        this.v++;
        if (!this.q) {
            this.d = this.p.cL;
            this.e = this.p.cM - 10;
        }
        if (this.u <= this.t || this.q) {
            return;
        }
        abm.a(this.p.cL, this.p.cM - 10, 12);
        abm.b.removeElement(this);
        this.p.a_();
        this.q = true;
        if (this.n[0] != null) {
            acv.s.a(this.n[0], 0, this.d, this.e - 15, 1, -2);
        }
        if (this.n[1] != null) {
            acv.s.a(this.n[1], 0, this.d, this.e - 15, 2, -2);
        }
        if (this.r) {
            if (this.z == 1) {
                yuVar = new yu(this.d, this.e, 4, 5, 14, 14, false, false);
            } else {
                yuVar = new yu(this.d, this.e, 28, 3, 32, 31, true, false);
                if (this.z == 2) {
                    dl dlVar = new dl(this.p.cL + mo.d[this.p.D], this.p.cM + mo.e[this.p.D], this.p, this.p, (byte) 5);
                    dlVar.o = this.o;
                    abm.b.addElement(dlVar);
                }
            }
            abm.a.addElement(yuVar);
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
        int iB = (this.u * yg.b(yg.c(this.s))) >> 10;
        int i = (-(this.u * yg.a(yg.c(this.s)))) >> 10;
        graphics.drawImage(yi.j, this.w + iB, this.x + i, 3);
        for (int i2 = 0; i2 < 3; i2++) {
            yi.a(graphics, A[this.z][0], 0, (this.y[i2] / 2) * B[this.z << 1][1], B[this.z << 1][0], B[this.z << 1][1], ((this.w + iB) + yi.m(10)) - 5, ((this.x + i) + yi.m(10)) - 10, 3);
            int[] iArr = this.y;
            int i3 = i2;
            iArr[i3] = iArr[i3] + 1;
            if (this.y[i2] >= C[this.z]) {
                this.y[i2] = 0;
            }
        }
    }
}
