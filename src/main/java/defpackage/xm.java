package defpackage;

import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:xm.class */
public final class xm extends bb {
    private int an;
    private Vector ak = new Vector();
    private byte[] al = {0, 0, 1, 1, 1, 1, 1, 1};
    private byte[] am = {0, 0, 0, 1, 1, 1};
    private byte ao = 0;
    private Vector ap = new Vector();

    public xm(int i) {
        this.an = i;
    }

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void a(Graphics graphics) {
        if (!this.S) {
            if (yi.T[this.l] != null && yi.T[this.l].a != null) {
                if (this.U != null) {
                    for (int i = 0; i < this.U.size(); i++) {
                        ((acc) this.U.elementAt(i)).b(graphics, this.cL, this.cM);
                    }
                }
                graphics.drawRegion(yi.T[this.l].a, 0, this.O * yi.T[this.l].f, yi.T[this.l].e, yi.T[this.l].f, 0, this.cL - (yi.T[this.l].e / 2), this.cM - yi.T[this.l].f, 0);
                if (this.T != null) {
                    for (int i2 = 0; i2 < this.T.size(); i2++) {
                        ((acc) this.T.elementAt(i2)).b(graphics, this.cL, this.cM);
                    }
                }
            }
            int size = this.ak.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((aas) this.ak.elementAt(i3)).a(graphics);
            }
        }
        super.b(graphics);
    }

    @Override // defpackage.bb, defpackage.vh
    public final void a(Graphics graphics, int i, int i2) {
        try {
            if (yi.T[this.l] == null || yi.T[this.l].a == null) {
                return;
            }
            graphics.drawRegion(yi.T[this.l].a, 0, 0 * yi.T[this.l].f, yi.T[this.l].e, 40, 0, i - yi.T[this.l].g, 0, 0);
            graphics.drawRegion(yi.A, this.q[this.P] << 4, 0, 16, 16, 0, i - 15, 23, 20);
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void b() throws NumberFormatException {
        b_();
        for (int i = 0; i < this.ak.size(); i++) {
            aas aasVar = (aas) this.ak.elementAt(i);
            aasVar.a();
            if (aasVar.c) {
                this.ak.removeElement(aasVar);
                if (this.ak.size() == 0) {
                    this.cF = true;
                }
            }
        }
        switch (this.cW) {
            case 0:
                if (this.an == 0) {
                    this.O = (byte) 0;
                    this.ap.removeAllElements();
                    break;
                } else if (this.an == 1) {
                    this.O = (byte) 0;
                    break;
                } else {
                    this.O = (byte) 0;
                    break;
                }
            case 2:
                this.O = (byte) 0;
                break;
            case 3:
                if (this.an == 0) {
                    this.i = (short) (this.i + 1);
                    if (this.i == this.al.length - 5) {
                        abm.a(this.cL - 3, this.cM - 30, 24);
                        for (int i2 = 0; i2 < 10; i2++) {
                            abm.b.addElement(new rq(this.cL - 5, this.cM - 70, this, this.ap));
                        }
                    }
                    if (this.i >= this.al.length - 3 && this.i <= this.al.length - 1) {
                        abm.a(this.cL - 5, this.cM - 65, 3);
                    }
                    if (this.i == this.al.length - 1 && this.ap.size() > 0) {
                        for (int i3 = 0; i3 < this.ap.size(); i3++) {
                            ap apVar = (ap) this.ap.elementAt(i3);
                            acv.s.a(this, apVar, 0, -65, 0, apVar.J, 2);
                        }
                    }
                    if (this.i > this.al.length - 1) {
                        this.i = (short) 0;
                        this.cW = (byte) 0;
                    }
                    this.O = this.al[this.i];
                    break;
                } else {
                    this.O = (byte) 0;
                    break;
                }
                break;
            case 4:
                this.O = (byte) 0;
                break;
            case 5:
                this.O = (byte) 0;
                if (this.ao < 15) {
                    this.ao = (byte) (this.ao + 1);
                    Random random = new Random(System.currentTimeMillis());
                    this.ak.addElement(new aas((this.cL - 12) + abj.c(random.nextInt() % 25), (this.cM - 30) + abj.c(random.nextInt() % 35), 0));
                    break;
                }
                break;
        }
        d_();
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

    @Override // defpackage.bb
    public final void a(Vector vector, byte b) {
        this.cW = (byte) 3;
        this.ap = vector;
        this.k = (short) 0;
        this.j = (short) 0;
        this.i = (short) 0;
    }

    @Override // defpackage.bb
    public final void a(by byVar) {
        super.a(byVar);
    }

    @Override // defpackage.vh
    public final boolean S() {
        return true;
    }
}
