package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:abx.class */
final class abx implements gj {
    private abj a;
    private final int b;
    private final String c;
    private final bz d;
    private final bz e;

    abx(abj abjVar, int i, String str, bz bzVar, bz bzVar2) {
        this.a = abjVar;
        this.b = i;
        this.c = str;
        this.d = bzVar;
        this.e = bzVar2;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        this.a.G.a(this.b, this.c, this.d.e().trim(), this.e.e().trim());
        acv.a("Đã gửi thông tin nạp");
    }
}
