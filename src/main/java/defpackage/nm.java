package defpackage;

/* loaded from: KPAH_225.jar:nm.class */
final class nm implements gj {
    private nu a;
    private final ql b;

    nm(nu nuVar, ql qlVar) {
        this.a = nuVar;
        this.b = qlVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.b.y >= 30 && this.b.y <= nu.L + 5 && this.b.y >= nu.L - 5 && this.b.K == nu.K) {
            if (nu.j(this.a)[2] != null) {
                int i = 0;
                while (true) {
                    if (i >= nu.j(this.a).length) {
                        break;
                    }
                    if (nu.j(this.a)[i] == null) {
                        nu.j(this.a)[i] = this.b;
                        this.a.I.removeElement(this.b);
                        break;
                    }
                    i++;
                }
            } else if (nu.N == this.b.q) {
                nu.j(this.a)[2] = this.b;
                this.a.I.removeElement(this.b);
            }
        } else {
            acv.a("Đồ ép phải cùng màu và chênh lệch +-5 level.");
        }
        this.a.c(1);
    }
}
