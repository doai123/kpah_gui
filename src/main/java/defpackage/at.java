package defpackage;

/* loaded from: KPAH_225.jar:at.class */
public final class at extends mo {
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
        if (hwVar.av == 3) {
            abj.b(0, hwVar, hwVar.ap, hwVar.cL, hwVar.cM - 15, hwVar.aM, hwVar.bB, 0);
        }
        hwVar.av = (short) (hwVar.av + 1);
    }
}
