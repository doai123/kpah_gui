package defpackage;

/* loaded from: KPAH_225.jar:vk.class */
final class vk implements gj {
    private final gz a;
    private final int b;
    private final byte c;

    vk(nu nuVar, gz gzVar, int i, byte b) {
        this.a = gzVar;
        this.b = i;
        this.c = b;
    }

    @Override // defpackage.gj
    public final void a() {
        acv.b("Bạn có muốn bỏ hết vật phẩm này không ?", new vn(this, this.a, this.b, this.c));
    }
}
