package defpackage;

/* loaded from: KPAH_225.jar:kf.class */
final class kf implements gj {
    private km a;

    kf(km kmVar) {
        this.a = kmVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (km.c >= km.b.size() || km.c < 0) {
            return;
        }
        if (((aag) km.b.elementAt(km.c)).b != 1) {
            acv.a("Vui lòng chọn 1 vật phẩm để quay số.");
            return;
        }
        sh.e().a();
        sh.e().b = this.a.a;
        sh.e().a = 90;
        sh.e().c = false;
    }
}
