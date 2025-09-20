package defpackage;

import game.GameMidlet;

/* loaded from: KPAH_225.jar:abp.class */
final class abp implements gj {
    private final String a;
    private final String b;

    abp(abj abjVar, String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.gj
    public final void a() {
        GameMidlet.a(this.a, new StringBuffer("sms://").append(this.b).toString(), new abq(this), new abr(this));
    }
}
