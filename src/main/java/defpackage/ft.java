package defpackage;

/* loaded from: KPAH_225.jar:ft.class */
final class ft implements gj {
    private po a;

    ft(po poVar) {
        this.a = poVar;
    }

    @Override // defpackage.gj
    public final void a() {
        if (!po.a(this.a)) {
            acv.a("Bạn chưa bỏ nguyên liệu vào ô!");
        } else {
            if (!po.a(this.a) || this.a.o) {
                return;
            }
            po.b(this.a);
            this.a.i = true;
            this.a.o = true;
        }
    }
}
