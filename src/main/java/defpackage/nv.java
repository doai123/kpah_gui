package defpackage;

import javax.microedition.lcdui.Graphics;

/* loaded from: KPAH_225.jar:nv.class */
public final class nv extends vh {
    public short a;
    public short d;
    public byte e;
    private byte f;
    public short c = 0;
    public short b = 0;

    public nv() {
        this.cG = (byte) 100;
        this.f = (byte) 0;
    }

    @Override // defpackage.vh
    public final void b() {
        abt abtVarA = abk.a(this.a);
        if (abtVarA != null) {
            this.f = (byte) (this.f + 1);
            if (this.f < abtVarA.a.length) {
                return;
            }
        }
        i();
    }

    @Override // defpackage.vh
    public final void a(Graphics graphics) {
        ad adVar;
        vh vhVarC;
        abt abtVarA = abk.a(this.a);
        if (abtVarA != null) {
            if (this.e == 0 && (vhVarC = acv.s.c(this.d)) != null) {
                this.cL = (short) (vhVarC.cL + this.b);
                this.cM = (short) (vhVarC.cM + this.c);
            }
            short s = this.cL;
            short s2 = this.cM;
            uq uqVar = abtVarA.d[abtVarA.a[this.f]];
            for (int i = 0; i < uqVar.a.length; i++) {
                byte b = uqVar.c[i];
                int i2 = 0;
                while (true) {
                    if (i2 >= abtVarA.b.length) {
                        adVar = null;
                        break;
                    } else {
                        if (abtVarA.b[i2].c == b) {
                            adVar = abtVarA.b[i2];
                            break;
                        }
                        i2++;
                    }
                }
                ad adVar2 = adVar;
                graphics.drawRegion(abtVarA.c, adVar2.d, adVar2.e, adVar2.a, adVar2.b, 0, s + uqVar.a[i], s2 + uqVar.b[i], 0);
            }
        }
    }

    private void i() {
        acv.s.o.removeElement(this);
    }

    @Override // defpackage.vh
    public final void a(short s, short s2) {
    }
}
