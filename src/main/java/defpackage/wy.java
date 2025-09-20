package defpackage;

/* loaded from: KPAH_225.jar:wy.class */
final class wy implements gj {
    final wx a;
    private final xv b;
    private final xv c;
    private final int d;

    wy(wx wxVar, xv xvVar, xv xvVar2, int i) {
        this.a = wxVar;
        this.b = xvVar;
        this.c = xvVar2;
        this.d = i;
    }

    @Override // defpackage.gj
    public final void a() throws NumberFormatException {
        try {
            int i = Integer.parseInt(acv.y.a.e());
            if (i < 0) {
                return;
            }
            if ((this.b.p != 0 || this.b.r * i <= acv.s.t.bs) && (this.b.p != 1 || this.b.r * i <= acv.s.t.aW)) {
                acv.b(new StringBuffer("Bạn có muốn mua ").append(i).append(" ").append(this.b.j).append(", Giá: ").append(this.b.r * i).append(this.b.p == 0 ? "$" : "lượng").append(" không?").toString(), new xf(this, this.c, this.d, i, this.b));
            } else {
                im.a(this.a.a, "Hết tiền", (this.a.a.c % this.a.a.d) * 18, (this.a.a.c / this.a.a.d) * 18);
            }
        } catch (Exception unused) {
            acv.a("Chỉ được nhập số.");
        }
    }
}
