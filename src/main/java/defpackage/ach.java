package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:ach.class */
final class ach implements gj {
    private abj a;
    private final abs b;
    private final short c;
    private final String d;
    private final int e;
    private final abs f;
    private final short g;

    ach(abj abjVar, abs absVar, short s, String str, int i, abs absVar2, short s2) {
        this.a = abjVar;
        this.b = absVar;
        this.c = s;
        this.d = str;
        this.e = i;
        this.f = absVar2;
        this.g = s2;
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [abj, java.lang.Throwable] */
    @Override // defpackage.gj
    public final void a() throws IOException {
        Object r0;
        try {
            this.b.c().writeByte(1);
            this.b.c().writeShort(this.c);
            this.a.G.a.a(this.b);
            this.b.d();
            sc.a(new xz(this.c, this.d, this.e, this.f.b().readByte()));
            this.a.t.cK = this.c;
            this.a.t.cJ = this.g;
            int iAvailable = this.f.b().available();
            while (iAvailable > 0) {
                sc.a(new xz(this.f.b().readShort(), this.f.b().readUTF(), this.f.b().readByte(), this.f.b().readByte()));
            }
            r0 = this.a;
            r0.a(new kk("", "Đã tham gia nhóm"));
        } catch (Exception e) {
            r0.printStackTrace();
        }
        acv.w = null;
    }
}
