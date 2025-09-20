package defpackage;

/* loaded from: KPAH_225.jar:ea.class */
final class ea implements gj {
    private po a;

    ea(po poVar) {
        this.a = poVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (!this.a.e) {
            this.a.e();
            this.a.c.a();
            return;
        }
        this.a.e = false;
        this.a.k = this.a.s;
        this.a.a.a();
        this.a.d = new String[]{""};
        if (this.a.f == 5) {
            this.a.j = this.a.t;
        } else if (this.a.f == 6) {
            this.a.j = this.a.u;
        }
    }
}
