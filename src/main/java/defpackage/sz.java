package defpackage;

/* loaded from: KPAH_225.jar:sz.class */
final class sz implements gj {
    private im a;

    sz(im imVar) {
        this.a = imVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (acv.s.t.bM != null) {
            if (hw.C()) {
                acv.a(new StringBuffer("Bạn phải mất ").append(0).append(" ").append("xu").append(" để luyện.").toString(), new tc(this), new tb(this));
            } else {
                acv.a(im.v[im.u] != 21 ? "Chưa đặt ngọc" : "Chưa đặt luyện kim dược");
            }
        }
    }
}
