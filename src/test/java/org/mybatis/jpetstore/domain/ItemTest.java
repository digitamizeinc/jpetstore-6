/*
 *    Copyright 2010-2026 the original author or authors.
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *       https://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */
package org.mybatis.jpetstore.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/**
 * The Class ItemTest.
 */
class ItemTest {

  /**
   * Zero quantity is not low stock because it is back ordered.
   */
  @Test
  void zeroQuantityIsNotLowStock() {
    Item item = new Item();
    item.setQuantity(0);

    assertThat(item.isLowStock()).isFalse();
  }

  /**
   * One unit left is low stock.
   */
  @Test
  void oneUnitLeftIsLowStock() {
    Item item = new Item();
    item.setQuantity(1);

    assertThat(item.isLowStock()).isTrue();
  }

  /**
   * One below the threshold is low stock.
   */
  @Test
  void oneBelowThresholdIsLowStock() {
    Item item = new Item();
    item.setQuantity(Item.LOW_STOCK_THRESHOLD - 1);

    assertThat(item.isLowStock()).isTrue();
  }

  /**
   * Quantity at the threshold is not low stock.
   */
  @Test
  void quantityAtThresholdIsNotLowStock() {
    Item item = new Item();
    item.setQuantity(Item.LOW_STOCK_THRESHOLD);

    assertThat(item.isLowStock()).isFalse();
  }

  /**
   * Plenty of stock is not low stock.
   */
  @Test
  void plentyOfStockIsNotLowStock() {
    Item item = new Item();
    item.setQuantity(100);

    assertThat(item.isLowStock()).isFalse();
  }

}
