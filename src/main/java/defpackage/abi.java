package defpackage;

import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:abi.class */
public final class abi extends bb {
    private int an;
    private int ao;
    private int ap;
    private boolean ar;
    private static byte[] as = {0, 1, 2, 2};
    private int ak = 0;
    private int al = 1;
    private int am = 0;
    private boolean aq = false;

    public abi() {
        this.x = 0;
    }

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void a(Graphics graphics) {
        if (!this.S) {
            graphics.drawImage(yi.j, this.cL, this.cM, 3);
            if (this.U != null) {
                for (int i = 0; i < this.U.size(); i++) {
                    ((acc) this.U.elementAt(i)).b(graphics, this.cL, this.cM);
                }
            }
            if (yi.T[this.l].a != null) {
                graphics.drawRegion(yi.T[this.l].a, 0, as[this.D] * 31, 20, 31, this.D == 3 ? 2 : 0, this.cL + this.B, (this.cM - this.an) + this.x + this.C + this.H, 33);
                if (this.ar) {
                    graphics.drawRegion(yi.f(33), 0, ((11 - this.ap) / 3) * 14, 14, 14, 0, this.cL + (((10 * (this.ap / 3)) * yg.b(this.ao)) >> 10), (this.cM + ((-((10 * (this.ap / 3)) * yg.a(this.ao))) >> 10)) - 25, 3);
                }
                if (this.T != null) {
                    for (int i2 = 0; i2 < this.T.size(); i2++) {
                        ((acc) this.T.elementAt(i2)).b(graphics, this.cL, this.cM);
                    }
                }
            }
        }
        super.b(graphics);
    }

    @Override // defpackage.bb, defpackage.ap, defpackage.vh
    public final void b() throws IOException, NumberFormatException {
        super.b();
        if (this.am == 0) {
            this.an += this.ak;
            this.ak += this.al << 1;
            if (yg.d(this.ak) > 4) {
                this.al = -this.al;
            }
            if (this.ak == 0 && this.al == 1) {
                this.am = 8;
            }
        }
        if (this.am > 0 && !this.aq) {
            this.am--;
        }
        if (this.cL == this.g && this.cM == this.h) {
            this.aq = true;
        } else {
            this.aq = false;
        }
        if (this.S || !this.ar) {
            return;
        }
        this.ap++;
        if (this.ap >= 12) {
            this.ar = false;
            this.ap = 0;
        }
    }

    @Override // defpackage.bb
    public final void v() {
        if (h() && this.am == 0) {
            super.v();
        }
    }

    @Override // defpackage.bb
    public final void a(Vector vector, byte b) {
        if (this.ar) {
            return;
        }
        ap apVar = (ap) vector.elementAt(0);
        this.ar = true;
        this.ap = 0;
        this.ao = yg.a(apVar.cL - this.cL, -(apVar.cM - this.cM));
        if (vector.size() > 0) {
            for (int i = 0; i < vector.size(); i++) {
                ap apVar2 = (ap) vector.elementAt(i);
                if (apVar2 != null) {
                    int i2 = apVar2.v;
                    apVar2.l();
                    acv.s.a(new StringBuffer("-").append(i2).toString(), 0, apVar2.cL, (apVar2.cM + apVar2.H) - 15, 1, -2);
                }
            }
        }
    }
}
