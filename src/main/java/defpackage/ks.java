package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:ks.class */
public final class ks extends mo {
    private Vector f = new Vector();
    private int g;
    private int h;
    private int i;
    private dn j;

    public ks(int i) {
        this.i = i;
    }

    @Override // defpackage.mo
    public final void a(Vector vector) {
        c(vector);
    }

    @Override // defpackage.mo
    public final void b(Vector vector) {
        c(vector);
    }

    private void c(Vector vector) {
        this.f.removeAllElements();
        for (int i = 0; i < vector.size(); i++) {
            vh vhVarC = acv.s.c(((ap) vector.elementAt(i)).cH);
            if (vhVarC != null) {
                this.f.addElement(vhVarC);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v50, types: [boolean] */
    @Override // defpackage.mo
    public final void a(hw hwVar) {
        hwVar.O = (byte) 4;
        if (hwVar.av == 16) {
            hwVar.cW = (byte) 0;
            hwVar.av = (short) 0;
            hwVar.ay = (short) 0;
        } else if (hwVar.av >= 14 && hwVar.av < 16) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 7;
        } else if (hwVar.av == 13 || hwVar.av == 12) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 6;
        } else if (hwVar.av == 11 || hwVar.av == 10) {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 5;
        } else {
            if (hwVar.av % 2 == 0) {
                this.g = hwVar.cL;
                this.h = hwVar.cM;
                abm.a(hwVar.cL, hwVar.cM - 40, 3);
            }
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 4;
        }
        if (hwVar.av == 9) {
            if (this.j == null) {
                this.j = new dn();
            }
            this.j.b();
            for (int i = 0; i < this.f.size(); i++) {
                vh vhVar = (vh) this.f.elementAt(i);
                this.j.n.addElement(new kt(vhVar.cL, vhVar.cM));
            }
            if (this.j.n.size() > 0) {
                this.j.a(this.j.n, new kt(this.g, this.h - 40), this.i == 4);
                abm.b.addElement(this.j);
            }
            int i2 = 0;
            while (true) {
                Object G_ = i2;
                if (G_ >= this.f.size()) {
                    break;
                }
                try {
                    G_ = ((vh) this.f.elementAt(i2)).g_();
                    if (G_ == 0) {
                        ap apVar = (ap) this.f.elementAt(i2);
                        if (hwVar.aM != 0 && hwVar.aM != 2000000) {
                            acv.s.a(new StringBuffer("-").append(hwVar.aM).toString(), 0, apVar.cL, apVar.cM - 15, 1, -2);
                        }
                        if (hwVar.bB != 0 && hwVar.bB < zp.d.length) {
                            acv.s.a(zp.d[hwVar.bB], 0, apVar.cL, apVar.cM - 15, 2, -2);
                        }
                        apVar.a_();
                    }
                } catch (Exception e) {
                    G_.printStackTrace();
                }
                i2++;
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }
}
