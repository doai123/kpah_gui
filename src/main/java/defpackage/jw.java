package defpackage;

import java.io.IOException;
import java.util.Random;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* loaded from: KPAH_225.jar:jw.class */
public final class jw extends bb {
    private Vector ak = new Vector();
    private Vector al = new Vector();
    private byte[][] am = {new byte[]{11, 11, 11, 11, 12, 12, 12, 12}, new byte[]{19, 19, 19, 19, 20, 20, 20, 20}, new byte[]{3, 3, 3, 3, 4, 4, 4, 4}, new byte[]{3, 3, 3, 3, 4, 4, 4, 4}};
    private byte[][][] an = {new byte[]{new byte[]{13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 15, 15, 15, 15, 15, 15}, new byte[]{21, 21, 21, 21, 21, 21, 21, 21, 22, 22, 23, 23, 23, 23, 23, 23}, new byte[]{5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 7, 7, 7, 7, 7, 7}, new byte[]{5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 7, 7, 7, 7, 7, 7}}, new byte[]{new byte[]{13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 15, 15, 15, 15, 15, 15}, new byte[]{21, 21, 21, 21, 21, 21, 21, 21, 22, 22, 23, 23, 23, 23, 23, 23}, new byte[]{5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 7, 7, 7, 7, 7, 7}, new byte[]{5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 7, 7, 7, 7, 7, 7}}};
    private byte[][] ao = {new byte[]{10, 10, 10}, new byte[]{18, 18, 18}, new byte[]{2, 2, 2}, new byte[]{2, 2, 2}};
    private byte[][] ap = {new byte[]{8, 8, 8, 8, 8, 9, 9, 9, 9, 9}, new byte[]{16, 16, 16, 16, 16, 17, 17, 17, 17, 17}, new byte[]{0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, new byte[]{0, 0, 0, 0, 0, 1, 1, 1, 1, 1}};
    private byte aq = 0;
    private byte ar = 0;

    static {
        Image imageCreateImage;
        try {
            imageCreateImage = Image.createImage("/m/bosshothanh.png");
        } catch (IOException e) {
            imageCreateImage.printStackTrace();
        }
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
                graphics.drawRegion(yi.T[this.l].a, 0, this.O * yi.T[this.l].f, yi.T[this.l].e, yi.T[this.l].f, this.D == 3 ? 2 : 0, this.cL, this.cM - 20, 3);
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
            graphics.drawRegion(yi.T[this.l].a, 0, 8 * yi.T[this.l].f, yi.T[this.l].e, 35, 0, i - yi.T[this.l].g, -5, 0);
            graphics.drawRegion(yi.A, this.q[this.P] << 4, 0, 16, 16, 0, i - 15, 23, 20);
        } catch (Exception unused) {
        }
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
                if (this.i > this.ap[this.D].length - 1) {
                    this.i = (short) 0;
                }
                this.O = this.ap[this.D][this.i];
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
                if (this.i == this.an[this.ar == 2 ? (byte) 0 : this.ar][this.D].length - 7) {
                    if (this.ar == 0) {
                        for (int i2 = 0; i2 < this.al.size(); i2++) {
                            ap apVar = (ap) this.al.elementAt(i2);
                            abj.b(7, this, apVar, this.cL - 20, this.cM - 50, apVar.J, (byte) 2, 8);
                            abj.b(7, this, apVar, this.cL, this.cM - 30, apVar.J, (byte) 2, 8);
                            abj.b(7, this, apVar, this.cL - 20, this.cM - 10, apVar.J, (byte) 2, 8);
                            apVar.l();
                        }
                    } else if (this.ar == 1) {
                        acv.s.C = 20;
                        abm.a.addElement(new ya(this.e, this.cL, this.cM, true));
                        if (this.e.J != 0 && this.e.J != 2000000) {
                            acv.s.a(new StringBuffer("-").append(this.e.J).toString(), 0, this.e.cL, this.e.cM - 15, -1, -2);
                        }
                    }
                }
                if (this.i > this.an[this.ar == 2 ? (byte) 0 : this.ar][this.D].length - 1) {
                    this.i = (short) 0;
                    this.cW = (byte) 2;
                    break;
                } else {
                    this.O = this.an[this.ar == 2 ? (byte) 0 : this.ar][this.D][this.i];
                    break;
                }
                break;
            case 4:
                this.i = (short) (this.i + 1);
                if (this.i > this.ao[this.D].length - 1) {
                    this.i = (short) 0;
                }
                this.O = this.ao[this.D][this.i];
                break;
            case 5:
                this.O = (byte) 0;
                if (this.aq < 15) {
                    this.aq = (byte) (this.aq + 1);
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
        this.al = vector;
        this.cW = (byte) 3;
        this.k = (short) 0;
        this.j = (short) 0;
        this.i = (short) 0;
        this.ar = b;
        if (b == 1) {
            this.e = (ap) vector.elementAt(0);
        }
    }

    @Override // defpackage.bb
    public final void a(by byVar) {
        super.a(byVar);
    }
}
