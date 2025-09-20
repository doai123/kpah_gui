package defpackage;

/* loaded from: KPAH_225.jar:lx.class */
final class lx implements gj {
    final abj a;

    lx(abj abjVar) {
        this.a = abjVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.u != null) {
            vo voVar = (vo) this.a.u;
            if (voVar.a != null) {
                acv.b("Bạn có muốn nhổ bỏ cây này không? ", new lz(this, voVar));
            }
        }
    }
}
