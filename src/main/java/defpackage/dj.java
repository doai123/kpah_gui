package defpackage;

import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:dj.class */
public final class dj extends bb {
    private int ap;
    private int aq;
    private byte at;
    private byte ax;
    private Vector ak = new Vector();
    private Vector al = new Vector();
    private int am = -1;
    private int an = 2;
    private int ao = 2;
    private byte ar = 4;
    private byte as = 1;
    private byte au = 0;
    private int av = -1;
    private long aw = 1;
    private long ay = System.currentTimeMillis();

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void a(Graphics graphics) {
        this.l = (short) 39;
        if (this.au < 15) {
            if (yi.T[this.l].p != null) {
                if (acv.l % 2 == 1) {
                    this.at = (byte) (this.at + this.as);
                    if (yg.d(this.at) > 1) {
                        this.as = (byte) (-this.as);
                    }
                }
                if (this.U != null) {
                    for (int i = 0; i < this.U.size(); i++) {
                        ((acc) this.U.elementAt(i)).b(graphics, this.cL, this.cM);
                    }
                }
                yi.T[this.l].p.a(graphics, this.cL, this.cM, 0, 0, 1, 1);
                yi.T[this.l].p.a(graphics, this.cL, this.cM, 0, 2, -1, 1);
                yi.T[this.l].p.a(graphics, this.cL, this.cM + this.at, this.ar, 0, 1, 1);
                yi.T[this.l].p.a(graphics, this.cL, this.cM + this.at, this.ar, 2, -1, 1);
                yi.T[this.l].p.a(graphics, this.cL, this.cM, 1, 0, 1, 1);
                yi.T[this.l].p.a(graphics, this.cL, this.cM, 1, 0, -1, 1);
                yi.T[this.l].p.a(graphics, this.cL, this.cM, this.an, 0, 1, 1);
                yi.T[this.l].p.a(graphics, this.cL, this.cM, this.ao, 2, -1, 1);
                if (this.T != null) {
                    for (int i2 = 0; i2 < this.T.size(); i2++) {
                        ((acc) this.T.elementAt(i2)).b(graphics, this.cL, this.cM);
                    }
                }
            } else if (System.currentTimeMillis() > this.ay) {
                this.ay = System.currentTimeMillis() + 10000;
                yi.T[this.l].o = false;
                yi.T[this.l].b();
            }
        }
        int size = this.ak.size();
        for (int i3 = 0; i3 < size; i3++) {
            xx xxVar = (xx) this.ak.elementAt(i3);
            if (xxVar != null) {
                xxVar.a(graphics);
            }
        }
    }

    @Override // defpackage.bb, defpackage.ap
    public final void a_() {
    }

    @Override // defpackage.ap
    public final void a(vh vhVar) {
        super.a(vhVar);
    }

    @Override // defpackage.bb, defpackage.ap
    public final void a(int i, int i2) {
        this.cW = (byte) 5;
    }

    @Override // defpackage.bb, defpackage.vh
    public final void a(Graphics graphics, int i, int i2) {
        if (this.w == 0 || yi.T[this.l].p == null) {
            return;
        }
        yi.T[this.l].p.a(graphics, i, 20, 4, 0, 1, 1);
    }

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void b() {
        b_();
        this.l = (short) 39;
        for (int i = 0; i < this.ak.size(); i++) {
            xx xxVar = (xx) this.ak.elementAt(i);
            if (xxVar != null) {
                xxVar.a();
                if (xxVar.c) {
                    this.ak.removeElement(xxVar);
                    if (this.ak.size() == 0) {
                        this.cF = true;
                    }
                }
            }
        }
        if (this.aw != 0) {
            this.x += this.av;
            this.av++;
            if (this.av > 1) {
                this.aw = 0L;
                this.av = -1;
            }
        } else if (acv.l % 10 == 0) {
            this.aw = 1L;
        }
        switch (this.cW) {
            case 0:
                this.ar = (byte) 4;
                this.O = (byte) 0;
                break;
            case 2:
                this.ar = (byte) 4;
                this.i = (short) (this.i + 1);
                if (this.i > 6) {
                    this.i = (short) 0;
                }
                this.O = (byte) 0;
                break;
            case 3:
                this.ar = (byte) 5;
                this.i = (short) (this.i + 1);
                if (this.i > 6) {
                    if (this.i > 15) {
                        this.i = (short) 0;
                        this.cW = (byte) 2;
                        break;
                    }
                } else if (this.i == 2 && this.d != null) {
                    this.d.a(this);
                    break;
                }
                break;
            case 5:
                this.ar = (byte) 4;
                this.O = (byte) 2;
                this.i = (short) (this.i + 1);
                this.cL = (short) (this.cL + this.j);
                this.cM = (short) (this.cM + this.k);
                this.j = (short) (this.j >> 1);
                this.k = (short) (this.k >> 1);
                if (this.au < 15) {
                    this.au = (byte) (this.au + 1);
                    Random random = new Random(System.currentTimeMillis());
                    this.ak.addElement(new aas((this.cL - 12) + abj.c(random.nextInt() % 25), (this.cM - 30) + abj.c(random.nextInt() % 35), 0));
                    break;
                }
                break;
        }
        if (this.am != -1) {
            this.am++;
            if (this.am >= 8) {
                this.am = -1;
            }
        }
        if (this.aq > 0) {
            this.aq--;
            if (this.aq == 0) {
                this.ao = 2;
                d(-1);
            }
        }
        if (this.ap > 0) {
            this.ap--;
            if (this.ap == 0) {
                this.an = 2;
                d(1);
            }
        }
    }

    private void d(int i) {
        for (int i2 = 0; i2 < this.al.size(); i2++) {
            ap apVar = (ap) this.al.elementAt(i2);
            kc kcVar = new kc(this.cL + (i * 40), this.cM + 30, apVar, 1, true);
            if (apVar.J != 0) {
                kcVar.n[0] = new StringBuffer("-").append(apVar.J).toString();
            }
            abm.a(this.cL + (i * 50), this.cM - 30, 14);
            abm.b.addElement(kcVar);
        }
    }

    @Override // defpackage.bb
    public final void a(Vector vector, byte b) {
        this.al.removeAllElements();
        this.cW = (byte) 3;
        this.k = (short) 0;
        this.j = (short) 0;
        this.i = (short) 0;
        this.am = 0;
        yi.m(2);
        this.ax = (byte) 0;
        this.O = (byte) 1;
        for (int i = 0; i < vector.size(); i++) {
            ap apVar = (ap) vector.elementAt(i);
            abm.b.addElement(new yh(apVar.cL, apVar.cM, this.cL, this.cM, apVar.J));
        }
    }

    @Override // defpackage.bb
    public final void a(by byVar) {
        super.a(byVar);
        yi.T[this.l].e = (byte) 50;
        this.ay = System.currentTimeMillis() + 10000;
        this.cN = (short) 100;
    }
}
