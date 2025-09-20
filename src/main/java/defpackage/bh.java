package defpackage;

/* loaded from: KPAH_225.jar:bh.class */
public final class bh extends mo {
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
        } else if (hwVar.av == 12 || hwVar.av == 11 || hwVar.av == 13 || hwVar.av == 14) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 7;
        } else if (hwVar.av == 10 || hwVar.av == 9) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 6;
        } else if (hwVar.av == 8 || hwVar.av == 7) {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 5;
        } else {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 4;
        }
        if (hwVar.av == 8) {
            if (hwVar.ap != null) {
                if (hwVar.ap.cG == 1) {
                    if (hwVar.bB == 0) {
                        abm.a(hwVar.ap.cL, hwVar.ap.cM - 10, 11);
                        ((bb) hwVar.ap).a((vh) hwVar);
                    } else if (hwVar.bB == 2) {
                        abm.a(hwVar.ap.cL, hwVar.ap.cM - 10, 12);
                        ((bb) hwVar.ap).l();
                    }
                }
                hwVar.ap.u = 2;
            }
            if (hwVar.bB != 1) {
                abm.b(hwVar.ap.cL, hwVar.ap.cM - 10, 13);
            }
            if (hwVar.aM != 0 && hwVar.aM != 2000000) {
                acv.s.a(new StringBuffer("-").append(hwVar.aM).toString(), 0, hwVar.ap.cL, hwVar.ap.cM - 15, -1, -2);
            }
            if (hwVar.bB != 0 && hwVar.bB < zp.d.length) {
                acv.s.a(zp.d[hwVar.bB], 0, hwVar.ap.cL, hwVar.ap.cM - 15, 2, -2);
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }
}
