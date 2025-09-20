package defpackage;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:xr.class */
public final class xr extends di {
    private Vector n;
    private hw o;
    private int p;
    private int q = 1;
    private int r;
    private int s;

    public xr(Vector vector, hw hwVar) {
        this.p = 12;
        this.n = vector;
        this.p = 12;
        this.o = hwVar;
        for (int i = 0; i < this.n.size(); i++) {
            ap apVar = (ap) this.n.elementAt(i);
            if (apVar instanceof bb) {
                ((bb) apVar).cW = (byte) 3;
            } else if (apVar instanceof hw) {
                ((hw) apVar).cW = (byte) 2;
            }
        }
    }

    @Override // defpackage.di
    public final void a() {
        this.r++;
        if (this.s > 6 && this.p == 0) {
            this.q = -1;
        }
        if (this.q == -1 && this.p != 11) {
            this.p++;
        }
        if (this.p > 0 && this.q == 1) {
            this.p--;
        }
        if (this.q == -1 && this.p == 11) {
            for (int i = 0; i < this.n.size(); i++) {
                ap apVar = (ap) this.n.elementAt(i);
                if (apVar instanceof bb) {
                    ((bb) apVar).cW = (byte) 0;
                } else if (apVar instanceof hw) {
                    ((hw) apVar).cW = (byte) 0;
                }
            }
            abm.b.removeElement(this);
        }
        for (int i2 = 0; i2 < this.n.size(); i2++) {
            ap apVar2 = (ap) this.n.elementAt(i2);
            apVar2.H = (short) (apVar2.H - (this.p * this.q));
        }
        if (this.p == 0 && this.q == 1 && this.r % 3 == 0) {
            if (this.s <= 3) {
                for (int i3 = 0; i3 < this.n.size(); i3++) {
                    abj.b(0, this.o, (ap) this.n.elementAt(i3), this.o.cL, this.o.cM - 15, this.o.aM, this.o.bB, 1);
                }
            }
            this.s++;
        }
    }

    @Override // defpackage.di
    public final void a(Graphics graphics) {
    }
}
