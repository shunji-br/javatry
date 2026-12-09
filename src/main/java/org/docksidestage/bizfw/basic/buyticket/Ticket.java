/*
 * Copyright 2019-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language
 * governing permissions and limitations under the License.
 */
package org.docksidestage.bizfw.basic.buyticket;

// #1on1: O/Rマッパーについて (2026/11/20)
// $Pythonのdjangoのイメージだったら、DBFluteちょっと違った
// o DDL, スキーマ定義、どこが元なのか？
// o 実装面のConditionBeanみたいな
//
// DBFluteのお話:
// o Introductionでコンセプト説明
// o DB管理支援ツール
// o ConditionBeanのライブコーディング (FK情報まで使って自動生成)
// o 外だしSQLの概要
// o 実務でビュー使った話
/**
 * @author jflute
 * @author shunji.suzuki
 */
public class Ticket {

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    private final int displayPrice; // written on ticket, park guest can watch this
    private final int usableDays; // e.g. one-day passport is 1, two-day passport is 2
    private int usedDays; // how many times in-park by this ticket, 0 means not used yet

    // ===================================================================================
    //                                                                         Constructor
    //                                                                         ===========
    public Ticket(int displayPrice, int usableDays) {
        this.displayPrice = displayPrice;
        this.usableDays = usableDays;
    }

    // ===================================================================================
    //                                                                             In Park
    //                                                                             =======
    public void doInPark() {
        if (usedDays >= usableDays) {
            throw new IllegalStateException(
                    "This ticket is already used up: displayedPrice=" + displayPrice + ", usableDays=" + usableDays);
        }
        ++usedDays;
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                            ========
    public int getDisplayPrice() {
        return displayPrice;
    }

    // #1on1: 元々、unavailableなニュアンスで使われていた可能性がある (2026/12/09)
    // isAlreadyIn()を利用しているプログラムも、unavailableなニュアンスで呼び出していたら...
    // usedDays > 0 の実装に変えたことで、意味が変わってしまって予期せぬ挙動にならないか？
    // ということで、互換性を気をつける話。
    // javatryとしては呼び出し側に意味を持たせてないので、結果どっちが良いということはないけど...
    // 「気にする」という行為はした方が良い。

    // #1on1: isAlreadyIn()という名前を変えたくなったとします (2026/12/09)
    // o isAlreadyIn()という名前をその今のタスク(プルリク単位)で直すか？
    // o isAlreadyIn()という名前をしばらく残すか？(別のタスクで修正するか？)
    // $今のチームでは別タスクで修正すると思う
    // $責務が別だったら別タスク(別プルリク)
    // $後でやりましょうリストに追加
    // $命名変更だけとかならすぐに実装してプルリクを重ねるもある
    // $ケースバイケース、リリースに影響するかどうか？影響範囲
    // 既存のローカル変数がへんてこりんだったときどうする？
    // $AIがあるのですぐにやっちゃうかも、でもプルリクは分ける
    // $プルリクは分ける行為自体もAIの支援があるので面倒さが下がっている
    //
    // 後でやりましょうリスト、本当にやるのか問題。
    // それがあって、その場で直しちゃおうポリシーも世の中存在する。
    // 「プルリクは分けるけどいますぐやる」ってのは理にかなってると思った。by jflute
    //
    // $記憶取り戻すの時間かかる
    // 素晴らしい、今すぐやったほうがトータルでは効率よいこといっぱい。
    // 後でやりましょうリストを消化する仕組みはある？
    // スクラムの最初に後でやりましょうリストの精査の時間がある。
    // リファクタリングチケットはどんどん後ろになっちゃう。
    // $悩ましい
    // o 毎週1時間リファクタリングタイム
    //  i ただし鉄則にすること
    //  i でないと何年も続かない
    // o 年末にリファクタリングタイム
    //  i お祭りみたいな感じ
    //  i ないよりマシ
    // セキュリティ対策も同じ理論になる。
    //
    public boolean isAlreadyIn() {
        return usedDays > 0;
    }

    // #1on1: getUsableDays() ではなく、getRemainingDays() にした意図は？ (2026/12/09)
    // $残り日数という概念が利用者にとって簡単に取得できる方が良いと思った
    // Good, 利用者にとっては残り日数の方が一番知りたいことかも。
    public int getRemainingDays() {
        return usableDays - usedDays;
    }
}
