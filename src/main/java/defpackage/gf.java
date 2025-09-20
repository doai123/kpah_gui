package defpackage;

/* loaded from: KPAH_225.jar:gf.class */
public final class gf extends mo {
    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
        }
        mo.e(hwVar);
        if (hwVar.av == 3) {
            if (hwVar.ap != null) {
                if (hwVar.ap.cG == 1) {
                    ((bb) hwVar.ap).a_();
                }
                hwVar.ap.u = 2;
            }
            abm.a(hwVar.ap.cL, hwVar.ap.cM - 10, 3);
            if (hwVar.aM != 2000000) {
                acv.s.a(new StringBuffer("-").append(hwVar.aM).toString(), 0, hwVar.ap.cL, hwVar.ap.cM - 15, -1, -2);
            }
        }
        hwVar.av = (short) (hwVar.av + 1);
    }
}
