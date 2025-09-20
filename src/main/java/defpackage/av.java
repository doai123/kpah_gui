package defpackage;

/* loaded from: KPAH_225.jar:av.class */
public final class av extends mo {
    @Override // defpackage.mo
    public final void a(bb bbVar) {
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
        super.a(hwVar);
        if (hwVar.cW == 0) {
            return;
        }
        mo.b(hwVar);
        if (hwVar.av == 10) {
            abj.b(0, hwVar, hwVar.ap, hwVar.cL, hwVar.cM - 15, hwVar.aM, hwVar.bB, 2);
        }
        hwVar.av = (short) (hwVar.av + 1);
    }
}
