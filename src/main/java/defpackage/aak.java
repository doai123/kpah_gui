package defpackage;

/* loaded from: KPAH_225.jar:aak.class */
final class aak implements gj {
    final bq a;

    aak(bq bqVar) {
        this.a = bqVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.e.a.equals("Xóa")) {
            acv.a("Bạn thật sự muốn xóa nhân vật này?", new aaj(this), new aah(this));
        } else if (this.a.e.a.equals("Khôi phục")) {
            acv.a("Bạn muốn khôi phục nhân vật này?", new aaf(this), new aam(this));
        }
    }
}
