package defpackage;

import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:hy.class */
public final class hy extends bb {
    private byte an;
    private byte ao;
    private byte ap;
    private byte as;
    private Vector ak = new Vector();
    private Vector al = new Vector();
    private byte[] am = {4, 6, 5};
    private byte aq = 10;
    private byte ar = 0;
    private long at = System.currentTimeMillis();

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void a(Graphics graphics) {
        if (!this.S) {
            if (yi.T[this.l].p != null) {
                graphics.drawImage(yi.j, this.cL, this.cM + 15, 3);
                if (this.U != null) {
                    for (int i = 0; i < this.U.size(); i++) {
                        ((acc) this.U.elementAt(i)).b(graphics, this.cL, this.cM);
                    }
                }
                int i2 = this.an / 5;
                int i3 = this.cM - (i2 * 3);
                if (i2 > 2) {
                    i2 = 2;
                }
                yi.T[this.l].p.a(graphics, this.cL, i3, 0, 0, 1, 1);
                yi.T[this.l].p.a(graphics, this.cL, i3, this.ap + 1, this.ao, 1, 1);
                yi.T[this.l].p.a(graphics, this.cL, i3, this.am[i2], 0, 1, 1);
                yi.T[this.l].p.a(graphics, this.cL, i3, this.am[i2], 2, -1, 1);
                if (this.cW == 3) {
                    yi.T[this.l].p.a(graphics, this.cL, i3, 3, 0, 1, 1);
                }
                if (this.T != null) {
                    for (int i4 = 0; i4 < this.T.size(); i4++) {
                        ((acc) this.T.elementAt(i4)).b(graphics, this.cL, this.cM);
                    }
                }
            } else if (System.currentTimeMillis() > this.at) {
                this.at = System.currentTimeMillis() + 10000;
                yi.T[this.l].o = false;
                yi.T[this.l].b();
            }
            int size = this.ak.size();
            for (int i5 = 0; i5 < size; i5++) {
                aas aasVar = (aas) this.ak.elementAt(i5);
                if (aasVar != null) {
                    aasVar.a(graphics);
                }
            }
        }
        super.b(graphics);
    }

    @Override // defpackage.bb, defpackage.ap
    public final void a_() {
    }

    private void d(int i) {
        if (this.x > 20) {
            this.ap = (byte) i;
            this.x = 0;
        }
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
    public final void b() throws NumberFormatException {
        b_();
        this.x++;
        this.an = (byte) (this.an + 1);
        if (this.an >= this.aq) {
            this.an = (byte) 0;
        }
        this.ao = (byte) 0;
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
        switch (this.cW) {
            case 0:
                this.aq = (byte) 10;
                d(1);
                break;
            case 2:
                this.aq = (byte) 10;
                d(0);
                if (this.an / 5 == 1 && this.ap == 0) {
                    this.ao = (byte) 2;
                }
                v();
                break;
            case 3:
                this.aq = (byte) 20;
                d(0);
                this.i = (short) (this.i + 1);
                if (this.an / 5 > 2 && this.i > 20) {
                    this.i = (short) 0;
                    this.cW = (byte) 2;
                    if (this.as == 1) {
                        byte[] bArr = {-1, 1};
                        for (int i2 = 0; i2 < 30; i2++) {
                            ef efVar = new ef((byte) 6);
                            int iM = yi.m(2);
                            efVar.a(this.cL + (bArr[iM] * 25), this.cM - ((this.an / 5) * 3), 0, (this.cL + (yi.m(200) * bArr[iM])) - (10 * bArr[iM]), this.cM + 20 + yi.m(150), (byte) (yi.m(10) + 15), false);
                            abj.q.addElement(efVar);
                        }
                        for (int i3 = 0; i3 < this.al.size(); i3++) {
                            ap apVar = (ap) this.al.elementAt(i3);
                            ef efVar2 = new ef((byte) 6);
                            efVar2.a(this.cL + (bArr[yi.m(2)] * 25), this.cM - ((this.an / 5) * 3), apVar.J, (int) apVar.cL, (int) apVar.cM, (byte) 20, true);
                            abj.q.addElement(efVar2);
                        }
                        break;
                    } else {
                        for (int i4 = 0; i4 < this.al.size(); i4++) {
                            ap apVar2 = (ap) this.al.elementAt(i4);
                            abm.b.addElement(new tx(apVar2.cL, apVar2.cM, apVar2.J));
                        }
                        break;
                    }
                }
                break;
            case 5:
                d(1);
                if (this.ar < 15) {
                    this.ar = (byte) (this.ar + 1);
                    Random random = new Random(System.currentTimeMillis());
                    this.ak.addElement(new aas((this.cL - 12) + abj.c(random.nextInt() % 25), (this.cM - 30) + abj.c(random.nextInt() % 35), 0));
                    break;
                }
                break;
        }
        d_();
    }

    @Override // defpackage.bb
    public final void a(Vector vector, byte b) {
        this.al = vector;
        this.cW = (byte) 3;
        this.k = (short) 0;
        this.j = (short) 0;
        this.i = (short) 0;
        this.as = b;
    }

    @Override // defpackage.bb
    public final void a(by byVar) {
        super.a(byVar);
        yi.T[this.l].e = (byte) 50;
        this.at = System.currentTimeMillis() + 10000;
        this.cN = (short) 100;
    }
}
