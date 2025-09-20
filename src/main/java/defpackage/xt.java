package defpackage;

/* loaded from: KPAH_225.jar:xt.class */
public final class xt extends mo {
    private int i;
    private byte l;
    private static byte[] g = {0, 20, 20, 0, 0, 20, 20, 20, 20};
    private static byte[] h = {0, 0, 0, 20, 20, 20, 20, 20, 20};
    public static short[][] f = {new short[]{90, 315, 225, 270, 315, 225, 90, 315, 225, 315, 225, 225}, new short[]{270, 135, 45, 90, 135, 45, 270, 135, 45, 135, 45, 45}, new short[]{180, 45, 315, 180, 45, 315, 180, 45, 315, 45, 315, 315}, new short[]{0, 135, 225, 0, 135, 225, 0, 135, 225, 135, 225, 225}};
    private byte k = 1;
    private int j = 0;

    public xt(int i) {
    }

    @Override // defpackage.mo
    public final void a(int i) {
        this.i = i;
    }

    @Override // defpackage.mo
    public final int a() {
        this.k = (byte) mo.a[this.i];
        return mo.a[this.i];
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
        }
        if (hwVar.av == 16) {
            this.l = (byte) 0;
        }
        mo.c(hwVar);
        if (hwVar.av == 9) {
            try {
                if (this.j == 0) {
                    abj.a(4, hwVar, hwVar.ap, hwVar.cL + mo.d[hwVar.D] + g[this.l], hwVar.cM + mo.e[hwVar.D] + h[this.l], hwVar.aM != 2000000 ? hwVar.aM / this.k : hwVar.aM, hwVar.bB, f[hwVar.D][this.l]);
                    this.l = (byte) (this.l + 1);
                    if (this.l < this.k) {
                        hwVar.av = (short) 8;
                    }
                } else {
                    kc kcVar = new kc(hwVar.cL, hwVar.cM + 30, hwVar.ap, 2, true);
                    if (this.i <= 0 || this.i >= 7) {
                        kcVar.o = true;
                    } else {
                        kcVar.o = false;
                    }
                    if (hwVar.aM != 0 && hwVar.aM != 2000000) {
                        kcVar.n[0] = new StringBuffer("-").append(hwVar.aM).toString();
                    }
                    if (hwVar.bB != 0 && hwVar.bB < zp.d.length) {
                        kcVar.n[1] = zp.d[hwVar.bB];
                    }
                    abm.b.addElement(kcVar);
                }
            } catch (Exception unused) {
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }
}
