package defpackage;

/* loaded from: KPAH_225.jar:ds.class */
final class ds implements gj {
    private hx a;

    ds(hx hxVar) {
        this.a = hxVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (!this.a.f) {
            this.a.d.a();
            return;
        }
        this.a.f = false;
        this.a.k = this.a.g;
        this.a.c.a();
        this.a.e = new String[]{""};
    }
}
