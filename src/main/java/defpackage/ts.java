package defpackage;

/* loaded from: KPAH_225.jar:ts.class */
public final class ts extends mo {
    private int f;
    private byte h;
    private byte i;
    private byte j = 1;
    private int g = 0;

    public ts(int i) {
    }

    @Override // defpackage.mo
    public final void a(int i) {
        this.f = i;
    }

    @Override // defpackage.mo
    public final int a() {
        this.j = (byte) mo.a[this.f];
        return mo.a[this.f];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
        }
        if (hwVar.av == 8) {
            this.h = (byte) 0;
            this.i = (byte) 0;
        }
        mo.d(hwVar);
        if (hwVar.av == 3 && this.g == 0) {
            short[] sArr = {new short[]{90, 315, 225, 270, 315, 225, 90, 315, 225, 315, 225}, new short[]{270, 135, 45, 90, 135, 45, 270, 135, 45, 135, 45}, new short[]{180, 45, 315, 180, 45, 315, 180, 45, 315, 45, 315}, new short[]{0, 135, 225, 0, 135, 225, 0, 135, 225, 135, 225}};
            if (hwVar.D <= mo.d.length - 1 && hwVar.D <= mo.e.length - 1 && hwVar.D <= sArr.length - 1 && this.h <= sArr[hwVar.D].length - 1) {
                abj.a(3, hwVar, hwVar.ap, hwVar.cL + mo.d[hwVar.D], hwVar.cM + mo.e[hwVar.D], hwVar.aM != 2000000 ? hwVar.aM / this.j : hwVar.aM, hwVar.bB, sArr[hwVar.D][this.h]);
            }
            this.h = (byte) (this.h + 1);
            if (this.h < this.j) {
                hwVar.av = (short) 0;
            }
        }
        if (this.i % 2 == 0 && this.g == 1) {
            int i = 1;
            if (this.f < 7 && this.f > 3) {
                i = 2;
            } else if (this.f >= 7) {
                i = 4;
            }
            for (int i2 = 0; i2 < i; i2++) {
                ic icVar = new ic(this, hwVar.ap.cL, hwVar.ap.cM - 200, hwVar.ap);
                if (hwVar.aM != 2000000) {
                    icVar.n = hwVar.aM / this.j;
                } else {
                    icVar.n = hwVar.aM;
                }
                abm.b.addElement(icVar);
                abm.a(hwVar.cL, hwVar.cM - 15, 23);
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
        if (this.g == 1) {
            this.i = (byte) (this.i + 1);
        }
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }
}
