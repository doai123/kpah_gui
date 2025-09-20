package defpackage;

/* loaded from: KPAH_225.jar:qg.class */
final class qg implements gj {
    final nu a;

    qg(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (acv.s.t.bM != null) {
            if (hw.C()) {
                acv.a(new StringBuffer("Bạn phải mất ").append(this.a.ah).append(" ").append("xu").append(" để luyện.").toString(), new pv(this), new qb(this));
            } else {
                acv.a(nu.A[nu.z] != 21 ? "Chưa đặt ngọc" : "Chưa đặt luyện kim dược");
            }
        }
    }
}
