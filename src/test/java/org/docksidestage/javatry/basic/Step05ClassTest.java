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
package org.docksidestage.javatry.basic;

import org.docksidestage.bizfw.basic.buyticket.Ticket;
import org.docksidestage.bizfw.basic.buyticket.TicketBooth;
import org.docksidestage.bizfw.basic.buyticket.TicketBooth.TicketShortMoneyException;
import org.docksidestage.bizfw.basic.buyticket.TicketBuyResult;
import org.docksidestage.unit.PlainTestCase;

/**
 * The test of class. <br>
 * Operate exercise as javadoc. If it's question style, write your answer before test execution. <br>
 * (javadocの通りにエクササイズを実施。質問形式の場合はテストを実行する前に考えて答えを書いてみましょう) <br>
 * 
 * If ambiguous requirement exists, you can determine specification that seems appropriate. <br>
 * (要件が曖昧なところがあれば、適切だと思われる仕様を決めても良いです)
 * 
 * @author jflute
 * @author shunji suzuki
 */
public class Step05ClassTest extends PlainTestCase {

    // ===================================================================================
    //                                                                          How to Use
    //                                                                          ==========
    /**
     * What string is sea variable at the method end? <br>
     * (メソッド終了時の変数 sea の中身は？)
     */
    // TicketBooth は7400円の10枚のチケット売られている
    // salesProceeds: Integer

    public void test_class_howToUse_basic() {
        TicketBooth booth = new TicketBooth();
        booth.buyOneDayPassport(7400);
        int sea = booth.getQuantity();
        log(sea); // your answer? => 9 | o
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_class_howToUse_overpay() {
        TicketBooth booth = new TicketBooth();
        booth.buyOneDayPassport(10000);
        Integer sea = booth.getSalesProceeds();
        log(sea); // your answer? => 10000 | o (修正後は 7400)
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_class_howToUse_nosales() {
        TicketBooth booth = new TicketBooth();
        Integer sea = booth.getSalesProceeds(); // Integer初期値だからnullか
        log(sea); // your answer? => null | o
    }

    /** Same as the previous method question. (前のメソッドの質問と同じ) */
    public void test_class_howToUse_wrongQuantity() {
        Integer sea = doTest_class_ticket_wrongQuantity();
        log(sea); // your answer? => 9 | o (修正後は 10)
    }

    private Integer doTest_class_ticket_wrongQuantity() {
        TicketBooth booth = new TicketBooth();
        int handedMoney = 7399;
        try {
            booth.buyOneDayPassport(handedMoney); // 所持金足りなくてもデクリメントしてるから9
            fail("always exception but none");
        } catch (TicketShortMoneyException continued) {
            log("Failed to buy one-day passport: money=" + handedMoney, continued);
        }
        return booth.getQuantity();
    }

    // ===================================================================================
    //                                                                           Let's fix
    //                                                                           =========
    /**
     * Fix the problem of ticket quantity reduction when short money. (Don't forget to fix also previous exercise answers) <br>
     * (お金不足でもチケットが減る問題をクラスを修正して解決しましょう (以前のエクササイズのanswerの修正を忘れずに))
     */
    public void test_class_letsFix_ticketQuantityReduction() {
        Integer sea = doTest_class_ticket_wrongQuantity();
        log(sea); // should be max quantity, visual check here
        // done
    }

    /**
     * Fix the problem of sales proceeds increased by handed money. (Don't forget to fix also previous exercise answers) <br>
     * (受け取ったお金の分だけ売上が増えていく問題をクラスを修正して解決しましょう (以前のエクササイズのanswerの修正を忘れずに))
     */
    public void test_class_letsFix_salesProceedsIncrease() {
        TicketBooth booth = new TicketBooth();
        booth.buyOneDayPassport(10000);
        Integer sea = booth.getSalesProceeds();
        log(sea); // should be same as one-day price, visual check here
        // done salesProceedsに受け取ったお金ではなく単価を足す
    }

    // #1on1: 二つの特徴的なバグ (2026/10/19)
    // お金不足でもチケットが減る問題: 複数行の流れのバグ
    //  → (TicketBoothでメモ書いた通り) 比較的、見つけにくい (やっかい)
    //  → 今回は異常時じゃないと顕在化しないバグなので、テストでも見つけづらい
    //
    // 受け取ったお金の分だけ売上が増えていく問題: 単行のロジックのバグ
    //  → 比較的、見つけやすい (一行だけの論理でおかしいことがわかるから、前後関係見なくても見つけられる)
    //
    // レビューワーになったとき、実装者のとき、流れのバグの方は特に、意識して見た方がいい。
    // AIも流れのバグはまだまだ見逃すこともあるようなので、それこそ人間が業務的な流れのバグを見つけあげる。

    // #1on1: UnitTestどこまで頑張る話 (2026/10/19)
    // $現場でも色々悩むことがある
    // 今回の件が、UnitTestでちゃんと見つかるように実装されているか？
    // AIにいかに理想のアサートを書かせるか？人間がいかにその理想を知ってるか？

    // done jflute 次回1on1ここから (2026/10/19)
    /**
     * Make method for buying two-day passport (price is 13200). (which can return change as method return value)
     * (TwoDayPassport (金額は13200) も買うメソッドを作りましょう (戻り値でお釣りをちゃんと返すように))
     */
    public void test_class_letsFix_makeMethod_twoday() {
        TicketBooth booth = new TicketBooth();
        int money = 14000;
        // 戻り値が TicketBuyResult になったので、お釣りは buyResult.getChange() で取る
        TicketBuyResult buyResult = booth.buyTwoDayPassport(money);
        int change = buyResult.getChange();
        Integer sea = booth.getSalesProceeds() + change;
        log(sea); // should be same as money | o

        // and show two-day passport quantity here
        // 在庫はOneDayと共有で、TwoDayも1枚減らす仕様にしたので 10 - 1 = 9 | o
        log(booth.getQuantity());
        // 10 - 1 = 9 | o
        //
        // 一回目の回答で間違えたところ
        // x 料金: 定数は作らず ONE_DAY_PRICE * 2 で出す（13200を見落としていた）
        //   → 7400 * 2 = 14800 で、問題文の 13200 にならない (2日券はまとめ買いで安い)
        //   → TWO_DAY_PRICE として素直に持つ。個人的には割引率とかの定数作って日数ごとに安くなる仕組みにしたい。
        // #1on1: 業務の値段の決めが計算で求まるのか？感覚的な決めなのか？そこ次第ではあるかも。 (2026/11/11)
    }

    /**
     * Recycle duplicate logics between one-day and two-day by e.g. private method in class. (And confirm result of both before and after) <br>
     * (OneDayとTwoDayで冗長なロジックがあったら、クラス内のprivateメソッドなどで再利用しましょう (修正前と修正後の実行結果を確認))
     */
    public void test_class_letsFix_refactor_recycle() {
        TicketBooth booth = new TicketBooth();
        booth.buyOneDayPassport(10000);
        log(booth.getQuantity(), booth.getSalesProceeds()); // should be same as before-fix
        // done 修正前: 9, 7400 → 修正後: 9, 7400
        // 違うのは料金だけなので、料金を引数にしてお釣りを返す private メソッドに共通化
        //
        // 共通化してて気づいた: quantity は OneDay/TwoDay で共通でいいの？
        // 実際のパークだと券種ごとに在庫を分けるほうが自然そう
        // #1on1: いいね、いいの？って思った事自体がいい (2026/11/11)
        // 業務のイメージを持つこと自体もトレーニング。
    }

    // ===================================================================================
    //                                                                           Challenge
    //                                                                           =========
    /**
     * Now you cannot get ticket if you buy one-day passport, so return Ticket class and do in-park. <br>
     * (OneDayPassportを買ってもチケットをもらえませんでした。戻り値でTicketクラスを戻すようにしてインしましょう)
     */
    public void test_class_moreFix_return_ticket() {
        TicketBooth booth = new TicketBooth();
        Ticket oneDayPassport = booth.buyOneDayPassport(10000);
        log(oneDayPassport.getDisplayPrice()); // should be same as one-day price
        log(oneDayPassport.isAlreadyIn()); // should be false
        oneDayPassport.doInPark();
        log(oneDayPassport.isAlreadyIn()); // should be true
        // done 戻り値をTicketにして、buyOneDayPassport()の中で new Ticket(ONE_DAY_PRICE) して返す
        // チケットの種類はワンデイ、ツーデイで違うのでそれぞれで返す。お釣りの計算は共通処理のまま
    }

    /**
     * Now also you cannot get ticket if two-day passport, so return class that has ticket and change. <br>
     * (TwoDayPassportもチケットをもらえませんでした。チケットとお釣りを戻すクラスを作って戻すようにしましょう)
     */
    public void test_class_moreFix_return_whole() {
        TicketBooth booth = new TicketBooth();
        int handedMoney = 20000;
        TicketBuyResult buyResult = booth.buyTwoDayPassport(handedMoney);
        Ticket twoDayPassport = buyResult.getTicket();
        int change = buyResult.getChange();
        log(twoDayPassport.getDisplayPrice() + change); // should be same as money
        // done TicketBuyResult を buyticketパッケージに作って、ticket と change を final で持つ
        // 13200 + 6800 = 20000
    }

    // done jflute 次回1on1ここから (2026/11/11)
    /**
     * Now you can use only one in spite of two-day passport, so fix Ticket to be able to handle plural days. <br>
     * (TwoDayPassportなのに一回しか利用できません。複数日数に対応できるようにTicketを修正しましょう)
     */
    public void test_class_moreFix_usePluralDays() {
        TicketBooth booth = new TicketBooth();
        Ticket twoDayPassport = booth.buyTwoDayPassport(13200).getTicket();
        log(twoDayPassport.getRemainingDays()); // 2 | o
        twoDayPassport.doInPark(); // 1日目
        log(twoDayPassport.getRemainingDays(), twoDayPassport.isAlreadyIn()); // 1, true | o
        twoDayPassport.doInPark(); // 2日目 (修正前はここで IllegalStateException)
        log(twoDayPassport.getRemainingDays(), twoDayPassport.isAlreadyIn()); // 0, true | o
        try {
            twoDayPassport.doInPark(); // 3日目は入れないはず
            fail("always exception but none");
        } catch (IllegalStateException continued) {
            log("Failed to in-park: remainingDays=" + twoDayPassport.getRemainingDays(), continued);
        }
        // 考えたこと:
        // - boolean alreadyIn (使ったか/使ってないか) の2択では、「1日目は使ったけど2日目はまだ」を表せない
        //   → 回数 (int) に変える
        // - 「残り日数」を1つだけ持って減らしていく案もあった (remainingDays = 2 → 1 → 0)
        //   → 元の日数がわからなくなる (2日券だったのか？が消える) ので、usableDays と usedDays の2つにした
        //   → 残り日数は getRemainingDays() で計算して返す (計算で出せるものはフィールドにしない)
        // - isAlreadyIn() の意味をどうするか迷った
        //   元のコメントは "true means this ticket is unavailable" (使えない = true)
        //   1日券なら「入った = 使えない」で同じだが、2日券だと1日目の後は「入った けど まだ使える」
        //   → 名前 (already in = もう入った) に合わせて「1回でも入ったか」にした
        //   → 「もう使えないか」が欲しい人は getRemainingDays() == 0 で判定できる
        //   (名前とコメントの意味がズレたまま残るのが一番まずいので、フィールドごと消した)
        // - 1日券 (test_class_moreFix_return_ticket) の結果が変わらないことも確認: 7400, false, true | o

        // #1on1: Ticket.javaの方で書いたけど、isAlreadyIn()の互換性も気にしないといけない (2026/12/09)
    }

    // TODO jflute 次回1on1ここから (2026/12/09)
    /**
     * Accurately determine whether type of bought ticket is two-day passport or not by if-statement. (fix Ticket classes if needed) <br>
     * (買ったチケットの種別がTwoDayPassportなのかどうかをif文で正確に判定してみましょう。(必要ならTicketクラスたちを修正))
     */
    public void test_class_moreFix_whetherTicketType() {
        // uncomment when you implement this exercise
        //TicketBooth booth = new TicketBooth();
        //Ticket oneDayPassport = booth.buyOneDayPassport(10000);
        //showTicketIfNeeds(oneDayPassport);
        //TicketBuyResult buyResult = booth.buyTwoDayPassport(10000);
        //Ticket twoDayPassport = buyResult.getTicket();
        //showTicketIfNeeds(twoDayPassport);
    }

    // uncomment when you implement this exercise
    //private void showTicketIfNeeds(Ticket ticket) {
    //    if (xxxxxxxxxxxxxxxxxx) { // write determination for two-day passport
    //        log("two-day passport");
    //    } else {
    //        log("other");
    //    }
    //}

    // ===================================================================================
    //                                                                           Good Luck
    //                                                                           =========
    /**
     * Fix it to be able to buy four-day passport (price is 22400). <br>
     * (FourDayPassport (金額は22400) のチケットも買えるようにしましょう)
     */
    public void test_class_moreFix_wonder_four() {
        // your confirmation code here
    }

    /**
     * Fix it to be able to buy night-only two-day passport (price is 7400), which can be used at only night. <br>
     * (NightOnlyTwoDayPassport (金額は7400) のチケットも買えるようにしましょう。夜しか使えないようにしましょう)
     */
    public void test_class_moreFix_wonder_night() {
        // your confirmation code here
    }

    // ===================================================================================
    //                                                                         Bonus Stage
    //                                                                         ===========
    /**
     * Refactor the code to the best readable code you can think of. <br>
     * (自分の中で思う最高に可読性の高いコードにリファクタリングしてみましょう)
     */
    public void test_class_moreFix_yourRefactoring() {
        // your confirmation code here
    }

    /**
     * Write intelligent JavaDoc comments seriously on the public classes/constructors/methods of the Ticket class. <br>
     * (Ticketクラスのpublicなクラス/コンストラクター/メソッドに、気の利いたJavaDocコメントを本気で書いてみましょう) <br>
     * <br>
     * Seriously → With the intention that the Ticket class (for example) becomes open source and is used by hundreds of people. <br>
     * (本気で → Ticketクラスが(例えば)オープンソースになって何百人の人から利用される想定のつもりで。)
     */
    public void test_class_moreFix_yourSuperJavaDoc() {
        // your confirmation code here
    }

    // ===================================================================================
    //                                                                         Devil Stage
    //                                                                         ===========
    /**
     * If your specification is to share inventory (quantity) between OneDay/TwoDay/...,
     * change the specification to separate inventory for each OneDay/TwoDay/.... <br>
     * (もし、OneDay/TwoDay/...で在庫(quantity)を共有する仕様になってたら、
     * OneDay/TwoDay/...ごとに在庫を分ける仕様に変えてみましょう)
     */
    public void test_class_moreFix_zonedQuantity() {
        // your confirmation code here
    }
}