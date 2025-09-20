package defpackage;

/* loaded from: KPAH_225.jar:rs.class */
final class rs implements gj {
    private ru a;
    private final int b;
    private final int c;

    rs(ru ruVar, int i, int i2) {
        this.a = ruVar;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.gj
    public final void a() throws NumberFormatException {
        try {
            int i = Integer.parseInt(acv.y.a.e());
            if (i < 0) {
                acv.a("Không được nhập số âm.");
                return;
            }
            if (i > 120) {
                acv.a("Chỉ được mua nhiều nhất 120 đơn vị một lần.");
                return;
            }
            ql qlVar = (ql) this.a.a.r.elementAt(this.b);
            qlVar.j = (short) (qlVar.j + i);
            acv.s.t.bs -= this.c;
            acv.g();
            this.a.a.C = 0;
            this.a.a.s();
            nu.a(this.a.a, qlVar.d(), (this.a.a.d % this.a.a.e) * 18, (this.a.a.d / this.a.a.e) * 18);
        } catch (Exception unused) {
            acv.a("Không được nhập chữ");
        }
    }
}
