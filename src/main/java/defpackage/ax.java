package defpackage;

/* loaded from: KPAH_225.jar:ax.class */
public final class ax extends mo {
    private int f;
    private byte h = 1;
    private int i = 0;
    private int g = 0;

    public ax(int i) {
    }

    @Override // defpackage.mo
    public final void a(int i) {
        this.f = i;
    }

    @Override // defpackage.mo
    public final int a() {
        this.h = (byte) mo.a[this.f];
        return mo.a[this.f];
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
        }
        if (hwVar.av == 15) {
            this.i = 0;
        }
        mo.b(hwVar);
        if (hwVar.av == 10) {
            if (this.g == 0) {
                abj.b(0, hwVar, hwVar.ap, hwVar.cL, hwVar.cM - 15, hwVar.aM != 2000000 ? hwVar.aM / this.h : hwVar.aM, hwVar.bB, 2);
                this.i++;
                if (this.i < this.h) {
                    hwVar.av = (short) 7;
                }
            } else {
                acv.s.a(hwVar, hwVar.ap, hwVar.D == 3 ? 10 : -10, -22, hwVar.D, hwVar.aM != 2000000 ? hwVar.aM / this.h : hwVar.aM, 1);
                abm.a(hwVar.ap.cL, hwVar.ap.cM - 15, 32);
                abm.a(hwVar.ap.cL, hwVar.ap.cM - 10, 9);
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }
}
