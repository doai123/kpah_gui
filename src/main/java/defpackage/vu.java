package defpackage;

/* loaded from: KPAH_225.jar:vu.class */
final class vu implements gj {
    final nu a;
    private final int b;

    vu(nu nuVar, int i) {
        this.a = nuVar;
        this.b = i;
    }

    @Override // defpackage.gj
    public final void a() {
        acv.b("Bạn muốn bỏ vật phẩm này không ?", new vt(this, this.b));
    }
}
