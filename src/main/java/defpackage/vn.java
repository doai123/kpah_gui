package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:vn.class */
final class vn implements gj {
    private final gz a;
    private final int b;
    private final byte c;

    vn(vk vkVar, gz gzVar, int i, byte b) {
        this.a = gzVar;
        this.b = i;
        this.c = b;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        go.a().a(this.a.a, this.b, this.c);
        acv.g();
    }
}
