package defpackage;

import java.util.Vector;

/* loaded from: KPAH_225.jar:mn.class */
public final class mn extends mo {
    private Vector g = new Vector();
    private boolean f = false;

    public mn(boolean z) {
    }

    @Override // defpackage.mo
    public final void a(Vector vector) {
        this.g = vector;
    }

    @Override // defpackage.mo
    public final void a(hw hwVar) {
    }

    @Override // defpackage.mo
    public final void a(bb bbVar) {
        if (bbVar.i == 3 && !this.f) {
            for (int i = 0; i < this.g.size(); i++) {
                ap apVar = (ap) this.g.elementAt(i);
                abj.a(7, bbVar, apVar, bbVar.cL + mo.d[bbVar.D], bbVar.cM + mo.e[bbVar.D], apVar.J, (byte) 0);
            }
        }
        bbVar.i = (short) (bbVar.i + 1);
    }
}
