package defpackage;

/* loaded from: KPAH_225.jar:re.class */
final class re implements gj {
    final nu a;

    re(nu nuVar) {
        this.a = nuVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.G.size() < 3) {
            acv.a("Bạn phải ép ít nhất 3 vật phẩm.");
        } else {
            acv.b(new StringBuffer("Bạn phải mất ").append(acv.a(this.a.ah)).append("Xu để hợp.").toString(), new qt(this));
        }
    }
}
