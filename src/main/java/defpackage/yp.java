package defpackage;

/* loaded from: KPAH_225.jar:yp.class */
final class yp implements gj {
    private im a;
    private final ql b;

    yp(im imVar, ql qlVar) {
        this.a = imVar;
        this.b = qlVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.b.y >= 30 && this.b.y <= 5 && this.b.y >= -5 && this.b.K == 0) {
            if (im.j(this.a)[2] != null) {
                int i = 0;
                while (true) {
                    if (i >= im.j(this.a).length) {
                        break;
                    }
                    if (im.j(this.a)[i] == null) {
                        im.j(this.a)[i] = this.b;
                        this.a.z.removeElement(this.b);
                        break;
                    }
                    i++;
                }
            } else if (0 == this.b.q) {
                im.j(this.a)[2] = this.b;
                this.a.z.removeElement(this.b);
            }
        } else {
            acv.a("Đồ ép phải cùng màu và chênh lệch +-5 level.");
        }
        this.a.b(1);
    }
}
