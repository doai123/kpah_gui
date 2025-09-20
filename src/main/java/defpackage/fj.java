package defpackage;

import java.io.IOException;
import java.util.Vector;

/* loaded from: KPAH_225.jar:fj.class */
final class fj implements gj {
    private ou a;
    private final Vector b;
    private final int c;
    private final Vector d;

    fj(ou ouVar, Vector vector, int i, Vector vector2) {
        this.a = ouVar;
        this.b = vector;
        this.c = i;
        this.d = vector2;
    }

    @Override // defpackage.gj
    public final void a() throws IOException, NumberFormatException {
        go.a().a(hr.r.i, this.b, this.c, this.d, -1);
        this.a.a.w = true;
        this.a.a.x = "Xin chờ";
        hr.E = false;
        acv.a("Xin chờ");
    }
}
