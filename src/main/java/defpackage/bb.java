package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:bb.class */
public class bb extends ap {
    public ap b;
    public static final byte[][][] c = {new byte[]{new byte[]{0, 1, 2, 3}, new byte[]{4, 5, 6, 7}, new byte[]{8, 9, 10, 11}, new byte[]{12, 13, 14, 15}}, new byte[]{new byte[]{0, 1, 2, 3}, new byte[]{4, 5, 6, 7}, new byte[]{0, 1, 2, 3}, new byte[]{4, 5, 6, 7}}, new byte[]{new byte[]{0, 1, 2, 3}, new byte[]{0, 1, 2, 3}, new byte[]{0, 1, 2, 3}, new byte[]{0, 1, 2, 3}}, new byte[]{new byte[]{0, 1, 2, 3}, new byte[]{4, 5, 6, 7}, new byte[]{0, 1, 2, 3}, new byte[]{4, 5, 6, 7}}, new byte[]{new byte[4], new byte[4], new byte[4], new byte[4]}};
    public mo d;
    public ap e;
    public short g;
    public short h;
    public short i;
    public short j;
    public short k;
    public short l;
    long m;
    int o;
    int p;
    long s;
    long Y;
    int Z;
    int aa;
    byte ac;
    byte ad;
    public boolean a = false;
    public int f = -1;
    byte[] q = {1, 4, 0, 2, 3};
    boolean r = false;
    short ab = -100;
    public short ae = 60;
    public boolean af = false;
    public long ag = System.currentTimeMillis();
    int ah = 12;
    public int ai = 0;
    public int aj = 0;
    public boolean n = false;

    public bb() {
        this.D = (byte) ap.W.nextInt(4);
        this.aa = yi.a(10, 20);
        this.cW = (byte) 0;
        this.Z = 0;
        this.k = (short) 0;
        this.j = (short) 0;
        this.i = (short) 0;
    }

    @Override // defpackage.vh
    public final String a() {
        return (yi.T == null || yi.T[this.l] == null) ? "" : yi.T[this.l].l;
    }

    @Override // defpackage.vh
    public final void a(short s) throws IOException {
        this.l = s;
        if (yi.T != null && yi.T[s] == null) {
            yi.T[s] = new ace();
            go.a().d(0, this.l);
        }
        this.m = System.currentTimeMillis() + 10000;
    }

    public final void s() {
        this.b = null;
        if (this.cW != 5) {
            this.cW = (byte) 7;
        }
    }

    public final void a(ap apVar) {
        this.b = apVar;
        this.cW = (byte) 6;
    }

    @Override // defpackage.vh
    public final void t() {
    }

    @Override // defpackage.ap, defpackage.vh
    public void a(Graphics graphics) {
        boolean z = this.cL >= abj.h && this.cL <= abj.h + acv.m && this.cM >= abj.i && this.cM <= (abj.i + acv.n) + 30;
        if (!z || this.cW == 8 || this.v <= 0) {
            return;
        }
        a(graphics, (int) this.cL, (int) this.cM, false);
        if (!this.S) {
            if (this.x != 0) {
                this.O = (byte) 3;
            }
            if (yi.T[this.l] != null) {
                byte b = c[yi.T[this.l].b][this.D][this.O];
                byte b2 = 0;
                byte b3 = 0;
                if (yi.T[this.l].a != null) {
                    b2 = yi.T[this.l].i;
                    b3 = yi.T[this.l].j;
                }
                if (this.U != null) {
                    for (int i = 0; i < this.U.size(); i++) {
                        ((acc) this.U.elementAt(i)).b(graphics, this.cL, this.cM);
                    }
                }
                graphics.drawImage(yi.j, this.cL + b2, this.cM + b3, 3);
                yi.T[this.l].a(graphics, this.cL + this.B, this.cM + this.C + this.H + this.x, 0, 0, b);
            }
            for (int i2 = 0; i2 < this.df.size(); i2++) {
                ((zx) this.df.elementAt(i2)).a(graphics);
            }
            if (this.T != null) {
                for (int i3 = 0; i3 < this.T.size(); i3++) {
                    ((acc) this.T.elementAt(i3)).b(graphics, this.cL, this.cM);
                }
            }
        }
        b(graphics, this.cL, this.cM, false);
        super.a(graphics);
    }

    @Override // defpackage.vh
    public void a(Graphics graphics, int i, int i2) {
        if (this.x != 0) {
            this.O = (byte) 3;
        }
        try {
            graphics.drawRegion(yi.T[this.l].a, 0, c[yi.T[this.l].b][0][this.O] * yi.T[this.l].f, yi.T[this.l].e, yi.T[this.l].f, 0, i - yi.T[this.l].g, 0, 0);
            graphics.drawRegion(yi.A, this.q[this.P] << 4, 0, 16, 16, 0, i - 15, 23, 20);
        } catch (Exception unused) {
        }
    }

    public final void u() {
        for (int i = 0; i < this.df.size(); i++) {
            zx zxVar = (zx) this.df.elementAt(i);
            zxVar.a();
            if (zxVar.i) {
                this.df.removeElementAt(i);
            } else {
                zxVar.a(this.cL, zxVar.b() ? this.cM - 12 : this.cM);
            }
        }
    }

    @Override // defpackage.ap
    public void a(int i, int i2) {
        this.cW = (byte) 5;
        this.i = (short) 0;
        this.j = (short) i;
        this.k = (short) i2;
        if (this.n) {
            acv.s.a(this.cL, this.cM);
            this.cF = true;
        }
    }

    @Override // defpackage.ap, defpackage.vh
    public void b() throws IOException, NumberFormatException {
        j();
        this.I = yi.T[this.l].c;
        if ((this.cF || this.v <= 0) && this.de != -1 && this.cW != 8) {
            this.cW = (byte) 8;
        }
        if (!this.af && System.currentTimeMillis() - this.ag > 15000) {
            this.ag = System.currentTimeMillis();
            acv.s.G.c(this.cH);
        }
        if (yi.T != null) {
            if (yi.T[this.l] == null) {
                if (!this.r && System.currentTimeMillis() > this.m) {
                    this.r = false;
                    go.a().d(0, this.l);
                    this.m = System.currentTimeMillis() + 10000;
                }
            } else if (!this.r) {
                a(this.l);
                this.r = true;
                this.I = yi.T[this.l].c;
                this.cN = yi.T[this.l].d;
                if (yi.T[this.l].a == null) {
                    yi.T[this.l].b();
                }
            }
        }
        if (this.cX && System.currentTimeMillis() > this.da) {
            this.cX = false;
        }
        b_();
        u();
        super.b();
        if (this.u > 0) {
            this.u--;
            if (this.u == 0) {
                if (this.t < 0) {
                    this.t = 0;
                }
                if (this.v > this.t || this.t == 0) {
                    this.v = this.t;
                }
                if (this.v == 0) {
                    this.cW = (byte) 4;
                }
            }
        }
        c_();
        switch (this.cW) {
            case 0:
                this.O = (byte) 0;
                this.Z++;
                if (this.Z > this.aa && this.f == -1) {
                    short s = (short) (this.cP - this.ae);
                    short s2 = (short) (this.cP + this.ae);
                    short s3 = (short) (this.cQ - this.ae);
                    short s4 = (short) (this.cQ + this.ae);
                    byte bNextInt = (byte) ap.W.nextInt(4);
                    if (this.ab != -100 && this.ab == bNextInt) {
                        if (bNextInt == 2) {
                            bNextInt = 3;
                        } else if (bNextInt == 3) {
                            bNextInt = 2;
                        } else if (bNextInt == 1) {
                            bNextInt = 0;
                        } else if (bNextInt == 0) {
                            bNextInt = 1;
                        }
                    }
                    if (bNextInt == 2) {
                        this.ac = (byte) (-this.I);
                        this.ad = (byte) 0;
                        if (Math.abs(this.cL - s) < 32) {
                            bNextInt = 3;
                            this.ac = (byte) this.I;
                        }
                    } else if (bNextInt == 3) {
                        this.ac = (byte) this.I;
                        this.ad = (byte) 0;
                        if (Math.abs(this.cL - s2) < 32) {
                            bNextInt = 2;
                            this.ac = (byte) (-this.I);
                        }
                    } else if (bNextInt == 1) {
                        this.ac = (byte) 0;
                        this.ad = (byte) (-this.I);
                        if (Math.abs(this.cM - s3) < 32) {
                            bNextInt = 0;
                            this.ad = (byte) this.I;
                        }
                    } else if (bNextInt == 0) {
                        this.ac = (byte) 0;
                        this.ad = (byte) this.I;
                        if (Math.abs(this.cM - s4) < 32) {
                            bNextInt = 1;
                            this.ad = (byte) (-this.I);
                        }
                    }
                    this.D = bNextInt;
                    this.cW = (byte) 2;
                    this.Z = 0;
                    break;
                }
                break;
            case 2:
            case 6:
            case 7:
                this.i = (short) (this.i + 1);
                if (this.i > 6) {
                    this.i = (short) 0;
                }
                if (this.i > 2) {
                    this.O = (byte) 1;
                } else {
                    this.O = (byte) 0;
                }
                if (h()) {
                    if (this.f <= -1) {
                        if (this.cW != 7) {
                            if (this.cW != 2) {
                                if (this.b != null) {
                                    if (this.b != null && Math.abs(this.cL - this.b.cL) <= this.ah && Math.abs(this.cM - this.b.cM) <= this.ah) {
                                        this.ad = (byte) 0;
                                        this.ac = (byte) 0;
                                        break;
                                    } else {
                                        b(this.b.cL + this.o, this.b.cM + this.p);
                                        break;
                                    }
                                } else {
                                    this.k = (short) 0;
                                    this.j = (short) 0;
                                    this.i = (short) 0;
                                    this.cW = (byte) 0;
                                    this.aa = yi.a(10, 20);
                                    this.ad = (byte) 0;
                                    this.ac = (byte) 0;
                                    this.ab = this.D;
                                    break;
                                }
                            } else {
                                v();
                                break;
                            }
                        } else {
                            b(this.cP, this.cQ);
                            break;
                        }
                    } else {
                        v();
                        break;
                    }
                }
                break;
            case 3:
                this.O = (byte) 2;
                this.i = (short) (this.i + 1);
                if (this.i <= 6) {
                    if (this.d != null) {
                        this.d.a(this);
                        break;
                    }
                } else {
                    this.i = (short) 0;
                    this.cW = (byte) 2;
                    break;
                }
                break;
            case 4:
                this.O = (byte) 3;
                this.i = (short) (this.i + 1);
                if (this.i == 5) {
                    acv.s.a(this.cL, this.cM);
                }
                if (this.i > 7) {
                    this.i = (short) 0;
                    this.cW = (byte) 0;
                    break;
                }
                break;
            case 5:
                this.O = (byte) 3;
                this.i = (short) (this.i + 1);
                if (!this.a) {
                    this.cL = (short) (this.cL + this.j);
                    this.cM = (short) (this.cM + this.k);
                }
                this.j = (short) (this.j >> 1);
                this.k = (short) (this.k >> 1);
                if (this.i == 5) {
                    acv.s.a(this.cL, this.cM);
                    this.Y = System.currentTimeMillis() + this.de;
                }
                this.n = true;
                this.s = (System.currentTimeMillis() / 1000) + 3;
                if (this.i > 7) {
                    this.n = false;
                    this.cF = true;
                    break;
                }
                break;
            case 8:
                if (acv.s.u != null && acv.s.u == this && acv.s.t.cW == 0) {
                    acv.s.u = null;
                }
                if (this.Y - System.currentTimeMillis() < 0) {
                    this.cF = false;
                    this.n = false;
                    this.D = (byte) ap.W.nextInt(4);
                    this.aa = yi.a(10, 20);
                    this.cW = (byte) 0;
                    this.Z = 0;
                    this.k = (short) 0;
                    this.j = (short) 0;
                    this.i = (short) 0;
                    short s5 = this.cP;
                    this.g = s5;
                    this.cL = s5;
                    short s6 = this.cQ;
                    this.h = s6;
                    this.cM = s6;
                    this.v = this.w;
                    acv.s.a(this.cL, this.cM);
                    this.Y = System.currentTimeMillis() + this.de;
                    break;
                }
                break;
        }
        if (this.n && this.s - (System.currentTimeMillis() / 1000) <= 0 && !this.cF) {
            acv.s.a(this.cL, this.cM);
            this.cF = true;
            this.dd = false;
        }
        if (this.v > 0 || acv.s.u == null || acv.s.u != this) {
            return;
        }
        acv.s.u = null;
    }

    public final void b(int i, int i2) {
        if (yi.T[this.l].b == 4) {
            this.k = (short) 0;
            this.j = (short) 0;
            this.i = (short) 0;
            this.cW = (byte) 0;
            return;
        }
        boolean z = false;
        boolean z2 = false;
        int iAbs = Math.abs(this.cL - i);
        int iAbs2 = Math.abs(this.cM - i2);
        if (iAbs <= this.I) {
            this.cL = (short) i;
            z = true;
        }
        if (iAbs2 < this.I) {
            this.cM = (short) i2;
            z2 = true;
        }
        if (z && z2) {
            this.k = (short) 0;
            this.j = (short) 0;
            this.i = (short) 0;
            this.cW = (byte) 0;
            this.aa = yi.a(10, 20);
            this.ad = (byte) 0;
            this.ac = (byte) 0;
            this.ab = this.D;
            return;
        }
        if (this.cL < i) {
            this.cL = (short) (this.cL + this.I);
            this.D = (short) 3;
            return;
        }
        if (this.cL > i) {
            this.cL = (short) (this.cL - this.I);
            this.D = (short) 2;
        } else if (this.cM > i2) {
            this.cM = (short) (this.cM - this.I);
            this.D = (short) 1;
        } else if (this.cM < i2) {
            this.D = (short) 0;
            this.cM = (short) (this.cM + this.I);
        }
    }

    public void v() {
        if (yi.T[this.l].b == 4) {
            this.k = (short) 0;
            this.j = (short) 0;
            this.i = (short) 0;
            this.cW = (byte) 0;
            return;
        }
        if (this.f != -1) {
            boolean z = false;
            boolean z2 = false;
            int iAbs = Math.abs(this.cL - this.g);
            int iAbs2 = Math.abs(this.cM - this.h);
            if (iAbs <= this.I) {
                this.cL = this.g;
                z = true;
            }
            if (iAbs2 < this.I) {
                this.cM = this.h;
                z2 = true;
            }
            if (z && z2) {
                this.k = (short) 0;
                this.j = (short) 0;
                this.i = (short) 0;
                this.cW = (byte) 0;
                return;
            }
            if (this.cL < this.g) {
                this.cL = (short) (this.cL + this.I);
                this.D = (short) 3;
                return;
            }
            if (this.cL > this.g) {
                this.cL = (short) (this.cL - this.I);
                this.D = (short) 2;
                return;
            } else if (this.cM > this.h) {
                this.cM = (short) (this.cM - this.I);
                this.D = (short) 1;
                return;
            } else {
                if (this.cM < this.h) {
                    this.D = (short) 0;
                    this.cM = (short) (this.cM + this.I);
                    return;
                }
                return;
            }
        }
        short s = (short) ((this.cP - this.ae) + this.I);
        short s2 = (short) ((this.cP + this.ae) - this.I);
        short s3 = (short) ((this.cQ - this.ae) + this.I);
        short s4 = (short) ((this.cQ + this.ae) - this.I);
        int i = this.cL - this.I;
        int i2 = this.cL + this.I;
        int i3 = this.cM - this.I;
        int i4 = this.cM + this.I;
        int iNextInt = ap.W.nextInt(50);
        if ((this.cL >= s2 && this.D == 3) || ((this.cL <= s && this.D == 2) || ((this.cM <= s3 && this.D == 1) || ((this.cM >= s4 && this.D == 0) || ((ls.a(i, this.cM, 2) && this.D == 2) || ((ls.a(i2, this.cM, 2) && this.D == 3) || ((ls.a(this.cL, i3, 2) && this.D == 1) || ((ls.a(this.cL, i4, 2) && this.D == 0) || iNextInt == 5)))))))) {
            this.k = (short) 0;
            this.j = (short) 0;
            this.i = (short) 0;
            this.cW = (byte) 0;
            this.aa = yi.a(10, 20);
            this.ad = (byte) 0;
            this.ac = (byte) 0;
            this.ab = this.D;
        }
        this.cL = (short) (this.cL + this.ac);
        this.cM = (short) (this.cM + this.ad);
    }

    @Override // defpackage.vh
    public void a(short s, short s2) {
        if (this.f > -1) {
            if (this.cW != 3 && this.cL == s && this.cM == s2) {
                this.cW = (byte) 0;
                return;
            }
            this.g = s;
            if (yi.T[this.l].b == 4) {
                this.h = s2;
            } else {
                this.h = (short) ((s2 - 4) + (acv.t.nextInt() % 8));
            }
            if (this.cW != 3) {
                this.cW = (byte) 2;
            }
            if (this.cW != 3 && this.cL == this.g && this.cM == this.h) {
                this.cW = (byte) 0;
            }
        }
    }

    public void a(by byVar) {
        this.de = byVar.g;
        int[] iArr = {16, 32, 48, -16, -32, -48};
        this.o = iArr[ap.W.nextInt(iArr.length - 1)];
        this.p = iArr[ap.W.nextInt(iArr.length - 1)];
        if (this.a) {
            this.cL = byVar.b;
            this.cM = byVar.c;
        } else {
            this.g = byVar.b;
            this.h = byVar.c;
        }
        this.ah = ap.W.nextInt(10) + 6;
        int i = byVar.e;
        this.v = i;
        this.t = i;
        this.P = byVar.i;
        this.cW = (byte) 0;
        this.i = (short) 0;
        this.j = (short) 0;
        this.k = (short) 0;
        this.l = byVar.h;
        if (yi.T != null && yi.T[this.l] != null) {
            this.I = yi.T[this.l].c;
            this.cN = yi.T[this.l].d;
            if (yi.T[this.l].a == null) {
                yi.T[this.l].b();
            }
        }
        this.N = (byte) byVar.d;
        this.w = byVar.f;
        this.af = true;
    }

    public final void w() {
        this.cW = (byte) 3;
        this.k = (short) 0;
        this.j = (short) 0;
        this.i = (short) 0;
    }

    public final void a(ap apVar, int i, byte b, byte b2) {
        this.cW = (byte) 3;
        this.k = (short) 0;
        this.j = (short) 0;
        this.i = (short) 0;
        this.ai = i;
        this.e = apVar;
        this.d = qz.f(8, 4);
    }

    public void a(Vector vector, byte b) {
        this.cW = (byte) 3;
        this.k = (short) 0;
        this.j = (short) 0;
        this.i = (short) 0;
        if (this.l == 90) {
            this.d = qz.a();
            this.d.a(vector);
        }
    }

    @Override // defpackage.ap
    public void a_() {
        if (this.a) {
            return;
        }
        this.x = -3;
        this.y = -5;
    }

    public final void c(int i) {
        this.v -= i;
    }

    @Override // defpackage.ap
    public void a(int i) {
        this.t = i;
        this.v = this.t;
        this.u = 20;
    }

    @Override // defpackage.vh
    public final boolean x() {
        return true;
    }

    @Override // defpackage.vh
    public final boolean y() {
        return this.a;
    }
}
