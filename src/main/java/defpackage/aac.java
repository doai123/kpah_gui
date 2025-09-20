package defpackage;

/* loaded from: KPAH_225.jar:aac.class */
final class aac implements gj {
    final aaa a;

    aac(aaa aaaVar) {
        this.a = aaaVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.b < 0 || this.a.b >= this.a.a.size()) {
            acv.a("Chọn sai. Vui lòng chọn lại");
        } else {
            acv.b("Bạn có muốn mua số này không ?", new aad(this));
        }
    }
}
