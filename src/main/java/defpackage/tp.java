package defpackage;

/* loaded from: KPAH_225.jar:tp.class */
public final class tp extends mo {
    @Override // defpackage.mo
    public final void a(bb bbVar) {
        abj.a(3, bbVar, bbVar.e, bbVar.cL + mo.d[bbVar.D], bbVar.cM + mo.e[bbVar.D], bbVar.ai, (byte) 0);
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
        }
        mo.d(hwVar);
        if (hwVar.av == 3) {
            abj.a(3, hwVar, hwVar.ap, hwVar.cL + mo.d[hwVar.D], hwVar.cM + mo.e[hwVar.D], hwVar.aM, hwVar.bB);
        }
        hwVar.av = (short) (hwVar.av + 1);
    }
}
