fun main() {
    println("جدول ضرب 5:")
    for (i in 1..10) {
        println("5 x $i = ${5 * i}")
    }
    
    var sum = 0
    for (i in 1..100) {
        sum += i
    }
    println("مجموع الأعداد من 1 إلى 100: $sum")
}