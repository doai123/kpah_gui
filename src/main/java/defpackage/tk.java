package defpackage;

/* loaded from: KPAH_225.jar:tk.class */
final class tk implements gj {
    private wc a;

    tk(wc wcVar) {
        this.a = wcVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (this.a.c == -1) {
            acv.s.a();
            return;
        }
        this.a.b = this.a.c;
        this.a.c = -1;
        this.a.d = wc.b(this.a).length;
        this.a.f = (this.a.d * this.a.h) - this.a.g;
        this.a.e = (this.a.b * this.a.h) - (this.a.g / 2);
    }
}
