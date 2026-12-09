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
            throw new IllegalStateException("This ticket is already used up: displayedPrice=" + displayPrice + ", usableDays=" + usableDays);
        }
        ++usedDays;
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                            ========
    public int getDisplayPrice() {
        return displayPrice;
    }

    public boolean isAlreadyIn() {
        return usedDays > 0;
    }

    public int getRemainingDays() {
        return usableDays - usedDays;
    }
}
