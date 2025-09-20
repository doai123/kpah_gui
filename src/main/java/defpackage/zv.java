package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:zv.class */
public final class zv extends bb {
    private Vector ak;
    private short am;
    private byte at;
    private Vector al = new Vector();
    private byte an = 0;
    private byte ao = 0;
    private byte[] ap = {-2, 2, -8, 8};
    private byte[] aq = {-10, -30, -10, -10};
    private byte[] ar = {0, 20, 20, 0, 0, 20, 20, 20, 20};
    private byte[] as = {0, 0, 0, 20, 20, 20, 20, 20, 20};
    private short au = -1;
    private byte av = 0;
    private boolean aw = false;

    public zv(int i) {
        this.ak = new Vector();
        this.n = false;
        this.D = (byte) ap.W.nextInt(4);
        this.aa = yi.a(10, 20);
        this.cW = (byte) 0;
        this.Z = 0;
        this.k = (short) 0;
        this.j = (short) 0;
        this.i = (short) 0;
        this.am = (short) i;
        if (yi.T[i] != null) {
            this.ak = yi.T[i].a();
        }
    }

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void a(Graphics graphics) {
        il ilVar;
        if (this.ak.size() == 0 || (ilVar = (il) this.ak.elementAt(this.an)) == null) {
            return;
        }
        if (this.U != null) {
            for (int i = 0; i < this.U.size(); i++) {
                ((acc) this.U.elementAt(i)).b(graphics, this.cL, this.cM);
            }
        }
        ilVar.a(graphics, ilVar.a(this.O, this.cW), this.cL, this.cM, this.ao, yi.T[this.l].a(this.an));
        if (this.T != null) {
            for (int i2 = 0; i2 < this.T.size(); i2++) {
                ((acc) this.T.elementAt(i2)).b(graphics, this.cL, this.cM);
            }
        }
    }

    @Override // defpackage.bb, defpackage.vh
    public final void a(Graphics graphics, int i, int i2) {
    }

    @Override // defpackage.vh
    public final void a_(Graphics graphics) {
        super.a_(graphics);
    }

    private void b(ap apVar) {
        if (yi.T[this.l] == null || yi.T[this.l].b == 4) {
            return;
        }
        this.an = (byte) (this.cM > apVar.cM ? 1 : 0);
        this.ao = (byte) (this.cL - apVar.cL > 0 ? 0 : 2);
        this.D = yg.b(this, apVar);
        z();
    }

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void b() throws IOException {
        b_();
        il ilVar = null;
        if (this.ak.size() > 0) {
            ilVar = (il) this.ak.elementAt(0);
            this.O = (byte) ((this.O + 1) % ilVar.a(this.cW).a.length);
            if ((this.cF || this.v <= 0) && this.de != -1 && this.cW != 8) {
                this.cW = (byte) 8;
            }
        } else if (yi.T[this.l] != null) {
            this.ak = yi.T[this.l].a();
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
        u();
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
                if (!this.S) {
                    if (this.f > -1) {
                        v();
                        break;
                    } else if (this.cW == 7) {
                        b(this.cP, this.cQ);
                        break;
                    } else if (this.cW == 2) {
                        v();
                        break;
                    } else if (this.b == null) {
                        this.k = (short) 0;
                        this.j = (short) 0;
                        this.i = (short) 0;
                        this.cW = (byte) 0;
                        this.aa = yi.a(10, 20);
                        this.ad = (byte) 0;
                        this.ac = (byte) 0;
                        this.ab = this.D;
                        break;
                    } else if (this.b == null || Math.abs(this.cL - this.b.cL) > this.ah || Math.abs(this.cM - this.b.cM) > this.ah) {
                        b(this.b.cL + this.o, this.b.cM + this.p);
                        break;
                    } else {
                        this.ad = (byte) 0;
                        this.ac = (byte) 0;
                        break;
                    }
                }
                break;
            case 3:
                if (this.al.size() == 0) {
                    this.cW = (byte) 0;
                    return;
                }
                if (ilVar != null) {
                    if (this.aw) {
                        if (this.al.size() > 0) {
                            if (this.O == ilVar.a(this.cW).a.length - 7) {
                                for (int i = 0; i < this.al.size(); i++) {
                                    ap apVar = (ap) this.al.elementAt(i);
                                    abj.a(apVar, this.au, 5000L, 1, apVar.J, this.av);
                                }
                                this.al.removeAllElements();
                            }
                            if (this.al.size() == 0 && this.O == ilVar.a(this.cW).a.length - 1) {
                                this.cW = (byte) 0;
                                break;
                            }
                        }
                    } else {
                        if (this.l == 117) {
                            if (this.al.size() > 0) {
                                ap apVar2 = (ap) this.al.elementAt(0);
                                b(apVar2);
                                if (this.O == ilVar.a(this.cW).a.length - 7) {
                                    if (this.at == 1) {
                                        abj.b(7, this, apVar2, this.cL, this.cM, apVar2.J, (byte) 0, 18);
                                    } else {
                                        abj.b(this.cL, this.cM, this.al);
                                    }
                                    this.al.removeElementAt(0);
                                }
                            }
                            if (this.al.size() == 0 && this.O == ilVar.a(this.cW).a.length - 1) {
                                this.cW = (byte) 0;
                            }
                        } else if (this.l == 116) {
                            if (this.al.size() > 0) {
                                ap apVar3 = (ap) this.al.elementAt(0);
                                b(apVar3);
                                if (this.O == ilVar.a(this.cW).a.length - 7) {
                                    apVar3.a_();
                                    if (this.at == 1) {
                                        abj.a(9, this, apVar3, this.cL, this.cM, apVar3.J, (byte) 0);
                                    } else if (this.at == 0) {
                                        for (int i2 = 0; i2 < 8; i2++) {
                                            abj.a(10, this, apVar3, this.cL + this.ap[this.D] + this.ar[i2], this.cM + this.aq[this.D] + this.as[i2], apVar3.J, (byte) 0, xt.f[this.D][i2]);
                                        }
                                    } else {
                                        abm.b.addElement(new fk(apVar3.cL, apVar3.cM, apVar3.J));
                                    }
                                    this.al.removeElementAt(0);
                                }
                            }
                            if (this.al.size() == 0 && this.O == ilVar.a(this.cW).a.length - 1) {
                                this.cW = (byte) 0;
                            }
                        } else if (!(this.am >= 95 && this.am <= 112) && (this.at == 0 || this.at == 2)) {
                            b((ap) this.al.elementAt(0));
                            if (this.O == ilVar.a(this.cW).a.length - 7 && this.D != 2) {
                                if (this.D == 3) {
                                    abj.a(this.cL + 50, this.cM, this.al);
                                } else if (this.D == 1) {
                                    abj.a(this.cL, this.cM - 50, this.al);
                                } else if (this.D == 0) {
                                    abj.a(this.cL, this.cM + 50, this.al);
                                }
                            }
                            if (this.O == ilVar.a(this.cW).a.length - 1) {
                                this.cW = (byte) 0;
                            }
                        } else if (this.at == 1) {
                            if (this.al.size() > 0) {
                                ap apVar4 = (ap) this.al.elementAt(0);
                                b(apVar4);
                                if (this.O == ilVar.a(this.cW).a.length - 7) {
                                    apVar4.a_();
                                    if (this.l == 115) {
                                        abj.b(14, this, apVar4, this.cL, this.cM - 15, apVar4.J, (byte) 0, 14);
                                    } else {
                                        abj.b(13, this, apVar4, this.cL, this.cM - 15, apVar4.J, (byte) 0, 13);
                                    }
                                }
                            }
                            if (this.al.size() == 0 && this.O == ilVar.a(this.cW).a.length - 1) {
                                this.cW = (byte) 0;
                            }
                        }
                        byte b = this.at;
                        il ilVar2 = ilVar;
                        if (this.al.size() > 0 && b > 2) {
                            ap apVar5 = (ap) this.al.elementAt(0);
                            b(apVar5);
                            switch (b) {
                                case 3:
                                    if (this.O == ilVar2.a(this.cW).a.length - 7 && this.D != 2) {
                                        if (this.D == 3) {
                                            abj.a(this.cL + 50, this.cM, this.al);
                                        } else if (this.D == 1) {
                                            abj.a(this.cL, this.cM - 50, this.al);
                                        } else if (this.D == 0) {
                                            abj.a(this.cL, this.cM + 50, this.al);
                                        }
                                    }
                                    if (this.O == ilVar2.a(this.cW).a.length - 1) {
                                        this.cW = (byte) 0;
                                        break;
                                    }
                                    break;
                                case 4:
                                    abj.a(9, this, apVar5, this.cL, this.cM, apVar5.J, (byte) 0);
                                    break;
                                case 5:
                                    abm.b.addElement(new fk(apVar5.cL, apVar5.cM, apVar5.J));
                                    break;
                                case 6:
                                    for (int i3 = 0; i3 < 8; i3++) {
                                        abj.a(10, this, apVar5, this.cL + this.ap[this.D] + this.ar[i3], this.cM + this.aq[this.D] + this.as[i3], apVar5.J, (byte) 0, xt.f[this.D][i3]);
                                    }
                                    break;
                                case 7:
                                    abj.b(7, this, apVar5, this.cL, this.cM, apVar5.J, (byte) 0, 18);
                                    break;
                                case 8:
                                    abj.b(this.cL, this.cM, this.al);
                                    break;
                                case 9:
                                    for (int i4 = 0; i4 < this.al.size(); i4++) {
                                        ap apVar6 = (ap) this.al.elementAt(i4);
                                        abm.b.addElement(new tx(apVar6.cL, apVar6.cM, apVar6.J));
                                    }
                                    break;
                                case 10:
                                    for (int i5 = 0; i5 < this.al.size(); i5++) {
                                        ap apVar7 = (ap) this.al.elementAt(i5);
                                        abj.b(7, this, apVar7, this.cL - 20, this.cM - 50, apVar7.J, (byte) 2, 8);
                                        abj.b(7, this, apVar7, this.cL, this.cM - 30, apVar7.J, (byte) 2, 8);
                                        abj.b(7, this, apVar7, this.cL - 20, this.cM - 10, apVar7.J, (byte) 2, 8);
                                        apVar5.l();
                                    }
                                    break;
                                case 11:
                                    for (int i6 = 0; i6 < this.al.size(); i6++) {
                                        abj.a(this, (ap) this.al.elementAt(i6), 30);
                                    }
                                    break;
                                case 12:
                                    for (int i7 = 0; i7 < this.al.size(); i7++) {
                                        ap apVar8 = (ap) this.al.elementAt(i7);
                                        abm.a(new bp(this.cL, this.cM, apVar8.cL, apVar8.cM, apVar8, i7 << 2));
                                    }
                                    break;
                                default:
                                    if (this.O == ilVar2.a(this.cW).a.length - 7 && this.D != 2) {
                                        if (this.D == 3) {
                                            abj.a(this.cL + 50, this.cM, this.al);
                                        } else if (this.D == 1) {
                                            abj.a(this.cL, this.cM - 50, this.al);
                                        } else if (this.D == 0) {
                                            abj.a(this.cL, this.cM + 50, this.al);
                                        }
                                    }
                                    if (this.O == ilVar2.a(this.cW).a.length - 1) {
                                        this.cW = (byte) 0;
                                        break;
                                    }
                                    break;
                            }
                            if (this.al.size() == 0 && this.O == ilVar2.a(this.cW).a.length - 1) {
                                this.cW = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 4:
                if (ilVar != null && this.O == ilVar.a(this.cW).a.length - 1) {
                    this.cW = (byte) 0;
                    break;
                }
                break;
            case 5:
                this.cF = true;
                this.O = (byte) 0;
                acv.s.o.removeElement(this);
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

    @Override // defpackage.bb
    public final void a(Vector vector, byte b) {
        if (this.l != 116 && b == 2) {
            b = this.l == 113 ? (byte) 1 : (byte) 0;
        }
        this.al = vector;
        this.cW = (byte) 3;
        this.k = (short) 0;
        this.j = (short) 0;
        this.i = (short) 0;
        this.O = (byte) 0;
        this.at = b;
    }

    @Override // defpackage.bb, defpackage.vh
    public final void a(short s, short s2) {
        if (this.f > -1) {
            if (this.cW != 3 && this.cL == s && this.cM == s2) {
                this.cW = (byte) 0;
                return;
            }
            this.g = s;
            if (yi.T[this.l].b == 4) {
                this.h = s2;
            } else {
                this.h = s2;
                this.an = (byte) (this.cM > s2 ? 1 : 0);
                this.ao = (byte) (this.cL - s > 0 ? 0 : 2);
                z();
            }
            if (this.cW != 3) {
                this.cW = (byte) 2;
            }
            if (this.cW != 3 && this.cL == this.g && this.cM == this.h) {
                this.cW = (byte) 0;
            }
        }
    }

    @Override // defpackage.vh
    public final void j(int i) {
        this.au = (short) i;
    }

    @Override // defpackage.vh
    public final void k(int i) {
        this.av = (byte) i;
    }

    @Override // defpackage.vh
    public final void l(int i) {
        this.aw = i == 1;
    }

    private void z() {
        if (this.ak.size() > 2) {
            this.ao = (byte) 0;
            if (this.D == 3) {
                this.ao = (byte) 2;
                this.an = (byte) 0;
            } else if (this.D == 2) {
                this.an = (byte) 0;
            } else if (this.D == 0) {
                this.an = (byte) 1;
            } else if (this.D == 1) {
                this.an = (byte) 2;
            }
        }
    }
}
