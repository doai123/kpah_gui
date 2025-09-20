package defpackage;

/* loaded from: KPAH_225.jar:sv.class */
final class sv implements gj {
    final im a;

    sv(im imVar) {
        this.a = imVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.c < this.a.w.size()) {
            acv.b("Bạn có muốn mua không ?", new st(this));
        }
    }
}
