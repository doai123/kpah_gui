package defpackage;

/* loaded from: KPAH_225.jar:mw.class */
final class mw implements gj {
    final na a;

    mw(na naVar) {
        this.a = naVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.b.size() == 0) {
            acv.a("Danh sách trống");
        } else {
            acv.b("Bạn có muốn xóa người này không ?", new lp(this));
        }
    }
}
