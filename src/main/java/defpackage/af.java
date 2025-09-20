package defpackage;

import java.io.IOException;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:af.class */
public class af extends hw {
    public short a;
    public short b;
    public short c;
    public short d;
    public short g;
    public short h;
    public short i;
    private short Y;
    public short l;
    public short m;
    public short n;
    public short o;
    public int p;
    public int q;
    public long r;
    public String s;
    private byte cC;
    public short e = 1;
    public short f = 1;
    public hw j = null;
    public short k = 5;
    private byte cB = 0;
    private byte[] cD = {-1, 0, 1, 0};
    private byte[][][] cE = {new byte[]{new byte[]{0, 0, 0, 1, 1, 1, 2, 2, 2, 1, 1, 1}, new byte[]{3, 3, 3, 4, 4, 4, 5, 5, 5, 4, 4, 4}, new byte[]{6, 6, 6, 7, 7, 7, 8, 8, 8, 7, 7, 7}, new byte[]{6, 6, 6, 7, 7, 7, 8, 8, 8, 7, 7, 7}}, new byte[]{new byte[]{0, 0, 1, 1, 2, 2, 1, 1, 3, 3}, new byte[]{5, 5, 6, 6, 5, 5, 7, 7}, new byte[]{9, 9, 10, 10, 9, 9, 11, 11}, new byte[]{9, 9, 10, 10, 9, 9, 11, 11}}, new byte[]{new byte[]{0, 0, 0, 0, 1, 1, 1, 1}, new byte[]{0, 0, 0, 0, 1, 1, 1, 1}, new byte[]{0, 0, 0, 0, 1, 1, 1, 1}, new byte[]{0, 0, 0, 0, 1, 1, 1, 1}}, new byte[]{new byte[]{0, 0, 1, 1}, new byte[]{2, 2, 3, 3}, new byte[]{4, 4, 5, 5}, new byte[]{4, 4, 5, 5}}, new byte[]{new byte[]{0, 0, 1, 1}, new byte[]{2, 2, 3, 3}, new byte[]{4, 4, 5, 5}, new byte[]{4, 4, 5, 5}}, new byte[]{new byte[]{0, 0, 1, 1, 2, 2, 1, 1, 3, 3}, new byte[]{5, 5, 6, 6, 5, 5, 7, 7}, new byte[]{9, 9, 10, 10, 9, 9, 11, 11}, new byte[]{9, 9, 10, 10, 9, 9, 11, 11}}, new byte[]{new byte[]{0, 0, 1, 1, 2, 2, 1, 1, 3, 3}, new byte[]{5, 5, 6, 6, 5, 5, 7, 7}, new byte[]{9, 9, 10, 10, 9, 9, 11, 11}, new byte[]{9, 9, 10, 10, 9, 9, 11, 11}}};
    private byte[][][] dl = {new byte[]{new byte[]{0, 0, 0, 1, 1, 1, 2, 2, 2, 1, 1, 1}, new byte[]{3, 3, 3, 4, 4, 4, 5, 5, 5, 4, 4, 4}, new byte[]{6, 6, 6, 7, 7, 7, 8, 8, 8, 7, 7, 7}, new byte[]{6, 6, 6, 7, 7, 7, 8, 8, 8, 7, 7, 7}}, new byte[]{new byte[]{0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, new byte[]{4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5}, new byte[]{8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9}, new byte[]{8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9}}, new byte[]{new byte[]{0, 0, 0, 0, 1, 1, 1, 1}, new byte[]{0, 0, 0, 0, 1, 1, 1, 1}, new byte[]{0, 0, 0, 0, 1, 1, 1, 1}, new byte[]{0, 0, 0, 0, 1, 1, 1, 1}}, new byte[]{new byte[]{0, 0, 1, 1}, new byte[]{2, 2, 3, 3}, new byte[]{4, 4, 5, 5}, new byte[]{4, 4, 5, 5}}, new byte[]{new byte[]{0, 0, 1, 1}, new byte[]{2, 2, 3, 3}, new byte[]{4, 4, 5, 5}, new byte[]{4, 4, 5, 5}}, new byte[]{new byte[]{0, 0, 1, 1, 2, 2, 1, 1, 3, 3}, new byte[]{5, 5, 6, 6, 5, 5, 7, 7}, new byte[]{9, 9, 10, 10, 9, 9, 11, 11}, new byte[]{9, 9, 10, 10, 9, 9, 11, 11}}, new byte[]{new byte[]{0, 0, 1, 1, 2, 2, 1, 1, 3, 3}, new byte[]{5, 5, 6, 6, 5, 5, 7, 7}, new byte[]{9, 9, 10, 10, 9, 9, 11, 11}, new byte[]{9, 9, 10, 10, 9, 9, 11, 11}}};

    public final void f_() {
        if (this.l == 4) {
            for (int i = 0; i < this.dl[this.l].length; i++) {
                for (int i2 = 0; i2 < this.dl[this.l][i].length; i2++) {
                    this.dl[this.l][i] = new byte[this.g * 3];
                    this.dl[this.l][i][0] = 0;
                    byte b = 0;
                    for (int i3 = 1; i3 < this.g * 3; i3++) {
                        this.dl[this.l][i][i3] = b;
                        if (i3 % 3 == 0) {
                            b = (byte) (b + 1);
                        }
                    }
                }
            }
            this.cE[this.l] = this.dl[this.l];
        }
    }

    @Override // defpackage.hw, defpackage.vh
    public void a(short s, short s2) {
        this.c = s;
        this.d = s2;
    }

    @Override // defpackage.hw, defpackage.ap, defpackage.vh
    public void b() throws NumberFormatException, IOException {
        af afVar;
        int i;
        switch (this.a) {
            case 0:
                this.n = (short) (this.n + 1);
                if (this.n > this.dl[this.l][this.b].length - 1) {
                    this.n = (short) 0;
                }
                this.o = this.dl[this.l][this.b][this.n];
                if (Q()) {
                    this.a = (short) 1;
                }
                this.Y = (short) 0;
                break;
            case 1:
                this.d = this.j.cM;
                if (this.l == 1) {
                    if (this.j.D == 2) {
                        this.c = (short) (this.j.cL + (this.j.cO / 2) + 16);
                    } else if (this.j.D == 3) {
                        afVar = this;
                        i = this.j.cL - (this.j.cO / 2);
                        afVar.c = (short) (i - i);
                    } else {
                        this.c = this.j.cL;
                        if (this.j.D == 1) {
                            this.d = (short) (this.j.cM + this.j.cN);
                        } else {
                            this.d = (short) ((this.j.cM - this.j.cN) - 10);
                        }
                    }
                } else if (this.j.D == 2 || this.j.D == 1) {
                    this.c = (short) (this.j.cL + (this.j.cO / 2) + (this.l == 2 ? 5 : 14));
                } else {
                    afVar = this;
                    i = this.j.cL - (this.j.cO / 2);
                    int i2 = this.l == 2 ? 5 : 10;
                    afVar.c = (short) (i - i2);
                }
                boolean z = false;
                boolean z2 = false;
                int iA = acv.a(this.cL - this.c);
                int iA2 = acv.a(this.cM - this.d);
                if (iA <= this.k + this.Y) {
                    this.cL = this.c;
                    z = true;
                }
                if (iA2 <= this.k + this.Y) {
                    this.cM = this.d;
                    z2 = true;
                }
                if (!z || !z2 || (this.j.cW != 0 && this.j.cW != 2)) {
                    if (this.cL < this.c) {
                        this.cL = (short) (this.cL + this.k + this.Y);
                        this.b = (short) 3;
                    } else if (this.cL > this.c) {
                        this.cL = (short) (this.cL - (this.k + this.Y));
                        this.b = (short) 2;
                    } else if (this.cM > this.d) {
                        this.cM = (short) (this.cM - (this.k + this.Y));
                        this.b = (short) 1;
                    } else if (this.cM < this.d) {
                        this.cM = (short) (this.cM + this.k + this.Y);
                        this.b = (short) 0;
                    } else {
                        this.b = this.j.D;
                    }
                    if (Q()) {
                        this.Y = (byte) (this.k / 2);
                    }
                    if (this.b == 0 && this.cM >= this.d) {
                        this.cM = this.d;
                        this.Y = (short) 0;
                    }
                    this.n = (short) (this.n + 1);
                    if (this.n > this.cE[this.l][this.b].length - 1) {
                        this.n = (short) 0;
                    }
                    this.o = this.cE[this.l][this.b][this.n];
                    break;
                } else if (this.j.cH != acv.s.t.cH || acv.s.t.s == null) {
                    this.a = (short) 0;
                    break;
                }
                break;
            case 3:
                if (this.q > 0) {
                    this.q--;
                }
                if (this.q <= 0) {
                    acv.s.o.removeElement(this);
                }
                if (this.q % 4 == 0) {
                    abm.a(this.cL, (this.cM + this.h) - (this.f / 2), this.l != 1 ? 11 : 23);
                    break;
                }
                break;
        }
        if (this.l != 1 && acv.l % 2 == 0) {
            this.cB = (byte) (this.cB + 1);
            if (this.cB > this.cD.length - 1) {
                this.cB = (byte) 0;
            }
        }
        if (this.j.dd && acv.s.o.contains(this)) {
            acv.s.o.removeElement(this);
        }
        if (this.p - ((System.currentTimeMillis() - this.r) / 60000) <= 0 && this.a != 3) {
            this.a = (short) 3;
            this.q = 20;
        }
        if (this.b == 2) {
            this.cC = (byte) 2;
        } else {
            this.cC = (byte) 0;
        }
        super.b();
    }

    private boolean Q() {
        if (this.j == null) {
            return false;
        }
        int i = 64;
        int i2 = 70;
        int i3 = 70;
        if (this.l == 2) {
            i = 32;
            i3 = 30;
            i2 = 30;
        }
        if (this.j.D == 0) {
            i = 48;
        }
        if (yg.a(this.cL, this.cM, this.j.cL, this.j.cM) <= i) {
            return !(Math.abs(this.cL - this.j.cL) <= i2 || this.b == 0 || this.b == 1) || Math.abs(this.cM - this.j.cM) > i3;
        }
        return true;
    }

    @Override // defpackage.hw, defpackage.ap, defpackage.vh
    public void a(Graphics graphics) {
        dh dhVarA = ko.a((short) (this.m + 5200));
        if (this.j == null || dhVarA == null || dhVarA.c) {
            return;
        }
        if (this.f == 1) {
            this.f = (short) (dhVarA.a.getHeight() / this.g);
        }
        if (this.e == 1) {
            this.e = (short) dhVarA.a.getWidth();
        }
        if (this.q % 2 == 0) {
            graphics.drawRegion(dhVarA.a, 0, this.f * this.o, this.e, this.f, this.cC, this.cL, this.cM + this.h + this.cD[this.cB] + ((this.j.cl != -1 || this.l == 1) ? 0 : 3), 33);
            graphics.drawImage(yi.p, this.cL, this.cM + ((this.j.cl != -1 || this.l == 1) ? (short) 0 : (short) 3), 3);
        }
    }
}
