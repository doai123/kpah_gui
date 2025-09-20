package defpackage;

/* loaded from: KPAH_225.jar:bn.class */
final class bn implements gj {
    private bj a;

    bn(bj bjVar) {
        this.a = bjVar;
    }

    @Override // defpackage.gj
    public final void a() {
        act.b(this.a.a).removeElementAt(act.a(this.a.a));
        if (act.a(this.a.a) >= act.b(this.a.a).size()) {
            act.a(this.a.a, act.b(this.a.a).size() - 1);
        }
        this.a.a.f();
        act.c(this.a.a);
    }
}
