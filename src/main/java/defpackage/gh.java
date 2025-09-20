package defpackage;

/* loaded from: KPAH_225.jar:gh.class */
public final class gh extends mo {
    private static byte[] f = {0, 20, 20, 0, 0, 20, 20, 20, 20, 20, 20, 20, 20};
    private static byte[] g = {0, 0, 0, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20};
    private static short[][][] h = {new short[]{new short[]{90, 315, 225}, new short[]{90, 315, 225}, new short[]{90, 315, 225}, new short[]{90, 315, 225, 270}, new short[]{90, 315, 225, 270}, new short[]{90, 315, 225, 270, 45}, new short[]{90, 315, 225, 270, 45, 135}, new short[]{90, 315, 225, 270, 45, 135, 180}, new short[]{90, 315, 225, 270, 45, 135, 0}, new short[]{90, 315, 225, 270, 45, 135, 0}, new short[]{90, 315, 225, 270, 45, 135, 0}}, new short[]{new short[]{270, 135, 45}, new short[]{270, 135, 45}, new short[]{270, 135, 45}, new short[]{270, 135, 45, 90}, new short[]{270, 135, 45, 90}, new short[]{270, 135, 45, 90, 315}, new short[]{270, 135, 45, 90, 315, 235}, new short[]{270, 135, 45, 90, 315, 235, 180}, new short[]{270, 135, 45, 90, 315, 235, 0}, new short[]{90, 315, 225, 270, 45, 135, 0}, new short[]{90, 315, 225, 270, 45, 135, 0}}, new short[]{new short[]{180, 45, 315}, new short[]{180, 45, 315}, new short[]{180, 45, 315}, new short[]{180, 45, 315, 0}, new short[]{180, 45, 315, 0}, new short[]{180, 45, 315, 0, 135}, new short[]{180, 45, 315, 0, 135, 225}, new short[]{180, 45, 315, 0, 135, 225, 270}, new short[]{180, 45, 315, 0, 135, 225, 270, 90}, new short[]{90, 315, 225, 270, 45, 135, 0}, new short[]{90, 315, 225, 270, 45, 135, 0}}, new short[]{new short[]{0, 135, 225}, new short[]{0, 135, 225}, new short[]{0, 135, 225}, new short[]{0, 135, 225, 180}, new short[]{0, 135, 225, 180}, new short[]{0, 135, 225, 180, 45}, new short[]{0, 135, 225, 180, 45, 90}, new short[]{0, 135, 225, 180, 45, 90, 270}, new short[]{0, 135, 225, 180, 45, 90, 270, 315}, new short[]{90, 315, 225, 270, 45, 135, 0}, new short[]{90, 315, 225, 270, 45, 135, 0}}};
    private int i;
    private byte k = 1;
    private int l = 0;
    private int j = 0;

    public gh(int i) {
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
        try {
            if (hwVar.cW == 0) {
                return;
            }
            if (hwVar.av == 16) {
                this.l = 0;
            }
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
                    abm.a(hwVar.cL + mo.b[hwVar.D], hwVar.cM + mo.c[hwVar.D], 3);
                    if (this.j == 1) {
                        abm.a(hwVar.cL, hwVar.cM - 15, 24);
                    }
                }
                hwVar.O = (byte) 4;
                hwVar.ay = (short) 4;
            }
            if (hwVar.av == 9 && this.i > 0) {
                if (this.j == 0) {
                    for (int i = 0; i < h[hwVar.D][this.i - 1].length; i++) {
                        abj.a(1, hwVar, hwVar.ap, hwVar.cL + mo.b[hwVar.D] + f[i], hwVar.cM + mo.c[hwVar.D] + g[i], hwVar.aM != 2000000 ? hwVar.aM / this.k : hwVar.aM, hwVar.bB, h[hwVar.D][this.i - 1][i]);
                    }
                } else if (this.j == 1) {
                    if (this.l <= (this.i - 1) / 2) {
                        abj.b(7, hwVar, hwVar.ap, hwVar.cL + mo.b[hwVar.D], hwVar.cM - 25, hwVar.aM != 2000000 ? hwVar.aM / this.k : hwVar.aM, hwVar.bB, 7);
                        abj.b(7, hwVar, hwVar.ap, hwVar.cL + mo.b[hwVar.D] + 10, hwVar.cM - 15, hwVar.aM != 2000000 ? hwVar.aM / this.k : hwVar.aM, hwVar.bB, 7);
                        abj.b(8, hwVar, hwVar.ap, (hwVar.cL + mo.b[hwVar.D]) - 10, hwVar.cM - 55, hwVar.aM != 2000000 ? hwVar.aM / this.k : hwVar.aM, hwVar.bB, 7);
                        abj.b(1, hwVar, hwVar.ap, hwVar.cL + mo.b[hwVar.D] + 20, hwVar.cM - 35, hwVar.aM != 2000000 ? hwVar.aM / this.k : hwVar.aM, hwVar.bB, 7);
                        abj.b(1, hwVar, hwVar.ap, (hwVar.cL + mo.b[hwVar.D]) - 20, hwVar.cM - 45, hwVar.aM != 2000000 ? hwVar.aM / this.k : hwVar.aM, hwVar.bB, 7);
                    }
                    this.l++;
                    if (this.l < this.k) {
                        hwVar.av = (short) 7;
                    }
                }
            }
            hwVar.av = (short) (hwVar.av + 1);
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }
}
