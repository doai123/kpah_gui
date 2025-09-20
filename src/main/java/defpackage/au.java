package defpackage;

/* loaded from: KPAH_225.jar:au.class */
public final class au extends mo {
    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
        }
        if (hwVar.av == 15) {
            hwVar.cW = (byte) 0;
            hwVar.av = (short) 0;
            hwVar.ay = (short) 0;
        } else if (hwVar.av == 12 || hwVar.av == 11) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 7;
        } else if (hwVar.av == 10 || hwVar.av == 9) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 6;
        } else if (hwVar.av == 8 || hwVar.av == 7) {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 5;
        } else {
            if (hwVar.av == 1) {
                abm.a(hwVar.cL + mo.d[hwVar.D], hwVar.cM + mo.e[hwVar.D], 16);
            }
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 4;
        }
        if (hwVar.av == 5) {
            abj.b(0, hwVar, hwVar.ap, hwVar.cL, hwVar.cM - 15, hwVar.aM, hwVar.bB, 1);
        }
        hwVar.av = (short) (hwVar.av + 1);
    }
}
