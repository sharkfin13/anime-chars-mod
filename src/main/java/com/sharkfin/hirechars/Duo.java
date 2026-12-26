package com.sharkfin.hirechars;

/** 連携奥義の組み合わせ (2キャラの組ごとに1つ) */
public enum Duo {
    BOMB("残光ボマー", Chara.GIN, Chara.HAIME),
    CANNON("人間大砲", Chara.HAM, Chara.HAIME),
    STAGE("ステージ上書き", Chara.CHAISU, Chara.HAISE),
    RUSH("分身乱打", Chara.HAM, Chara.GIN),
    PARCEL("超速達便", Chara.CHAISU, Chara.HAM),
    SKETCH("実体化ドカン", Chara.CHAISU, Chara.HAIME),
    COPY("コピペ千人斬り", Chara.CHAISU, Chara.GIN),
    ROBO("ガラクタロボ起動", Chara.HAIME, Chara.HAISE),
    PAUSE("一時停止斬り", Chara.GIN, Chara.HAISE),
    FIGHT("双撃乱舞", Chara.HAM, Chara.HAISE);

    public final String label;
    public final Chara a;
    public final Chara b;

    Duo(String label, Chara a, Chara b) {
        this.label = label;
        this.a = a;
        this.b = b;
    }

    /** 同じキャラ同士には連携がない */
    public static Duo of(Chara x, Chara y) {
        for (Duo d : values()) {
            if ((d.a == x && d.b == y) || (d.a == y && d.b == x)) return d;
        }
        return null;
    }
}
