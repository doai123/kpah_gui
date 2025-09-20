package defpackage;

import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:e.class */
public final class e extends bb {
    private static int[] al = {0, 2};
    private Vector ak = new Vector();
    private byte am = 0;

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void a(Graphics graphics) {
        if (this.x != 0) {
            this.O = (byte) (this.O + 1);
            if (this.O > 1) {
                this.O = (byte) 0;
            }
        }
        if (yi.T[this.l] != null) {
            byte b = bb.c[yi.T[this.l].b][this.D][this.O];
            graphics.drawImage(yi.j, this.cL, this.cM, 3);
            if (this.U != null) {
                for (int i = 0; i < this.U.size(); i++) {
                    ((acc) this.U.elementAt(i)).b(graphics, this.cL, this.cM);
                }
            }
            graphics.drawRegion(yi.T[this.l].a, 0, (b % 4) * yi.T[this.l].f, yi.T[this.l].e, yi.T[this.l].f, al[b / 4], (this.cL - yi.T[this.l].g) + this.B, (this.cM - yi.T[this.l].h) + this.x + this.C, 0);
            if (this.T != null) {
                for (int i2 = 0; i2 < this.T.size(); i2++) {
                    ((acc) this.T.elementAt(i2)).b(graphics, this.cL, this.cM);
                }
            }
        }
        int size = this.ak.size();
        for (int i3 = 0; i3 < size; i3++) {
            aas aasVar = (aas) this.ak.elementAt(i3);
            if (aasVar != null) {
                aasVar.a(graphics);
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

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void b() {
        for (int i = 0; i < this.ak.size(); i++) {
            aas aasVar = (aas) this.ak.elementAt(i);
            if (aasVar != null) {
                aasVar.a();
                if (aasVar.c) {
                    this.ak.removeElement(aasVar);
                    if (this.ak.size() == 0) {
                        this.cF = true;
                    }
                }
            }
        }
        b_();
        if (this.x < 0) {
            this.x += this.y;
            this.y++;
            if (this.x > 0) {
                this.x = 0;
            }
        }
        this.B += this.z;
        this.C += this.A;
        if (this.z > 0) {
            this.z--;
        }
        if (this.z < 0) {
            this.z++;
        }
        if (this.A > 0) {
            this.A--;
        }
        if (this.A < 0) {
            this.A++;
        }
        if (this.z == 0 && this.A == 0) {
            if (this.B > 1) {
                this.B >>= 1;
            } else {
                this.B = 0;
            }
            if (this.C > 1) {
                this.C >>= 1;
            } else {
                this.C = 0;
            }
        }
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
        switch (this.cW) {
            case 0:
                this.O = (byte) 0;
                break;
            case 2:
                this.i = (short) (this.i + 1);
                if (this.i > 6) {
                    this.i = (short) 0;
                }
                if (this.i > 2) {
                    this.O = (byte) 1;
                } else {
                    this.O = (byte) 0;
                }
                v();
                break;
            case 3:
                this.O = (byte) 2;
                this.i = (short) (this.i + 1);
                if (this.i % 6 == 3) {
                    if (this.ai != 0) {
                        acv.s.a(new StringBuffer("-").append(this.ai).toString(), 0, this.e.cL, (this.e.cM + this.e.H) - 15, 1, -2);
                    } else {
                        acv.s.a("MISS", 0, this.e.cL, (this.e.cM + this.e.H) - 15, 1, -2);
                    }
                    abm.b.addElement(bb.c[yi.T[this.l].b][this.D][this.O] < 4 ? new xp(this.e, this.cL - 20, this.cM - 30) : new xp(this.e, this.cL + 20, this.cM - 30));
                }
                if (this.i > 10) {
                    this.i = (short) 0;
                    this.cW = (byte) 2;
                    break;
                }
                break;
            case 5:
                this.O = (byte) 3;
                this.i = (short) (this.i + 1);
                this.cL = (short) (this.cL + this.j);
                this.cM = (short) (this.cM + this.k);
                this.j = (short) (this.j >> 1);
                this.k = (short) (this.k >> 1);
                if (this.am < 15) {
                    this.am = (byte) (this.am + 1);
                    Random random = new Random(System.currentTimeMillis());
                    this.ak.addElement(new aas((this.cL - 12) + abj.c(random.nextInt() % 25), (this.cM - 30) + abj.c(random.nextInt() % 35), 0));
                    break;
                }
                break;
        }
    }
}
