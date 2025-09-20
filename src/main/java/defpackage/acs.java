package defpackage;

import java.io.IOException;

/* loaded from: KPAH_225.jar:acs.class */
final class acs implements gj {
    private abj a;
    private final int b;
    private final byte[] c;

    acs(abj abjVar, int i, byte[] bArr) {
        this.a = abjVar;
        this.b = i;
        this.c = bArr;
    }

    @Override // defpackage.gj
    public final void a() throws IOException {
        this.a.c(this.b, this.c[this.c.length - 1], this.c[this.c.length - 2]);
    }
}
