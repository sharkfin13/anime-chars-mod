package com.sharkfin.hirechars.client;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.PlayerEntityModel;

import java.util.HashMap;
import java.util.Map;

/** 能力ごとの体の動き (番号 = キャラ×4 + スキル) */
public final class Poses {
    private record Move(int millis, float[][] frames) {
    }

    private record Playing(int pose, long start) {
    }

    private static final Map<Integer, Playing> PLAYING = new HashMap<>();

    // 1行 = 時間, 右腕xyz, 左腕xyz, 頭x, 頭y, 体y, 右脚x, 左脚x, 脚の開き
    private static final Move[] MOVES = {
            // パレット一筆: 体をひねって大きく筆を払う
            new Move(500, new float[][]{
                    {0f, -2.8f, -1.1f, 0.2f, 0.4f, 0f, -0.6f, 0f, 0f, -0.5f, 0f, 0f, 0f},
                    {0.35f, -2.6f, -1f, 0.2f, 0.4f, 0f, -0.6f, 0f, 0f, -0.6f, 0f, 0f, 0f},
                    {0.7f, -0.5f, 1f, 0.1f, 0.6f, 0f, -0.9f, 0f, 0f, 0.6f, -0.3f, 0.3f, 0f},
                    {1f, -0.3f, 1.1f, 0f, 0.3f, 0f, -0.4f, 0f, 0f, 0.4f, 0f, 0f, 0f}}),
            // 切り取り: 両手で枠を作って引き広げる
            new Move(700, new float[][]{
                    {0f, -1.6f, -0.6f, 0f, -1.6f, 0.6f, 0f, 0f, 0f, 0f, 0f, 0f, 0f},
                    {0.3f, -1.6f, -0.5f, 0f, -1.6f, 0.5f, 0f, 0.15f, 0f, 0f, 0f, 0f, 0f},
                    {0.75f, -2.3f, 0.6f, 0f, -0.9f, -0.6f, 0f, 0f, 0f, 0f, 0f, 0f, 0f},
                    {1f, -2.3f, 0.6f, 0f, -0.9f, -0.6f, 0f, 0f, 0f, 0f, 0f, 0f, 0f}}),
            // コピー&ペースト: 左手で取って右手で貼り付ける
            new Move(800, new float[][]{
                    {0f, 0f, 0f, 0f, -1.6f, 0.2f, 0f, 0f, 0.3f, 0f, 0f, 0f, 0f},
                    {0.3f, 0f, 0f, 0f, -1f, 0.9f, 0f, 0f, 0.4f, 0.3f, 0f, 0f, 0f},
                    {0.55f, -2.8f, 0f, 0f, -1f, 0.9f, 0f, 0f, 0f, -0.2f, 0f, 0f, 0f},
                    {0.75f, -0.9f, -0.2f, 0f, 0f, 0f, -0.3f, 0.35f, -0.2f, -0.3f, 0f, 0f, 0f},
                    {1f, -0.9f, -0.2f, 0f, 0f, 0f, -0.3f, 0.35f, -0.2f, 0f, 0f, 0f, 0f}}),
            // 虹色ガチャ: ハンドルを回して両手を上げて喜ぶ
            new Move(1800, new float[][]{
                    {0f, -1f, -0.4f, 0f, 0f, 0f, 0f, 0.4f, 0f, 0f, 0f, 0f, 0f},
                    {0.12f, -1.6f, -0.4f, 0f, 0f, 0f, 0f, 0.4f, 0f, 0f, 0f, 0f, 0f},
                    {0.24f, -1.2f, 0.2f, 0f, 0f, 0f, 0f, 0.4f, 0f, 0f, 0f, 0f, 0f},
                    {0.36f, -0.6f, -0.3f, 0f, 0f, 0f, 0f, 0.4f, 0f, 0f, 0f, 0f, 0f},
                    {0.48f, -1.4f, -0.5f, 0f, 0f, 0f, 0f, 0.4f, 0f, 0f, 0f, 0f, 0f},
                    {0.62f, -0.5f, 0f, 0f, -0.5f, 0f, 0f, 0.5f, 0f, 0f, -0.2f, 0.2f, 0f},
                    {0.75f, -2.9f, 0f, 0.45f, -2.9f, 0f, -0.45f, -0.5f, 0f, 0f, 0f, 0f, 0.2f},
                    {1f, -2.9f, 0f, 0.45f, -2.9f, 0f, -0.45f, -0.5f, 0f, 0f, 0f, 0f, 0.2f}}),
            // 猛ダッシュタックル: 肩から突っ込む
            new Move(750, new float[][]{
                    {0f, -0.9f, -0.9f, 0f, 1f, 0f, -0.3f, 0.3f, -0.4f, 0.7f, -1f, 1f, 0f},
                    {0.25f, -0.9f, -0.9f, 0f, 1f, 0f, -0.3f, 0.3f, -0.4f, 0.7f, 1f, -1f, 0f},
                    {0.5f, -0.9f, -0.9f, 0f, 1f, 0f, -0.3f, 0.3f, -0.4f, 0.7f, -1f, 1f, 0f},
                    {0.75f, -0.9f, -0.9f, 0f, 1f, 0f, -0.3f, 0.3f, -0.4f, 0.7f, 1f, -1f, 0f},
                    {1f, -1.4f, -0.5f, 0f, 0.4f, 0f, -0.3f, 0f, 0f, 0.4f, 0f, 0f, 0f}}),
            // 段ボールガード: 箱をかぶって頭を抱え込む
            new Move(1200, new float[][]{
                    {0f, -3f, 0f, 0f, -3f, 0f, 0f, 0f, 0f, 0f, 0f, 0f, 0f},
                    {0.2f, -2.7f, -0.6f, 0f, -2.7f, 0.6f, 0f, 0.55f, 0f, 0f, 0f, 0f, 0.3f},
                    {1f, -2.7f, -0.6f, 0f, -2.7f, 0.6f, 0f, 0.55f, 0f, 0f, 0f, 0f, 0.3f}}),
            // 話をきかない: 耳をふさいで首を振る
            new Move(1400, new float[][]{
                    {0f, -2.5f, -0.35f, 0.65f, -2.5f, 0.35f, -0.65f, 0.2f, -0.6f, 0f, 0f, 0f, 0f},
                    {0.2f, -2.5f, -0.35f, 0.65f, -2.5f, 0.35f, -0.65f, 0.2f, 0.6f, 0f, 0f, 0f, 0f},
                    {0.4f, -2.5f, -0.35f, 0.65f, -2.5f, 0.35f, -0.65f, 0.2f, -0.6f, 0f, 0f, 0f, 0f},
                    {0.6f, -2.5f, -0.35f, 0.65f, -2.5f, 0.35f, -0.65f, 0.2f, 0.6f, 0f, 0f, 0f, 0f},
                    {0.8f, -2.5f, -0.35f, 0.65f, -2.5f, 0.35f, -0.65f, 0.2f, -0.6f, 0f, 0f, 0f, 0f},
                    {1f, -2.5f, -0.35f, 0.65f, -2.5f, 0.35f, -0.65f, -0.15f, 0.8f, 0f, 0f, 0f, 0f}}),
            // 赤オーラ全開: 力をためて天に向かって吠える
            new Move(1700, new float[][]{
                    {0f, -0.6f, -0.5f, 0.5f, -0.6f, 0.5f, -0.5f, 0.5f, 0f, 0f, 0f, 0f, 0.25f},
                    {0.35f, 0.3f, 0f, 0.8f, 0.3f, 0f, -0.8f, 0.6f, 0f, 0f, 0f, 0f, 0.4f},
                    {0.5f, -0.4f, 0f, 2.1f, -0.4f, 0f, -2.1f, -0.8f, 0f, 0f, 0f, 0f, 0.4f},
                    {1f, -0.4f, 0f, 2f, -0.4f, 0f, -2f, -0.8f, 0f, 0f, 0f, 0f, 0.4f}}),
            // おもしろ爆弾: 大きく振りかぶって投げる
            new Move(600, new float[][]{
                    {0f, -3.4f, 0f, 0.3f, -1.4f, 0.3f, 0f, 0f, 0f, -0.5f, 0f, -0.5f, 0f},
                    {0.35f, -3.6f, 0f, 0.3f, -1.5f, 0.3f, 0f, 0f, 0f, -0.6f, 0f, -0.7f, 0f},
                    {0.65f, -0.6f, 0.2f, 0f, 0.5f, 0f, -0.3f, 0f, 0f, 0.5f, 0.5f, -0.3f, 0f},
                    {1f, -0.1f, 0.2f, 0f, 0.3f, 0f, -0.2f, 0f, 0f, 0.4f, 0f, 0f, 0f}}),
            // 爆発ジャンプ: 片手を突き上げて飛ぶ
            new Move(900, new float[][]{
                    {0f, 0.8f, 0f, 0.3f, 0.8f, 0f, -0.3f, 0.4f, 0f, 0f, -0.6f, -0.6f, 0f},
                    {0.2f, -3.1f, 0f, 0f, 0.5f, 0f, -0.3f, -0.6f, 0f, 0f, 0.1f, 0.6f, 0f},
                    {1f, -3.1f, 0f, 0f, 0.5f, 0f, -0.3f, -0.6f, 0f, 0f, 0.1f, 0.6f, 0f}}),
            // ヘンテコ発明: カチャカチャ組み立てて掲げる
            new Move(1100, new float[][]{
                    {0f, -1.1f, -0.5f, 0f, -1.1f, 0.5f, 0f, 0.5f, 0f, 0f, 0f, 0f, 0f},
                    {0.12f, -1.4f, -0.5f, 0f, -0.9f, 0.5f, 0f, 0.5f, 0f, 0f, 0f, 0f, 0f},
                    {0.24f, -0.9f, -0.5f, 0f, -1.4f, 0.5f, 0f, 0.5f, 0f, 0f, 0f, 0f, 0f},
                    {0.36f, -1.4f, -0.5f, 0f, -0.9f, 0.5f, 0f, 0.5f, 0f, 0f, 0f, 0f, 0f},
                    {0.55f, -2.9f, 0f, 0.2f, 0.2f, 0f, -0.9f, -0.3f, 0.2f, 0f, 0f, 0f, 0.15f},
                    {1f, -2.9f, 0f, 0.2f, 0.2f, 0f, -0.9f, -0.3f, 0.2f, 0f, 0f, 0f, 0.15f}}),
            // 大失敗大爆発: ボタンを押して、慌てて暴れる
            new Move(2600, new float[][]{
                    {0f, -2.4f, 0f, 0f, -1.2f, 0.5f, 0f, 0.3f, 0f, 0f, 0f, 0f, 0f},
                    {0.1f, -1f, -0.6f, 0f, -1.2f, 0.5f, 0f, 0.4f, 0f, 0f, 0f, 0f, 0f},
                    {0.3f, -1f, -0.6f, 0f, -1.2f, 0.5f, 0f, 0.4f, -0.5f, 0f, 0f, 0f, 0f},
                    {0.45f, -2.9f, 0f, 0.9f, -0.4f, 0f, -0.5f, 0f, 0.6f, 0f, -0.5f, 0.5f, 0f},
                    {0.55f, -0.4f, 0f, 0.5f, -2.9f, 0f, -0.9f, 0f, -0.6f, 0f, 0.5f, -0.5f, 0f},
                    {0.66f, -2.9f, 0f, 0.9f, -2.9f, 0f, -0.9f, -0.5f, 0f, 0f, 0f, 0f, 0.5f},
                    {1f, -2.2f, 0f, 1.6f, -2.2f, 0f, -1.6f, -0.6f, 0f, 0f, -0.8f, 0.8f, 0.4f}}),
            // 残像ステップ: 低く構えて一瞬で抜ける
            new Move(550, new float[][]{
                    {0f, 1.5f, 0f, 0.3f, -1.2f, 0.8f, 0f, 0.2f, 0.3f, -0.5f, 0.9f, -0.9f, 0f},
                    {0.6f, 1.5f, 0f, 0.3f, -1.2f, 0.8f, 0f, 0.2f, 0.3f, -0.5f, 0.9f, -0.9f, 0f},
                    {1f, -0.8f, 1f, 0f, 0.6f, 0f, -0.3f, 0f, 0f, 0.4f, 0f, 0f, 0f}}),
            // 分身かく乱: 顔の前で印を結ぶ
            new Move(900, new float[][]{
                    {0f, -1.5f, -0.5f, 0f, -1.5f, 0.5f, 0f, 0f, 0f, 0f, 0f, 0f, 0f},
                    {0.25f, -1.75f, -0.62f, 0f, -1.35f, 0.62f, 0f, 0.2f, 0f, 0f, 0f, 0f, 0f},
                    {0.5f, -1.35f, -0.62f, 0f, -1.75f, 0.62f, 0f, 0.2f, 0f, 0f, 0f, 0f, 0f},
                    {0.75f, -1.6f, -0.65f, 0f, -1.6f, 0.65f, 0f, 0.3f, 0f, 0f, 0f, 0f, 0f},
                    {1f, -0.3f, 0f, 1.3f, -0.3f, 0f, -1.3f, -0.1f, 0f, 0f, 0f, 0f, 0f}}),
            // 浸食: 片手をかざし、もう片手で腕を押さえる
            new Move(1100, new float[][]{
                    {0f, -1.57f, 0f, 0f, -1.2f, 0.9f, 0f, 0f, 0f, -0.4f, 0f, 0f, 0f},
                    {0.2f, -1.62f, -0.05f, 0f, -1.3f, 0.95f, 0f, 0.1f, 0f, -0.45f, -0.3f, 0.3f, 0f},
                    {0.45f, -1.5f, 0.05f, 0f, -1.3f, 0.95f, 0f, 0.1f, 0f, -0.45f, -0.3f, 0.3f, 0f},
                    {0.7f, -1.64f, -0.03f, 0f, -1.3f, 0.95f, 0f, 0.1f, 0f, -0.45f, -0.3f, 0.3f, 0f},
                    {1f, -1.57f, 0f, 0f, -1.2f, 0.9f, 0f, 0f, 0f, -0.4f, 0f, 0f, 0f}}),
            // 千の残像: 左右の高速連続斬り
            new Move(2400, new float[][]{
                    {0f, -0.6f, -0.8f, 0f, -0.6f, 0.8f, 0f, 0.2f, 0f, 0f, 0f, 0f, 0f},
                    {0.0714f, -2.2f, 0.9f, 0f, 1.2f, 0f, -0.4f, 0f, 0f, 0.6f, -0.7f, 0.7f, 0f},
                    {0.143f, 1.2f, 0f, 0.4f, -2.2f, -0.9f, 0f, 0f, 0f, -0.6f, 0.7f, -0.7f, 0f},
                    {0.214f, -2.2f, 0.9f, 0f, 1.2f, 0f, -0.4f, 0f, 0f, 0.6f, -0.7f, 0.7f, 0f},
                    {0.286f, 1.2f, 0f, 0.4f, -2.2f, -0.9f, 0f, 0f, 0f, -0.6f, 0.7f, -0.7f, 0f},
                    {0.357f, -2.2f, 0.9f, 0f, 1.2f, 0f, -0.4f, 0f, 0f, 0.6f, -0.7f, 0.7f, 0f},
                    {0.429f, 1.2f, 0f, 0.4f, -2.2f, -0.9f, 0f, 0f, 0f, -0.6f, 0.7f, -0.7f, 0f},
                    {0.5f, -2.2f, 0.9f, 0f, 1.2f, 0f, -0.4f, 0f, 0f, 0.6f, -0.7f, 0.7f, 0f},
                    {0.571f, 1.2f, 0f, 0.4f, -2.2f, -0.9f, 0f, 0f, 0f, -0.6f, 0.7f, -0.7f, 0f},
                    {0.643f, -2.2f, 0.9f, 0f, 1.2f, 0f, -0.4f, 0f, 0f, 0.6f, -0.7f, 0.7f, 0f},
                    {0.714f, 1.2f, 0f, 0.4f, -2.2f, -0.9f, 0f, 0f, 0f, -0.6f, 0.7f, -0.7f, 0f},
                    {0.786f, -2.2f, 0.9f, 0f, 1.2f, 0f, -0.4f, 0f, 0f, 0.6f, -0.7f, 0.7f, 0f},
                    {0.857f, 1.2f, 0f, 0.4f, -2.2f, -0.9f, 0f, 0f, 0f, -0.6f, 0.7f, -0.7f, 0f},
                    {1f, 0.4f, 0f, 1.2f, 0.4f, 0f, -1.2f, 0.4f, 0f, 0f, 0f, 0f, 0.2f}}),
            // コマンド: 格ゲーのように構えて拳を突き出す
            new Move(600, new float[][]{
                    {0f, -0.6f, -0.3f, 0f, -1.3f, 0.5f, 0f, 0f, 0f, -0.6f, 0.4f, -0.4f, 0f},
                    {0.35f, 0.3f, 0f, 0.3f, -1.3f, 0.5f, 0f, 0f, 0f, -0.7f, 0.4f, -0.4f, 0f},
                    {0.6f, -1.6f, -0.1f, 0f, 0.5f, 0f, -0.3f, 0f, 0f, 0.5f, -0.6f, 0.6f, 0f},
                    {1f, -1.6f, -0.1f, 0f, 0.5f, 0f, -0.3f, 0f, 0f, 0.5f, -0.6f, 0.6f, 0f}}),
            // バグ: 体がカクカクと壊れた動きをする
            new Move(1200, new float[][]{
                    {0f, -1.6f, 0f, 0f, 0f, 0f, 0f, 0f, 0f, 0f, 0f, 0f, 0f},
                    {0.15f, -1.6f, 0f, 0f, -2.8f, 0f, -1.2f, 0.2f, 0.9f, -0.4f, 0f, 0f, 0f},
                    {0.16f, -0.2f, 0.8f, 1.4f, -1.6f, 0.3f, 0f, -0.5f, -0.9f, 0.5f, -0.8f, 0f, 0f},
                    {0.4f, -0.2f, 0.8f, 1.4f, -1.6f, 0.3f, 0f, -0.5f, -0.9f, 0.5f, -0.8f, 0f, 0f},
                    {0.41f, -3f, 0f, 0.2f, 0.8f, 0f, -1.6f, 0.7f, 0.2f, -0.6f, 0f, 0.9f, 0f},
                    {0.65f, -3f, 0f, 0.2f, 0.8f, 0f, -1.6f, 0.7f, 0.2f, -0.6f, 0f, 0.9f, 0f},
                    {0.66f, -1.6f, 0f, 0f, -1.6f, 0f, 0f, 0f, 1.2f, 0f, 0f, 0f, 0f},
                    {1f, -1.6f, 0f, 0f, -1.6f, 0f, 0f, 0f, 0f, 0f, 0f, 0f, 0f}}),
            // ハック: キーボードを打ってから指をさす
            new Move(1100, new float[][]{
                    {0f, -1.1f, -0.3f, 0f, -1.1f, 0.3f, 0f, 0.4f, 0f, 0f, 0f, 0f, 0f},
                    {0.1f, -1.3f, -0.3f, 0f, -0.9f, 0.3f, 0f, 0.4f, 0f, 0f, 0f, 0f, 0f},
                    {0.2f, -0.9f, -0.3f, 0f, -1.3f, 0.3f, 0f, 0.4f, 0f, 0f, 0f, 0f, 0f},
                    {0.3f, -1.3f, -0.3f, 0f, -0.9f, 0.3f, 0f, 0.4f, 0f, 0f, 0f, 0f, 0f},
                    {0.4f, -0.9f, -0.3f, 0f, -1.3f, 0.3f, 0f, 0.4f, 0f, 0f, 0f, 0f, 0f},
                    {0.6f, -1.57f, 0f, 0f, 0.2f, 0f, -0.4f, 0f, 0f, -0.3f, 0f, 0f, 0f},
                    {1f, -1.57f, 0f, 0f, 0.2f, 0f, -0.4f, 0f, 0f, -0.3f, 0f, 0f, 0f}}),
            // 完全攻略: 本を読んで、ページを閉じ、拳を高く上げる
            new Move(4200, new float[][]{
                    {0f, -1.1f, -0.5f, 0f, -1.1f, 0.5f, 0f, 0.55f, 0f, 0f, 0f, 0f, 0f},
                    {0.09f, -1.3f, -0.8f, 0f, -1.1f, 0.5f, 0f, 0.55f, -0.15f, 0f, 0f, 0f, 0f},
                    {0.16f, -1.2f, 0.2f, 0f, -1.1f, 0.5f, 0f, 0.55f, 0.2f, 0f, 0f, 0f, 0f},
                    {0.23f, -1.1f, -0.6f, 0f, -1.1f, 0.6f, 0f, 0.1f, 0f, 0f, 0f, 0f, 0f},
                    {0.33f, -1.57f, 0f, 0f, 0.3f, 0f, -0.3f, -0.1f, 0f, -0.3f, -0.2f, 0.2f, 0f},
                    {0.7f, -1.57f, 0f, 0f, 0.3f, 0f, -0.3f, -0.1f, 0f, -0.3f, -0.2f, 0.2f, 0f},
                    {0.8f, -3f, 0f, 0.15f, 0.1f, 0f, -0.5f, -0.5f, 0f, 0f, 0f, 0f, 0.2f},
                    {1f, -3f, 0f, 0.15f, 0.1f, 0f, -0.5f, -0.5f, 0f, 0f, 0f, 0f, 0.2f}})
    };

    static void play(int entityId, int pose) {
        if (pose >= 0 && pose < MOVES.length) PLAYING.put(entityId, new Playing(pose, System.currentTimeMillis()));
    }

    static void clear() {
        PLAYING.clear();
    }

    private static float mix(float from, float to, float w) {
        return from + (to - from) * w;
    }

    private static void set(ModelPart part, float w, float pitch, float yaw, float roll) {
        part.pitch = mix(part.pitch, pitch, w);
        part.yaw = mix(part.yaw, yaw, w);
        part.roll = mix(part.roll, roll, w);
    }

    public static void apply(int entityId, PlayerEntityModel<?> model) {
        Playing playing = PLAYING.get(entityId);
        if (playing == null) return;
        Move move = MOVES[playing.pose()];
        float t = (System.currentTimeMillis() - playing.start()) / (float) move.millis();
        if (t >= 1f) {
            PLAYING.remove(entityId);
            return;
        }
        float[][] frames = move.frames();
        int next = 1;
        while (next < frames.length - 1 && frames[next][0] < t) next++;
        float[] a = frames[next - 1];
        float[] b = frames[next];
        float k = Math.max(0f, Math.min(1f, (t - a[0]) / (b[0] - a[0])));
        k = k * k * (3f - 2f * k);
        float[] v = new float[a.length];
        for (int i = 1; i < a.length; i++) v[i] = mix(a[i], b[i], k);
        // 出だしと終わりは普段の姿勢となめらかにつなぐ
        float w = Math.max(0f, Math.min(1f, Math.min(t * 8f, (1f - t) * 6f)));

        set(model.rightArm, w, v[1], v[2], v[3]);
        set(model.leftArm, w, v[4], v[5], v[6]);
        model.head.pitch = mix(model.head.pitch, v[7], w);
        model.head.yaw = mix(model.head.yaw, model.head.yaw + v[8], w);
        model.body.yaw = mix(model.body.yaw, v[9], w);
        set(model.rightLeg, w, v[10], 0f, v[12]);
        set(model.leftLeg, w, v[11], 0f, -v[12]);

        model.hat.copyTransform(model.head);
        model.jacket.copyTransform(model.body);
        model.rightSleeve.copyTransform(model.rightArm);
        model.leftSleeve.copyTransform(model.leftArm);
        model.rightPants.copyTransform(model.rightLeg);
        model.leftPants.copyTransform(model.leftLeg);
    }
}
