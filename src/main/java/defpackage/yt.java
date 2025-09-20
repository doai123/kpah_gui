package defpackage;

import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:yt.class */
public final class yt extends bb {
    private Vector ak = new Vector();
    private Vector al = new Vector();
    private byte[][] am = {new byte[]{1, 1, 1, 1, 2, 2, 2, 2}, new byte[]{5, 5, 5, 5, 6, 6, 6, 6}, new byte[]{1, 1, 1, 1, 2, 2, 2, 2}, new byte[]{1, 1, 1, 1, 2, 2, 2, 2}};
    private byte[][] an = {new byte[]{3, 3, 3, 3, 3, 3}, new byte[]{7, 7, 7, 7, 7, 7}, new byte[]{3, 3, 3, 3, 3, 3}, new byte[]{3, 3, 3, 3, 3, 3}};
    private byte[][] ao = {new byte[]{0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, new byte[]{5, 5, 5, 5, 5, 6, 6, 6, 6, 6}, new byte[]{0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, new byte[]{0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, new byte[]{0, 0, 0, 0, 0, 1, 1, 1, 1, 1}};
    private byte ap = 0;
    private byte aq;

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void a(Graphics graphics) {
        if (!this.S) {
            if (yi.T[this.l] != null && yi.T[this.l].a != null) {
                graphics.drawImage(yi.j, this.cL, this.cM - 5, 3);
                if (this.U != null) {
                    for (int i = 0; i < this.U.size(); i++) {
                        ((acc) this.U.elementAt(i)).b(graphics, this.cL, this.cM);
                    }
                }
                graphics.drawRegion(yi.T[this.l].a, 0, this.O * yi.T[this.l].f, yi.T[this.l].e, yi.T[this.l].f, this.D == 3 ? 2 : 0, this.cL, this.cM, 33);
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
        super.b(graphics);
    }

    @Override // defpackage.bb, defpackage.vh
    public final void a(Graphics graphics, int i, int i2) {
        try {
            if (yi.T[this.l] == null || yi.T[this.l].a == null) {
                return;
            }
            graphics.drawRegion(yi.T[this.l].a, 0, 0, yi.T[this.l].e, yi.T[this.l].f / 2, 0, i - yi.T[this.l].g, 0, 0);
            graphics.drawRegion(yi.A, this.q[this.P] << 4, 0, 16, 16, 0, i - 15, 23, 20);
        } catch (Exception e) {
            graphics.printStackTrace();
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
    public final void b() throws NumberFormatException {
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
        switch (this.cW) {
            case 0:
                this.i = (short) (this.i + 1);
                if (this.i > this.ao[this.D].length - 1) {
                    this.i = (short) 0;
                }
                this.O = this.ao[this.D][this.i];
                break;
            case 2:
                this.i = (short) (this.i + 1);
                if (this.i > this.am[this.D].length - 1) {
                    this.i = (short) 0;
                }
                this.O = this.am[this.D][this.i];
                if (!this.S) {
                    v();
                    break;
                }
                break;
            case 3:
                this.i = (short) (this.i + 1);
                if (this.i % 3 == 0) {
                    abm.b(this.cL - 20, this.cM - 14, 30);
                    abm.b(this.cL + 20, this.cM - 14, 30);
                    abm.b(this.cL - 20, this.cM - 4, 30);
                    abm.b(this.cL + 20, this.cM - 4, 30);
                    abm.b(this.cL, this.cM + 4, 30);
                }
                if (this.i > this.an[this.D].length - 1) {
                    this.i = (short) 0;
                    if (this.aq == 0) {
                        for (int i2 = 0; i2 < this.al.size(); i2++) {
                            acv.s.a(this, (ap) this.al.elementAt(i2), 4, 52);
                        }
                    } else if (this.aq != 1) {
                        for (int i3 = 0; i3 < this.al.size(); i3++) {
                            ap apVar = (ap) this.al.elementAt(i3);
                            if (apVar != null) {
                                int i4 = apVar.J;
                                apVar.l();
                                acv.s.a(new StringBuffer("-").append(i4).toString(), 0, apVar.cL, (apVar.cM + apVar.H) - 15, 1, -2);
                                for (int i5 = 0; i5 < 15; i5++) {
                                    abm.a((apVar.cL - 12) + abj.c(ap.W.nextInt() % 25), (apVar.cM - 30) + abj.c(ap.W.nextInt() % 35), 33);
                                }
                            }
                        }
                    }
                    this.cW = (byte) 2;
                }
                this.O = this.an[this.D][this.i];
                break;
            case 4:
                if (this.D != 1) {
                    this.O = (byte) 3;
                    break;
                } else {
                    this.O = (byte) 7;
                    break;
                }
            case 5:
                this.O = (byte) 3;
                if (this.ap < 15) {
                    this.ap = (byte) (this.ap + 1);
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
        this.aq = b;
    }

    @Override // defpackage.bb
    public final void a(by byVar) {
        super.a(byVar);
    }
}
