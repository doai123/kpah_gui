package defpackage;

import game.GameMidlet;

/* loaded from: KPAH_225.jar:fb.class */
final class fb implements gj {
    private final String a;

    fb(bi biVar, String str) {
        this.a = str;
    }

    @Override // defpackage.gj
    public final void a() throws InterruptedException {
        try {
            GameMidlet.a.platformRequest(this.a);
            Thread.sleep(500L);
        } catch (Exception unused) {
        }
        GameMidlet.a.notifyDestroyed();
    }
}
