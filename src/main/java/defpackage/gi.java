package defpackage;

/* loaded from: KPAH_225.jar:gi.class */
public final class gi extends mo {
    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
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
            }
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 4;
        }
        if (hwVar.av == 9) {
            abj.a(1, hwVar, hwVar.ap, hwVar.cL + mo.b[hwVar.D], hwVar.cM + mo.c[hwVar.D], hwVar.aM, hwVar.bB);
        }
        hwVar.av = (short) (hwVar.av + 1);
    }
}
