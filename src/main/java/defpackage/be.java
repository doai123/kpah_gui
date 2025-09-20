package defpackage;

/* loaded from: KPAH_225.jar:be.class */
public final class be extends mo {
    private int f;
    private int i;
    private byte h = 1;
    private int g = 0;

    public be(int i) {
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
        if (hwVar.av == 20) {
            this.i = 0;
        }
        a(hwVar, true, this.h, this.g);
        if (hwVar.av == 13) {
            if (hwVar.ap != null && this.g == 0) {
                this.i++;
                if (this.i < this.h) {
                    hwVar.av = (short) 10;
                }
            }
            if (this.g == 1) {
                abm.b.addElement(new ew(hwVar.ap.cL, hwVar.ap.cM - 200, hwVar.ap));
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }
}
