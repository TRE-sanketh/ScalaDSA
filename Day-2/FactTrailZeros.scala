package day2

import scala.util.control.Breaks.break


object FactTrailZeros extends App {


  /*

  Given an integer n, return the number of trailing zeroes in n!.

  Note that n! = n * (n - 1) * (n - 2) * ... * 3 * 2 * 1.



  Example 1:

  Input: n = 3
  Output: 0
  Explanation: 3! = 6, no trailing zero.
  Example 2:

  Input: n = 5
  Output: 1
  Explanation: 5! = 120, one trailing zero.
  Example 3:

  Input: n = 0
  Output: 0


  Constraints:

  0 <= n <= 104

   */
  val num=5

  def calcFact(n:Int ):Int={
  if(n==0) return 1;

  n*calcFact(n-1)
  }



  val numString:String = calcFact(13).toString
  var zeroCounter=0
  var foundZero = true

  for (i <- numString.length - 1 to 0 by -1 if foundZero) {
    if (numString(i) == '0') {
      zeroCounter += 1
    }else {
      foundZero=false
    }
  }

  println(zeroCounter)

  def trailingZeroes(n: Int): Int = {

    var res=0;
    var counter=1;

    while (math.pow(5, counter) <= n) {
      res += (n / math.pow(5, counter)).toInt
      counter += 1
    }
    res

  }

  
  println(trailingZeroes(13))


}
