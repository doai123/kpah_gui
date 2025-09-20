package defpackage;

/* loaded from: KPAH_225.jar:iq.class */
final class iq implements gj {
    final jh a;
    private final ql b;

    iq(jh jhVar, ql qlVar) {
        this.a = jhVar;
        this.b = qlVar;
    }

    @Override // defpackage.gj
    public final void a() throws NumberFormatException {
        try {
            int i = Integer.parseInt(acv.y.a.e());
            acv.g();
            if (i < 0 || i <= this.b.N || i >= this.b.B) {
                acv.a(new StringBuffer("Giá bid phải lớn hơn ").append(this.b.N).append(" và nhỏ hơn ").append(this.b.B).toString());
            } else {
                acv.b(new StringBuffer("Bạn có muốn đặt bid cho ").append(this.b.b().a).append(" với giá ").append(i).append(" không?").toString(), new is(this, i));
            }
        } catch (Exception unused) {
            acv.g();
            acv.a("Nhập sai,vui lòng chỉ nhập số");
        }
    }
}
