package com.example.lib.android_related.arrays

fun main() {
//    Input: prices = [7,1,5,3,6,4]
//    Output: 5
    val nums = intArrayOf(7, 1, 5, 3, 6, 4)
//    val nums = intArrayOf(7, 6, 4, 3, 1)
//    val nums = intArrayOf(1, 2)
    print(timeToSellStocks2(nums))
}

fun timeToSellStocks2(prices: IntArray): Int {
    var result = 0

    for (i in 0 until prices.size - 1) {
        if (prices[i] < prices[i + 1]) {
            val profit = prices[i + 1] - prices[i]
            result += profit
        }
    }
    return result
}
