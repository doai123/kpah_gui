package defpackage;

/* loaded from: KPAH_225.jar:sq.class */
final class sq implements gj {
    final im a;

    sq(im imVar) {
        this.a = imVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.y.size() < 3) {
            acv.a("Bạn phải ép ít nhất 3 vật phẩm.");
        } else {
            acv.b(new StringBuffer("Bạn phải mất ").append(acv.a(0L)).append("Xu để hợp.").toString(), new ss(this));
        }
    }
}
