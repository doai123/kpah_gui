package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:abk.class */
public final class abk {
    public short a;
    public short b;
    public short c;
    public short d;
    public short e;
    public short f;
    public short g = 0;
    private short n;
    private short o;
    public short h;
    public byte i;
    public byte j;
    public short[] k;
    public short[] l;
    public static Vector m = new Vector();

    public final void a() {
        if (a(this.a) == null) {
            return;
        }
        if (this.i == 0) {
            vh vhVarC = acv.s.c(this.h);
            this.e = vhVarC.cL;
            this.f = vhVarC.cM;
        }
        if (this.g == this.c) {
            this.g = (short) 0;
            nv nvVar = new nv();
            nvVar.a = this.a;
            nvVar.d = this.h;
            nvVar.e = this.i;
            switch (this.j) {
                case 0:
                    nvVar.cL = this.e;
                    nvVar.cM = this.f;
                    break;
                case 1:
                    int iM = yi.m(this.d);
                    int iM2 = yi.m(360);
                    int iB = (iM * yg.b(yg.c(iM2))) >> 10;
                    int i = (-(iM * yg.a(yg.c(iM2)))) >> 10;
                    nvVar.cL = this.e;
                    nvVar.cM = this.f;
                    nvVar.b = (short) iB;
                    nvVar.c = (short) i;
                    break;
                case 2:
                    nvVar.cL = this.e;
                    nvVar.cM = this.f;
                    if (this.i != 0) {
                        nvVar.cL = (short) (nvVar.cL + this.k[this.o]);
                        nvVar.cM = (short) (nvVar.cM + this.l[this.o]);
                        break;
                    } else {
                        nvVar.b = this.k[this.o];
                        nvVar.c = this.l[this.o];
                        break;
                    }
            }
            this.n = (short) (this.n + 1);
            this.o = (short) (this.o + 1);
            if (this.k != null && this.o >= this.k.length) {
                this.o = (short) 0;
            }
            if (this.b != -1 && this.n >= this.b) {
                abj.ap.removeElement(this);
            }
            switch (this.i) {
                case 0:
                case 1:
                    acv.s.o.addElement(nvVar);
                    break;
            }
        }
        this.g = (short) (this.g + 1);
    }

    public static abt a(short s) {
        for (int i = 0; i < m.size(); i++) {
            abt abtVar = (abt) m.elementAt(i);
            if (abtVar.e == s) {
                return abtVar;
            }
        }
        return null;
    }
}
