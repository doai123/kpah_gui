package defpackage;

/* loaded from: KPAH_225.jar:jf.class */
final class jf implements gj {
    final jg a;
    private final ql b;

    jf(jg jgVar, ql qlVar) {
        this.a = jgVar;
        this.b = qlVar;
    }

    @Override // defpackage.gj
    public final void a() {
        acv.b(new StringBuffer("Bạn có muốn mua ").append(this.b.b().a).append(" với giá ").append(this.b.B).append(" không?").toString(), new ji(this));
    }
}
