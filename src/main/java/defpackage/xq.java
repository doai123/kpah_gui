package defpackage;

/* loaded from: KPAH_225.jar:xq.class */
public final class xq extends mo {
    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
        }
        if (hwVar.av == 8) {
            hwVar.cW = (byte) 0;
            hwVar.av = (short) 0;
            hwVar.ay = (short) 0;
        } else if (hwVar.av == 7 || hwVar.av == 6) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 7;
        } else if (hwVar.av == 5 || hwVar.av == 4) {
            hwVar.O = (byte) 5;
            hwVar.ay = (short) 6;
        } else if (hwVar.av == 3 || hwVar.av == 2) {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 5;
        } else {
            hwVar.O = (byte) 4;
            hwVar.ay = (short) 4;
        }
        if (hwVar.av == 3 && hwVar.ap != null) {
            if (hwVar.ap.cG == 1) {
                if (hwVar.bB == 0) {
                    abm.a(hwVar.ap.cL, hwVar.ap.cM - 10, 11);
                    ((bb) hwVar.ap).a_();
                } else if (hwVar.bB == 2) {
                    abm.a(hwVar.ap.cL, hwVar.ap.cM - 10, 12);
                    ((bb) hwVar.ap).l();
                }
            }
            hwVar.ap.u = 2;
            if (hwVar.aM != 0 && hwVar.aM != 2000000) {
                acv.s.a(new StringBuffer("-").append(hwVar.aM).toString(), 0, hwVar.ap.cL, hwVar.ap.cM - 15, -1, -2);
                abm.a(hwVar.ap.cL, hwVar.ap.cM - 20, 15);
            }
            if (hwVar.bB != 0 && hwVar.bB < zp.d.length) {
                acv.s.a(zp.d[hwVar.bB], 0, hwVar.ap.cL, hwVar.ap.cM - 15, 2, -2);
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }
}
