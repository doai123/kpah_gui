package defpackage;

/* loaded from: KPAH_225.jar:ey.class */
final class ey implements gj {
    final abj a;
    private final short[] b;
    private final int c;

    ey(abj abjVar, short[] sArr, int i) {
        this.a = abjVar;
        this.b = sArr;
        this.c = i;
    }

    @Override // defpackage.gj
    public final void a() {
        acv.y.a("Tên bang hội của bạn", new eu(this, this.b, this.c), 0, 25, true);
        acv.w = acv.y;
    }
}
